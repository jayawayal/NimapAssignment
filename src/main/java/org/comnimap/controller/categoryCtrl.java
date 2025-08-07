package org.comnimap.controller;

import java.util.List;
import java.util.Optional;

import org.comnimap.model.Category;
import org.comnimap.repository.CategoryRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/api")


public class categoryCtrl {
	
	@Autowired
	private CategoryRepo cr;
	

	@PostMapping("/Categories/addcat")
	@ResponseStatus(code=HttpStatus.CREATED)
	public ResponseEntity<String> addnewCat(@RequestBody Category cat) {
		try {
			if(cat.getCname()==null || cat.getCname().trim().isEmpty())
			{
				return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Category Name Must not be null or empty");
			}
			cr.save(cat);
			return ResponseEntity.status(HttpStatus.CREATED).body("Category Added Sucsessfully");
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
		
	}
	
	@GetMapping("/Categories")
	public ResponseEntity<List<Category>> getAllCat(
	    @RequestParam(defaultValue = "0") int page,
	    @RequestParam(defaultValue = "5") int size) {

	    try {
	        Pageable pageable = PageRequest.of(page, size);
	        Page<Category> catpage = cr.findAll(pageable);
	        return ResponseEntity.ok(catpage.getContent());
	    } catch (Exception e) {
	        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
	    }
	}
	
	@GetMapping("/Categories/{cid}")
	public ResponseEntity<?> getCategoryById(@PathVariable int cid){
	try{
		Optional<Category> catopt=cr.findById(cid);
		
		if(catopt.isPresent())
		{
			return ResponseEntity.ok(catopt.get());
		}
		else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Category Not Found");
		}
		
	}catch(Exception e)
	{
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		
	}
	}
	
	@PutMapping("/Categories/update/{cid}")
	public ResponseEntity<?>updatedCat(@PathVariable int cid,@RequestBody Category updatedcat) {
		try{
			Optional<Category> optcat=cr.findById(cid);
		
		if(!optcat.isPresent()) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("category Not Found");
		}
		
		if(updatedcat.getCname()==null || updatedcat.getCname().trim().isEmpty())
		{
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Category Name must not be empty");
		}
		
		Category existingCategory=optcat.get();
		existingCategory.setCname(updatedcat.getCname());
		
		cr.save(existingCategory);
		return ResponseEntity.ok("Category Updated Sucessfully");
		
	}catch(Exception e)
	{
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
	}
	}
	
	@DeleteMapping("/Categories/Delete/{cid}")
	
	public ResponseEntity<?> deleteCat(@PathVariable int cid){
		try {
			Optional<Category>optcat=cr.findById(cid);
			
			if(!optcat.isPresent())
			{
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Category not found");
			}
			
			cr.deleteById(cid);
			
			return ResponseEntity.ok("Category Deleted Sucessfully");
		}
		catch(DataIntegrityViolationException e)
		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
	
	}
