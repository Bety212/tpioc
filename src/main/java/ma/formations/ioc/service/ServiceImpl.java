package ma.formations.ioc.service;

import ma.formations.ioc.dao.IDao;
import ma.formations.ioc.service.model.Article;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ServiceImpl implements IService {

    // INJECTION PAR FACTORY (via @Autowired sur la variable)
    @Autowired
    private IDao dao;

    @Override
    public List<Article> getAll() {
        return dao.getAll();
    }

    @Override
    public void save(Article article) {
        dao.save(article);
    }

    @Override
    public void deleteById(Long id) {
        dao.deleteById(id);
    }

    @Override
    public Article findById(Long id) {
        return dao.findById(id);
    }
}