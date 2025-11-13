import { useEffect, useState } from 'react';
import { api } from '../lib/api';

export default function useLogin() {
    const [form, setform] = useState({ id:0, usuario: '', senha: '', nome: '' });
    useEffect(() => {
        api.get('/login/').then(response => {
            setform(response.data);
        });
    }, []);


    return { form };
}