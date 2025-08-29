package org.example.dao;

import org.example.entity.Carro;

import java.util.List;
import java.util.Optional;

public interface CarroDao {
    Optional<Carro> obtenerCarroById(int id) throws Exception;
    List<Carro> obtenerCarros() throws Exception;
    Carro crearCarro(Carro carro) throws Exception;
    int actualizarCarro(Carro carro) throws Exception;
    int eliminarCarro(int id) throws Exception;
    List<Carro> obtenerPorMarca(String marca) throws Exception;
}
