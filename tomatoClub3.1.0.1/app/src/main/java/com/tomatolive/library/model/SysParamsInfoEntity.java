package com.tomatolive.library.model;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;

/* loaded from: classes2.dex */
public class SysParamsInfoEntity implements Parcelable {
    public static final Parcelable.Creator<SysParamsInfoEntity> CREATOR = new Parcelable.Creator<SysParamsInfoEntity>() { // from class: com.tomatolive.library.model.SysParamsInfoEntity.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SysParamsInfoEntity createFromParcel(Parcel parcel) {
            return new SysParamsInfoEntity(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SysParamsInfoEntity[] newArray(int i) {
            return new SysParamsInfoEntity[i];
        }
    };
    public String enableGradeUpperLimit;
    public String enableOffence;
    public String enablePaster;
    public String enableTranslationLevel;
    public String entryNoticeLevelThreshold;
    public String giftTrumpetPlayPeriod;
    public String onlineCountSynInterval;

    public SysParamsInfoEntity() {
        this.enableTranslationLevel = "1";
        this.entryNoticeLevelThreshold = "";
        this.enableGradeUpperLimit = "";
        this.enableOffence = "";
        this.enablePaster = "";
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isEnableGrade120() {
        return TextUtils.equals(this.enableGradeUpperLimit, "1");
    }

    public boolean isEnableReport() {
        return TextUtils.equals(this.enableOffence, "1");
    }

    public boolean isEnableSticker() {
        if (TextUtils.isEmpty(this.enablePaster)) {
            return true;
        }
        return TextUtils.equals(this.enablePaster, "1");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.onlineCountSynInterval);
        parcel.writeString(this.giftTrumpetPlayPeriod);
        parcel.writeString(this.enableTranslationLevel);
        parcel.writeString(this.entryNoticeLevelThreshold);
        parcel.writeString(this.enableGradeUpperLimit);
        parcel.writeString(this.enableOffence);
        parcel.writeString(this.enablePaster);
    }

    protected SysParamsInfoEntity(Parcel parcel) {
        this.enableTranslationLevel = "1";
        this.entryNoticeLevelThreshold = "";
        this.enableGradeUpperLimit = "";
        this.enableOffence = "";
        this.enablePaster = "";
        this.onlineCountSynInterval = parcel.readString();
        this.giftTrumpetPlayPeriod = parcel.readString();
        this.enableTranslationLevel = parcel.readString();
        this.entryNoticeLevelThreshold = parcel.readString();
        this.enableGradeUpperLimit = parcel.readString();
        this.enableOffence = parcel.readString();
        this.enablePaster = parcel.readString();
    }
}
