pipeline {
    agent any

     stages {
        stage('Pull') {
            steps {
                git branch: 'main' , url: git branch: 'main', url: 'https://github.com/dhananjay0111/Cyber-full-stack.git'
            }
        }
    }
    stages {
        stage('Build') {
            steps {
                echo 'Building..'
            }
        }
        stage('Test') {
            steps {
                echo 'Testing..'
            }
        }
        stage('Deploy') {
            steps {
                echo 'Deploying....'
            }
        }
    }
}