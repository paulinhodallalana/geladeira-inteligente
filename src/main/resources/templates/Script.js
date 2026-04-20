const API = "http://localhost:8080/alimentos";

// 🔹 LISTAR
async function listar() {
    try {
        const response = await fetch(`${API}/listar`);
        const dados = await response.json();

        const lista = document.getElementById("lista");
        lista.innerHTML = "";

        dados.forEach(alimento => {
            lista.innerHTML += `
                <li>
                    ${alimento.nome} - ${alimento.categoria}
                    (Qtd: ${alimento.quantidade})
                    - Validade: ${alimento.validade}

                    <button onclick="deletar(${alimento.id})">🗑️</button>
                </li>
            `;
        });

    } catch (erro) {
        console.error("Erro ao listar:", erro);
    }
}

// 🔹 ADICIONAR
async function adicionar() {
    try {
        const nome = document.getElementById("nome").value;
        const categoria = document.getElementById("categoria").value;
        const quantidade = document.getElementById("quantidade").value;
        const validade = document.getElementById("validade").value;

        await fetch(`${API}/criar`, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                nome,
                categoria,
                quantidade,
                validade
            })
        });

        alert("Alimento adicionado!");
        listar();

    } catch (erro) {
        console.error("Erro ao adicionar:", erro);
    }
}

// 🔹 DELETAR
async function deletar(id) {
    try {
        await fetch(`${API}/deletar/${id}`, {
            method: "DELETE"
        });

        listar();

    } catch (erro) {
        console.error("Erro ao deletar:", erro);
    }
}

// 🔹 GERAR RECEITA
async function gerarReceita() {
    const receitaElemento = document.getElementById("receita");

    receitaElemento.innerText = "⏳ Gerando receita...";

    try {
        const response = await fetch(`${API}/receita`);
        const texto = await response.text();

        receitaElemento.innerText = texto;

    } catch (erro) {
        console.error("Erro ao gerar receita:", erro);
        receitaElemento.innerText = "Erro ao gerar receita 😢";
    }
}

// 🔥 CARREGA AUTOMÁTICO
window.onload = listar;