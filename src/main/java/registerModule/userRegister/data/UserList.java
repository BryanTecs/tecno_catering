
package registerModule.userRegister.data;

import java.util.ArrayList;
import java.util.List;

public final class UserList {
    
    private static UserList globalList = new UserList();
    private List<UsuarioDTOcrt> users = new ArrayList<>();
    
    private UserList() {
        
    }

    
    public static UserList getGlobalList() {
        
        return globalList;
        
    }

    public static void setGlobalList(UserList globalList) {
        
        UserList.globalList = globalList;
        
    }


    public List<UsuarioDTOcrt> getUsers() {
        
        return users;
        
    }

    public void setUsers(List<UsuarioDTOcrt> users) {
        
        this.users = users;
        
    }
    
    public UsuarioDTOrdup getUser (int registration) {
        
        return null;
        
    }
    
    public void addUser(UsuarioDTOcrt newUser) throws Exception {
        
        if (this.users.size() != 0){
            
            for (UsuarioDTOcrt u: this.users) {
                
                if (u.getRegistration() == newUser.getRegistration()){
                    
                    throw new Exception("A matrícula já existe para outro usuário.");
                }
                
                if (u.getEmail().equals(newUser.getEmail())){
                    
                    throw new Exception("O e-mail já existe para outro usuário.");
                }
            }
            
            this.users.add(newUser);
        }
        else {

                this.users.add(newUser);
            }
        
        
        
    }

    public void modifyUser (int regToFind, UsuarioDTOrdup newData) {
        
        for (UsuarioDTOcrt u : this.users) {
            
            if (u.getRegistration() == regToFind) {
                
                u.setName(newData.getName());
                u.setSurname(newData.getSurname());
                u.setPosition(newData.getPosition());
                u.setDepartment(newData.getDepartment());
                u.setProfile(newData.getProfile());
                
                return;
                
            }
        }
        
    }
    
}
