// Pipeline Jenkins pour tpmaven.
// Outils attendus (Manage Jenkins > Tools) : JDK "jdk21" et Maven "maven3".
// Plugins : Git, Pipeline, JUnit, JaCoCo, Warnings Next Generation, SonarQube Scanner (optionnel).
pipeline {
    agent any

    tools {
        jdk 'jdk21'
        maven 'maven3'
    }

    // Build automatique tous les jours vers 1h du matin (H = minute choisie par Jenkins)
    triggers {
        cron('H 1 * * *')
    }

    options {
        timestamps()
        buildDiscarder(logRotator(numToKeepStr: '20'))
    }

    environment {
        MVN_ARGS = '--batch-mode --no-transfer-progress'
    }

    stages {
        stage('Build & tests') {
            steps {
                // verify : compile, tests Surefire, JaCoCo, jar (shade), zips (assembly)
                sh "mvn ${MVN_ARGS} clean verify"
            }
            post {
                always {
                    junit 'target/surefire-reports/TEST-*.xml'
                }
            }
        }

        stage('Qualité') {
            parallel {
                stage('JaCoCo') {
                    steps {
                        jacoco execPattern: 'target/jacoco.exec',
                               classPattern: 'target/classes',
                               sourcePattern: 'src/main/java'
                    }
                }
                stage('PMD') {
                    steps {
                        sh "mvn ${MVN_ARGS} pmd:pmd"
                        recordIssues tools: [pmdParser(pattern: 'target/pmd.xml')]
                    }
                }
                stage('SonarQube') {
                    when { expression { env.SONAR_HOST_URL != null } }
                    steps {
                        withSonarQubeEnv('sonar') {
                            sh "mvn ${MVN_ARGS} sonar:sonar"
                        }
                    }
                }
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'target/*.jar, target/*.zip', fingerprint: true
        }
    }
}
