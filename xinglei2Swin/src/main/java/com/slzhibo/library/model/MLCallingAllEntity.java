package com.slzhibo.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

public class MLCallingAllEntity implements Parcelable {
    public static final Creator<MLCallingAllEntity> CREATOR = new Creator<MLCallingAllEntity>() {
        public MLCallingAllEntity createFromParcel(Parcel parcel) {
            return new MLCallingAllEntity(parcel);
        }

        public MLCallingAllEntity[] newArray(int i) {
            return new MLCallingAllEntity[i];
        }
    };
    private MLCallAnchorEntity mlCallAnchorEntity;
    private MLRTCEntity mlrtcEntity;

    public int describeContents() {
        return 0;
    }

    public MLCallingAllEntity(MLRTCEntity mLRTCEntity, MLCallAnchorEntity mLCallAnchorEntity) {
        this.mlrtcEntity = mLRTCEntity;
        this.mlCallAnchorEntity = mLCallAnchorEntity;
    }

    protected MLCallingAllEntity(Parcel parcel) {
        this.mlrtcEntity = (MLRTCEntity) parcel.readParcelable(MLRTCEntity.class.getClassLoader());
        this.mlCallAnchorEntity = (MLCallAnchorEntity) parcel.readParcelable(MLCallAnchorEntity.class.getClassLoader());
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mlrtcEntity, i);
        parcel.writeParcelable(this.mlCallAnchorEntity, i);
    }

    public MLRTCEntity getMlrtcEntity() {
        return this.mlrtcEntity;
    }

    public MLCallAnchorEntity getMlCallAnchorEntity() {
        return this.mlCallAnchorEntity;
    }
}
