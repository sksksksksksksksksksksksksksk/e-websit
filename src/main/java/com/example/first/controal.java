package com.example.first;

import com.example.first.database.model;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import java.security.Provider;
import java.util.List;

@RestController
public class controal {
    @Autowired
    services ser;
    @GetMapping("/data")
    public List<model> getdata()
    {
        return ser.getdata();
    }
   /* @GetMapping("/")
    public String get()
    {
        return "scaessfully strong ....";
    }*/
    @PostMapping("/data")
    public String postdata(@RequestBody model model)
    {
        ser.adddata_post(model);
        return  "add....";

    }
    @PutMapping("/data")

    public String putdata(@RequestBody model data)
    {
        ser.putdata(data);
        return "updata";
    }
    @DeleteMapping("/data")
    public String reome(@RequestBody model data)
    {
        ser.delete(data);
        return "delete scessfully....";
    }
}
