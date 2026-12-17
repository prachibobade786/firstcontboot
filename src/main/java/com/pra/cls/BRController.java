package com.pra.cls;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BRController {
	
	private BooksRepository br;
	private RetvalsRepository rr;
	
	public BRController(BooksRepository b, RetvalsRepository r) {
		this.br=b;
		this.rr=r;
	}
	
	@GetMapping("/sendval")
	public RetVals insVals() {
		int id=120;
		int ida=1;
		RetVals r= new RetVals();
		Books b=br.findById(id).get();
		RetVals rv=rr.findById(ida).get();
		String aa=b.toString();
		rv.setValsent(aa);
		rv.setSname("ServiceOne");
		rr.save(rv);
		r=rv;
		return r;
	}
	

}
