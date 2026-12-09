package com.rutaaustral.rutaaustral.persistencia;

import com.rutaaustral.rutaaustral.modelo.*;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ArriendoDAOImpl implements IArriendoDAO {

    @Override
    public void insertar(Arriendo a) throws SQLException {
        String sql = "INSERT INTO arriendos (codigo, tipo_equipo, fecha_retiro, dias_arriendo, sucursal, estado, rut_cliente, "
                + "capacidad_personas, temporada, largo_metros, plazas, aro, tipo_bicicleta) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            cargarParametros(ps, a);
            ps.executeUpdate();
        }
    }

    @Override
    public void actualizar(Arriendo a) throws SQLException {
        String sql = "UPDATE arriendos SET tipo_equipo=?, fecha_retiro=?, dias_arriendo=?, sucursal=?, estado=?, rut_cliente=?, "
                + "capacidad_personas=?, temporada=?, largo_metros=?, plazas=?, aro=?, tipo_bicicleta=? "
                + "WHERE codigo=?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getTipoEquipo());
            ps.setDate(2, Date.valueOf(a.getFechaRetiro()));
            ps.setInt(3, a.getDiasArriendo());
            ps.setString(4, a.getSucursal());
            ps.setString(5, a.getEstado());
            ps.setString(6, a.getCliente().getRut());
            setCamposEspecificos(ps, a, 7);
            ps.setString(13, a.getCodigo());
            ps.executeUpdate();
        }
    }

    @Override
    public void eliminar(String codigo) throws SQLException {
        String sql = "DELETE FROM arriendos WHERE codigo = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, codigo);
            ps.executeUpdate();
        }
    }

    @Override
    public int contarPorCliente(String rutCliente) throws SQLException {
        String sql = "SELECT COUNT(*) FROM arriendos WHERE rut_cliente = ?";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, rutCliente);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        }
    }

    @Override
    public List<Arriendo> listarTodos() throws SQLException {
        List<Arriendo> lista = new ArrayList<>();
        String sql = "SELECT a.*, c.nombre_completo, c.telefono "
                + "FROM arriendos a "
                + "JOIN clientes c ON a.rut_cliente = c.rut "
                + "ORDER BY a.fecha_retiro DESC";
        try (Connection conn = ConexionBD.obtenerConexion();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente cli = new Cliente(rs.getString("rut_cliente"), rs.getString("nombre_completo"), rs.getString("telefono"));
                String cod = rs.getString("codigo");
                String tipo = rs.getString("tipo_equipo");
                LocalDate fecha = rs.getDate("fecha_retiro").toLocalDate();
                int dias = rs.getInt("dias_arriendo");
                String suc = rs.getString("sucursal");
                String est = rs.getString("estado");

                Arriendo arr;
                switch (tipo) {
                    case "CARPA":
                        arr = new Carpa(cod, fecha, dias, suc, est, cli, rs.getInt("capacidad_personas"), rs.getString("temporada"));
                        break;
                    case "KAYAK":
                        arr = new Kayak(cod, fecha, dias, suc, est, cli, rs.getDouble("largo_metros"), rs.getInt("plazas"));
                        break;
                    case "BICICLETA":
                        arr = new Bicicleta(cod, fecha, dias, suc, est, cli, rs.getInt("aro"), rs.getString("tipo_bicicleta"));
                        break;
                    default:
                        throw new SQLException("Tipo de equipo desconocido: " + tipo);
                }
                lista.add(arr);
            }
        }
        return lista;
    }

    private void cargarParametros(PreparedStatement ps, Arriendo a) throws SQLException {
        ps.setString(1, a.getCodigo());
        ps.setString(2, a.getTipoEquipo());
        ps.setDate(3, Date.valueOf(a.getFechaRetiro()));
        ps.setInt(4, a.getDiasArriendo());
        ps.setString(5, a.getSucursal());
        ps.setString(6, a.getEstado());
        ps.setString(7, a.getCliente().getRut());
        setCamposEspecificos(ps, a, 8);
    }

    private void setCamposEspecificos(PreparedStatement ps, Arriendo a, int inicio) throws SQLException {
        for (int i = inicio; i < inicio + 6; i++) {
            ps.setNull(i, Types.NULL);
        }
        if (a instanceof Carpa) {
            Carpa c = (Carpa) a;
            ps.setInt(inicio, c.getCapacidadPersonas());
            ps.setString(inicio + 1, c.getTemporada());
        } else if (a instanceof Kayak) {
            Kayak k = (Kayak) a;
            ps.setDouble(inicio + 2, k.getLargoMetros());
            ps.setInt(inicio + 3, k.getPlazas());
        } else if (a instanceof Bicicleta) {
            Bicicleta b = (Bicicleta) a;
            ps.setInt(inicio + 4, b.getAro());
            ps.setString(inicio + 5, b.getTipoBicicleta());
        }
    }
}
