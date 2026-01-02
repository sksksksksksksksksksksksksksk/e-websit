package com.example.first;

import com.example.first.database.model;
import com.example.first.resporty.resporty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class services {
    @Autowired
    resporty res;
    public List<model> getdata() {
        return res.findAll();
    }

    public void adddata_post(model model) {
        res.save(model);
    }

    public void putdata(model data) {
        res.save(data);
    }

    public void delete(model data) {
        res.delete(data);
    }
}
