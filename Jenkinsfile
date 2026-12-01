pipeline {
    agent any

    options {
        timestamps()
        disableConcurrentBuilds()
    }

    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }

        stage('Check Java and Maven') {
            steps {
                sh 'java -version'
                sh 'mvn -version'
            }
        }

        stage('Build WAR') {
            steps {
                sh 'mvn -B clean package'
            }
        }

        stage('Confirm Artifact') {
            steps {
                sh 'ls -lh target/nexus-coffee.war'
            }
        }
    }

    post {
        success {
            archiveArtifacts artifacts: 'target/*.war', fingerprint: true
            echo 'WAR built and archived. Tomcat deployment is manual for now.'
        }
        failure {
            echo 'Build failed: inspect Maven or Java output above.'
        }
    }
}
