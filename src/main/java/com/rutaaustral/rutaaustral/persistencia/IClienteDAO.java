package com.rutaaustral.rutaaustral.persistencia;

import com.rutaaustral.rutaaustral.modelo.Cliente;
import java.sql.SQLException;
import java.util.List;

public interface IClienteDAO {
    void insertar(Cliente cliente) throws SQLException;
    Cliente buscarPorRut(String rut) throws SQLException;
    List<Cliente> listarTodos() throws SQLException;
}
