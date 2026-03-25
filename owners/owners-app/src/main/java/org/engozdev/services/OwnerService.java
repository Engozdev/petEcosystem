package org.engozdev.services;

import org.engozdev.models.OwnerDto;
import java.util.List;

public interface OwnerService {
    OwnerDto findById(int id);
    void creation(OwnerDto ownerDto);
    void deleteById(int id);
    List<OwnerDto> getAll();
}