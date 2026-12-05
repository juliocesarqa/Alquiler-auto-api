package com.alquiler.autos.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.alquiler.autos.model.Rol;
import com.alquiler.autos.model.Usuario;
import com.alquiler.autos.repository.RolRepository;
import com.alquiler.autos.repository.UsuarioRepository;

@Service
public class UsuarioService {
	
	@Autowired
	UsuarioRepository usuRepo;
	@Autowired
    private RolRepository rolRepo;
	
	public List<Usuario> listarUsuario(){
		return usuRepo.findAll();
	}
	
	public Usuario obtenerUsuario(Long id) {
		return usuRepo.findById(id).orElse(null);
	}
	
	public Usuario saveUsuario(Usuario us) {
		return usuRepo.save(us);
	}
	
	public void eliminarUsuario(Long id) {
		usuRepo.deleteById(id);
	}
	
	
	public Usuario validarLogin(String correo, String contraseña) {
	    return usuRepo.findByCorreoAndContraseña(correo, contraseña).orElse(null);
	}

	public Usuario updateUsuario(Long id, Usuario datosNuevos) {
	    return usuRepo.findById(id).map(usuarioExistente -> {
	        usuarioExistente.setNombre(datosNuevos.getNombre());
	        usuarioExistente.setApellido(datosNuevos.getApellido());
	        usuarioExistente.setCorreo(datosNuevos.getCorreo());
	        usuarioExistente.setContraseña(datosNuevos.getContraseña());
	        return usuRepo.save(usuarioExistente);
	    }).orElse(null);
	}


  

    public Usuario guardarUsuario(Usuario us) {
    	us.setIdUsuario(null); 

        Rol rolNormal = rolRepo.findByNombreRol("USER")
                .orElseThrow(() -> new RuntimeException("Error: El rol USER no existe en la base de datos"));

        us.setRol(rolNormal);

        return usuRepo.save(us);
    }
	
	

}
