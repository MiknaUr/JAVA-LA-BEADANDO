package org.example.demo.repository;
import org.example.demo.entity.Szinesz;
import org.springframework.data.jpa.repository.JpaRepository;
public interface SzineszRepository extends JpaRepository<Szinesz, Integer> {
}
