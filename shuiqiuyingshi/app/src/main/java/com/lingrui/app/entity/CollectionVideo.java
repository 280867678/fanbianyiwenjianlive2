package com.lingrui.app.entity;

/* loaded from: classes6.dex */
public class CollectionVideo {
    private String WatchThe;
    private int currentPosition;
    private Long id;
    private int playSourcePosition;
    private int typeId;
    private int vodCurrentTime;
    private String vodEn;
    private int vodId;
    private String vodName;
    private String vodPic;
    private int vodRemainTime;
    private String vodRemarks;
    private String vodScore;
    private String vodTimeAdd;
    private int vodTotalTime;

    public CollectionVideo(Long l, int i, String str, String str2, String str3, int i2, String str4, String str5, String str6, int i3, int i4, int i5, String str7, int i6, int i7) {
        this.id = l;
        this.vodId = i;
        this.vodName = str;
        this.vodPic = str2;
        this.vodScore = str3;
        this.typeId = i2;
        this.vodEn = str4;
        this.vodTimeAdd = str5;
        this.vodRemarks = str6;
        this.vodCurrentTime = i3;
        this.vodRemainTime = i4;
        this.vodTotalTime = i5;
        this.WatchThe = str7;
        this.currentPosition = i6;
        this.playSourcePosition = i7;
    }

    public CollectionVideo() {
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long l) {
        this.id = l;
    }

    public int getVodId() {
        return this.vodId;
    }

    public void setVodId(int i) {
        this.vodId = i;
    }

    public String getVodName() {
        return this.vodName;
    }

    public void setVodName(String str) {
        this.vodName = str;
    }

    public String getVodPic() {
        return this.vodPic;
    }

    public void setVodPic(String str) {
        this.vodPic = str;
    }

    public String getVodScore() {
        return this.vodScore;
    }

    public void setVodScore(String str) {
        this.vodScore = str;
    }

    public int getTypeId() {
        return this.typeId;
    }

    public void setTypeId(int i) {
        this.typeId = i;
    }

    public String getVodEn() {
        return this.vodEn;
    }

    public void setVodEn(String str) {
        this.vodEn = str;
    }

    public String getVodTimeAdd() {
        return this.vodTimeAdd;
    }

    public void setVodTimeAdd(String str) {
        this.vodTimeAdd = str;
    }

    public String getVodRemarks() {
        return this.vodRemarks;
    }

    public void setVodRemarks(String str) {
        this.vodRemarks = str;
    }

    public int getVodCurrentTime() {
        return this.vodCurrentTime;
    }

    public void setVodCurrentTime(int i) {
        this.vodCurrentTime = i;
    }

    public int getVodRemainTime() {
        return this.vodRemainTime;
    }

    public void setVodRemainTime(int i) {
        this.vodRemainTime = i;
    }

    public int getVodTotalTime() {
        return this.vodTotalTime;
    }

    public void setVodTotalTime(int i) {
        this.vodTotalTime = i;
    }

    public String getWatchThe() {
        return this.WatchThe;
    }

    public void setWatchThe(String str) {
        this.WatchThe = str;
    }

    public int getCurrentPosition() {
        return this.currentPosition;
    }

    public void setCurrentPosition(int i) {
        this.currentPosition = i;
    }

    public int getPlaySourcePosition() {
        return this.playSourcePosition;
    }

    public void setPlaySourcePosition(int i) {
        this.playSourcePosition = i;
    }
}
