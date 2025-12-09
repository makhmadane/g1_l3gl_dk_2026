package repository.impl;

import entity.Assurance;
import repository.Database;
import repository.IAssurance;
import repository.ICrud;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class AssuranceRepository implements ICrud<Assurance> {

    private Connection connection;

    public AssuranceRepository() {
        this.connection = new Database().getConnection();
    }

    @Override
    public List<Assurance> getAll() {
        List<Assurance> assurances = new ArrayList<>();
        String sql =  "SELECT * FROM assurance";
        try {
            PreparedStatement pstmt =  this.connection.prepareStatement(sql);
            ResultSet rs = pstmt.executeQuery();
            while (rs.next()) {
                assurances.add(castAssurance(rs));
            }

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

       return assurances;
    }

    @Override
    public void insert(Assurance assurance) {
        String sql ="INSERT INTO assurance (numero, nom, montant) VALUES (?,?,?)";
        try {
          PreparedStatement statement =  this.connection.prepareStatement(sql);
          statement.setString(1, assurance.getNumero());
          statement.setString(2,assurance.getNomClient());
          statement.setDouble(3,assurance.getMontant());
          statement.executeUpdate();

        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public void delete(int id) {
        String sql = "DELETE FROM assurance WHERE id = ?";
        try {
            PreparedStatement statement = this.connection.prepareStatement(sql);
            statement.setInt(1, id);
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Assurance get(int id) {
        Assurance assurance = null;
        String sql = "SELECT * FROM assurance WHERE id = ?";
        try {
            PreparedStatement statement = this.connection.prepareStatement(sql);
            statement.setInt(1, id);
            ResultSet rs = statement.executeQuery();
            while (rs.next()) {
               assurance = castAssurance(rs);
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return  assurance;
    }

    @Override
    public void update(Assurance assurance) {
        String sql ="Update assurance set nom = ?, montant = ? where id = ?";
        try {
            PreparedStatement statement = this.connection.prepareStatement(sql);
            statement.setString(1, assurance.getNomClient());
            statement.setDouble(2, assurance.getMontant());
            statement.setInt(3,assurance.getId());
            statement.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Assurance castAssurance(ResultSet rs) throws SQLException {
      Assurance  assurance = new Assurance(
                rs.getInt("id"),
                rs.getString("numero"),
                rs.getString("nom"),
                rs.getDouble("montant")
        );
      return assurance;
    }
}
