pipeline {
    agent any

    options {
        skipDefaultCheckout()
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                sh 'git rev-parse --short HEAD'
            }
        }

        stage('Identify') {
            steps {
                echo 'Jenkinsfile revision: v2'
            }
        }
    }
}