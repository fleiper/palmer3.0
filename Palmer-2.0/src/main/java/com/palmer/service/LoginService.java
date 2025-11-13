package com.palmer.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.palmer.entidade.Login;
import com.palmer.repository.LoginRepository;

@Service
public class LoginService {
	private final LoginRepository loginRepository;

	@Autowired
	public LoginService(LoginRepository loginRepository) {
		this.loginRepository = loginRepository;
	}

	public List<Login> buscaTodoLogin() {
		return loginRepository.findAll();
	}

	public Login buscaLoginById(Long id) {
		Optional<Login> Login = loginRepository.findById(id);
		return Login.orElse(null);
	}
	
	 // --- NOVO MÉTODO DE AUTENTICAÇÃO ---
    public Login authenticate(String email, String senha) {
        Login user = loginRepository.findByEmail(email);

        // Verifica se o usuário existe e se a senha corresponde
        if (user != null && user.getSenha().equals(senha)) {
            // IMPORTANTE: Em um projeto real, você usaria um comparador de hash de senhas aqui.
            return user;
        }
        // Retorna null se a autenticação falhar
        return null;
    }

	public Login salvarLogin(Login login) {
		return loginRepository.save(login);
	}

	public Login alterarLogin(Long id, Login alterarU) {
		Optional<Login> existeLogin = loginRepository.findById(id);
		if (existeLogin.isPresent()) {
			alterarU.setId(id);
			return loginRepository.save(alterarU);
		}
		return null;
	}

	public boolean ApagarLogin(Long id) {
		Optional<Login> existeLogin = loginRepository.findById(id);
		if (existeLogin.isPresent()) {
			loginRepository.deleteById(id);
			return true;
		}
		return false;

	}
}
