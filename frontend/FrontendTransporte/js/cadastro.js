document.getElementById('form-cadastro').addEventListener('submit', function(evento) {
    evento.preventDefault();
    
    const nome = document.getElementById('nome').value;
    const email = document.getElementById('email').value;
    const senha = document.getElementById('senha').value;
    const tipoUsuario = document.getElementById('tipoUsuario').value;
    const elementoMensagem = document.getElementById('mensagem');
    
    const dados = {
        nome: nome,
        email: email,
        senha: senha,
        tipoUsuario: tipoUsuario
    };

    fetch(`${API_URL}/cadastro`, {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json',
        },
        body: JSON.stringify(dados),
    })
    .then(resposta => {
        return resposta.json().then(data => {
            if (!resposta.ok) {
                throw new Error(data.mensagem || 'Erro desconhecido');
            }
            return data;
        });
    })
    .then(dadosResposta => {
        elementoMensagem.innerHTML = `<div class="alert alert-success">${dadosResposta.mensagem}</div>`;
        document.getElementById('form-cadastro').reset();
        
        setTimeout(() => {
            window.location.href = 'login.html';
        }, 2000);
    })
    .catch(erro => {
        console.error('Erro no cadastro:', erro);
        elementoMensagem.innerHTML = `<div class="alert alert-danger">${erro.message}</div>`;
    });
});