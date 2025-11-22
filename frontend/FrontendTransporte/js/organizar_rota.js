document.addEventListener('DOMContentLoaded', () => {

    verificarSessao(["MOTORISTA"]);
    
    const listaAlunosUI = document.getElementById('lista-alunos-organizavel');
    const btnSalvarRota = document.getElementById('btn-salvar-rota');
    const feedbackElement = document.getElementById('feedback-mensagem');
    
    let alunosConfirmados = [];

    const showFeedback = (message, isSuccess) => {
        feedbackElement.textContent = message;
        feedbackElement.classList.remove('d-none', 'alert-success', 'alert-danger');
        feedbackElement.classList.add(isSuccess ? 'alert-success' : 'alert-danger');
        setTimeout(() => feedbackElement.classList.add('d-none'), 3000);
    };

    async function carregarAlunosConfirmados() {
        listaAlunosUI.innerHTML = `<li class="list-group-item"><i class="fas fa-spinner fa-spin"></i> Carregando...</li>`;
        
        try {
            const response = await fetch(`${API_URL}/rota/confirmados`, { credentials: 'include' });
            
            if (!response.ok) {
                const erro = await response.json();
                throw new Error(erro.mensagem || 'Erro ao carregar alunos confirmados.');
            }
            
            alunosConfirmados = await response.json();
            
            if (alunosConfirmados.length === 0) {
                listaAlunosUI.innerHTML = `<li class="list-group-item list-group-item-warning">Nenhum aluno confirmou presença ainda.</li>`;
                return;
            }
            
            btnSalvarRota.disabled = false;
            renderizarLista();
            
        } catch (erro) {
            listaAlunosUI.innerHTML = `<li class="list-group-item list-group-item-danger">Erro: ${erro.message}</li>`;
        }
    }

    function renderizarLista() {
        listaAlunosUI.innerHTML = '';
        
        alunosConfirmados.forEach((aluno, index) => {
            const item = document.createElement('li');
            item.className = 'list-group-item d-flex justify-content-between align-items-center';
            item.dataset.id = aluno.id; 
            
            item.innerHTML = `
                <div>
                    <span class="badge bg-primary rounded-pill me-3">${index + 1}</span>
                    <strong>${aluno.nomeAluno}</strong>
                    <small class="d-block text-muted">Endereço: ${aluno.enderecoAluno}</small>
                </div>
                <div>
                    <button class="btn btn-outline-secondary btn-sm" onclick="moverParaCima(${index})" ${index === 0 ? 'disabled' : ''}>
                        <i class="fas fa-arrow-up"></i>
                    </button>
                    <button class="btn btn-outline-secondary btn-sm" onclick="moverParaBaixo(${index})" ${index === alunosConfirmados.length - 1 ? 'disabled' : ''}>
                        <i class="fas fa-arrow-down"></i>
                    </button>
                </div>
            `;
            listaAlunosUI.appendChild(item);
        });
    }

    window.moverParaCima = (index) => {
        if (index === 0) return;

        const [itemMovido] = alunosConfirmados.splice(index, 1);
        alunosConfirmados.splice(index - 1, 0, itemMovido);
        
        renderizarLista();
    };
    
    window.moverParaBaixo = (index) => {
        if (index === alunosConfirmados.length - 1) return;
        
        const [itemMovido] = alunosConfirmados.splice(index, 1);
        alunosConfirmados.splice(index + 1, 0, itemMovido);
        
        renderizarLista();
    };
     
    btnSalvarRota.addEventListener('click', () => {
        
        try {
            sessionStorage.setItem('rotaOrganizada', JSON.stringify(alunosConfirmados));
            
            showFeedback('Ordem da rota salva com sucesso! A iniciar...', true);
            
            setTimeout(() => {
                window.location.href = 'rota_motorista.html';
            }, 1500);
            
        } catch (e) {
            showFeedback('Erro ao salvar a rota no navegador.', false);
        }
    });

    document.getElementById('btn-logout').addEventListener('click', limparSessao);
    carregarAlunosConfirmados();
});