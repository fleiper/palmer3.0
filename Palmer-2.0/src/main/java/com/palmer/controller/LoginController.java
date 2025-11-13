package com.palmer.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.palmer.entidade.Login;
import com.palmer.service.LoginService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

@Tag(name = " Modulo Login -", description= "API REST - GERENCIAMENTO DE Login")
@RestController
@RequestMapping("login")
public class LoginController {

	private final LoginService loginService;

	@Autowired
	public LoginController(LoginService loginService) {
		this.loginService = loginService;
	}
	
    @Operation (summary = "localizar usuário por ID")
	@GetMapping("/{id}")
	public ResponseEntity<Login> buscaLoginControlId(@PathVariable Long id) {
		Login login = loginService.buscaLoginById(id);
		if (login != null) {
			return ResponseEntity.ok(login);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
    
    @Operation (summary = "localizar usuários")
	@GetMapping("/")
	public ResponseEntity<List<Login>> buscaTodosLoginControl() {
		List<Login> Login = loginService.buscaTodoLogin();
		return ResponseEntity.ok(Login);
	}

    @Operation (summary = "criar usuário")
	@PostMapping
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	public ResponseEntity<Login> criarLogin(@RequestBody @Valid Login login) {
		Login criarLogin= loginService.salvarLogin(login);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarLogin);
	}
    
    @Operation (summary = "autentica usuário")
    @PostMapping("/")
    public ResponseEntity<Login> authenticate(@RequestBody Login loginDetails) {
        Login authenticatedUser = loginService.authenticate(loginDetails.getEmail(), loginDetails.getSenha());

        if (authenticatedUser != null) {
            // Retorna 200 OK com os dados do usuário (sem a senha)
            authenticatedUser.setSenha(null); // Nunca retorne a senha para o front-end
            return ResponseEntity.ok(authenticatedUser);
        }
        // Retorna 401 Unauthorized se as credenciais estiverem incorretas
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }
    
    @Operation (summary = "alterar usuário")
	@PutMapping("/{id}")
	public ResponseEntity<Login> alterarLogin(@PathVariable Long id, @RequestBody Login login) {
		Login alterarLogin = loginService.alterarLogin(id, login);
		if (alterarLogin != null) {
			return ResponseEntity.ok(alterarLogin);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
    
    @Operation (summary = "deletar usuário")
	@DeleteMapping("/{id}")
	public ResponseEntity<Login> apagarLogin(@PathVariable Long id) {
		boolean Login = loginService.ApagarLogin(id);
		if (Login) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		} else {
			return ResponseEntity.notFound().build();
		}
	}
}

