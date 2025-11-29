package com.one.cucumber.entity;

import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class ChannelBean implements MultiItemEntity, Serializable {
    private AddressBean address;
    private String aliasName;
    private String browCntStr;
    private String cover;
    private String disCnt;
    private String gmtCreate;
    private boolean hasUp;
    private String icon;

    /* renamed from: id */
    private int f29489id;
    private int itemType;
    private String mins;
    private int movId;
    private String myInviteCode;
    private String name;
    private int originalMovid;
    private String primevalCover;
    private boolean showGif;
    private long size;
    private String thumbnail;
    private int type;
    private int typeId;
    private long uId;
    private int upCnt;
    private int vipFlag;

    public String getThumbnail() {
        return this.thumbnail;
    }

    public void setThumbnail(String str) {
        this.thumbnail = str;
    }

    public boolean isShowGif() {
        return this.showGif;
    }

    public void setShowGif(boolean z) {
        this.showGif = z;
    }

    public long getSize() {
        return this.size;
    }

    public void setSize(long j) {
        this.size = j;
    }

    public String getBrowCntStr() {
        return this.browCntStr;
    }

    public void setBrowCntStr(String str) {
        this.browCntStr = str;
    }

    public long getuId() {
        return this.uId;
    }

    public void setuId(long j) {
        this.uId = j;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }

    public void setItemType(int i) {
        this.itemType = i;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public int getVipFlag() {
        return this.vipFlag;
    }

    public void setVipFlag(int i) {
        this.vipFlag = i;
    }

    public String getMins() {
        return this.mins;
    }

    public void setMins(String str) {
        this.mins = str;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public String getAliasName() {
        return this.aliasName;
    }

    public void setAliasName(String str) {
        this.aliasName = str;
    }

    public String getPrimevalCover() {
        return this.primevalCover;
    }

    public void setPrimevalCover(String str) {
        this.primevalCover = str;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public int getUpCnt() {
        return this.upCnt;
    }

    public void setUpCnt(int i) {
        this.upCnt = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getGmtCreate() {
        return this.gmtCreate;
    }

    public void setGmtCreate(String str) {
        this.gmtCreate = str;
    }

    public int getOriginalMovid() {
        return this.originalMovid;
    }

    public void setOriginalMovid(int i) {
        this.originalMovid = i;
    }

    public String getCover() {
        return this.cover;
    }

    public void setCover(String str) {
        this.cover = str;
    }

    public long getUId() {
        return this.uId;
    }

    public void setUId(long j) {
        this.uId = j;
    }

    public boolean isHasUp() {
        return this.hasUp;
    }

    public void setHasUp(boolean z) {
        this.hasUp = z;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getTypeId() {
        return this.typeId;
    }

    public void setTypeId(int i) {
        this.typeId = i;
    }

    public String getDisCnt() {
        return this.disCnt;
    }

    public void setDisCnt(String str) {
        this.disCnt = str;
    }

    public int getId() {
        return this.f29489id;
    }

    public void setId(int i) {
        this.f29489id = i;
    }

    public int getMovId() {
        return this.movId;
    }

    public void setMovId(int i) {
        this.movId = i;
    }
}
