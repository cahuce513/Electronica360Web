package electronica360.service;

import electronica360.entity.Usuario;
import java.util.List;

public interface UsuarioService {

    List<Usuario> listarUsuarios();

    Usuario guardarUsuario(Usuario usuario);

    Usuario obtenerUsuarioPorId(Integer id);

    Usuario actualizarUsuario(Usuario usuario);

    void eliminarUsuario(Integer id);
}