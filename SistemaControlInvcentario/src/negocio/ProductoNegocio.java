/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package negocio;

import excepciones.DatoInvalidoException;
import excepciones.ProductoDuplicadoException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import modelo.Producto;
import repositorio.ProductoRepositorio;

public class ProductoNegocio {

    private ProductoRepositorio repositorio;
    private int contadorId = 1;

    public ProductoNegocio() {
        repositorio = new ProductoRepositorio();
    }

    public void agregarProducto(Producto producto)
            throws DatoInvalidoException, ProductoDuplicadoException {

        validarProducto(producto);

        if (repositorio.existeCodigo(producto.getCodigo())) {
            throw new ProductoDuplicadoException("El código ya existe.");
        }

        producto.setId(contadorId++);
        repositorio.agregar(producto);
    }

    private void validarProducto(Producto producto)
            throws DatoInvalidoException {

        if (producto.getCodigo().trim().isEmpty()) {
            throw new DatoInvalidoException("Debe ingresar un código.");
        }

        if (producto.getNombre().trim().isEmpty()) {
            throw new DatoInvalidoException("Debe ingresar un nombre.");
        }

        if (producto.getNombre().length() < 3) {
            throw new DatoInvalidoException("El nombre debe tener mínimo 3 caracteres.");
        }

        if (producto.getCategoria() == null
                || producto.getCategoria().trim().isEmpty()) {
            throw new DatoInvalidoException("Debe seleccionar una categoría.");
        }

        if (producto.getCantidad() < 0) {
            throw new DatoInvalidoException("La cantidad no puede ser negativa.");
        }

        if (producto.getPrecio() <= 0) {
            throw new DatoInvalidoException("El precio debe ser mayor que cero.");
        }
    }

    public List<Producto> listarProductos() {
        return repositorio.listar();
    }

    public void ordenarPorNombre() {

        Collections.sort(repositorio.listar(),
                Comparator.comparing(Producto::getNombre));
    }

    public void ordenarPorPrecio() {

        Collections.sort(repositorio.listar(),
                Comparator.comparing(Producto::getPrecio));
    }

    public void ordenarPorCantidad() {

        Collections.sort(repositorio.listar(),
                Comparator.comparing(Producto::getCantidad));
    }

    public Producto buscarCodigo(String codigo) {
        return repositorio.buscarPorCodigo(codigo);
    }

    public void eliminarProducto(Producto producto) {
        repositorio.eliminar(producto);
    }

    public ProductoRepositorio getRepositorio() {
        return repositorio;
    }
}