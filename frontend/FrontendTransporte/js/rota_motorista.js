document.addEventListener('DOMContentLoaded', () => {
    
    verificarSessao(["MOTORISTA"]);

    const timelineContainer = document.getElementById('timeline-container');
    const timelineFim = document.getElementById('timeline-fim');
    const feedbackElement = document.getElementById('feedback-mensagem');
    let rotaOrganizada = [];
    let alunoAtualIndex = 0;

    const showFeedback = (message, isSuccess) => {
        feedbackElement.textContent = message;
        feedbackElement.classList.remove('d-none', 'alert-success', 'alert-danger');
        feedbackElement.classList.add(isSuccess ? 'alert-success' : 'alert-danger');
        setTimeout(() => feedbackElement.classList.add('d-none'), 3000);
    };
    function carregarRota() {
        const rotaSalva = sessionStorage.getItem('rotaOrganizada');
        
        if (!rotaSalva) {
            showFeedback('Erro: Nenhuma rota foi organizada. A redirecionar...', false);
            setTimeout(() => {
                window.location.href = 'organizar_rota.html';
            }, 2000);
            return;
        }
        rotaOrganizada = JSON.parse(rotaSalva);
        
        if (rotaOrganizada.length === 0) {
            showFeedback('Nenhum aluno confirmado nesta rota.', true);
            timelineFim.classList.remove('d-none');
            return;
        }
        
        renderizarRota();
    }
    function renderizarRota() {
        timelineContainer.innerHTML = '';
        
        rotaOrganizada.forEach((aluno, index) => {
            
            const item = document.createElement('div');
            item.className = 'timeline-item';
            
            let conteudoHTML = '';

            if (index % 2 === 0) {
                item.classList.add('direita');
            } else {
                item.classList.add('esquerda');
            }
            
            if (index < alunoAtualIndex) {
                item.classList.add('completo');
                conteudoHTML = `
                    <div class="timeline-conteudo bg-light text-muted">
                        <h5 class="text-muted"><i class="fas fa-check-circle me-2"></i>${aluno.nomeAluno} (Recolhido)</h5>
                        <p class="mb-0">${aluno.enderecoAluno}</p>
                    </div>
                `;
            } 
            else if (index === alunoAtualIndex) {
                item.classList.add('atual');
                conteudoHTML = `
                    <div class="timeline-conteudo border-primary shadow">
                        <span class="badge bg-primary mb-2">PRÓXIMA PARADA</span>
                        <h5>${aluno.nomeAluno}</h5>
                        <p class="mb-1"><b>Endereço:</b> ${aluno.enderecoAluno}</p>
                        <p class="mb-0"><b>Colégio:</b> ${aluno.destinoColegio}</p>
                        <button class="btn btn-success mt-3 w-100" onclick="confirmarEmbarque()">
                            <i class="fas fa-check me-2"></i>Confirmar Embarque
                        </button>
                    </div>
                `;
            } 
            else {
                conteudoHTML = `
                    <div class="timeline-conteudo bg-light text-muted">
                        <h5 class="text-muted">${aluno.nomeAluno}</h5>
                        <p class="mb-0">${aluno.enderecoAluno}</p>
                    </div>
                `;
            }
            
            item.innerHTML = conteudoHTML;
            timelineContainer.appendChild(item);
        });

        if (alunoAtualIndex >= rotaOrganizada.length) {
            timelineFim.classList.remove('d-none');
            showFeedback('Rota concluída com sucesso!', true);
            
            sessionStorage.removeItem('rotaOrganizada');
        }
    }
    
    window.confirmarEmbarque = () => {
        alunoAtualIndex++;
        renderizarRota();
    };
    document.getElementById('btn-logout').addEventListener('click', limparSessao);
    carregarRota();
});