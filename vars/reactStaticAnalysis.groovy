def call(Map config = [:]) {

    echo "Cloning Repository..."
    git branch: config.branch ?: 'main',
        url: config.repo

    echo " Installing Node Dependencies..."
    sh "npm install"

    echo " Running ESLint Static Code Analysis..."
    sh "npx eslint src || true"   // non-blocking during POC
}
