package com.ot.react

class NodeInstall implements Serializable {

    def steps

    NodeInstall(steps) {
        this.steps = steps
    }

    void run() {
        steps.stage('Install Dependencies') {
            steps.sh '''
              set -e
              node --version
              npm --version

              if [ -f package-lock.json ]; then
                npm ci
              else
                npm install
              fi
            '''
        }
    }
}
