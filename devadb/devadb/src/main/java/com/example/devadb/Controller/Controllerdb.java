package com.example.devadb.Controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.devadb.Entity.Entitydb;
import com.example.devadb.Service.Servicedb;

@RestController
@RequestMapping("/welcome")
public class Controllerdb {
	
	@Autowired
      Servicedb sb;
	
	
	@PostMapping("/posts")
	public Entitydb method1 (@RequestBody Entitydb ed) {
		return sb.methodService(ed);
	}
	
	
	@GetMapping("/getAll")
	public List<Entitydb>get()
	{
		return sb.getAllData();
	}
	
	@GetMapping("/get/{ids}")
	public Optional<Entitydb> getDataById(@PathVariable("ids") int ids){
		return sb.method3(ids);
		
	}
	
	@PutMapping("/updates/{data}")
	public Entitydb method4(@RequestBody Entitydb edd, @PathVariable(value = "data") int id) {
		return sb.methodservice4(edd, id);
	}
	
	@DeleteMapping("/deletes/{del}")
	public String method5(@PathVariable(value = "del")int id) {
		return sb.methodservice5(id);
	}
}
