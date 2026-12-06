package org.example.demo.repository;
import org.example.demo.entity.Elismeres;
import org.example.demo.entity.Kapott;
import org.example.demo.entity.Szinesz;
import org.springframework.data.jpa.repository.JpaRepository;
public interface KapottRepository extends JpaRepository<Kapott, Integer> {
    void deleteBySzinesz(Szinesz szinesz);
    void deleteByElismeres(Elismeres elismeres);
}
