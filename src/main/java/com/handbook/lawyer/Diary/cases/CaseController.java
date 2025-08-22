package com.handbook.lawyer.Diary.cases;

import java.time.LocalDate;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.ModelMap;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.SessionAttributes;

@Controller
@SessionAttributes({"name","id"})
public class CaseController {
	
	@Autowired
	CasesRepository repo;
	private Logger log = LoggerFactory.getLogger(getClass());
	
	@RequestMapping(value="/" ,method=RequestMethod.GET)
	public String listCase(ModelMap model)
	{
		model.put("name","Ashish");
		model.put("allcases", repo.findAll());
		return "listcases";
	}
	
	@RequestMapping(value="add-case")
	public String showAddCase(ModelMap model)
	{
		return "addCase";
	}
	
	@RequestMapping(value="add-case" ,method= RequestMethod.POST)
	public String addCase(@RequestParam(value = "regDate", required = false) LocalDate regDate,
			@RequestParam(value = "prevDate", required = false) LocalDate prevDate,
			@RequestParam String nameofCourt,
			@RequestParam String typeofCourt,
			@RequestParam int caseno,
			@RequestParam String nameofParty,
			@RequestParam String particular,
			@RequestParam String particularType,
			@RequestParam String year,
			@RequestParam String stage,
			@RequestParam String stageType,
			@RequestParam(value = "nextDate", required = false) LocalDate nextDate,
			ModelMap model)
	{
		//check for dulplicate or missing caseno
		/*
		 * if(regDate == null) { regDate= LocalDate.now(); } if(prevDate == null) {
		 * prevDate= LocalDate.now(); } if(nameofCourt==null) { nameofCourt =
		 * "Not Available"; } if(typeofCourt==null) { typeofCourt = "Not Available"; }
		 * if(particular==null) { particular = "Not Available"; }
		 * if(particularType==null) { particularType = "Not Available"; } if(year==null)
		 * { year = "Not Available"; } if(stage==null) { stage = "Not Available"; }
		 * if(stageType==null) { stageType = "Not Available"; } if(nextDate == null) {
		 * nextDate= LocalDate.now(); }
		 */
		
		Case_data c = new Case_data(regDate,prevDate,nameofCourt,typeofCourt,caseno,nameofParty,particular,particularType,year,stage,stageType,nextDate);
		repo.save(c);
		return "redirect:/";
	}
	
	
	@RequestMapping(value="delete-case")
	public String deleteCase(@RequestParam int id)
	{
		repo.deleteById(id);//DeletebyId --here id is not column name ...its primary key
		return "redirect:/"; // redirect to mapping not page
	}
	
	@RequestMapping(value="update-case")
	public String showupdatecase(@RequestParam int id , ModelMap model)
	{
		
		model.put("id",id);
		return "updatecase";
	}
	
	@RequestMapping(value="update-case" ,method= RequestMethod.POST)
	public String updatetodo(@RequestParam(value = "regDate", required = false) LocalDate regDate,
			@RequestParam(value = "prevDate", required = false) LocalDate prevDate,
			@RequestParam String nameofCourt,
			@RequestParam String typeofCourt,
			//@RequestParam int caseno,
			@RequestParam String nameofParty,
			@RequestParam String particular,
			@RequestParam String particularType,
			@RequestParam String year,
			@RequestParam String stage,
			@RequestParam String stageType,
			@RequestParam(value = "nextDate", required = false) LocalDate nextDate,
			ModelMap model)
	{
		//try to implement if page can have previous values populated
		
		int id = Integer.parseInt(model.get("id").toString());
		
		Case_data c = new Case_data(regDate,prevDate,nameofCourt,typeofCourt,id,nameofParty,particular,particularType,year,stage,stageType,nextDate);
		repo.save(c);
		
		return "redirect:/";
	}

	@RequestMapping(value="search-case")
	public String search(ModelMap model)
	{
		return "searchCase";
	}
	
	@RequestMapping(value="search-case" ,method= RequestMethod.POST)
	public String searchCase(@RequestParam int caseno, ModelMap model)
	{
		model.put("searchcase", repo.findByCaseno(caseno));
		return "searchCaseResult";
	}
	
	@RequestMapping(value="list-case" ,method=RequestMethod.GET)
	public String listAllCase(ModelMap model)
	{
		model.put("name","Ashish");
		model.put("allcases", repo.findAll());
		return "listcases";
	}
	
}
