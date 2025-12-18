package pontoDeEquilibrio;

public class Produto {

    private CustoFixo custoFixo;
    private CustoVariável custoVariavel;
    private Producao producao;
    private PontoEquilibrio pontoEquilibrio;

    public Produto(CustoFixo custoFixo,
                   CustoVariável custoVariavel,
                   Producao producao,
                   PontoEquilibrio pontoEquilibrio) {

        this.custoFixo = custoFixo;
        this.custoVariavel = custoVariavel;
        this.producao = producao;
        this.pontoEquilibrio = pontoEquilibrio;
    }

    public void exibirInformacoes() {

        System.out.println("======================================");
        System.out.println("           RELATÓRIO DO PRODUTO " + custoVariavel.produto);
        System.out.println("======================================");

        System.out.printf("Preço de venda.................... R$ %.2f%n",
                producao.valorVendaProduto);
        System.out.printf("Quantidade produzida.............. %d%n",
                producao.qtde);

        System.out.println("--------------------------------------");

        System.out.printf("Custo fixo total.................. R$ %.2f%n",
                custoFixo.custoFixoTotal());
        System.out.printf("Custo variável unitário........... R$ %.2f%n",
                custoVariavel.calculoCustoVariavel());

        System.out.println("--------------------------------------");

        System.out.printf("Margem de contribuição............ R$ %.2f%n",
                pontoEquilibrio.mcValor());
        System.out.printf("Ponto de equilíbrio (unidades).... %.2f%n",
                pontoEquilibrio.pontoEquilibrioOperacional());
        System.out.printf("Ponto de equilíbrio (valor)....... R$ %.2f%n",
                pontoEquilibrio.pontoEquilivrioValor());

        System.out.println("--------------------------------------");

        double resultado = producao.getLucroOuPrejuizo();

        if (resultado > 0) {
            System.out.printf("Lucro............................. R$ %.2f%n", resultado);
        } else if (resultado < 0) {
            System.out.printf("Prejuízo.......................... R$ %.2f%n", resultado);
        } else {
            System.out.println("Resultado......................... Ponto de equilíbrio");
        }

        System.out.println("======================================");
    }
}
