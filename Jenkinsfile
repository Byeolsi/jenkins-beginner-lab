@Library('jenkins-mid-maven@v1.0.0') _

pipeline {
    agent none

    options {
        skipDefaultCheckout()
        timeout(time: 20, unit: 'MINUTES')
    }

    stages {
        stage('Parallel Tests') {
            failFast false

            parallel {
                stage('Basic Tests') {
                    agent { label 'linux-docker' }
                    tools { maven 'maven-3' }

                    steps {
                        dir('basic-test') {
                            deleteDir()
                            checkout scm
                            mavenCheck 'ShippingFeeTest'
                            sh 'git rev-parse HEAD > .lab-basic-commit'
                            stash name: 'verified-basic', includes: '.lab-basic-commit'
                        }
                    }
                }

                stage('Extended Tests') {
                    agent { label 'linux-docker' }
                    tools { maven 'maven-3' }

                    steps {
                        dir('extended-test') {
                            deleteDir()
                            checkout scm
                            mavenCheck 'ShippingFeeExtendedTest'
                            sh 'git rev-parse HEAD > .lab-extended-commit'
                            stash name: 'verified-extended', includes: '.lab-extended-commit'
                        }
                    }
                }
            }
        }

        stage('Publish locally') {
            when {
                beforeInput true
                branch 'main'
                expression { currentBuild.currentResult == 'SUCCESS' }
            }

            input {
                id 'lab-release-approval'
                message '테스트를 통과한 JAR를 로컬에 보관합니까?'
                ok '릴리스 후보 보관'
                submitterParameter 'LAB_APPROVER'
            }

            agent { label 'linux-docker' }
            tools { maven 'maven-3' }

            steps {
                echo "APPROVED_BY=${env.LAB_APPROVER}"

                dir('publish-src') {
                    deleteDir()
                    checkout scm
                    unstash 'verified-basic'
                    unstash 'verified-extended'

                    sh '''
                        actual_commit=$(git rev-parse HEAD)
                        if [ "$(cat .lab-basic-commit)" != "$actual_commit" ] ||
                           [ "$(cat .lab-extended-commit)" != "$actual_commit" ]; then
                            echo 'Checked out commit differs from the tested commit.' >&2
                            exit 1
                        fi
                        echo "VERIFIED_COMMIT=$actual_commit"
                    '''

                    sh 'mvn -B -DskipTests clean package'

                    withCredentials([string(credentialsId: 'mid-lab-publish',
                                            variable: 'LAB_PUBLISH_TOKEN')]) {
                        sh '''
                            set +x
                            test -n "$LAB_PUBLISH_TOKEN"
                            mkdir -p release-candidate
                            cp target/jenkins-beginner-lab-1.0.0.jar release-candidate/
                            echo 'LAB_CREDENTIAL_CHECK_OK'
                        '''
                    }

                    sh '''
                        set +x
                        test -z "${LAB_PUBLISH_TOKEN:-}"
                        echo 'LAB_CREDENTIAL_SCOPE_ENDED'
                    '''
                }

                archiveArtifacts artifacts: 'publish-src/release-candidate/jenkins-beginner-lab-1.0.0.jar',
                                 fingerprint: true
            }
        }
    }
}