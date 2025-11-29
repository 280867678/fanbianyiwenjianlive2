package com.seven.movie.commonservice.content.bean;

/* loaded from: classes10.dex */
public class VideoListBean {
    private int duration;
    private String extraInfo;
    private int id;
    private boolean isHighlight;
    private int lastPlayTime;
    private String period;
    private int size;
    private VideoSize sizeMap;
    private int sortNum;
    private StatEndTime startEndTime;
    private String subTitle;
    private int videoState;
    private String vimg;

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public void setExtraInfo(String str) {
        this.extraInfo = str;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public boolean isIsHighlight() {
        return this.isHighlight;
    }

    public void setIsHighlight(boolean z) {
        this.isHighlight = z;
    }

    public int getLastPlayTime() {
        return this.lastPlayTime;
    }

    public void setLastPlayTime(int i) {
        this.lastPlayTime = i;
    }

    public String getPeriod() {
        return this.period;
    }

    public void setPeriod(String str) {
        this.period = str;
    }

    public int getSize() {
        return this.size;
    }

    public void setSize(int i) {
        this.size = i;
    }

    public int getSortNum() {
        this.sortNum = 1;
        return this.sortNum;
    }

    public void setSortNum(int i) {
        this.sortNum = i;
    }

    public StatEndTime getStartEndTime() {
        return this.startEndTime;
    }

    public void setStartEndTime(StatEndTime statEndTime) {
        this.startEndTime = statEndTime;
    }

    public String getSubTitle() {
        return this.subTitle;
    }

    public void setSubTitle(String str) {
        this.subTitle = str;
    }

    public String getvImg() {
        return this.vimg;
    }

    public void setvImg(String str) {
        this.vimg = str;
    }

    public int getVideoState() {
        return this.videoState;
    }

    public void setVideoState(int i) {
        this.videoState = i;
    }

    public VideoSize getSizeMap() {
        return this.sizeMap;
    }

    public void setSizeMap(VideoSize videoSize) {
        this.sizeMap = videoSize;
    }

    /* loaded from: classes10.dex */
    public static class StatEndTime {
        private int e;
        private int s;

        public int getS() {
            return this.s;
        }

        public void setS(int i) {
            this.s = i;
        }

        public int getE() {
            return this.e;
        }

        public void setE(int i) {
            this.e = i;
        }
    }
}
