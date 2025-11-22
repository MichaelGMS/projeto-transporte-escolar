package transporte.entidades;

public class Aluno {

    private Long id;
    private String nomeAluno;
    private String enderecoAluno;
    private String destinoColegio;
    private boolean presencaConfirmada;
    private Long motoristaId; 
    private Long responsavelId;
    
    public Aluno() {
    }
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNomeAluno() { return nomeAluno; }
    public void setNomeAluno(String nomeAluno) { this.nomeAluno = nomeAluno; }
    public String getEnderecoAluno() { return enderecoAluno; }
    public void setEnderecoAluno(String enderecoAluno) { this.enderecoAluno = enderecoAluno; }
    public String getDestinoColegio() { return destinoColegio; }
    public void setDestinoColegio(String destinoColegio) { this.destinoColegio = destinoColegio; }
    public boolean isPresencaConfirmada() { return presencaConfirmada; }
    public void setPresencaConfirmada(boolean presencaConfirmada) { this.presencaConfirmada = presencaConfirmada; }
    public Long getMotoristaId() { return motoristaId; }
    public void setMotoristaId(Long motoristaId) { this.motoristaId = motoristaId; }
    public Long getResponsavelId() { return responsavelId; }
    public void setResponsavelId(Long responsavelId) { this.responsavelId = responsavelId; }
}