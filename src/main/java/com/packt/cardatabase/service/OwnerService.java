package com.packt.cardatabase.service;

import com.packt.cardatabase.dto.OwnerDTO;
import java.util.List;

public interface OwnerService {
    List<OwnerDTO> getAllOwners();
    OwnerDTO getOwnerById(Long id);
    OwnerDTO createOwner(OwnerDTO dto);
    OwnerDTO updateOwner(Long id, OwnerDTO dto);
    void deleteOwner(Long id);
}