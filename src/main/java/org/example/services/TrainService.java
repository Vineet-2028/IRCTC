package org.example.services;

import org.example.entities.Train;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class TrainService
{
    private List<Train> trainList = new ArrayList<>();
    public List<Train> searchTrains(String source, String destination) {
        return trainList.stream().filter(train -> validTrain(train, source, destination)).collect(Collectors.toList());
    }

    private boolean validTrain(Train train, String source, String destination){
        List<String> stationOrder = train.getStations();
        int sourceIndex = stationOrder.indexOf(source.toLowerCase());
        int destinationindex = stationOrder.indexOf(destination.toLowerCase());

        return sourceIndex != -1 && destinationindex != -1 && sourceIndex < destinationindex;
    }
}
