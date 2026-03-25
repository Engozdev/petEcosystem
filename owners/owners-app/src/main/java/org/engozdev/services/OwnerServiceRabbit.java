package org.engozdev.services;

import org.engozdev.messages.IdMessage;
import org.engozdev.models.OwnerDto;

public interface OwnerServiceRabbit {
    void creation(OwnerDto ownerDto);


    void deleteById(IdMessage idMessage);
}
