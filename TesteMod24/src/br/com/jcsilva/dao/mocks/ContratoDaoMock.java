package br.com.jcsilva.dao.mocks;

import br.com.jcsilva.dao.IContratoDao;

public class ContratoDaoMock implements IContratoDao {

    @Override
    public void salvar() {
        // Mock - não faz nada
    }

    @Override
    public String buscar() {
        return "Contrato encontrado";
    }

    @Override
    public void excluir() {
        // Mock - não faz nada
    }

    @Override
    public void atualizar() {
        // Mock - não faz nada
    }
}
