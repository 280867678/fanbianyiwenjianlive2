package com.seven.movie.commonservice.actress.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.McnInfoDetailInfop;

/* loaded from: classes10.dex */
public class PActress implements Parcelable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: com.seven.movie.commonservice.actress.bean.PActress.1
        @Override // android.os.Parcelable.Creator
        public PActress createFromParcel(Parcel parcel) {
            return new PActress(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public PActress[] newArray(int i) {
            return new PActress[i];
        }
    };
    private String cup;
    private String headImg;

    /* renamed from: id */
    private int f1897id;
    private boolean isLike;
    private int moduleType;
    private String name;
    private int vodNum;
    private String yearBirth;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PActress(Parcel parcel) {
        this.cup = parcel.readString();
        this.headImg = parcel.readString();
        this.f1897id = parcel.readInt();
        this.name = parcel.readString();
        this.vodNum = parcel.readInt();
        this.yearBirth = parcel.readString();
        this.moduleType = parcel.readInt();
        boolean[] zArr = new boolean[1];
        parcel.readBooleanArray(zArr);
        this.isLike = zArr[0];
    }

    public PActress() {
    }

    public String getCup() {
        return this.cup;
    }

    public void setCup(String str) {
        this.cup = str;
    }

    public String getHeadImg() {
        return this.headImg;
    }

    public void setHeadImg(String str) {
        this.headImg = str;
    }

    public int getId() {
        return this.f1897id;
    }

    public void setId(int i) {
        this.f1897id = i;
    }

    public boolean isIsLike() {
        return this.isLike;
    }

    public void setIsLike(boolean z) {
        this.isLike = z;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public int getVodNum() {
        return this.vodNum;
    }

    public void setVodNum(int i) {
        this.vodNum = i;
    }

    public String getYearBirth() {
        return this.yearBirth;
    }

    public void setYearBirth(String str) {
        this.yearBirth = str;
    }

    public int getModuleType() {
        return this.moduleType;
    }

    public void setModuleType(int i) {
        this.moduleType = i;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.cup);
        parcel.writeString(this.headImg);
        parcel.writeInt(this.f1897id);
        parcel.writeString(this.name);
        parcel.writeInt(this.vodNum);
        parcel.writeString(this.yearBirth);
        parcel.writeInt(this.moduleType);
        parcel.writeBooleanArray(new boolean[]{this.isLike});
    }

    public String toNameString() {
        return this.name + ',';
    }

    public String toString() {
        return this.name + ',';
    }

    public McnInfoDetailInfop toMcnInfo() {
        return new McnInfoDetailInfop(0, this.headImg, this.isLike, this.f1897id, this.name, SessionManager.getDefault().getSessionUser().getVipType().intValue(), 0);
    }
}
