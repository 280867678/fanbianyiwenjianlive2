package com.seven.movie.svideo.mvp.model.entity.rep;

/* loaded from: classes4.dex */
public class ShortVideoRep {
    private double doubanScore;
    private int duration;
    private Object episodeId;
    private int episodeState;
    private int episodeTotalCount;
    private int episodeUploadCount;
    private String flowAdKey;
    private String focus;
    private String focusH;

    /* renamed from: id */
    private int f2876id;
    private int isFree;
    private Object lastPeriod;
    private String name;
    private int playNum;
    private int[] positions;
    private String previewGif;
    private int type;
    private String upAddr;
    private int upId;
    private String upName;
    private int upTimeStr;
    private int vodId;
    private VodImgRsBean vodImgRs;

    public String getFlowAdKey() {
        return this.flowAdKey;
    }

    public void setFlowAdKey(String str) {
        this.flowAdKey = str;
    }

    public int getId() {
        return this.f2876id;
    }

    public void setId(int i) {
        this.f2876id = i;
    }

    public int getVodId() {
        return this.vodId;
    }

    public void setVodId(int i) {
        this.vodId = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public VodImgRsBean getVodImgRs() {
        return this.vodImgRs;
    }

    public void setVodImgRs(VodImgRsBean vodImgRsBean) {
        this.vodImgRs = vodImgRsBean;
    }

    public String getPreviewGif() {
        return this.previewGif;
    }

    public void setPreviewGif(String str) {
        this.previewGif = str;
    }

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int getIsFree() {
        return this.isFree;
    }

    public void setIsFree(int i) {
        this.isFree = i;
    }

    public int getPlayNum() {
        return this.playNum;
    }

    public void setPlayNum(int i) {
        this.playNum = i;
    }

    public int getUpTimeStr() {
        return this.upTimeStr;
    }

    public void setUpTimeStr(int i) {
        this.upTimeStr = i;
    }

    public double getDoubanScore() {
        return this.doubanScore;
    }

    public void setDoubanScore(double d) {
        this.doubanScore = d;
    }

    public int getEpisodeState() {
        return this.episodeState;
    }

    public void setEpisodeState(int i) {
        this.episodeState = i;
    }

    public int getEpisodeTotalCount() {
        return this.episodeTotalCount;
    }

    public void setEpisodeTotalCount(int i) {
        this.episodeTotalCount = i;
    }

    public int getEpisodeUploadCount() {
        return this.episodeUploadCount;
    }

    public void setEpisodeUploadCount(int i) {
        this.episodeUploadCount = i;
    }

    public Object getLastPeriod() {
        return this.lastPeriod;
    }

    public void setLastPeriod(Object obj) {
        this.lastPeriod = obj;
    }

    public String getFocus() {
        return this.focus;
    }

    public void setFocus(String str) {
        this.focus = str;
    }

    public String getFocusH() {
        return this.focusH;
    }

    public void setFocusH(String str) {
        this.focusH = str;
    }

    public int getUpId() {
        return this.upId;
    }

    public void setUpId(int i) {
        this.upId = i;
    }

    public String getUpAddr() {
        return this.upAddr;
    }

    public void setUpAddr(String str) {
        this.upAddr = str;
    }

    public String getUpName() {
        return this.upName;
    }

    public void setUpName(String str) {
        this.upName = str;
    }

    public Object getEpisodeId() {
        return this.episodeId;
    }

    public void setEpisodeId(Object obj) {
        this.episodeId = obj;
    }

    public int[] getPositions() {
        return this.positions;
    }

    public void setPositions(int[] iArr) {
        this.positions = iArr;
    }

    /* loaded from: classes4.dex */
    public static class VodImgRsBean {
        private Object cycleLarge;
        private String horizontalLarge;
        private String verticalLarge;

        public String getVerticalLarge() {
            return this.verticalLarge;
        }

        public void setVerticalLarge(String str) {
            this.verticalLarge = str;
        }

        public String getHorizontalLarge() {
            return this.horizontalLarge;
        }

        public void setHorizontalLarge(String str) {
            this.horizontalLarge = str;
        }

        public Object getCycleLarge() {
            return this.cycleLarge;
        }

        public void setCycleLarge(Object obj) {
            this.cycleLarge = obj;
        }
    }
}
