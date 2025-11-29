package com.one.cucumber.entity;

/* loaded from: classes4.dex */
public class FavoBean {
    private AddressBean address;
    private int attentionStates;
    private int commentCnt;
    private String cover;
    private int favorCnt;
    private String icon;

    /* renamed from: id */
    private int f29508id;
    private String mins;
    private String movDesc;
    private String movName;
    private int movPackageId;
    private String movSnOri;
    private String myInviteCode;
    private String name;
    private String playCntStr;
    private String tag;
    private int type;
    private String vipFlag;
    private Boolean myCheckedShow = false;
    private Boolean mySelector = false;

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

    public String getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(String str) {
        this.vipFlag = str;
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

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public Boolean getMyCheckedShow() {
        return this.myCheckedShow;
    }

    public void setMyCheckedShow(Boolean bool) {
        this.myCheckedShow = bool;
    }

    public Boolean getMySelector() {
        return this.mySelector;
    }

    public void setMySelector(Boolean bool) {
        this.mySelector = bool;
    }

    public int getId() {
        return this.f29508id;
    }

    public void setId(int i) {
        this.f29508id = i;
    }

    public String getMovName() {
        return this.movName;
    }

    public void setMovName(String str) {
        this.movName = str;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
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

    public int getAttentionStates() {
        return this.attentionStates;
    }

    public void setAttentionStates(int i) {
        this.attentionStates = i;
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
}
