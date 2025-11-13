'use client';
import React from 'react';
import Cards from './components/Cards';
export default function Login() {
  return(
    <section>
      <div className="login"> 

        <label htmlFor="usuario">Nome:</label>
        <input type="text" id="Nome" name="usuario" />

        <label htmlFor="password">Senha:</label>
        <input type="password" id="senha" name="senha" />

        <button type="submit">Entrar</button>
        <a href="/registro">Não tem uma conta? Cadastre-se</a>

      </div>
    </section>
  )
}