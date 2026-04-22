import java.util.Objects;

public class Notebook {

    private final String processador;
    private final String memoriaRAM;
    private final String armazenamento;
    private final String placaDeVideo;
    private final String sistemaOperacional;

    private Notebook(Builder builder) {
        this.processador = builder.processador;
        this.memoriaRAM = builder.memoriaRAM;
        this.armazenamento = builder.armazenamento;
        this.placaDeVideo = builder.placaDeVideo;
        this.sistemaOperacional = builder.sistemaOperacional;
    }

    public String getProcessador() {
        return processador;
    }

    public String getMemoriaRAM() {
        return memoriaRAM;
    }

    public String getArmazenamento() {
        return armazenamento;
    }

    public String getPlacaDeVideo() {
        return placaDeVideo;
    }

    public String getSistemaOperacional() {
        return sistemaOperacional;
    }

    @Override
    public String toString() {
        return "Notebook {\n" +
                "  Processador: " + processador + "\n" +
                "  Memória RAM: " + memoriaRAM + "\n" +
                "  Armazenamento: " + armazenamento + "\n" +
                "  Placa de Vídeo: " + placaDeVideo + "\n" +
                "  Sistema Operacional: " + sistemaOperacional + "\n" +
                "}";
    }

    // ===== Builder (Inner Class) =====
    public static class Builder {

        // obrigatórios
        private final String processador;
        private final String memoriaRAM;
        private final String armazenamento;

        // opcionais
        private String placaDeVideo = "Integrada";
        private String sistemaOperacional = "Linux";

        public Builder(String processador, String memoriaRAM, String armazenamento) {
            this.processador = validar(processador, "Processador");
            this.memoriaRAM = validar(memoriaRAM, "Memória RAM");
            this.armazenamento = validar(armazenamento, "Armazenamento");
        }

        public Builder placaDeVideo(String placaDeVideo) {
            this.placaDeVideo = Objects.requireNonNull(placaDeVideo);
            return this;
        }

        public Builder sistemaOperacional(String sistemaOperacional) {
            this.sistemaOperacional = Objects.requireNonNull(sistemaOperacional);
            return this;
        }

        public Notebook build() {
            return new Notebook(this);
        }

        private String validar(String valor, String campo) {
            if (valor == null || valor.isBlank()) {
                throw new IllegalArgumentException(campo + " é obrigatório.");
            }
            return valor;
        }
    }
}