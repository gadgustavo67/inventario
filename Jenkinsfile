pipeline {
    agent any

    environment {
        JAVA_HOME = '/home/gustavo/.tools/jdk-21.0.11+10'
        PATH = "${JAVA_HOME}/bin:${env.PATH}"
        APP_DIR = '/home/gustavo/proyectos/inventario'
    }

    options {
        disableConcurrentBuilds()
    }

    stages {
        stage('Preparar') {
            steps {
                sh '''
                    set -e
                    # Copia al workspace de Jenkins (evita escribir en el proyecto)
                    find . -mindepth 1 -maxdepth 1 -exec rm -rf {} +
                    cp -a "$APP_DIR"/. .
                    rm -rf target
                '''
            }
        }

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
