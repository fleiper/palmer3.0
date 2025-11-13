import { useState } from "react";

export default function useRegistro() {
    const [form, setform] = useState(
        {
            nome: '',
            cpf:'',
            telefone:'', 
            email:'', 
        }
    );
    
    const handleChange = (e: React.ChangeEvent<HTMLInputElement>) =>
        setform(f=>({...form, [e.target.name]: e.target.value}));

    return {form, handleChange};
}