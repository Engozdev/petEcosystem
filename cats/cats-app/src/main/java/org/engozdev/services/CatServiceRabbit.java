package org.engozdev.services;

import org.engozdev.messages.DropFriendshipMessage;
import org.engozdev.messages.IdMessage;
import org.engozdev.messages.CreateFriendshipMessage;
import org.engozdev.messages.NewOwnerMessage;
import org.engozdev.models.CatDto;

public interface CatServiceRabbit {

    void creation(CatDto catDto);


    void deleteById(IdMessage messageId);


    void makeFriends(CreateFriendshipMessage createFriendshipMessage);


    void dropFriends(DropFriendshipMessage dropFriendshipMessage);


    void changeOwner(NewOwnerMessage newOwnerMessage);
}
