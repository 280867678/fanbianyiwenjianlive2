package com.slzhibo.library.model;

public class BackpackItemEntity extends BaseGiftBackpackEntity {
    public String animalType;
    public String animalUrl;
    public String count;
    public String coverUrl;
    public String endTime;
    public String exp;
    public String imgUrl;
    public int isFragment;
    public int isNobilityTrumpet;
    public boolean isStayTuned = false;
    public String laveTime;
    public String name;
    public String remainTime;
    public int status = 1;
    public String type;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BackpackItemEntity{count='");
        stringBuilder.append(this.count);
        stringBuilder.append('\'');
        stringBuilder.append(", isNobilityTrumpet=");
        stringBuilder.append(this.isNobilityTrumpet);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }

    public boolean isNobilityTrumpetBoolean() {
        return this.isNobilityTrumpet == 1;
    }

    public boolean isFreeze() {
        return this.status == 0;
    }

    public boolean isPropFragmentBoolean() {
        return this.isFragment == 1;
    }
}
