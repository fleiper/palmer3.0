'use client';


import Navbar from '../components/navbar';
import useDashboard from '../hooks/useDashboard';

export default function Dashboard() {
    const {form} = useDashboard();

    return (
            <section>
            <Navbar texto='Dashboard' />

                <section >
                    <h1>{form.nome}</h1>
                </section>
            </section>
    );
}