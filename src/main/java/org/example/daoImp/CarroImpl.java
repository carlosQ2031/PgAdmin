package org.example.daoImp;

import org.example.dao.CarroDao;
import org.example.entity.Carro;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class CarroImpl implements CarroDao {
    private final String url = "jdbc:postgresql://localhost:5432/demo1";
    private final String user = "postgres";
    private final String password = "postgres";


    @Override
    public Optional<Carro> obtenerCarroById(int id)throws SQLException{
        //Creamos la query para la base de datos
        //Aquí defines la consulta SQL, con un placeholder (?) que luego se reemplaza con un valor.
        String query = "SELECT id, marca, modelo, anio, precio FROM carro WHERE id = ?";

        try(Connection c = DriverManager.getConnection(url,user,password);//<-Abre una conexión hacia la BD con los datos de conexión.
            PreparedStatement ps = c.prepareStatement(query)){//<-Aqui defines la consulta pero no la ejecutas todavia
            ps.setInt(1,id);//asignas el valor id recibido en los parametros y lo colocas en la query

            //ResultSet rs = ps.executeQuery() ->Ejecuta la query y devuelve una tabla con los resultados
            try(ResultSet rs = ps.executeQuery()){
                //rs.next() -> Mueve el curso a la siguiente fila y devuelve un booleano
                if(rs.next())return Optional.of(mapRow(rs));
                return Optional.empty();
            }
        }
    }

    @Override
    public List<Carro> obtenerCarros() throws Exception{
        String query = "SELECT id, marca, modelo, anio, precio FROM carro ORDER BY id";
        try(Connection c = DriverManager.getConnection(url, user, password);
            PreparedStatement ps = c.prepareStatement(query);
            ResultSet set = ps.executeQuery()){

            List<Carro> carros = new ArrayList<>();

            while(set.next()) carros.add(mapRow(set));

            return carros;
        }
    }

    @Override
    public Carro crearCarro(Carro carro) throws Exception{
        String query = "INSERT INTO Carro  (marca, modelo, anio, precio) VALUES (?, ?, ?, ?)";
        try(Connection c = DriverManager.getConnection(url, user, password);
        PreparedStatement ps = c.prepareStatement(query,Statement.RETURN_GENERATED_KEYS)){

            ps.setString(1, carro.getMarca());
            ps.setString(2, carro.getModelo());
            ps.setInt(3, carro.getAnio());
            ps.setBigDecimal(4, carro.getPrecio());

            ps.executeUpdate();
            try(ResultSet rs = ps.getGeneratedKeys()){
                if(rs.next())carro.setId(rs.getInt(1));
            }
            return carro;
        }
    }

    @Override
    public int eliminarCarro(int id) throws Exception {
        // Defino la query para eliminar el carro con el id que me pasan
        String query = "DELETE FROM carro WHERE id = ?";

        // Abro la conexión a la base de datos y preparo la consulta
        try (Connection c = DriverManager.getConnection(url, user, password);
             PreparedStatement ps = c.prepareStatement(query)) {

            // Asigno el valor del id al placeholder de la query
            ps.setInt(1, id);

            // Ejecuto la query y retorno cuántas filas fueron afectadas
            return ps.executeUpdate();
        }
    }

    @Override
    public int actualizarCarro(Carro carro) throws Exception{
        String sql = "UPDATE carro SET marca = ?, modelo = ?, anio = ?, precio = ? WHERE id = ?";
        try(Connection c = DriverManager.getConnection(url, user, password);
        PreparedStatement ps = c.prepareStatement(sql)){
            ps.setString(1, carro.getMarca());
            ps.setString(2, carro.getModelo());
            ps.setInt(3, carro.getAnio());
            ps.setBigDecimal(4, carro.getPrecio());
            ps.setInt(5, carro.getId());

            return ps.executeUpdate();
        }
    }

    @Override
    public List<Carro> obtenerPorMarca(String marca) throws Exception {
        String query = "SELECT * FROM carro WHERE marca = ?";
        try(Connection c = DriverManager.getConnection(url, user, password);
        PreparedStatement ps = c.prepareStatement(query)){
            ps.setString(1, marca);
            try(ResultSet rs = ps.executeQuery()){
                List<Carro> carros = new ArrayList<>();
                while(rs.next()){
                    carros.add(mapRow(rs));
                }
                return carros;
            }
        }
    }

    //MapRow sirve para obtener datos
    private Carro mapRow(ResultSet rs)throws SQLException{
        return new Carro(
                rs.getInt("id"),
                rs.getString("marca"),
                rs.getString("modelo"),
                rs.getInt("anio"),
                rs.getBigDecimal("precio")
        );
    }
}
