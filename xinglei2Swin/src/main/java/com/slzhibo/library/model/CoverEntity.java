package com.slzhibo.library.model;

import java.io.Serializable;

public class CoverEntity implements Serializable {
    public String isChecked;
    public String liveCoverUrl;
    public String tag;
    public String topic;

    public CoverEntity() {
        String str = "";
        this.tag = str;
        this.topic = str;
    }
}
