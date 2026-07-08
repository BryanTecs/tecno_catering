
package factory;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class JPAUtil {
    

    private static final EntityManagerFactory FACTORY;
  
    public JPAUtil() {
        
    }

    static {
        
        Map<String, String> properties = new HashMap<>();
        
        properties.put("jakarta.persistence.jdbc.url", System.getenv("DB_URL") + "tecno_catering");
        
        properties.put("jakarta.persistence.jdbc.user", System.getenv("DB_USER"));
        
        properties.put("jakarta.persistence.jdbc.password", System.getenv("DB_PASSWORD"));
        
        FACTORY = Persistence.createEntityManagerFactory("StreamingPU", properties);
        
    }

    public static EntityManager getEntityManager() {
        
        return FACTORY.createEntityManager();
        
    }
}
