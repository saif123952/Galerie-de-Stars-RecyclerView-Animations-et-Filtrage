package com.example.lab7.services;

import com.example.lab7.entities.Celebrity;
import com.example.lab7.dao.IGenericDao;
import java.util.ArrayList;
import java.util.List;

public class CelebrityManager implements IGenericDao<Celebrity> {
    private List<Celebrity> celebrities;
    private static CelebrityManager instance;

    private CelebrityManager() {
        celebrities = new ArrayList<>();
        populateData();
    }

    public static synchronized CelebrityManager getInstance() {
        if (instance == null) {
            instance = new CelebrityManager();
        }
        return instance;
    }

    private void populateData() {
        celebrities.add(new Celebrity("Emma Watson", "https://i.imgur.com/EmWat.jpg", 4.5f));
        celebrities.add(new Celebrity("Tom Cruise", "https://i.imgur.com/TomCr.jpg", 4.2f));
        celebrities.add(new Celebrity("Scarlett Johansson", "https://i.imgur.com/ScarJo.jpg", 4.7f));
        celebrities.add(new Celebrity("Leonardo DiCaprio", "https://i.imgur.com/LeoD.jpg", 4.8f));
    }

    @Override
    public boolean add(Celebrity item) {
        return celebrities.add(item);
    }

    @Override
    public boolean modify(Celebrity item) {
        for (int i = 0; i < celebrities.size(); i++) {
            if (celebrities.get(i).getRef() == item.getRef()) {
                celebrities.set(i, item);
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean remove(Celebrity item) {
        return celebrities.remove(item);
    }

    @Override
    public Celebrity getById(int id) {
        for (Celebrity c : celebrities) {
            if (c.getRef() == id) return c;
        }
        return null;
    }

    @Override
    public List<Celebrity> getAll() {
        return celebrities;
    }
}
