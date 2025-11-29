package com.seven.movie.commonservice.operation.bean;

public class CollectMovieModule extends BaseCollectEvent {
    private int modelId;
    private int plateId;
    private int type;

    protected int fetchCEventType() {
        return 8;
    }

    public CollectMovieModule(int i, int i2, int i3) {
        this.modelId = i;
        this.plateId = i2;
        this.type = i3;
    }

    public int getModelId() {
        return this.modelId;
    }

    public void setModelId(int i) {
        this.modelId = i;
    }

    public int getPlateId() {
        return this.plateId;
    }

    public void setPlateId(int i) {
        this.plateId = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }
}
