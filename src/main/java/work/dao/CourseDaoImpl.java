package work.dao;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.transaction.annotation.Isolation;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional(isolation = Isolation.READ_COMMITTED,
        timeout = 20, propagation = Propagation.REQUIRED, readOnly = false /* default */)
public class CourseDaoImpl implements CourseDaoCustomized {
    @PersistenceContext
    private EntityManager em;

    @Transactional(readOnly = true)
    @Override
    public double medianLength() {
        List<Integer> l = em.createQuery("select c.length from Course c order by c.length", Integer.class).getResultList();
        if (l.size() % 2 == 1) {
            return l.get(l.size() / 2);
        }
        else return (l.get(l.size() / 2 - 1) + l.get(l.size() / 2))/2d;
    }

    @Transactional(readOnly = true)
    @Override
    public double averageLength() {
        return em.createQuery("SELECT AVG(c.length) FROM Course c", Double.class).getSingleResult();
    }

    @Transactional(readOnly = true, isolation = Isolation.SERIALIZABLE)
    @Override
    public AverageMediana getAverageAndMedianLength() {
        return new AverageMediana(averageLength(), medianLength());
    }
}
