import { faculdades } from "../data/Faculdades";
import "./Cards.css";

export default function Cards() {
    return(
        <section className="cards">
            <h1 className="cards-title">Faculdades Parceiras</h1>
            <main className="cards-container">
                {faculdades.map((faculdade, index) => (
                    <div key={index} className="card">
                        <div className="card-image"> <img src={faculdade.image} alt={faculdade.title}/> </div>
                        <div className="card-content">
                            <div>
                            <h2 className="card-title">{faculdade.title}</h2>
                            <p className="card-description">{faculdade.description}</p>
                            </div>
                            <button className="card-button">Conhecer Afundo</button>
                        </div>
                    </div>
                ))}
            </main>
        </section>
    )       
}