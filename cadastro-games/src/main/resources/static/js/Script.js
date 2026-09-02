const RAWG_API_KEY = '7498229b61724f75b8d9fcd838e78bb2';

/**
 * Funções globais para abrir e fechar a janela Modal de Detalhes
 */
function abrirModal(idModal) {
    const modal = document.getElementById(idModal);
    if (modal) {
        modal.style.display = 'flex';
    }
}

function fecharModal(idModal) {
    const modal = document.getElementById(idModal);
    if (modal) {
        modal.style.display = 'none';
    }
}

// Fechar o modal se o usuário clicar na área escura fora do conteúdo
window.onclick = function(event) {
    if (event.target.classList.contains('modal')) {
        event.target.style.display = 'none';
    }
};

document.addEventListener('DOMContentLoaded', () => {
    const form = document.querySelector('form');
    if (form) {
        form.addEventListener('submit', () => {
            const submitBtn = form.querySelector('button[type="submit"]');
            if (submitBtn) {
                submitBtn.disabled = true;
                submitBtn.textContent = 'Salvando...';
            }
        });
    }
});

/**
 * Integração com a RAWG API para Busca e Preenchimento Automático
 */
async function buscarJogoAPI() {
    const query = document.getElementById('apiSearchInput').value;
    const resultsContainer = document.getElementById('apiSearchResults');
    
    if (!query) return alert('Digite o nome de um jogo!');

    resultsContainer.style.display = 'block';
    resultsContainer.innerHTML = '<p style="color:#aaa; padding: 5px;">Buscando jogos...</p>';

    try {
        const response = await fetch(`https://api.rawg.io/api/games?key=${RAWG_API_KEY}&search=${encodeURIComponent(query)}&page_size=5`);
        const data = await response.json();

        if (!data.results || data.results.length === 0) {
            resultsContainer.innerHTML = '<p style="color:#aaa; padding: 5px;">Nenhum jogo encontrado.</p>';
            return;
        }

        resultsContainer.innerHTML = '';
        data.results.forEach(game => {
            const item = document.createElement('div');
            item.style.cssText = 'padding: 8px; cursor: pointer; border-bottom: 1px solid #21262d; display: flex; align-items: center; gap: 10px; color: #fff;';
            item.innerHTML = `
                <img src="${game.background_image || 'https://via.placeholder.com/40'}" width="40" height="40" style="object-fit:cover; border-radius:4px;">
                <span><strong>${game.name}</strong> (${game.released ? game.released.split('-')[0] : 'N/A'})</span>
            `;
            
            item.onclick = () => preencherFormularioComAPI(game.id);
            resultsContainer.appendChild(item);
        });
    } catch (error) {
        resultsContainer.innerHTML = '<p style="color:#ff5555; padding: 5px;">Erro ao buscar dados na API.</p>';
    }
}

async function preencherFormularioComAPI(gameId) {
    try {
        const response = await fetch(`https://api.rawg.io/api/games/${gameId}?key=${RAWG_API_KEY}`);
        const game = await response.json();

        // Mapeia e preenche os campos do formulário
        const nomeField = document.querySelector('[name="nome"]');
        const imagemField = document.querySelector('[name="imagemUrl"]');
        const anoField = document.querySelector('[name="anoLancamento"]');
        const notaField = document.querySelector('[name="nota"]');
        const generoField = document.querySelector('[name="genero"]');
        const produtoraField = document.querySelector('[name="produtora"]');

        if (nomeField) nomeField.value = game.name || '';
        if (imagemField) imagemField.value = game.background_image || '';
        if (anoField) anoField.value = game.released ? game.released.split('-')[0] : '';
        if (notaField) notaField.value = game.rating ? (game.rating * 2).toFixed(1) : ''; // Ajusta escala de 5 para 10
        if (generoField) generoField.value = game.genres ? game.genres.map(g => g.name).join(', ') : '';
        if (produtoraField) produtoraField.value = game.developers ? game.developers.map(d => d.name).join(', ') : '';

        // Oculta a lista de resultados após a seleção
        document.getElementById('apiSearchResults').style.display = 'none';
    } catch (error) {
        alert('Erro ao carregar os detalhes do jogo selecionado.');
    }
}