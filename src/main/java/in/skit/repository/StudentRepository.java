package in.skit.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import in.skit.entity.StudentEntity;

public interface StudentRepository extends JpaRepository<StudentEntity,Integer >
{
	
}
