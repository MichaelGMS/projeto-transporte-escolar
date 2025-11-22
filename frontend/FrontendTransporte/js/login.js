document.getElementById('form-login').addEventListener('submit', function(evento) {
    evento.preventDefault();
    
    const email = document.getElementById('email').value;
    const senha = document.getElementById('senha').value;
    const elementoMensagem = document.getElementById('mensagem');
    
    const dados = {
        email: email,
        senha: senha
    };

    fetch(`${API_URL}/login`, {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        
        credentials: 'include', 
        
        body: JSON.stringify(dados),
    })
    .then(resposta => {
        return resposta.json().then(data => {
            if (!resposta.ok) throw new Error(data.mensagem || 'Erro desconhecido');
            return data;
        });
    })
    .then(dadosResposta => {
        elementoMensagem.innerHTML = '<div class="alert alert-success">Login bem-sucedido! A redirecionar...</div>';
        
        salvarSessao(dadosResposta);
        
        setTimeout(() => {
            window.location.href = 'index.html';
        }, 1000);
    })
    .catch(erro => {
        console.error('Erro no login:', erro);
        elementoMensagem.innerHTML = `<div class="alert alert-danger">${erro.message}</div>`;
    });
});