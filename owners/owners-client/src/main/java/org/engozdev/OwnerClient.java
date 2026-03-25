package org.engozdev;

import org.engozdev.models.OwnerDto;

import java.util.List;

public interface OwnerClient {
    OwnerDto findById(int id);
    List<OwnerDto> getAll();
}
