package com.seven.movie.commonservice.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.content.bean.VodImgRsBean;
import java.util.List;

/* loaded from: classes10.dex */
public class RankInfo implements Parcelable {
    public static final Parcelable.Creator<RankInfo> CREATOR = new Parcelable.Creator<RankInfo>() { // from class: com.seven.movie.commonservice.search.bean.RankInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RankInfo createFromParcel(Parcel parcel) {
            return new RankInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RankInfo[] newArray(int i) {
            return new RankInfo[i];
        }
    };
    private boolean createFlag;
    private int duration;
    private int favoritesCount;

    /* renamed from: id */
    private int f1957id;
    private int isFree;
    private String name;
    private int playNum;
    private int price;
    private int type;
    private List<String> typeNameList;
    private String upName;
    private VodImgRsBean vodImgRs;
    private String vodIssuer;
    private String vodNumber;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isCreateFlag() {
        return this.createFlag;
    }

    public void setCreateFlag(boolean z) {
        this.createFlag = z;
    }

    public int getPlayNum() {
        return this.playNum;
    }

    public void setPlayNum(int i) {
        this.playNum = i;
    }

    public List<String> getTypeNameList() {
        return this.typeNameList;
    }

    public void setTypeNameList(List<String> list) {
        this.typeNameList = list;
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

    public int getDuration() {
        return this.duration;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public int getPrice() {
        return this.price;
    }

    public void setPrice(int i) {
        this.price = i;
    }

    public String getVodIssuer() {
        return this.vodIssuer;
    }

    public void setVodIssuer(String str) {
        this.vodIssuer = str;
    }

    public String getVodNumber() {
        return this.vodNumber;
    }

    public void setVodNumber(String str) {
        this.vodNumber = str;
    }

    public String getUpName() {
        return this.upName;
    }

    public void setUpName(String str) {
        this.upName = str;
    }

    public int getFavoritesCount() {
        return this.favoritesCount;
    }

    public void setFavoritesCount(int i) {
        this.favoritesCount = i;
    }

    public int getId() {
        return this.f1957id;
    }

    public void setId(int i) {
        this.f1957id = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public boolean isShowPrice() {
        return this.isFree == 2 && this.price > 0;
    }

    public int getIsFree() {
        return this.isFree;
    }

    public String getLobelUrl() {
        VodImgRsBean vodImgRsBean = this.vodImgRs;
        return vodImgRsBean == null ? "" : vodImgRsBean.getHorizontalPath();
    }

    public RankInfo() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f1957id);
        parcel.writeString(this.name);
        parcel.writeInt(this.type);
        parcel.writeParcelable(this.vodImgRs, i);
        parcel.writeInt(this.duration);
        parcel.writeInt(this.price);
        parcel.writeString(this.vodIssuer);
        parcel.writeString(this.vodNumber);
        parcel.writeString(this.upName);
        parcel.writeInt(this.favoritesCount);
        parcel.writeInt(this.playNum);
        parcel.writeStringList(this.typeNameList);
        parcel.writeByte(this.createFlag ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.isFree);
    }

    protected RankInfo(Parcel parcel) {
        this.f1957id = parcel.readInt();
        this.name = parcel.readString();
        this.type = parcel.readInt();
        this.vodImgRs = (VodImgRsBean) parcel.readParcelable(VodImgRsBean.class.getClassLoader());
        this.duration = parcel.readInt();
        this.price = parcel.readInt();
        this.vodIssuer = parcel.readString();
        this.vodNumber = parcel.readString();
        this.upName = parcel.readString();
        this.favoritesCount = parcel.readInt();
        this.playNum = parcel.readInt();
        this.typeNameList = parcel.createStringArrayList();
        this.createFlag = parcel.readByte() != 0;
        this.isFree = parcel.readInt();
    }
}
