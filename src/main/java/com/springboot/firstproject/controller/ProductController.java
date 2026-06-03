package com.springboot.firstproject.controller;

import java.util.List;

// import org.modelmapper.internal.bytebuddy.asm.Advice.Return;
// import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.springboot.firstproject.dto.ProductDTO;

import com.springboot.firstproject.service.ProductService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    //@Autowired //IoC//כך נעשית הזרקה אוטומטית של המופע המתאים על ידי ה
    private final ProductService ps;
    @GetMapping("/getAll")
    public ResponseEntity<List<ProductDTO>> getAll()
    {
        //return ResponseEntity.status(HttpStatus.OK).body(ps.getAll());
        return ResponseEntity.ok(ps.getAll());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody ProductDTO p)
    {
       // try
        //{
            ps.add(p);
            return ResponseEntity.status(HttpStatus.CREATED).build();
       /*  }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The addition didn't succeed");
        }*/
    }

    @PutMapping("/update")
    public ResponseEntity<?> update(@RequestBody ProductDTO p)
    {
        /*try
        {*/
            ps.update(p);
            return ResponseEntity.ok().build();
       /*  }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The update didn't succeed");
        }*/
    }

    @DeleteMapping("/delete/{code}")
    public void delete(@PathVariable int code)
    {
        ps.delete(code);
    }

    @GetMapping("/getById/{code}")
    public ResponseEntity<?> getByCode(@PathVariable int code)
    {
        try
        {
            ProductDTO p= ps.getByCode(code);
            return ResponseEntity.ok(p);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The code wasn't found");
        }

    }

    @GetMapping("/getByName/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name)
    {
        try
        {
            ProductDTO p= ps.getByName(name);
            return ResponseEntity.ok(p);
        }
        catch(Exception e)
        {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The code wasn't found");
        }
    }
    
}
