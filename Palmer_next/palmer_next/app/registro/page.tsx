'use client';

import useRegistro from '../hooks/useRegistro';
import './registro.css';

export default function Registro() {
    const {form, handleChange} = useRegistro();
    return(
      <section>
        <div className='image'>
        <div className="registro">
            <form>
                <div className='form'>
                    <input onChange={handleChange} type='text' name='nome' placeholder="Digite seu nome" />
                    <input onChange={handleChange} type='text' name='cpf' placeholder="Digite seu CPF" />
                    <input onChange={handleChange} type='text' name='telefone' placeholder="Digite seu telefone" />
                    <input onChange={handleChange} type='text' name='email' placeholder="Digite seu email" />
                </div>

                <p><input onChange={handleChange} type="checkbox" name='confirmar' />Eu concordo. Clicando em registrar, você concorda com os Termos e condições</p>
                

                <div className='boto'>
                    <a href="/">Entrar</a>
                </div>
                
                </form>
                </div>
</div>
            </section>
    )
}