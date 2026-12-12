pipeline {
    agent any

    environment {
        PROJECT_NAME = 'jof-pmng'
        COMPOSE_FILE = 'docker-compose.yml'
        // Secret file en Jenkins con el contenido del .env
        ENV_FILE     = credentials('pmng-env')
    }

    stages {
        stage('Parar servicios') {
            steps {
                echo "Deteniendo contenedores de ${env.PROJECT_NAME}..."
                sh '''
                    docker compose -p ${PROJECT_NAME} -f ${COMPOSE_FILE} --env-file ${ENV_FILE} down
                '''
            }
        }

        stage('Eliminar imagenes') {
            steps {
                echo 'Eliminando imagenes anteriores...'
                sh '''
                    IMAGES=$(docker compose -p ${PROJECT_NAME} -f ${COMPOSE_FILE} --env-file ${ENV_FILE} config --images | sort -u)

                    for IMAGE in $IMAGES; do
                        echo "Eliminando imagen: $IMAGE"
                        docker rmi "$IMAGE" || true
                    done
                '''
            }
        }

        stage('Construir imagenes') {
            steps {
                echo "Construyendo imagenes de ${env.PROJECT_NAME}..."
                sh '''
                    docker compose -p ${PROJECT_NAME} -f ${COMPOSE_FILE} --env-file ${ENV_FILE} build --no-cache
                '''
            }
        }

        stage('Levantar servicios') {
            steps {
                echo 'Levantando contenedores...'
                sh '''
                    docker compose -p ${PROJECT_NAME} -f ${COMPOSE_FILE} --env-file ${ENV_FILE} up -d
                '''
            }
        }
    }

    post {
        always {
            echo 'Ejecucion del pipeline finalizada'
        }
        success {
            echo 'El despliegue con Docker Compose se realizo exitosamente.'
        }
        failure {
            echo 'Ocurrio un error. Revisa los logs de la etapa que fallo.'
        }
    }
}
