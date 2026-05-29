package com.mycompany.app;
public interface PagamentoStrategy {
    void pagar(double valor);
}

public class PagamentoCartao implements PagamentoStrategy {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento de "+ valor +"com Cartão de Crédito.");   
    }
}
public class PagamentoPix implements PagamentoStrategy {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento de "+ valor + " com Pix.");
    }
}

public abstract class PagamentoFactory {
    public abstract PagamentoStrategy criarMetodoPagamento();
}

public class CartaoFactory extends PagamentoFactory {
    @Override
    public PagamentoStrategy criarMetodoPagamento() {
        return new PagamentoCartao();
    }
}

public class PixFactory extends PagamentoFactory {
    @Override
    public PagamentoStrategy criarMetodoPagamento() {
        return new PagamentoPix();
    }
}

public class ServicoPagamento {
    private PagamentoStrategy pagamento;

    public ServicoPagamento (PagamentoFactory factory) {
        this.pagamento = factory.criarMetodoPagamento(); 
    }
    public void executarPagamento(double valor) {
        pagamento.pagar(valor);
    }

    public static void main(String[] args) {
        new ServicoPagamento(new CartaoFactory()).executarPagamento(100);
    }
    
}