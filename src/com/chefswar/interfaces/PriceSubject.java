package com.chefswar.interfaces;

import com.chefswar.interfaces.PriceObserver;

public interface PriceSubject {
    void registerObserver(PriceObserver observer);
    void removeObserver(PriceObserver observer);
    void notifyObservers(String dishName, double newPrice);
}
