
package registerModule.userRegister.data;


public class UsuarioDTOrdup {
    
    private int registration;
    private String name;
    private String surname;
    private String position;
    private String department;
    private String email;
    private String profile;
    
    public UsuarioDTOrdup() {
        
    }

    public UsuarioDTOrdup(int registration, String name, String surname, String position, String department, String email, String profile) {
        
        this.registration = registration;
        this.name = name;
        this.surname = surname;
        this.position = position;
        this.department = department;
        this.email = email;
        this.profile = profile;
        
    }
    
    public UsuarioDTOrdup(String name, String surname, String position, String department, String profile) {
        
        this.name = name;
        this.surname = surname;
        this.position = position;
        this.department = department;
        this.profile = profile;
        
    }

    public int getRegistration() {
        return registration;
    }

    public void setRegistration(int registration) {
        this.registration = registration;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }
    
    
    
}
