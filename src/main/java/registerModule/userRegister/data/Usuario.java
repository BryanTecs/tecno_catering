
package registerModule.userRegister.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "usuario")
public class Usuario {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    
    @Column(name = "Matricula_RH")
    private long matriculaRh;
    
    @Column(name = "Nome")
    private String nome;
    
    @Column(name = "Sobrenome")
    private String sobrenome;
    
    @Column(name = "Cargo")
    private String cargo;
    
    @Column(name = "Departamento")
    private String departamento;
    
    @Column(name = "email")
    private String email;
    
    @Column(name = "Senha")
    private String senha;
    
    @Column(name = "Perfil")
    private String perfil;
    
    @Column(name = "Usuario_ativo")
    private boolean estadoAtivo = true;
    
    public Usuario(){
        
    }

    public Usuario(long matriculaRh, String nome, String sobrenome, String cargo, String departamento, String email, String senha, String perfil) {
        
        this.matriculaRh = matriculaRh;
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.cargo = cargo;
        this.departamento = departamento;
        this.email = email;
        this.senha = senha;
        this.perfil = perfil;
    }
    
    public Usuario(UsuarioDTOcrt dataToRegister) {
        
        this.matriculaRh = dataToRegister.getRegistration();
        this.nome = dataToRegister.getName();
        this.sobrenome = dataToRegister.getSurname();
        this.cargo = dataToRegister.getPosition();
        this.departamento = dataToRegister.getDepartment();
        this.email = dataToRegister.getEmail();
        this.senha = dataToRegister.getPassword();
        this.perfil = dataToRegister.getProfile();
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public long getMatriculaRh() {
        return matriculaRh;
    }

    public void setMatriculaRh(long matriculaRh) {
        this.matriculaRh = matriculaRh;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    public boolean getEstadoAtivo() {
        return estadoAtivo;
    }

    public void setEstadoAtivo(boolean estadoAtivo) {
        this.estadoAtivo = estadoAtivo;
    }
    
    
}
