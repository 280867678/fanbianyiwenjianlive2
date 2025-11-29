package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.slzhibo.library.utils.NumberUtils;

public class MLCallAnchorEntity extends MLInviteInfoEntity implements Parcelable {
    public static final Parcelable.Creator<MLCallAnchorEntity> CREATOR = new Parcelable.Creator<MLCallAnchorEntity>() {
        /* class com.slzhibo.library.model.MLCallAnchorEntity.AnonymousClass1 */

        @Override // android.os.Parcelable.Creator
        public MLCallAnchorEntity createFromParcel(Parcel parcel) {
            return new MLCallAnchorEntity(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public MLCallAnchorEntity[] newArray(int i) {
            return new MLCallAnchorEntity[i];
        }
    };
    public String nobilityGoldFrozenStatus;
    public String nobilityPrice = "0";
    public String price = "0";
    public String score = "0";

    @Override // com.slzhibo.library.model.MLInviteInfoEntity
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
    }

    @Override // com.slzhibo.library.model.MLInviteInfoEntity
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.nobilityGoldFrozenStatus);
        parcel.writeString(this.price);
        parcel.writeString(this.nobilityPrice);
        parcel.writeString(this.score);
    }

    protected MLCallAnchorEntity(Parcel parcel) {
        super(parcel);
        this.nobilityGoldFrozenStatus = parcel.readString();
        this.price = parcel.readString();
        this.nobilityPrice = parcel.readString();
        this.score = parcel.readString();
    }
}
