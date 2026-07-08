
package registerModule.userRegister.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "departamento")
public class Departamento {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    @Column(name = "Codigo")
    private int codigo;
    
    @Column(name = "Nome")
    private String nome;
    
    @Column(name = "Ativo")
    private boolean estadoAtivo = true;

    public Departamento() {
        
    }
    
    public Departamento(int id, int codigo, String nome) {
        
        this.id = id;
        this.codigo = codigo;
        this.nome = nome;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public boolean isEstadoAtivo() {
        return estadoAtivo;
    }

    public void setEstadoAtivo(boolean estadoAtivo) {
        this.estadoAtivo = estadoAtivo;
    }
}
