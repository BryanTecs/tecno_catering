
package registerModule.userRegister.data;

public class UsuarioDTOcrt {
    
    private int registration;
    private String name;
    private String surname;
    private String position;
    private String department;
    private String email;
    private String password;
    private String profile;
    
    public UsuarioDTOcrt() {
    
    }

    public UsuarioDTOcrt(int registration, String name, String surname, String position, String department, String email, String password, String profile) {
        
        this.registration = registration;
        this.name = name;
        this.surname = surname;
        this.position = position;
        this.department = department;
        this.email = email;
        this.password = password;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getProfile() {
        return profile;
    }

    public void setProfile(String profile) {
        this.profile = profile;
    }
    
}
