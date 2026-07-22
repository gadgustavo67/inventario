pipeline {
    agent any

    environment {
        JAVA_HOME = '/home/gustavo/.tools/jdk-21.0.11+10'
        PATH = "${JAVA_HOME}/bin:${env.PATH}"
    }

    options {
        disableConcurrentBuilds()
    }

    stages {
        stage('Verificar entorno') {
            steps {
                sh '''
                    set -e
                    java -version
                    ./mvnw -v
                '''
            }
        }

        stage('Compilar') {
            steps {
                sh './mvnw -B -DskipTests clean package'
            }
            post {
                success {
                    archiveArtifacts artifacts: 'target/*.jar', fingerprint: true
                }
            }
        }

        stage('Imagen Docker') {
            steps {
                sh 'docker build -t inventario:${BUILD_NUMBER} -t inventario:latest .'
            }
        }
    }
}
