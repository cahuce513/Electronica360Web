/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package electronica360.service;

import electronica360.entity.Producto;
import java.util.List;

public interface ProductoService {

    List<Producto> listarProductos();

    Producto guardarProducto(Producto producto);

    Producto obtenerProductoPorId(Integer id);

    Producto actualizarProducto(Producto producto);

    void eliminarProducto(Integer id);

}