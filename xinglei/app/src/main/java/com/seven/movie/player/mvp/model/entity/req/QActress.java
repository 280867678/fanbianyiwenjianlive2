package com.seven.movie.player.mvp.model.entity.req;

/* loaded from: classes2.dex */
public class QActress {
    private int femaleId;
    private int queryType;

    public int getFemaleId() {
        return this.femaleId;
    }

    public void setFemaleId(int i) {
        this.femaleId = i;
    }

    public int getQueryType() {
        return this.queryType;
    }

    public void setQueryType(int i) {
        this.queryType = i;
    }

    public String getKey() {
        return this.femaleId + "_" + this.queryType;
    }
}
