package com.one.cucumber.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class CommunityDetailBean<T> implements Parcelable, MultiItemEntity, Serializable {
    public static final int BEG_NUMBER_GIF = 4;
    public static final int BEG_NUMBER_MOV = 5;
    public static final Parcelable.Creator<CommunityDetailBean> CREATOR = new Parcelable.Creator<CommunityDetailBean>() { // from class: com.one.cucumber.entity.CommunityDetailBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommunityDetailBean createFromParcel(Parcel parcel) {
            return new CommunityDetailBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommunityDetailBean[] newArray(int i) {
            return new CommunityDetailBean[i];
        }
    };
    public static final int GIF = 2;
    public static final int GRAPHIC = 3;
    public static final int START_GRAPHIC = 6;
    public static final int START_MOV = 7;
    private AddressBean address;
    private String aliasName;
    private ArrayList<String> cover;
    private T data;
    private int disCnt;
    private int downCnt;
    private int fansNum;
    private int favoCnt;
    private String gender;
    private boolean hasAtten;
    private boolean hasFavo;
    private String icon;

    /* renamed from: id */
    private int f29499id;
    private String isMcn;
    private String isUper;
    private String isWanghong;
    private String isZhenren;
    private int itemType;
    private ArrayList<String> jCover;
    private String mine;
    private int originalMovid;
    private String publishTime;
    private int size;
    private String title;
    private int type;
    private int uploadUserId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    protected CommunityDetailBean(Parcel parcel) {
        this.f29499id = parcel.readInt();
        this.title = parcel.readString();
        this.type = parcel.readInt();
        this.uploadUserId = parcel.readInt();
        this.aliasName = parcel.readString();
        this.icon = parcel.readString();
        this.gender = parcel.readString();
        this.isZhenren = parcel.readString();
        this.isUper = parcel.readString();
        this.isWanghong = parcel.readString();
        this.isMcn = parcel.readString();
        this.originalMovid = parcel.readInt();
        this.cover = parcel.createStringArrayList();
        this.jCover = parcel.createStringArrayList();
        this.publishTime = parcel.readString();
        this.address = (AddressBean) parcel.readParcelable(AddressBean.class.getClassLoader());
        this.mine = parcel.readString();
        this.disCnt = parcel.readInt();
        this.favoCnt = parcel.readInt();
        this.downCnt = parcel.readInt();
        this.hasAtten = parcel.readByte() != 0;
        this.size = parcel.readInt();
        this.fansNum = parcel.readInt();
        this.itemType = parcel.readInt();
    }

    public T getData() {
        return this.data;
    }

    public void setData(T t) {
        this.data = t;
    }

    @Override // com.chad.library.adapter.base.entity.MultiItemEntity
    public int getItemType() {
        return this.itemType;
    }

    public void setItemType(int i) {
        this.itemType = i;
    }

    public int getId() {
        return this.f29499id;
    }

    public void setId(int i) {
        this.f29499id = i;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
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

    public void setUploadUserId(int i) {
        this.uploadUserId = i;
    }

    public String getAliasName() {
        return this.aliasName;
    }

    public void setAliasName(String str) {
        this.aliasName = str;
    }

    public String getIcon() {
        return this.icon;
    }

    public void setIcon(String str) {
        this.icon = str;
    }

    public String getGender() {
        return this.gender;
    }

    public void setGender(String str) {
        this.gender = str;
    }

    public String getIsZhenren() {
        return this.isZhenren;
    }

    public void setIsZhenren(String str) {
        this.isZhenren = str;
    }

    public String getIsUper() {
        return this.isUper;
    }

    public void setIsUper(String str) {
        this.isUper = str;
    }

    public String getIsWanghong() {
        return this.isWanghong;
    }

    public void setIsWanghong(String str) {
        this.isWanghong = str;
    }

    public String getIsMcn() {
        return this.isMcn;
    }

    public void setIsMcn(String str) {
        this.isMcn = str;
    }

    public int getOriginalMovid() {
        return this.originalMovid;
    }

    public void setOriginalMovid(int i) {
        this.originalMovid = i;
    }

    public ArrayList<String> getCover() {
        return this.cover;
    }

    public void setCover(ArrayList<String> arrayList) {
        this.cover = arrayList;
    }

    public ArrayList<String> getjCover() {
        return this.jCover;
    }

    public void setjCover(ArrayList<String> arrayList) {
        this.jCover = arrayList;
    }

    public String getPublishTime() {
        return this.publishTime;
    }

    public void setPublishTime(String str) {
        this.publishTime = str;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public String getMine() {
        return this.mine;
    }

    public void setMine(String str) {
        this.mine = str;
    }

    public int getDisCnt() {
        return this.disCnt;
    }

    public void setDisCnt(int i) {
        this.disCnt = i;
    }

    public int getFavoCnt() {
        return this.favoCnt;
    }

    public void setFavoCnt(int i) {
        this.favoCnt = i;
    }

    public int getDownCnt() {
        return this.downCnt;
    }

    public void setDownCnt(int i) {
        this.downCnt = i;
    }

    public boolean isHasAtten() {
        return this.hasAtten;
    }

    public void setHasAtten(boolean z) {
        this.hasAtten = z;
    }

    public int getSize() {
        return this.size;
    }

    public void setSize(int i) {
        this.size = i;
    }

    public int getFansNum() {
        return this.fansNum;
    }

    public void setFansNum(int i) {
        this.fansNum = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f29499id);
        parcel.writeString(this.title);
        parcel.writeInt(this.type);
        parcel.writeInt(this.uploadUserId);
        parcel.writeString(this.aliasName);
        parcel.writeString(this.icon);
        parcel.writeString(this.gender);
        parcel.writeString(this.isZhenren);
        parcel.writeString(this.isUper);
        parcel.writeString(this.isWanghong);
        parcel.writeString(this.isMcn);
        parcel.writeInt(this.originalMovid);
        parcel.writeStringList(this.cover);
        parcel.writeStringList(this.jCover);
        parcel.writeString(this.publishTime);
        parcel.writeParcelable(this.address, i);
        parcel.writeString(this.mine);
        parcel.writeInt(this.disCnt);
        parcel.writeInt(this.favoCnt);
        parcel.writeInt(this.downCnt);
        parcel.writeByte(this.hasAtten ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.size);
        parcel.writeInt(this.fansNum);
        parcel.writeInt(this.itemType);
    }

    public boolean isHasFavo() {
        return this.hasFavo;
    }

    public void setHasFavo(boolean z) {
        this.hasFavo = z;
    }
}
