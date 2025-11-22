document.addEventListener('DOMContentLoaded', () => {
    
    verificarSessao(["MOTORISTA"]); 
    
    const form = document.getElementById('aluno-form');
    const alunoList = document.getElementById('alunos-list');
    const btnCancelar = document.getElementById('btn-cancelar-edicao');
    
    const inputAlunoId = document.getElementById('aluno-id');
    const inputNome = document.getElementById('nomeAluno');
    const inputEndereco = document.getElementById('enderecoAluno');
    const inputColegio = document.getElementById('destinoColegio');

    const selectResponsavel = document.getElementById('responsavel-id');
    const infoResponsavelSelecionado = document.getElementById('responsavel-selecionado-info');
    const feedbackSuccess = document.getElementById('feedback-success');
    const feedbackError = document.getElementById('feedback-error');


    const showFeedback = (idElemento, message, isSuccess) => {
        const element = idElemento === 'feedback-success' ? feedbackSuccess : feedbackError;
        const other = idElemento === 'feedback-success' ? feedbackError : feedbackSuccess;

        element.textContent = message;
        element.classList.remove('d-none');
        other.classList.add('d-none');

        setTimeout(() => {
            element.classList.add('d-none');
        }, 5000);
    };

    function limparFormulario() {
        form.reset();
        inputAlunoId.value = '';
        document.getElementById('form-title').textContent = 'Cadastrar Novo Aluno';
        infoResponsavelSelecionado.textContent = 'Responsável Selecionado: Nenhum';
        btnCancelar.classList.add('d-none');
        selectResponsavel.value = ''; 
    }

    
    async function carregarResponsaveisDropdown() {
        selectResponsavel.innerHTML = '<option value="">Carregando...</option>';

        try {
            const response = await fetch(`${API_URL}/responsaveis/todos`, { credentials: 'include' });
            
            if (!response.ok) {
                 const errorText = await response.text();
                 throw new Error(`Erro ${response.status}: Falha ao buscar responsáveis.`);
            }

            const responsaveis = await response.json();

            selectResponsavel.innerHTML = '<option value="">-- Selecione o Responsável --</option>';

            if (responsaveis.length === 0) {
                selectResponsavel.innerHTML = '<option value="">Nenhum responsável encontrado.</option>';
                return;
            }

            responsaveis.forEach(r => {
                const option = document.createElement('option');
                option.value = r.id;
                option.textContent = `${r.nome} (${r.email})`;
                selectResponsavel.appendChild(option);
            });

        } catch (error) {
            console.error('Erro ao carregar lista de Responsáveis:', error);
            showFeedback('feedback-error', 'Erro ao carregar lista de Responsáveis.', false);
            selectResponsavel.innerHTML = '<option value="">Erro ao carregar lista.</option>';
        }
    }
    
    selectResponsavel.addEventListener('change', () => {
        const selectedOption = selectResponsavel.options[selectResponsavel.selectedIndex];
        if (selectResponsavel.value) {
            infoResponsavelSelecionado.textContent = `Responsável Selecionado: ${selectedOption.textContent}`;
        } else {
            infoResponsavelSelecionado.textContent = 'Responsável Selecionado: Nenhum';
        }
    });


    async function carregarAlunos() {
        alunoList.innerHTML = '<tr><td colspan="6">A carregar alunos...</td></tr>';
        
        try {
            const response = await fetch(`${API_URL}/aluno`, { credentials: 'include' });
            const alunos = await response.json();
            
            alunoList.innerHTML = '';
            
            if (!response.ok || alunos.length === 0) {
                 alunoList.innerHTML = '<tr><td colspan="6" class="alert alert-warning">Nenhum aluno cadastrado.</td></tr>';
                 return;
            }
            
            alunos.forEach(aluno => {
                const row = alunoList.insertRow();
                
                const presencaConfirmada = aluno.hasOwnProperty('presencaConfirmada') ? aluno.presencaConfirmada : false;
                const status = presencaConfirmada ? 'Confirmado' : 'Pendente';
                const badgeClass = presencaConfirmada ? 'bg-success' : 'bg-warning'; 
                
                row.insertCell().textContent = aluno.nomeAluno;
                row.insertCell().textContent = aluno.enderecoAluno;
                row.insertCell().textContent = aluno.destinoColegio;
                row.insertCell().textContent = aluno.responsavelId;
                
                row.insertCell().innerHTML = `<span class="badge ${badgeClass} text-white p-2">${status}</span>`;

                const actionsCell = row.insertCell();
                actionsCell.innerHTML = `
                    <button class="btn btn-sm btn-warning me-2" onclick="prepararEdicao(${aluno.id}, '${aluno.nomeAluno}', '${aluno.enderecoAluno}', '${aluno.destinoColegio}', ${aluno.responsavelId})"><i class="fas fa-edit"></i> Editar</button>
                    <button class="btn btn-sm btn-danger" onclick="deletarAluno(${aluno.id})"><i class="fas fa-trash"></i> Deletar</button>
                `;
            });
        } catch (error) {
            alunoList.innerHTML = `<tr><td colspan="6" class="alert alert-danger">Erro ao carregar tabela: ${error.message}</td></tr>`;
        }
    }

    form.addEventListener('submit', async (e) => {
        e.preventDefault();
        
        const alunoId = inputAlunoId.value;
        const responsavelId = selectResponsavel.value;
        
        if (!responsavelId) {
            showFeedback('feedback-error', 'Selecione um Responsável na lista.', false);
            return;
        }
        
        const metodo = alunoId ? 'PUT' : 'POST';
        const url = `${API_URL}/aluno`;

        const alunoData = { 
            id: alunoId ? parseInt(alunoId) : undefined, 
            nomeAluno: inputNome.value, 
            enderecoAluno: inputEndereco.value, 
            destinoColegio: inputColegio.value,
            responsavelId: parseInt(responsavelId) 
        };

        try {
            const response = await fetch(url, {
                method: metodo,
                headers: { 'Content-Type': 'application/json' },
                credentials: 'include',
                body: JSON.stringify(alunoData)
            });

            const resultado = await response.json();

            if (response.ok) {
                showFeedback('feedback-success', resultado.mensagem, true);
                limparFormulario();
                carregarAlunos(); 
            } else {
                showFeedback('feedback-error', resultado.mensagem || 'Erro desconhecido ao salvar o aluno.', false);
            }
        } catch (error) {
            showFeedback('feedback-error', 'Erro de comunicação com o servidor: ' + error.message, false);
        }
    });

    window.prepararEdicao = (id, nome, endereco, colegio, respId) => {
        inputAlunoId.value = id;
        inputNome.value = nome;
        inputEndereco.value = endereco;
        inputColegio.value = colegio;
        selectResponsavel.value = String(respId); 
        
        const selectedOption = selectResponsavel.options[selectResponsavel.selectedIndex];
        infoResponsavelSelecionado.textContent = `Responsável Selecionado: ${selectedOption.textContent} (Editando)`;

        document.getElementById('form-title').textContent = 'Editar Aluno Existente';
        btnCancelar.classList.remove('d-none');
        window.scrollTo(0, 0); 
    };
    
    btnCancelar.addEventListener('click', limparFormulario);

    window.deletarAluno = async (id) => {
        if (!confirm('Tem certeza que deseja deletar este aluno?')) return;

        try {
            const response = await fetch(`${API_URL}/aluno?id=${id}`, {
                method: 'DELETE',
                credentials: 'include' 
            });

            const resultado = await response.json();

            if (response.ok) {
                showFeedback('feedback-success', 'Aluno deletado com sucesso!', true);
                carregarAlunos();
            } else {
                showFeedback('feedback-error', resultado.mensagem || 'Erro ao deletar.', false);
            }
        } catch (error) {
            showFeedback('feedback-error', 'Erro de comunicação: ' + error.message, false);
        }
    };

    if (typeof limparSessao === 'function') {
        const btnLogout = document.getElementById('btn-logout');
        if (btnLogout) {
            btnLogout.addEventListener('click', limparSessao);
        }
    }

    carregarResponsaveisDropdown();
    carregarAlunos();
});