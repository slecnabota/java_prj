package com.packt.cardatabase;

import com.packt.cardatabase.entity.Owner;
import com.packt.cardatabase.repository.OwnerRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class OwnerRepositoryTest {
    @Autowired
    private OwnerRepository repository;

    @Test
    void saveOwner() {
        repository.save(Owner.builder().firstName("Lucy").lastName("Smith").build());
        Optional<Owner> found = repository.findByFirstName("Lucy");
        assertThat(found).isPresent();
        assertThat(found.get().getLastName()).isEqualTo("Smith");
    }

    @Test
    void deleteOwners() {
        repository.save(Owner.builder().firstName("Lisa").lastName("Morrison").build());
        repository.deleteAll();
        assertThat(repository.count()).isEqualTo(0);
    }
}