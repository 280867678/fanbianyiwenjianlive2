package com.slzhibo.library.model;

import java.io.Serializable;

public class GiftBatchItemEntity implements Serializable {
    public int active_time;
    public String animalUrl;
    public String desc;
    public int duration;
    public int num;

    public GiftBatchItemEntity(String str, int i) {
        this.desc = str;
        this.num = i;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("GiftBatchItemEntity{desc='");
        stringBuilder.append(this.desc);
        stringBuilder.append('\'');
        stringBuilder.append(", num=");
        stringBuilder.append(this.num);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
