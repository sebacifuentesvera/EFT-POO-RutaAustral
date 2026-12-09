package com.rutaaustral.rutaaustral.persistencia;

import com.rutaaustral.rutaaustral.modelo.Arriendo;
import java.sql.SQLException;
import java.util.List;

public interface IArriendoDAO {
    void insertar(Arriendo arriendo) throws SQLException;
    List<Arriendo> listarTodos() throws SQLException;
    void actualizar(Arriendo arriendo) throws SQLException;
    void eliminar(String codigo) throws SQLException;
    int contarPorCliente(String rutCliente) throws SQLException;
}
