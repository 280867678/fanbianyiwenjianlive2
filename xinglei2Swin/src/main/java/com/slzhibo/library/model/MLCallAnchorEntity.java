package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.slzhibo.library.utils.NumberUtils;

public class MLCallAnchorEntity extends MLInviteInfoEntity implements Parcelable {
    public static final Creator<MLCallAnchorEntity> CREATOR = new Creator<MLCallAnchorEntity>() {
        public MLCallAnchorEntity createFromParcel(Parcel parcel) {
            return new MLCallAnchorEntity(parcel);
        }

        public MLCallAnchorEntity[] newArray(int i) {
            return new MLCallAnchorEntity[i];
        }
    };
    public String nobilityGoldFrozenStatus;
    public String nobilityPrice;
    public String price;
    public String score;

    public int describeContents() {
        return 0;
    }

    public boolean isFrozen() {
        return TextUtils.equals(this.nobilityGoldFrozenStatus, "1");
    }

    public String getAccountBalance() {
        if (isFrozen()) {
            return this.price;
        }
        return String.valueOf(NumberUtils.string2long(this.price) + NumberUtils.string2long(this.nobilityPrice));
    }

    public MLCallAnchorEntity() {
        String str = "0";
        this.price = str;
        this.nobilityPrice = str;
        this.score = str;
    }

    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.nobilityGoldFrozenStatus);
        parcel.writeString(this.price);
        parcel.writeString(this.nobilityPrice);
        parcel.writeString(this.score);
    }

    protected MLCallAnchorEntity(Parcel parcel) {
        super(parcel);
        String str = "0";
        this.price = str;
        this.nobilityPrice = str;
        this.score = str;
        this.nobilityGoldFrozenStatus = parcel.readString();
        this.price = parcel.readString();
        this.nobilityPrice = parcel.readString();
        this.score = parcel.readString();
    }
}
