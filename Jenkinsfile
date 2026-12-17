pipeline {
    agent any

    tools {
        maven 'Maven3'
    }

    stages {
        stage('Build & Test') {
            steps {
                bat 'mvn clean package'
            }
        }
        // Keep your remaining stages (Docker Build, Docker Run, SonarQube Analysis, etc.) below here
