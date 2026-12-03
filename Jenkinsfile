pipeline {
    agent {
        label 'linux-docker'
    }

    tools {
        maven 'maven-3'
    }

    parameters {
        booleanParam(
            name: 'RUN_EXTENDED_TESTS',
            defaultValue: false,
            description: '추가 배송비 테스트를 실행합니다.'
        )
    }

    environment {
        LAB_MODE = 'pipeline-control'
    }

    options {
        skipDefaultCheckout()
        timeout(time: 20, unit: 'MINUTES')
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
                sh 'git rev-parse --short HEAD'
                echo "LAB_MODE=${env.LAB_MODE}"
                echo "RUN_EXTENDED_TESTS=${params.RUN_EXTENDED_TESTS == true}"
            }
        }

        stage('Workspace Transfer') {
            steps {
                script {
                    def baseWorkspace = pwd()

                    ws("${baseWorkspace}@note-out") {
                        echo "OUT_WORKSPACE=${pwd()}"
                        writeFile file: 'agent-check.txt',
                                  text: "node=${env.NODE_NAME}, build=${env.BUILD_NUMBER}\n"
                        stash name: 'agent-check', includes: 'agent-check.txt'
                    }

                    ws("${baseWorkspace}@note-in") {
                        echo "IN_WORKSPACE=${pwd()}"
                        unstash 'agent-check'
                        echo "RESTORED=${readFile('agent-check.txt').trim()}"
                    }
                }
            }
        }

        stage('Basic Test') {
            steps {
                sh 'mvn -B clean -Dtest=ShippingFeeTest test'
            }
            post {
                always {
                    junit testResults: 'target/surefire-reports/TEST-lesson.ShippingFeeTest.xml',
                          allowEmptyResults: true
                }
            }
        }

        stage('Extended Test') {
            when {
                expression { params.RUN_EXTENDED_TESTS == true }
            }
            steps {
                sh 'mvn -B -Dtest=ShippingFeeExtendedTest test'
            }
            post {
                always {
                    junit testResults: 'target/surefire-reports/TEST-lesson.ShippingFeeExtendedTest.xml',
                          allowEmptyResults: true
                }
            }
        }
    }

    post {
        always {
            echo "BUILD_NUMBER=${env.BUILD_NUMBER}, RESULT=${currentBuild.currentResult}"
        }
    }
}