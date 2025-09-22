package Exemplo.dao;

import Exemplo.Model.X;
import Exemplo.util.Database;

import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class dao {

    public List<X> listAll() throws Exception {
        String sql = "SELECT id, nome, descricao, criado_em FROM x ORDER BY id";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            List<X> list = new ArrayList<>();
            while (rs.next()) {
                X x = new X();
                x.setId(rs.getInt("id"));
                x.setNome(rs.getString("nome"));
                x.setDescricao(rs.getString("descricao"));
                Timestamp ts = rs.getTimestamp("criado_em");
                if (ts != null) x.setCriadoEm(ts.toLocalDateTime());
                list.add(x);
            }
            return list;
        }
    }

    public X findById(int id) throws Exception {
        String sql = "SELECT id, nome, descricao, criado_em FROM x WHERE id = ?";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    X x = new X();
                    x.setId(rs.getInt("id"));
                    x.setNome(rs.getString("nome"));
                    x.setDescricao(rs.getString("descricao"));
                    Timestamp ts = rs.getTimestamp("criado_em");
                    if (ts != null) x.setCriadoEm(ts.toLocalDateTime());
                    return x;
                } else {
                    return null;
                }
            }
        }
    }

    public int insert(X x) throws Exception {
        String sql = "INSERT INTO x (nome, descricao, criado_em) VALUES (?, ?, ?) RETURNING id";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, x.getNome());
            ps.setString(2, x.getDescricao());
            ps.setTimestamp(3, x.getCriadoEm() != null ? Timestamp.valueOf(x.getCriadoEm()) : Timestamp.valueOf(LocalDateTime.now()));
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int id = rs.getInt(1);
                    x.setId(id);
                    return id;
                } else {
                    return -1;
                }
            }
        }
    }

    public boolean update(X x) throws Exception {
        String sql = "UPDATE x SET nome = ?, descricao = ? WHERE id = ?";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, x.getNome());
            ps.setString(2, x.getDescricao());
            ps.setInt(3, x.getId());
            int affected = ps.executeUpdate();
            return affected > 0;
        }
    }

    public boolean delete(int id) throws Exception {
        String sql = "DELETE FROM x WHERE id = ?";
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, id);
            int affected = ps.executeUpdate();
            return affected > 0;
        }
    }
}
