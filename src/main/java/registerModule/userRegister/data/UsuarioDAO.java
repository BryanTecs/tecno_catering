
package registerModule.userRegister.data;

import factory.JPAUtil;
import jakarta.persistence.EntityManager;
import java.util.List;


public class UsuarioDAO {
    
    private EntityManager em = JPAUtil.getEntityManager();
    
    public UsuarioDAO() {
        
    }
    
    public void registerUser(Usuario userToRegister) throws Exception{
        
        try {
            
            em.getTransaction().begin();           
            em.persist(userToRegister);           
            em.getTransaction().commit();
            
        }
        catch (Exception e) {
            
            em.getTransaction().rollback();
            
            throw new Exception("DAO. Erro JPA ao registrar: " + e.getMessage());
            
        } finally {
            
            em.close();
            
        }
        
    }
    
    public List<Usuario> searchUsers (int reg) throws Exception{

        try {
            
            return em.createQuery("FROM usuario WHERE Matricula_RH = :registration", Usuario.class)
            .setParameter("registration", reg)
            .getResultList();            
        }
        finally {
            
            em.close();
        }
    }
    
    public List<Usuario> searchUsers (String nameSearch) throws Exception{
        
        try {
 
                return em.createQuery("FROM usuario WHERE category = :name", Usuario.class)
                         .setParameter("name", nameSearch)
                         .getResultList();   
        }
        finally {
            
            em.close();
        }
        
    }

    
    public void updateUser(Usuario userToModify) throws Exception{

        try {
            
            em.getTransaction().begin();
            em.merge(userToModify);
            em.getTransaction().commit();
            
        } catch (Exception e) {
            
            em.getTransaction().rollback();
            
            throw new Exception("Erro JPA ao atualizar: " + e.getMessage());
            
        }
        finally {
            
            em.close();
            
        }
        
    }
}
