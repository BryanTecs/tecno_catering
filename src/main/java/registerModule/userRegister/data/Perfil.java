
package registerModule.userRegister.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.List;

@Entity
@Table(name = "perfil")
public class Perfil {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(name = "tipo")
    private String tipo;
    
    private List<Usuario> usuarios;
    
    @Column(name = "Ativo")
    private boolean estadoAtivo = true;
    
    public Perfil() {
        
    }

    public Perfil(int id, String tipo, List<Usuario> usuarios) {
        
        this.id = id;
        this.tipo = tipo;
        this.usuarios = usuarios;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(List<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public boolean isEstadoAtivo() {
        return estadoAtivo;
    }

    public void setEstadoAtivo(boolean estadoAtivo) {
        this.estadoAtivo = estadoAtivo;
    }
}
