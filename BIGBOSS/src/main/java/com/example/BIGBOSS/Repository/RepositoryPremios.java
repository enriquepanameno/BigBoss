package com.example.BIGBOSS.Repository;

import com.example.BIGBOSS.Entity.PremiosEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RepositoryPremios extends JpaRepository <PremiosEntity, Long> {


}
