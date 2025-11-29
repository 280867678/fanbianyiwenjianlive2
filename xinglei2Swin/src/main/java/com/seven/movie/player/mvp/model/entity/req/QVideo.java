package com.seven.movie.player.mvp.model.entity.req;

public class QVideo {
    private boolean openBootad = true;
    private int queryType;
    private int type;
    private int typeId;

    public int getQueryType() {
        return this.queryType;
    }

    public void setQueryType(int i) {
        this.queryType = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getTypeId() {
        return this.typeId;
    }

    public void setTypeId(int i) {
        this.typeId = i;
    }

    public boolean isOpenBootad() {
        return this.openBootad;
    }

    public void setOpenBootad(boolean z) {
        this.openBootad = z;
    }

    public String getKey() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.type);
        String str = "_";
        stringBuilder.append(str);
        stringBuilder.append(this.queryType);
        stringBuilder.append(str);
        stringBuilder.append(this.typeId);
        return stringBuilder.toString();
    }
}
