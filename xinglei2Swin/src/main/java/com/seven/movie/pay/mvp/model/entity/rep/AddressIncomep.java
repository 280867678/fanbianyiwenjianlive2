package com.seven.movie.pay.mvp.model.entity.rep;

import com.seven.movie.common.mvp.model.entity.DeleteBean;

public class AddressIncomep extends DeleteBean {
    private String text;

    public String getText() {
        return this.text;
    }

    public void setText(String str) {
        this.text = str;
    }
}
