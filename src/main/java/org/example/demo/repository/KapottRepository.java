package org.example.demo.repository;
import org.example.demo.entity.Kapott;
import org.springframework.data.jpa.repository.JpaRepository;
public interface KapottRepository extends JpaRepository<Kapott, Integer> {
}
