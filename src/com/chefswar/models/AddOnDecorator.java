package com.chefswar.models;

import com.chefswar.interfaces.Customizable;

public abstract class AddOnDecorator implements Customizable {
    protected Customizable dish;

    public AddOnDecorator(Customizable dish){
        this.dish = dish;
    }
}

