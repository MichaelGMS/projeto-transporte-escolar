document.addEventListener('DOMContentLoaded', () => {
    verificarSessao(["RESPONSAVEL"]);
    
    const containerAlunos = document.getElementById('lista-alunos-container');
    const feedbackElement = document.getElementById('feedback-mensagem');
    
    const showFeedback = (message, isSuccess) => {
        feedbackElement.textContent = message;
        feedbackElement.classList.remove('d-none', 'alert-success', 'alert-danger');
        feedbackElement.classList.add(isSuccess ? 'alert-success' : 'alert-danger');
        setTimeout(() => feedbackElement.classList.add('d-none'), 5000);
    };

    async function carregarAlunos() {
        containerAlunos.innerHTML = '<p><i class="fas fa-spinner fa-spin"></i> A carregar alunos...</p>';
        
        try {
            const response = await fetch(`${API_URL}/aluno`, { credentials: 'include' });
            
            if (!response.ok) {
                const erro = await response.json();
                throw new Error(erro.mensagem || 'Erro ao carregar alunos.');
            }
            
            const alunos = await response.json();
            
            containerAlunos.innerHTML = '';
            
            if (alunos.length === 0) {
                containerAlunos.innerHTML = '<div class="alert alert-warning">Nenhum aluno vinculado a sua conta.</div>';
                return;
            }
            
            alunos.forEach(aluno => {
                const cartao = document.createElement('div');
                const isPresente = aluno.presencaConfirmada;
                
                cartao.className = `card shadow-sm mb-3 ${isPresente ? 'border-success' : 'border-danger'}`;
                cartao.id = `aluno-${aluno.id}`;
                
                cartao.innerHTML = `
                    <div class="card-body d-flex justify-content-between align-items-center">
                        <div>
                            <h5 class="card-title">${aluno.nomeAluno}</h5>
                            <p class="card-text mb-1">Colégio: ${aluno.destinoColegio}</p>
                            <p class="card-text mb-0"><small class="text-muted">Status Atual: <span class="fw-bold">${isPresente ? 'PRESENÇA CONFIRMADA' : 'PENDENTE'}</span></small></p>
                        </div>
                        <div class="d-flex flex-column flex-sm-row">
                            <button class="btn btn-sm btn-success mb-2 mb-sm-0 me-sm-2" onclick="atualizarPresenca(${aluno.id}, true)">
                                <i class="fas fa-check"></i> Confirma
                            </button>
                            <button class="btn btn-sm btn-danger" onclick="atualizarPresenca(${aluno.id}, false)">
                                <i class="fas fa-times"></i> Ausente
                            </button>
                        </div>
                    </div>
                `;
                containerAlunos.appendChild(cartao);
            });
            
        } catch (erro) {
            containerAlunos.innerHTML = `<div class="alert alert-danger">Erro: ${erro.message}</div>`;
        }
    }

    window.atualizarPresenca = async (alunoId, status) => {
        const dados = {
            alunoId: alunoId,
            status: status
        };
        
        try {
            const response = await fetch(`${API_URL}/confirmacao`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                credentials: 'include',
                body: JSON.stringify(dados)
            });
            
            const dadosResposta = await response.json();
            
            if (!response.ok) {
                throw new Error(dadosResposta.mensagem || 'Erro ao atualizar.');
            }
            
            const cartao = document.getElementById(`aluno-${alunoId}`);
            
            if (status) {
                cartao.className = 'card shadow-sm mb-3 border-success';
                cartao.querySelector('small span').textContent = 'PRESENÇA CONFIRMADA';
            } else {
                cartao.className = 'card shadow-sm mb-3 border-danger';
                cartao.querySelector('small span').textContent = 'PENDENTE';
            }
            
            showFeedback(dadosResposta.mensagem, true);
            
        } catch (erro) {
            showFeedback(erro.message, false);
        }
    };

    document.getElementById('btn-logout').addEventListener('click', limparSessao);
    
    carregarAlunos();
});