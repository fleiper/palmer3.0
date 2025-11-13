import {useState} from 'react';

export default function useLogin() {
    const [form, setform] = useState({usuario: '', senha:''});
    const handleChange = (e: React.ChangeEvent<HTMLInputElement>) =>
        setform(f=>({...form, [e.target.name]: e.target.value}));
    return {form, handleChange};
}