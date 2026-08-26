package com.cadastrogames.controller;

import com.cadastrogames.entity.Jogo;
import com.cadastrogames.service.JogoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador Web para a gestão de Jogos.
 * Responsável por interceptar as requisições HTTP do navegador,
 * acionar a camada de serviço (JogoService) e definir qual template 
 * Thymeleaf (HTML) será renderizado para o usuário.
 */
@Controller
@RequestMapping("/jogos") // Define o prefixo da URL para todas as rotas deste controller (ex: /jogos)
public class JogoController {

    // Injeção de dependência do serviço de negócios
    private final JogoService service;

    /**
     * Construtor para injeção automática de dependência do JogoService.
     * @param service Instância do serviço gerenciada pelo Spring Boot.
     */
    public JogoController(JogoService service) {
        this.service = service;
    }

    /**
     * Rota GET /jogos
     * Exibe a listagem completa de jogos cadastrados.
     * 
     * @param model Objeto do Spring usado para enviar dados do back-end para a página HTML.
     * @return O caminho do arquivo HTML relativo à pasta 'templates' ("jogos/lista.html").
     */
    @GetMapping
    public String listar(Model model) {
        // Busca todos os jogos no serviço e adiciona à variável 'jogos' acessível pelo Thymeleaf
        model.addAttribute("jogos", service.listarTodos());
        return "jogos/lista";
    }

    /**
     * Rota GET /jogos/novo
     * Exibe o formulário em branco para o cadastro de um novo jogo.
     * 
     * @param model Objeto para enviar um objeto Jogo vazio ao formulário Thymeleaf.
     * @return O caminho do arquivo HTML do formulário ("jogos/formulario.html").
     */
    @GetMapping("/novo")
    public String novoFormulario(Model model) {
        // Passa uma nova instância de Jogo para vincular aos campos do formulário (th:object)
        model.addAttribute("jogo", new Jogo());
        return "jogos/formulario";
    }

    /**
     * Rota POST /jogos
     * Processa e salva as informações enviadas pelo formulário de cadastro ou edição.
     * 
     * @param jogo Objeto preenchido automaticamente pelo Spring com os dados do formulário.
     * @return Redirecionamento HTTP para a rota de listagem (/jogos).
     */
    @PostMapping
    public String salvar(@ModelAttribute Jogo jogo) {
        // Envia o objeto para ser salvo ou atualizado no banco de dados via Service
        service.salvar(jogo);
        // Redireciona o navegador para atualizar a lista de jogos
        return "redirect:/jogos";
    }

    /**
     * Rota GET /jogos/{id}/editar
     * Carrega os dados de um jogo existente no formulário para alteração.
     * 
     * @param id O identificador do jogo extraído diretamente da URL.
     * @param model Objeto para enviar o jogo encontrado para o formulário Thymeleaf.
     * @return O caminho do HTML do formulário preenchido ("jogos/formulario.html").
     */
    @GetMapping("/{id}/editar")
    public String editarFormulario(@PathVariable Long id, Model model) {
        // Se encontrar o jogo pelo ID, adiciona ao model para preencher o formulário
        service.buscarPorId(id).ifPresent(jogo -> model.addAttribute("jogo", jogo));
        return "jogos/formulario";
    }

    /**
     * Rota GET /jogos/{id}/excluir
     * Exclui um registro de jogo com base no ID informado na URL.
     * 
     * @param id O identificador único do jogo a ser removido.
     * @return Redirecionamento HTTP para a rota de listagem (/jogos).
     */
    @GetMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id) {
        // Aciona a exclusão no banco de dados através do serviço
        service.excluir(id);
        // Redireciona para recarregar a lista atualizada
        return "redirect:/jogos";
    }
}