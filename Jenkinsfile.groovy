pipeline {
    agent any
    stages {
        stage('Disk usage') {
            steps {
                echo 'Информация по дискам:'
                sh '''
                    echo "=== Disk partitions usage ==="
                    df -h
                '''
            }
        }
        stage('Memory top process') {
            steps {
                echo 'Процесс, использующий больше всего памяти:'
                sh '''
                    echo "=== Process using most memory ==="
                    ps -eo pid,comm,%mem,rss --sort=-rss | head -2
                '''
            }
        }
    }
    post {
        always {
            echo 'Проверка системы завершена.'
        }
    }
}