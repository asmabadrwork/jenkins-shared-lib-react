package com.ot.react

import groovy.json.JsonOutput

class Notification implements Serializable {

    def steps

    Notification(steps) {
        this.steps = steps
    }

    void success() {
        send("SUCCESS")
    }

    void failure() {
        send("FAILURE")
    }

    private void send(String status) {

        def time = steps.sh(
            script: "TZ=Asia/Kolkata date +'%Y-%m-%d %H:%M:%S'",
            returnStdout: true
        ).trim()

        def message = """
${status}: React Static Code Analysis

Job      : ${steps.env.JOB_NAME}
Build    : #${steps.env.BUILD_NUMBER}
Time     : ${time}
URL      : ${steps.env.BUILD_URL}
"""

        // Slack
        steps.withCredentials([
            steps.string(credentialsId: 'slack-webhook', variable: 'SLACK_URL')
        ]) {
            def payload = JsonOutput.toJson([text: message])
            steps.writeFile file: 'slack.json', text: payload
            steps.sh 'curl -s -X POST -H "Content-Type: application/json" --data @slack.json "$SLACK_URL" || true'
        }

        // Email
        steps.mail(
            to: 'downtimerakshak@gmail.com',
            subject: "${status}: ${steps.env.JOB_NAME} #${steps.env.BUILD_NUMBER}",
            body: message
        )
    }
}
