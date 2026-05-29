package com.mycompany.app;

interface PagamentoStrategy {
    void pagar(double valor);
}

class PagamentoCartao implements PagamentoStrategy {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento de "+ valor +" com Cartão de Crédito.");   
    }
}
class PagamentoPix implements PagamentoStrategy {
    @Override
    public void pagar(double valor) {
        System.out.println("Pagamento de "+ valor + " com Pix.");
    }
}

abstract class PagamentoFactory {
    public abstract PagamentoStrategy criarMetodoPagamento();
}

class CartaoFactory extends PagamentoFactory {
    @Override
    public PagamentoStrategy criarMetodoPagamento() {
        return new PagamentoCartao();
    }
}

class PixFactory extends PagamentoFactory {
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