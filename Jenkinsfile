@Library('ot-shared-lib') _
node {

    stage("Setup Node") {
        // Get NodeJS installation path
        def nodeHome = tool name: 'node16', type: 'NodeJSInstallation'
        env.PATH = "${nodeHome}/bin:${env.PATH}"
        env.PATH = "${env.PATH}:/opt/sonar-scanner/bin"
    }

    stage("React Static Analysis") {
        reactStaticAnalysis(
            repo: "https://github.com/OT-MICROSERVICES/frontend",
            branch: "main"
        )
    }

    stage("SonarQube Analysis") {
        sonarAnalysis(
            sonarInstance: "sonarqube-server",
            projectKey: "frontend",
            projectName: "frontend"
        )
    }

    stage("Complete") {
        echo "All analysis stages completed!"
    }
}
