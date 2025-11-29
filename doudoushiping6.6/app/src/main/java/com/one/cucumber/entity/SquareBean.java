package com.one.cucumber.entity;

import android.support.annotation.Keep;
import java.io.Serializable;
import java.util.List;

@Keep
/* loaded from: classes4.dex */
public class SquareBean implements Serializable {
    private AddressBean address;
    private String aliasName;
    private int browCnt;
    private String content;
    private List<String> cover;
    private Object data;
    private int disCnt;
    private int downCnt;
    private int fansNum;
    private int favoCnt;
    private int gender;
    private boolean hasAtten;
    private boolean hasFavo;
    private String icon;

    /* renamed from: id */
    private int f29553id;
    private boolean isDownloading = false;
    private int isLimit;
    private int isMcn;
    private int isOfficial;
    private int isUper;
    private int isWanghong;
    private int isZhenren;
    private int isZhubo;
    private List<String> jCover;
    private int liveStatus;
    private String mins;
    private String movDesc;
    private String movName;
    private String movSnOri;
    private String myInviteCode;
    private int originalMovid;
    private int playCnt;
    private String playCntStr;
    private String publishTime;
    private int size;
    private List<LabelsBean> tagName;
    private String title;
    private int topicId;
    private String topicName;
    private int type;
    private int uploadUserId;

    public boolean isDownloading() {
        return this.isDownloading;
    }

    public void setDownloading(boolean z) {
        this.isDownloading = z;
    }

    public Object getData() {
        return this.data;
    }

    public void setData(Object obj) {
        this.data = obj;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public String getAliasName() {
        return this.aliasName;
    }

    public int getBrowCnt() {
        return this.browCnt;
    }

    public String getContent() {
        return this.content;
    }

    public int getDisCnt() {
        return this.disCnt;
    }

    public int getDownCnt() {
        return this.downCnt;
    }

    public void setDownCnt(int i) {
        this.downCnt = i;
    }

    public int getFansNum() {
        return this.fansNum;
    }

    public int getFavoCnt() {
        return this.favoCnt;
    }

    public void setFavoCnt(int i) {
        this.favoCnt = i;
    }

    public int getGender() {
        return this.gender;
    }

    public boolean isHasAtten() {
        return this.hasAtten;
    }

    public void setHasAtten(boolean z) {
        this.hasAtten = z;
    }

    public boolean isHasFavo() {
        return this.hasFavo;
    }

    public void setHasFavo(boolean z) {
        this.hasFavo = z;
    }

    public String getIcon() {
        return this.icon;
    }

    public int getId() {
        return this.f29553id;
    }

    public int getIsLimit() {
        return this.isLimit;
    }

    public int getIsMcn() {
        return this.isMcn;
    }

    public int getIsUper() {
        return this.isUper;
    }

    public int getIsWanghong() {
        return this.isWanghong;
    }

    public int getIsZhenren() {
        return this.isZhenren;
    }

    public int getIsZhubo() {
        return this.isZhubo;
    }

    public int getLiveStatus() {
        return this.liveStatus;
    }

    public String getMins() {
        return this.mins;
    }

    public String getMovDesc() {
        return this.movDesc;
    }

    public String getMovName() {
        return this.movName;
    }

    public String getMovSnOri() {
        return this.movSnOri;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public int getOriginalMovid() {
        return this.originalMovid;
    }

    public int getPlayCnt() {
        return this.playCnt;
    }

    public String getPlayCntStr() {
        return this.playCntStr;
    }

    public String getPublishTime() {
        return this.publishTime;
    }

    public int getSize() {
        return this.size;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public int getTopicId() {
        return this.topicId;
    }

    public String getTopicName() {
        return this.topicName;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getUploadUserId() {
        return this.uploadUserId;
    }

    public List<String> getCover() {
        return this.cover;
    }

    public List<String> getjCover() {
        return this.jCover;
    }

    public List<LabelsBean> getTagName() {
        return this.tagName;
    }

    public int getIsOfficial() {
        return this.isOfficial;
    }
}
