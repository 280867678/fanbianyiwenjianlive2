package com.slzhibo.library.model.db;

public class AnchorLiveDataEntity extends BaseDBEntity {
    public String anchorId;
    public String appId;
    public String barrageNum;
    public String coinNum;
    public long endTime;
    public String expGrade;
    public String liveId;
    public String nickname;
    public long startTime;
    public String tag;
    public String viewerCount;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AnchorLiveDataEntity{anchorId='");
        stringBuilder.append(this.anchorId);
        stringBuilder.append('\'');
        stringBuilder.append(", tag='");
        stringBuilder.append(this.tag);
        stringBuilder.append('\'');
        stringBuilder.append(", expGrade='");
        stringBuilder.append(this.expGrade);
        stringBuilder.append('\'');
        stringBuilder.append(", nickname='");
        stringBuilder.append(this.nickname);
        stringBuilder.append('\'');
        stringBuilder.append(", liveId='");
        stringBuilder.append(this.liveId);
        stringBuilder.append('\'');
        stringBuilder.append(", endTime=");
        stringBuilder.append(this.endTime);
        stringBuilder.append(", startTime=");
        stringBuilder.append(this.startTime);
        stringBuilder.append(", coinNum='");
        stringBuilder.append(this.coinNum);
        stringBuilder.append('\'');
        stringBuilder.append(", barrageNum='");
        stringBuilder.append(this.barrageNum);
        stringBuilder.append('\'');
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
