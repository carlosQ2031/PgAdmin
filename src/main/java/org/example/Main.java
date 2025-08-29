package org.example;

import org.example.dao.CarroDao;
import org.example.daoImp.CarroImpl;
import org.example.entity.Carro;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    private static final CarroDao carroDao = new CarroImpl();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("\n====CRUD Carro====");
            System.out.println("1. Crear Carro");
            System.out.println("2. Modificar Carro");
            System.out.println("3. Eliminar Carro");
            System.out.println("4. Listar Carros");
            System.out.println("5. Buscar Carro");
            System.out.println("6. Buscar por Marca");
            System.out.println("0. Salir");
            System.out.println("\n***INGRESE OPCIÓN***");
            String opcion = sc.nextLine();
            try {
                switch (opcion) {
                    case "1" -> crearCarro(sc);
                    case "2" -> modificarCarro(sc);
                    case "3" -> eliminarCarro(sc);
                    case "4" -> listarCarros();
                    case "5" -> buscarUnCarro(sc);
                    case "6" -> buscarPorMarca(sc);
                    case "0" -> { System.out.println("Saliendo...");return; }
                    default -> System.out.println("Opción inválida");
                }
            }catch (Exception e){
                System.out.println("Error: Contenido inválido");
            }

            System.out.println("\nENTER para continuar");
            sc.nextLine();
        }

    }

    private static void listarCarros()throws Exception{
        List<Carro>  carros = carroDao.obtenerCarros();
        if(carros.isEmpty()) System.out.println("Sin Carros en la lista");
        else carros.forEach(System.out::println);
    }

    private static  void crearCarro(Scanner sc) throws Exception{
        Carro carro = carroDao.crearCarro(pedirDtos(sc));
        System.out.println("Carro: "+carro);
    }

    private static void modificarCarro(Scanner sc) throws Exception{
        System.out.println("Ingrese id: ");
        int id = Integer.parseInt(sc.nextLine());

        Optional <Carro> carroAntiguo = carroDao.obtenerCarroById(id);
        carroAntiguo.ifPresentOrElse(
                c -> System.out.println("Carro antiguo: " + c),
                () ->System.out.println("No se encontró carro con id " + id)
        );

        int filasAfectadas = carroDao.actualizarCarro(pedirDtos(sc,id));
        System.out.println(filasAfectadas > 0 ? "Carro actualizado con éxito!!!" : "No se pudo actualizar el carro");

    }

    private static void buscarUnCarro(Scanner sc)throws Exception{
        System.out.println("Ingrese id: ");
        int id = Integer.parseInt(sc.nextLine());
        Optional<Carro> carro = carroDao.obtenerCarroById(id);
        carro.ifPresentOrElse(
                c -> System.out.println("Carro: " + c),
                () -> System.out.println("No se encontró carro con id " + id)
        );

    }

    private static void eliminarCarro(Scanner sc) throws Exception{
        System.out.println("Ingrese id: ");
        int id = Integer.parseInt(sc.nextLine());
        int lineasAfectadas = carroDao.eliminarCarro(id);
        System.out.println(lineasAfectadas > 0 ? "Carro eliminado con éxito!!!" : "No se pudo eliminar el carro");

    }

    private static void buscarPorMarca(Scanner sc) throws Exception{
        System.out.println("Ingrese marca: ");
        String marca = sc.nextLine();
        List<Carro> carros = carroDao.obtenerPorMarca(marca);
        if(carros.isEmpty()) System.out.println("Sin Carros en la lista");
        else carros.forEach(System.out::println);
    }

    private static Carro pedirDtos(Scanner sc){
        Carro carro =  new Carro();

        System.out.println("Ingrese marca:");
        carro.setMarca(sc.nextLine());

        System.out.println("Ingrese modelo:");
        carro.setModelo(sc.nextLine());

        System.out.println("Ingrese año:");
        carro.setAnio(Integer.parseInt(sc.nextLine()));

        System.out.println("Ingrese precio:");
        carro.setPrecio(new BigDecimal(sc.nextLine()));

        return carro;
    }
    private static Carro pedirDtos(Scanner sc,int id){
        Carro carro =  new Carro();

        carro.setId(id);

        System.out.println("Ingrese marca:");
        carro.setMarca(sc.nextLine());

        System.out.println("Ingrese modelo:");
        carro.setModelo(sc.nextLine());

        System.out.println("Ingrese año:");
        carro.setAnio(Integer.parseInt(sc.nextLine()));

        System.out.println("Ingrese precio:");
        carro.setPrecio(new BigDecimal(sc.nextLine()));

        return carro;
    }
}