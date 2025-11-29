package com.seven.movie.player.mvp.model.entity.req;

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
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.femaleId);
        stringBuilder.append("_");
        stringBuilder.append(this.queryType);
        return stringBuilder.toString();
    }
}
