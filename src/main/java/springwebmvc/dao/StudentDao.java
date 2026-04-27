package springwebmvc.dao;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;
import javax.persistence.Query;

import sppringwebmvc.dto.Student;

public class StudentDao {
  EntityManagerFactory emf=Persistence.createEntityManagerFactory("dev");
  EntityManager em=emf.createEntityManager();
  EntityTransaction et=em.getTransaction();
  
  public String insert(Student student) {
	  et.begin();
	  em.persist(student);
	  et.commit();
	  return "data inserted";
  }
  
  public void edit(Student student) {
	  et.begin();
	  em.merge(student);
	  et.commit();
  }
  
  public Student fetchById(long id) {
	  Student student=em.find(Student.class, id);
	  return student;
  }
  
  public String deleteById(long id) 
  {
	  
	  Student student=em.find(Student.class, id);
	  if(student ==null) {
		  return "no data found";
	  }
	  else {
		  et.begin();
		  em.remove(student);
		  et.commit();
		  return "data deleted";
	  }
  }
  
  public List<Student> fetchAll() {
	  
	 Query q=em.createQuery("select a from Student a");
	 List<Student> list=q.getResultList();
	 
	 if(list.isEmpty()) {
		  return null;
	 }
	 
	 else {
		 return list;
	 }
	 
  }
  
  public String deleteAll() {
	  Query q=em.createQuery("select data from Student data");
	  List<Student> list=q.getResultList();
	  if(!list.isEmpty()) {
		  et.begin();
		  for(Student s:list) {
		    em.remove(s);	  
		  }
		  et.commit();
		  return "data deleted";
	  }else {
		  return "no data";
	  }
  }
  
  
  
}
