
package registerModule.userRegister.controller;

import java.util.ArrayList;
import java.util.List;
import registerModule.userRegister.data.Usuario;
import registerModule.userRegister.data.UsuarioDAO;
import registerModule.userRegister.data.UsuarioDTOcrt;
import registerModule.userRegister.data.UsuarioDTOrdup;
import registerModule.userRegister.view.UserCreatingView;
import registerModule.userRegister.view.UserModifyView;


public class UserRegisterController {
    
    
    public UserRegisterController() {
        
    }
    
    public void dataCheck(UsuarioDTOcrt dataToRegister) throws Exception {
        
        String registration = String.valueOf(dataToRegister.getRegistration());
        String name = dataToRegister.getName();
        String surname = dataToRegister.getSurname();
        String position = dataToRegister.getPosition();
        String department = dataToRegister.getDepartment();
        String email = dataToRegister.getEmail();
        String password = dataToRegister.getPassword();
        String profile = dataToRegister.getProfile();
        
        
        if ((registration.isEmpty() || registration.isBlank()) || (name.isEmpty() || name.isBlank()) || (surname.isEmpty() || surname.isBlank()) || (position.isEmpty() || position.isBlank()) 
                || department.equals("Selecione...") || (email.isEmpty() || email.isBlank()) || (password.isEmpty() || password.isBlank()) || profile.equals("Selecione...")) {
            
            throw new Exception("Preencha todos os campos!");
            
        }
        
        String regexRegistration = "^[1-9]{1}[0-9]{0,5}$";
        if (!registration.matches(regexRegistration)) {
            
            throw new Exception("Informe uma matrícula diferente de 0 (zero) e com até seis dígitos!");
            
        }
        
        String regexName = "^[a-zA-Z]{2,45}$";
        if (!name.matches(regexName)) {
            
            throw new Exception("Informe um nome com pelo menos duas e no máximo quarenta e cinco letras!");
            
        }
        
        String regexSurname = "^[a-zA-Z]{2,45}$";
        if (!surname.matches(regexSurname)) {
            
            throw new Exception("Informe um sobrenome com pelo menos duas e no máximo quarenta e cinco letras!");
        
        }
        
        String regexPosition = "^.{2,45}$";
        if (!position.matches(regexPosition)) {
            
            throw new Exception("Informe um cargo com pelo menos dois e no máximo quarenta e cinco caracteres!");
        
        }
        
        String regexEmail = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,255}$";
        if (!email.matches(regexEmail)) {
            
            throw new Exception("Informe um e-mail válido!");
        
        }
        
        String regexPassword = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).{8,}$";
        if (!password.matches(regexPassword)) {
            
            throw new Exception("""
                                Informe uma senha com no m\u00ednimo 8 caracteres!
                                Requisitos: n\u00fameros, letras min\u00fasculas e mai\u00fasculas.""");
            
        }
    }
    
    public void dataCheck(UsuarioDTOrdup newData) throws Exception {
        
        String name = newData.getName();
        String surname = newData.getSurname();
        String position = newData.getPosition();
        String department = newData.getDepartment();
        String profile = newData.getProfile();
        
        
        if ( (name.isEmpty() || name.isBlank()) || (surname.isEmpty() || surname.isBlank()) || (position.isEmpty() || position.isBlank()) 
                || department.equals("Selecione...") || profile.equals("Selecione...")) {
            
            throw new Exception("Preencha todos os campos!");
            
        }
        
        String regexName = "^[a-zA-Z]{2,45}$";
        if (!name.matches(regexName)) {
            
            throw new Exception("Informe um nome com pelo menos duas e no máximo quarenta e cinco letras!");
            
        }
        
        String regexSurname = "^[a-zA-Z]{2,45}$";
        if (!surname.matches(regexSurname)) {
            
            throw new Exception("Informe um sobrenome com pelo menos duas e no máximo quarenta e cinco letras!");
        
        }
        
        String regexPosition = "^.{2,45}$";
        if (!position.matches(regexPosition)) {
            
            throw new Exception("Informe um cargo com pelo menos dois e no máximo quarenta e cinco caracteres!");
        
        }
    }
    
    public void userRegisterAction (UserCreatingView savingScreen) throws Exception {
            
        UsuarioDTOcrt dataToRegister = savingScreen.getData();
        
        dataCheck(dataToRegister);
        
        Usuario userToRegister = new Usuario(dataToRegister);
        
        UsuarioDAO dao = new UsuarioDAO();
        
        dao.registerUser(userToRegister);
    }
    
    public List<UsuarioDTOrdup> userListSearchAction (String registrationSearch, String nameSearch) throws Exception {
        if ((registrationSearch.isEmpty() || registrationSearch.isBlank()) && (nameSearch.isEmpty() || nameSearch.isBlank())) {
            
            throw new Exception ("Informe a matrícula ou o trecho do nome!");
            
        }           
        
        if (!registrationSearch.isEmpty() && !registrationSearch.isBlank()) {
            
            int reg = 0;
            
            try{
                
                reg = Integer.parseInt(registrationSearch);
                
            }
            catch (Exception e) {
                
                throw new Exception ("Informe a matrícula no formato correto!");
                
            }
            
            UsuarioDAO dao = new UsuarioDAO();
            List<Usuario> foundList = dao.searchUsers(reg);
            
            List<UsuarioDTOrdup> searchResult = new ArrayList<>();
            
            return searchResult;
        }
        
        if (!nameSearch.isEmpty() && !nameSearch.isBlank()){
            
            UsuarioDAO dao = new UsuarioDAO();
            List<Usuario> foundList = dao.searchUsers(nameSearch);
            
            List<UsuarioDTOrdup> searchResult = new ArrayList<>();
            
            for (Usuario u : foundList){
                
                UsuarioDTOrdup userToRead = new UsuarioDTOrdup();
                
                userToRead.setRegistration((int) u.getMatriculaRh());
                userToRead.setName(u.getNome());
                userToRead.setSurname(u.getSobrenome());
                userToRead.setPosition(u.getCargo());
                userToRead.setDepartment(u.getDepartamento());
                userToRead.setEmail(u.getEmail());
                userToRead.setProfile(u.getPerfil());
                
            }
            
            return searchResult;
        }
        
        return null;
    }
    
    public void userUpdateAction(UserModifyView updatingScreen) throws Exception {
        
        UsuarioDTOrdup dataToModify = updatingScreen.getData();
        
        dataCheck(dataToModify);
        
        UsuarioDAO dao = new UsuarioDAO();
        
        Usuario userToModify = new Usuario();
        
        List<Usuario> userFoundToModify = dao.searchUsers(dataToModify.getRegistration());
        
        for (Usuario u : userFoundToModify) {
            
            userToModify.setId(u.getId());
            userToModify.setMatriculaRh(u.getMatriculaRh());
            userToModify.setNome(u.getNome());
            userToModify.setSobrenome(u.getSobrenome());
            userToModify.setCargo(u.getCargo());
            userToModify.setDepartamento(u.getDepartamento());
            userToModify.setEmail(u.getEmail());
            userToModify.setSenha(u.getSenha());
            userToModify.setPerfil(u.getPerfil());
            userToModify.setEstadoAtivo(u.getEstadoAtivo());
        }
        
        dao.updateUser(userToModify);
    }
}