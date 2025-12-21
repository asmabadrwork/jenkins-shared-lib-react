package com.ot.react

class Checkout implements Serializable {

    def script

    Checkout(script) {
        this.script = script
    }

    def run(String repoUrl, String branch) {
        script.stage('Checkout') {
            script.git(
                url: repoUrl,
                branch: branch
            )
        }
    }
}
