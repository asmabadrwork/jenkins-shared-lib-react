package com.ot.react

class SonarScan implements Serializable {

    def steps

    SonarScan(steps) {
        this.steps = steps
    }

    void run(String projectKey, String projectName) {

        steps.stage('SonarQube Scan') {
            steps.withSonarQubeEnv('SonarQube') {
                steps.sh """
                  set -e
                  "\${SCANNER_HOME}/bin/sonar-scanner" \
                    -Dsonar.projectKey=${projectKey} \
                    -Dsonar.projectName=${projectName} \
                    -Dsonar.sources=. \
                    -Dsonar.exclusions=node_modules/** \
                    -Dsonar.host.url="\$SONAR_HOST_URL" \
                    -Dsonar.login="\$SONAR_AUTH_TOKEN"
                """
            }
        }

            steps.env.SONAR_PROJECT_KEY   = projectKey
            steps.env.SONAR_QG_STATUS    = qg.status
            steps.env.SONAR_DASHBOARD_URL =
                    "${steps.env.SONAR_HOST_URL}/dashboard?id=${projectKey}"

            if (qg.status != 'OK') {
                steps.error "SonarQube Quality Gate failed: ${qg.status}"
            }
        }
    }
}
