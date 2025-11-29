package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class HistoryBean {
    public static final int TYPE_GIF = 2;
    public static final int TYPE_LONG_VIDEO = 1;
    public static final int TYPE_SHORT_VIDEO = 3;
    private AddressBean address;
    private int attentionStates;
    private int caretTime;
    private int commentCnt;
    private String cover;
    private int favorCnt;
    private boolean hasFavor;
    private String icon;

    /* renamed from: id */
    private int f29518id;
    private int isHot;
    private int isLimit;
    private int isOriginal;
    private String mins;
    private String movDesc;
    private int movId;
    private String movName;
    private int movPackageId;
    private String movSnOri;
    private String myInviteCode;
    private String name;
    private String playCntStr;
    private String tag;
    private String thumbnail;
    private int type;
    private int vipFlag;
    private Boolean myCheckedShow = false;
    private Boolean mySelector = false;
    private String percent = "未观看";

    public int getIsHot() {
        return this.isHot;
    }

    public void setIsHot(int i) {
        this.isHot = i;
    }

    public int getIsLimit() {
        return this.isLimit;
    }

    public void setIsLimit(int i) {
        this.isLimit = i;
    }

    public int getMovPackageId() {
        return this.movPackageId;
    }

    public void setMovPackageId(int i) {
        this.movPackageId = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public String getPlayCntStr() {
        return this.playCntStr;
    }

    public void setPlayCntStr(String str) {
        this.playCntStr = str;
    }

    public String getMovSnOri() {
        return this.movSnOri;
    }

    public void setMovSnOri(String str) {
        this.movSnOri = str;
    }

    public String getPercent() {
        return this.percent;
    }

    public void setPercent(String str) {
        this.percent = str;
    }

    public int getMovId() {
        return this.movId;
    }

    public void setMovId(int i) {
        this.movId = i;
    }

    public Boolean getMySelector() {
        return this.mySelector;
    }

    public void setMySelector(Boolean bool) {
        this.mySelector = bool;
    }

    public Boolean getMyCheckedShow() {
        return this.myCheckedShow;
    }

    public void setMyCheckedShow(Boolean bool) {
        this.myCheckedShow = bool;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public int getId() {
        return this.f29518id;
    }

    public void setId(int i) {
        this.f29518id = i;
    }

    public int getCaretTime() {
        return this.caretTime;
    }

    public void setCaretTime(int i) {
        this.caretTime = i;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public int getCommentCnt() {
        return this.commentCnt;
    }

    public void setCommentCnt(int i) {
        this.commentCnt = i;
    }

    public int getFavorCnt() {
        return this.favorCnt;
    }

    public void setFavorCnt(int i) {
        this.favorCnt = i;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }

    public int getAttentionStates() {
        return this.attentionStates;
    }

    public void setAttentionStates(int i) {
        this.attentionStates = i;
    }

    public boolean isHasFavor() {
        return this.hasFavor;
    }

    public void setHasFavor(boolean z) {
        this.hasFavor = z;
    }

    public String getMovDesc() {
        return this.movDesc;
    }

    public void setMovDesc(String str) {
        this.movDesc = str;
    }

    public String getTag() {
        return this.tag;
    }

    public void setTag(String str) {
        this.tag = str;
    }

    public int getIsOriginal() {
        return this.isOriginal;
    }

    public void setIsOriginal(int i) {
        this.isOriginal = i;
    }
}
