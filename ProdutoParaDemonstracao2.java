package pontoDeEquilibrio2;

public class ProdutoParaDemonstracao2 {

    private CustoFixo2 custoFixoProduto;
    private CustoVariavel2 custoVariavelProduto;
    private Producao2 producaoProduto;
    private PontoEquilibrio2 pontoEquilibrioProduto;
    private DadosDeEntrada dadosdeEntradaProduto; 

    public ProdutoParaDemonstracao2(CustoFixo2 custoFixo,
                   CustoVariavel2 custoVariavel,
                   Producao2 producao,
                   PontoEquilibrio2 pontoEquilibrio, DadosDeEntrada dadosdeEntrada) {

        this.custoFixoProduto = custoFixo;
        this.custoVariavelProduto = custoVariavel;
        this.producaoProduto = producao;
        this.pontoEquilibrioProduto = pontoEquilibrio;
        this.dadosdeEntradaProduto = dadosdeEntrada; 
    }

    public void exibirInformacoes() {

        System.out.println("======================================");
        System.out.println("           RELATÓRIO DO PRODUTO " + dadosdeEntradaProduto.produto);
        System.out.println("======================================");

        System.out.printf("Preço de venda.................... R$ %.2f%n",
                dadosdeEntradaProduto.valorVendaProduto);
        System.out.printf("Quantidade produzida.............. %d%n",
                dadosdeEntradaProduto.qtde);

        System.out.println("--------------------------------------");

        System.out.printf("Custo fixo total.................. R$ %.2f%n",
                custoFixoProduto.custoFixoTotal());
        System.out.printf("Custo variável unitário........... R$ %.2f%n",
                custoVariavelProduto.calculoCustoVariavel());

        System.out.println("--------------------------------------");

        System.out.printf("Margem de contribuição............ R$ %.2f%n",
                pontoEquilibrioProduto.mcValor());
        System.out.printf("Ponto de equilíbrio (unidades).... %.2f%n",
                pontoEquilibrioProduto.pontoEquilibrioOperacional());
        System.out.printf("Ponto de equilíbrio (valor)....... R$ %.2f%n",
                pontoEquilibrioProduto.pontoEquilivrioValor());

        System.out.println("--------------------------------------");

        double resultado = producaoProduto.getLucroOuPrejuizo();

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
