package com.handbook.lawyer.Diary.cases;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


public interface CasesRepository extends JpaRepository<Case_data, Integer> {
	
	List<Case_data> findByCaseno(int caseno);

}
