package com.rutaaustral.rutaaustral.persistencia;

import com.rutaaustral.rutaaustral.modelo.Arriendo;
import com.rutaaustral.rutaaustral.modelo.Cliente;
import java.sql.SQLException;
import java.util.List;

public class ArriendoRepository {
    private final IArriendoDAO arriendoDAO = new ArriendoDAOImpl();
    private final IClienteDAO clienteDAO = new ClienteDAOImpl();

    public List<Arriendo> obtenerTodos() throws SQLException {
        return arriendoDAO.listarTodos();
    }

    public List<Cliente> obtenerClientes() throws SQLException {
        return clienteDAO.listarTodos();
    }

    public void guardarClienteSiNoExiste(Cliente cliente) throws SQLException {
        if (clienteDAO.buscarPorRut(cliente.getRut()) == null) {
            clienteDAO.insertar(cliente);
        }
    }

    public void registrarArriendo(Arriendo arriendo) throws SQLException {
        guardarClienteSiNoExiste(arriendo.getCliente());
        arriendoDAO.insertar(arriendo);
    }

    public void actualizarArriendo(Arriendo arriendo) throws SQLException {
        guardarClienteSiNoExiste(arriendo.getCliente());
        arriendoDAO.actualizar(arriendo);
    }

    public void eliminar(String codigo) throws SQLException {
        arriendoDAO.eliminar(codigo);
    }

    // Regla R4: 10% de descuento si el cliente tiene 3 o más arriendos asociados
    public double calcularCostoConDescuentoR4(Arriendo arriendo) {
        double costoBase = arriendo.calcularCostoTotal();
        try {
            int cantidad = arriendoDAO.contarPorCliente(arriendo.getCliente().getRut());
            if (cantidad >= 3) {
                return costoBase * 0.90;
            }
        } catch (SQLException e) {
            System.err.println("Error al verificar descuento R4: " + e.getMessage());
        }
        return costoBase;
    }
}
