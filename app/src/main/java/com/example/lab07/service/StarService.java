package com.example.lab07.service;

import com.example.lab07.R;
import com.example.lab07.beans.Star;
import com.example.lab07.dao.IDao;

import java.util.ArrayList;
import java.util.List;

public class StarService implements IDao<Star> {
    private static StarService instance;
    private final List<Star> stars = new ArrayList<>();

    private StarService() {
        seed();
    }

    public static StarService getInstance() {
        if (instance == null) {
            instance = new StarService();
        }
        return instance;
    }

    private void seed() {
        create(new Star("Emma Watson", R.drawable.star_avatar1, 4.5f));
        create(new Star("Tom Cruise", R.drawable.star_avatar2, 4.2f));
        create(new Star("Scarlett Johansson", R.drawable.star_avatar3, 4.7f));
        create(new Star("Leonardo DiCaprio", R.drawable.star_avatar4, 4.8f));
        create(new Star("Zendaya", R.drawable.star_avatar5, 4.6f));
        create(new Star("Ryan Gosling", R.drawable.star_avatar6, 4.1f));
    }

    @Override
    public boolean create(Star item) {
        return stars.add(item);
    }

    @Override
    public boolean update(Star item) {
        Star existing = findById(item.getId());
        if (existing == null) {
            return false;
        }
        existing.setName(item.getName());
        existing.setImageRes(item.getImageRes());
        existing.setRating(item.getRating());
        return true;
    }

    @Override
    public boolean delete(Star item) {
        return stars.remove(item);
    }

    @Override
    public Star findById(int id) {
        for (Star star : stars) {
            if (star.getId() == id) {
                return star;
            }
        }
        return null;
    }

    @Override
    public List<Star> findAll() {
        return stars;
    }
}
