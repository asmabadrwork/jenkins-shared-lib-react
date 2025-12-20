package com.ot.react

class Checkout implements Serializable {

    def steps

    Checkout(steps) {
        this.steps = steps
    }

    void run(String repoUrl, String branch) {
        steps.stage('Checkout') {
            steps.git branch: branch, url: repoUrl
        }
    }
}
