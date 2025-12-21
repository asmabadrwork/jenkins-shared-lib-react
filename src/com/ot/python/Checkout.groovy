package com.ot.python

class Checkout implements Serializable {

    def steps

    Checkout(steps) {
        this.steps = steps
    }

    void run(String repoUrl, String branch) {
        steps.stage('Checkout') {
            steps.git url: repoUrl, branch: branch
        }
    }
}
