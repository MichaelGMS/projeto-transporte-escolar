const API_URL = 'http://localhost:8081/TransporteEscolar';

function salvarSessao(dadosUsuario) {
    sessionStorage.setItem('usuario', JSON.stringify(dadosUsuario));
}

function getSessao() {
    const dados = sessionStorage.getItem('usuario');
    return dados ? JSON.parse(dados) : null;
}

function limparSessao() {
    sessionStorage.removeItem('usuario');
    window.location.href = 'login.html';
}
function verificarSessao(tiposPermitidos = []) {
    const usuario = getSessao();
    
    if (!usuario) {
        window.location.href = 'login.html';
        return;
    }

    if (tiposPermitidos.length > 0 && !tiposPermitidos.includes(usuario.tipoUsuario)) {
        alert('Você não tem permissão para aceder a esta página.');
        window.location.href = 'index.html';
        return;
    }
    
    return usuario; 
}