package domain.enums;

public enum CategoriaDespesa {
    ALIMENTACAO("Alimentação", true),
    TRANSPORTE("Transporte", false),
    LAZER("Lazer", false),
    ASSINATURA("Assinatura", false);

    private final String descricao;
    private final boolean aceitoNoVale;

    CategoriaDespesa(String descricao, boolean aceitoNoVale) {
        this.descricao = descricao;
        this.aceitoNoVale = aceitoNoVale;
    }

    public String getDescricao() {
        return descricao;
    }

    public boolean isAceitoNoVale() {
        return aceitoNoVale;
    }
}
