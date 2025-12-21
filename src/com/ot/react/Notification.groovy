package com.ot.common

class Notification implements Serializable {

    def steps

    Notification(steps) {
        this.steps = steps
    }

    // ---------- SUCCESS ----------
    void success(Map config = [:]) {
        send(
            status : "SUCCESS",
            emoji  : "✅",
            title  : config.title ?: "Job Success",
            reason : config.message ?: "Pipeline executed successfully"
        )
    }

    // ---------- FAILURE ----------
    void failure(Map config = [:]) {
        send(
            status : "FAILED",
            emoji  : "❌",
            title  : config.title ?: "Job Failed",
            reason : config.message ?: "Pipeline execution failed"
        )
    }

    // ---------- COMMON SENDER ----------
    private void send(Map data) {

        def msg = """${data.emoji} ${data.title} ${data.status}

Job Name     : ${steps.env.JOB_NAME}
Build Number : ${steps.env.BUILD_NUMBER}

Reason:
${data.reason}

Build URL:
${steps.env.BUILD_URL}
"""

        // ---- Slack ----
        steps.slackSend(
            channel: '#jenkins-alerts',
            tokenCredentialId: 'slack-token',
            message: msg
        )

        // ---- Email ----
        steps.mail(
            to: 'downtimerakshak@gmail.com',
            subject: "${data.status}: ${data.title} | #${steps.env.BUILD_NUMBER}",
            body: msg
        )
    }
}
