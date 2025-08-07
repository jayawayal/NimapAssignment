package org.comnimap.controller;


import java.util.List;
import java.util.Optional;

import org.comnimap.model.Category;
import org.comnimap.model.Product;
import org.comnimap.repository.CategoryRepo;
import org.comnimap.repository.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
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
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/product")
public class productCtrl {
	@Autowired
	private ProductRepo pr;
	
	@Autowired
	private CategoryRepo cr;
	
	@PostMapping("/add/{cid}")
	
	public ResponseEntity<?> addProductToCategory(@PathVariable int cid,@RequestBody Product product)
	{
		try {
			Optional<Category>optcat=cr.findById(cid);
			if(!optcat.isPresent())
			{
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Category Not Found");
			}
			
			Category category=optcat.get();
			product.setCat(category);
			
			Product saveproduct=pr.save(product);
			
			return ResponseEntity.status(HttpStatus.CREATED).body("Product Added Sucessfully");
		}
		catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}	
		
	}
	
	@GetMapping("/allProduct")
	public ResponseEntity<?> getAllProducts(
			@RequestParam(defaultValue="0") int page,
			@RequestParam(defaultValue="5")int size)
	{
		try {
			Pageable pageable=PageRequest.of(page, size);
			Page<Product>productPage=pr.findAll(pageable);
			
			if(productPage.isEmpty())
			{
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No Product Found");
				
			}
			return ResponseEntity.ok(productPage);
		}catch(Exception e)
		{
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
	
	@GetMapping("/{pid}")
	
	public ResponseEntity<?> getProductById(@PathVariable int pid)
	{
		try {
			Optional<Product> prdopt=pr.findById(pid);
			if(!prdopt.isPresent())
			{
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product Not Found");
			}
			return ResponseEntity.ok(prdopt.get());
		}catch(Exception e)
		{
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
	
	@DeleteMapping("/delete/{pid}")
	
	public ResponseEntity<?> deleteProdById(@PathVariable int pid)
	{
		try {
		Optional<Product> prodopt=pr.findById(pid);
		
		if(!prodopt.isPresent())
		{
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product Not Found");
		}
		
		pr.deleteById(pid);
		return ResponseEntity.ok("Product Deleted Sucessfully");
		}
		catch(org.springframework.dao.DataIntegrityViolationException ex)
		{
			return ResponseEntity.status(HttpStatus.CONFLICT).body("Cannot Delete Product");
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
		}
	}
	
	@PutMapping("/update/{pid}")
	public ResponseEntity<?> updateProductById(@PathVariable int pid, @RequestBody Product updateProd )
	{
		try {
			Optional<Product>prodopt=pr.findById(pid);
			
			if(!prodopt.isPresent())
			{
				return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Product Not Found");
				
			}
			Product existingProduct=prodopt.get();
			
			existingProduct.setPname(updateProd.getPname());
			existingProduct.setPrice(updateProd.getPrice());
			
			if(updateProd.getCat()!=null)
			{
				int newcid=updateProd.getCat().getCid();
				
				Optional<Category> catOpt=cr.findById(newcid);
				
				if(!catOpt.isPresent())
				{
					return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Category Not Found");
				}
				
				existingProduct.setCat(catOpt.get());
			}
			
			pr.save(existingProduct);
			return ResponseEntity.ok("Product Updated Sucessfully");
		}
		catch(Exception e)
		{
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Product Not Updated");
		}
	}
	

}
