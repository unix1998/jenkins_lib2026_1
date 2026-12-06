// vars/deployApp.groovy
def call(body) {
    def config = [:]
    body.resolveStrategy = Closure.DELEGATE_FIRST
    body.delegate = config
    body()

    pipeline {
        agent any
        stages {
            stage('Deploy') {
                steps {
                    echo "Deploying ${config.appName} to ${config.environment}"
                    // Example using JFrog CLI or Artifactory:
                    // jf "rt u ${config.artifactPath} ${config.repoName}/"
                }
            }
        }
    }
}

