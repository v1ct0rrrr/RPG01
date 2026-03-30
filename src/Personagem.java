public class Personagem {
    private final String nome;
    private final String classe;
    private final int nivel;
    private final boolean temMontariaVoadora;
    private final boolean companheiroGabi;
    private final boolean companheiroGigi;
    private EstadoPersonagem estadoAtual;

    private Personagem(Builder builder) {
        this.nome = builder.nome;
        this.classe = builder.classe;
        this.nivel = builder.nivel;
        this.temMontariaVoadora = builder.temMontariaVoadora;
        this.companheiroGabi = builder.companheiroGabi;
        this.companheiroGigi = builder.companheiroGigi;
        this.estadoAtual = builder.estadoInicial;
    }

    public static Builder builder() {
        return new Builder();
    }

    public void atacar() {
        estadoAtual.atacar(this);
    }

    public void alterarEstado(EstadoPersonagem novoEstado) {
        this.estadoAtual = novoEstado;
    }

    public String getNome() {
        return nome;
    }

    public String getClasse() {
        return classe;
    }

    public int getNivel() {
        return nivel;
    }

    public boolean isTemMontariaVoadora() {
        return temMontariaVoadora;
    }

    public boolean isCompanheiroGabi() {
        return companheiroGabi;
    }

    public boolean isCompanheiroGigi() {
        return companheiroGigi;
    }

    public String getStatusAtual() {
        return estadoAtual.nome();
    }

    public static class Builder {
        private String nome;
        private String classe;
        private int nivel;
        private boolean temMontariaVoadora;
        private boolean companheiroGabi;
        private boolean companheiroGigi;
        private EstadoPersonagem estadoInicial = new EstadoVivo();

        public Builder comNome(String nome) {
            this.nome = nome;
            return this;
        }

        public Builder comClasse(String classe) {
            this.classe = classe;
            return this;
        }

        public Builder comNivel(int nivel) {
            this.nivel = nivel;
            return this;
        }

        public Builder comMontariaVoadora(boolean temMontariaVoadora) {
            this.temMontariaVoadora = temMontariaVoadora;
            return this;
        }

        public Builder comCompanheiroGabi(boolean companheiroGabi) {
            this.companheiroGabi = companheiroGabi;
            return this;
        }

        public Builder comCompanheiroGigi(boolean companheiroGigi) {
            this.companheiroGigi = companheiroGigi;
            return this;
        }

        public Builder comEstadoInicial(EstadoPersonagem estadoInicial) {
            this.estadoInicial = estadoInicial;
            return this;
        }

        public Personagem build() {
            if (nome == null || nome.isEmpty()) {
                throw new IllegalStateException("Nome do personagem e obrigatorio.");
            }
            if (classe == null || classe.isEmpty()) {
                throw new IllegalStateException("Classe do personagem e obrigatoria.");
            }
            return new Personagem(this);
        }
    }
}