package com.seven.movie.commonres.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class ResgisterShowq implements Parcelable {
    public static final Creator<ResgisterShowq> CREATOR = new Creator<ResgisterShowq>() {
        public ResgisterShowq createFromParcel(Parcel parcel) {
            return new ResgisterShowq(parcel);
        }

        public ResgisterShowq[] newArray(int i) {
            return new ResgisterShowq[i];
        }
    };
    private boolean isUniversalPromotion;
    private int num;
    private String registerToast;
    private int toastType;

    public int describeContents() {
        return 0;
    }

    public boolean isUniversalPromotion() {
        return this.isUniversalPromotion;
    }

    public void setUniversalPromotion(boolean z) {
        this.isUniversalPromotion = z;
    }

    public int getNum() {
        return this.num;
    }

    public void setNum(int i) {
        this.num = i;
    }

    public int getToastType() {
        return this.toastType;
    }

    public void setToastType(int i) {
        this.toastType = i;
    }

    public String getRegisterToast() {
        return this.registerToast;
    }

    public void setRegisterToast(String str) {
        this.registerToast = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.registerToast);
        parcel.writeInt(this.toastType);
        parcel.writeInt(this.num);
    }

    protected ResgisterShowq(Parcel parcel) {
        this.registerToast = parcel.readString();
        this.toastType = parcel.readInt();
        this.num = parcel.readInt();
    }
}
