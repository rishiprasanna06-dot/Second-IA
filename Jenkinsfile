pipeline {
    agent any

    stages {
        stage('Build & Test') {
            steps {
                sh 'mvn clean package'
            }
        }
        stage('Docker Build') {
            steps {
                sh 'docker build -t area-calculator .'
            }
        }
        stage('Docker Run') {
            steps {
                sh 'docker run --rm area-calculator'
            }
        }
    }
}
