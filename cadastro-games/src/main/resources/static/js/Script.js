/**
 * Script de utilidades front-end do Catálogo de Games.
 * Executado ao carregar o DOM da página.
 */
document.addEventListener('DOMContentLoaded', () => {
    // Adiciona feedback interativo aos botões de formulário
    const form = document.querySelector('form');
    
    if (form) {
        form.addEventListener('submit', (e) => {
            const submitBtn = form.querySelector('button[type="submit"]');
            if (submitBtn) {
                submitBtn.disabled = true;
                submitBtn.textContent = 'Salvando...';
            }
        });
    }
});
