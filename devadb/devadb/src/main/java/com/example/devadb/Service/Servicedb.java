package com.example.devadb.Service;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.devadb.Entity.Entitydb;
import com.example.devadb.Repository.Repodb;

@Service
public class Servicedb {
   @Autowired
	Repodb rb;
   
   public Entitydb methodService(Entitydb ed) {
	   return rb.save(ed);
   }
  
   public List<Entitydb>getAllData(){
	   return rb.findAll();
   }
   
   
   public Optional<Entitydb> method3(int id){
	   return rb.findById(id);
   }
   
   public Entitydb methodservice4(Entitydb newdata,int id) {
	   Entitydb olddata= rb.findById(id).orElseThrow(()-> new NullPointerException("Id NOT FOUND"));
		   olddata.setS_name(newdata.getS_name());
		   olddata.setDept(newdata.getDept());
		   olddata.setEmail(newdata.getEmail());
		   return rb.save(olddata);
	 }
   
   public String methodservice5(int id) {
	   if(rb.existsById(id)) {
		   rb.deleteById(id);
		   return "Deleted Successfully!";
		    }
	   else {
		   return "Id is not found";
	   }
	 
   }
}
