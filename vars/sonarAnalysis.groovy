def call(Map config = [:]) {

    echo " Starting SonarQube Scan..."

    withSonarQubeEnv(config.sonarInstance ?: 'sonarqube-server') {
        sh """
            sonar-scanner \
            -Dsonar.projectKey=${config.projectKey} \
            -Dsonar.projectName=${config.projectName} \
            -Dsonar.sources=. \
            -Dsonar.exclusions=node_modules/** \
            -Dsonar.host.url=$SONAR_HOST_URL \
            -Dsonar.login=$SONAR_AUTH_TOKEN
        """
    }

    echo "⏳ Waiting for Quality Gate..."
    timeout(time: 5, unit: 'MINUTES') {
        waitForQualityGate abortPipeline: false
    }
}
