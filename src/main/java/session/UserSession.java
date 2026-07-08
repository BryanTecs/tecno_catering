
package session;

import registerModule.userRegister.data.Usuario;

/**
 * Gerencia a sessão do usuário atualmente autenticado na aplicação.
 * <p>
 * Esta classe atua como um repositório estático e simples para armazenar
 * o usuário que está logado no sistema. Todos os métodos e o estado são
 * estáticos, permitindo acesso global sem necessidade de instanciar a
 * classe.
 * </p>
 * <p>
 * Observação: a implementação é intencionalmente simples e apenas reflete
 * a lógica apresentada — um holder estático para o usuário logado. Caso
 * seja necessário controle de concorrência, invalidação de sessão ou
 * escopo por requisição, recomenda-se introduzir mecanismos adicionais
 * fora desta classe.
 * </p>
 *
 * @author Bruno Silva
 * @version 1.0
 * @since 2026-05
 * @see User
 */
public class UserSession {
    
    private static Usuario usuarioLogado;
    
    /**
     * Cria uma instância vazia de {@link UserSession}.
     *
     * @since 2026-05
     */
    public UserSession() {
        
    }

    /**
     * Retorna o usuário atualmente armazenado na sessão.
     *
     * @return o {@link User} atualmente logado, ou {@code null} se não houver
     *         nenhum usuário definido nesta sessão.
     * @see #setUsuarioLogado(User)
     */
    public static Usuario getUsuarioLogado() {
        return usuarioLogado;
    }

    /**
     * Define o usuário da sessão atual.
     * <p>
     * Ao passar um objeto {@code usuario}, este será armazenado no campo
     * estático interno e poderá ser recuperado por chamadas subsequentes a
     * {@link #getUsuarioLogado()}.
     * </p>
     *
     * @param usuario instância de {@link User} que representa o usuário a ser
     *                considerado como logado; ao passar {@code null} a sessão
     *                é limpa (nenhum usuário logado).
     * @see #getUsuarioLogado()
     */
    public static void setUsuarioLogado(Usuario usuario) {
        usuarioLogado = usuario;
    }
}
