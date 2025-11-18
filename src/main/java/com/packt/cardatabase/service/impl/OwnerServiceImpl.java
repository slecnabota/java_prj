package com.packt.cardatabase.service.impl;

import com.packt.cardatabase.dto.OwnerDTO;
import com.packt.cardatabase.entity.Car;
import com.packt.cardatabase.entity.Owner;
import com.packt.cardatabase.exception.OwnerNotFoundException;
import com.packt.cardatabase.repository.OwnerRepository;
import com.packt.cardatabase.service.OwnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OwnerServiceImpl implements OwnerService {

    private final OwnerRepository ownerRepository;

    private OwnerDTO toDto(Owner owner) {
        List<Long> carIds = owner.getCars() != null
                ? owner.getCars().stream().map(Car::getId).toList()
                : List.of();
        return new OwnerDTO(owner.getId(), owner.getFirstName(), owner.getLastName(), carIds);
    }

    private Owner toEntity(OwnerDTO dto) {
        return Owner.builder()
                .id(dto.id())
                .firstName(dto.firstName())
                .lastName(dto.lastname())
                .build();
    }

    @Override
    public List<OwnerDTO> getAllOwners() {
        return ownerRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public OwnerDTO getOwnerById(Long id) {
        return ownerRepository.findById(id)
                .map(this::toDto)
                .orElseThrow(() -> new OwnerNotFoundException(id));
    }

    @Override
    public OwnerDTO createOwner(OwnerDTO dto) {
        Owner saved = ownerRepository.save(toEntity(dto));
        return toDto(saved);
    }

    @Override
    public OwnerDTO updateOwner(Long id, OwnerDTO dto) {
        Owner owner = ownerRepository.findById(id)
                .orElseThrow(() -> new OwnerNotFoundException(id));

        owner.setFirstName(dto.firstName());
        owner.setLastName(dto.lastname());

        return toDto(ownerRepository.save(owner));
    }

    @Override
    public void deleteOwner(Long id) {
        if (!ownerRepository.existsById(id)) {
            throw new OwnerNotFoundException(id);
        }
        ownerRepository.deleteById(id);
    }
}