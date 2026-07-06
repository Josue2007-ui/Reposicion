/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package repositorio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Stack;
import modelo.Producto;

public class ProductoRepositorio {

    private List<Producto> listaProductos;
    private Set<String> codigos;
    private Map<String, Integer> categorias;
    private Stack<String> historial;

    public ProductoRepositorio() {
        listaProductos = new ArrayList<>();
        codigos = new HashSet<>();
        categorias = new HashMap<>();
        historial = new Stack<>();
    }

    public void agregar(Producto producto) {
        listaProductos.add(producto);
        codigos.add(producto.getCodigo());

        categorias.put(producto.getCategoria(),
                categorias.getOrDefault(producto.getCategoria(), 0) + 1);

        historial.push("Producto registrado: " + producto.getNombre());
    }

    public List<Producto> listar() {
        return listaProductos;
    }

    public boolean existeCodigo(String codigo) {
        return codigos.contains(codigo);
    }

    public Producto buscarPorCodigo(String codigo) {

        for (Producto producto : listaProductos) {

            if (producto.getCodigo().equalsIgnoreCase(codigo)) {
                return producto;
            }

        }

        return null;
    }

    public void eliminar(Producto producto) {

        listaProductos.remove(producto);
        codigos.remove(producto.getCodigo());

        categorias.put(producto.getCategoria(),
                categorias.get(producto.getCategoria()) - 1);

        historial.push("Producto eliminado: " + producto.getNombre());
    }

    public void editar() {
        historial.push("Producto editado");
    }

    public Map<String, Integer> getCategorias() {
        return categorias;
    }

    public Stack<String> getHistorial() {
        return historial;
    }
}