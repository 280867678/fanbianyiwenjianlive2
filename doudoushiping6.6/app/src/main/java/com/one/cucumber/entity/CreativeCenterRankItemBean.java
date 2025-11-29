package com.one.cucumber.entity;

import android.os.Parcel;
import android.os.Parcelable;
import android.support.annotation.Keep;
import com.google.gson.annotations.SerializedName;

@Keep
/* loaded from: classes4.dex */
public class CreativeCenterRankItemBean implements Parcelable {
    public static final Parcelable.Creator<CreativeCenterRankItemBean> CREATOR = new Parcelable.Creator<CreativeCenterRankItemBean>() { // from class: com.one.cucumber.entity.CreativeCenterRankItemBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CreativeCenterRankItemBean createFromParcel(Parcel parcel) {
            return new CreativeCenterRankItemBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CreativeCenterRankItemBean[] newArray(int i) {
            return new CreativeCenterRankItemBean[i];
        }
    };
    @SerializedName(alternate = {"name"}, value = "aliasName")
    private String aliasName;
    @SerializedName(alternate = {"profit", "uploadVideoCnt", "fansCnt", "likeTimes"}, value = "count")
    private int count;
    private String icon;
    private String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAliasName() {
        return this.aliasName;
    }

    public int getCount() {
        return this.count;
    }

    public String getIcon() {
        return this.icon;
    }

    public String getUserId() {
        return this.userId;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.aliasName);
        parcel.writeInt(this.count);
        parcel.writeString(this.icon);
        parcel.writeString(this.userId);
    }

    public CreativeCenterRankItemBean() {
    }

    protected CreativeCenterRankItemBean(Parcel parcel) {
        this.aliasName = parcel.readString();
        this.count = parcel.readInt();
        this.icon = parcel.readString();
        this.userId = parcel.readString();
    }
}
