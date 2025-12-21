package com.ot.react

class Notification {
    def script

    Notification(script) {
        this.script = script
    }

    def success(Map config = [:]) {
        send(
            status : "SUCCESS",
            emoji  : "✅",
            title  : config.title,
            reason : config.message
        )
    }

    def failure(Map config = [:]) {
        send(
            status : "FAILED",
            emoji  : "❌",
            title  : config.title,
            reason : config.message
        )
    }

    private void send(Map data) {
        def msg = """${data.emoji} ${data.title} ${data.status}

Job Name     : ${script.env.JOB_NAME}
Build Number : ${script.env.BUILD_NUMBER}

Reason:
${data.reason}

Build URL:
${script.env.BUILD_URL}
"""

        script.slackSend(
            channel: '#jenkins-alerts',
            tokenCredentialId: 'slack-token',
            message: msg
        )

        script.mail(
            to: 'downtimerakshak@gmail.com',
            subject: "${data.status}: ${data.title} | #${script.env.BUILD_NUMBER}",
            body: msg
        )
    }
}
