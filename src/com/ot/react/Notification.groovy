package com.ot.react

class Notification implements Serializable {

    def script

    Notification(script) {
        this.script = script
    }

    def success(Map config = [:]) {
        send(
            status : "SUCCESS",
            title  : config.title,
            reason : config.message
        )
    }

    def failure(Map config = [:]) {
        send(
            status : "FAILED",
            title  : config.title,
            reason : config.message
        )
    }

    private void send(Map data) {

        def sonarSection = """
SonarQube Report:
• Project Key   : ${script.env.SONAR_PROJECT_KEY ?: 'N/A'}
• Quality Gate  : ${script.env.SONAR_QG_STATUS ?: 'N/A'}
• Dashboard URL :
${script.env.SONAR_DASHBOARD_URL ?: 'N/A'}
"""

        def msg = """${data.emoji} ${data.title} — ${data.status}

Job Name     : ${script.env.JOB_NAME}
Build Number : ${script.env.BUILD_NUMBER}

Reason:
${data.reason}

${sonarSection}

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
