package com.slzhibo.library.model.db;

public class LiveDataEntity extends BaseDBEntity {
    public String anchorId;
    public String appId;
    public long endTime;
    public String expGrade;
    public String liveId;
    public String nickname;
    public long startTime;
    public String tag;
    public String viewerLevel;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LiveDataEntity{anchorId='");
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
        stringBuilder.append(", viewerLevel='");
        stringBuilder.append(this.viewerLevel);
        stringBuilder.append('\'');
        stringBuilder.append(", endTime=");
        stringBuilder.append(this.endTime);
        stringBuilder.append(", startTime=");
        stringBuilder.append(this.startTime);
        stringBuilder.append('}');
        return stringBuilder.toString();
    }
}
