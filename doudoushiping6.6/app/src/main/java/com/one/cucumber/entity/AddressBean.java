package com.one.cucumber.entity;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.success.wtsecret.base.C11999d;
import java.io.Serializable;

/* loaded from: classes4.dex */
public class AddressBean implements Parcelable, Serializable {
    public static final Parcelable.Creator<AddressBean> CREATOR = new Parcelable.Creator<AddressBean>() { // from class: com.one.cucumber.entity.AddressBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AddressBean createFromParcel(Parcel parcel) {
            return new AddressBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AddressBean[] newArray(int i) {
            return new AddressBean[i];
        }
    };
    @SerializedName("useless1080P")
    private String _$1080P;
    @SerializedName("useless240P")
    private String _$240P;
    @SerializedName("360P")
    private String _$360P;
    @SerializedName("480P")
    private String _$480P;
    @SerializedName("720P")
    private String _$720P;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public AddressBean() {
    }

    protected AddressBean(Parcel parcel) {
        this._$240P = parcel.readString();
        this._$360P = parcel.readString();
        this._$480P = parcel.readString();
        this._$720P = parcel.readString();
        this._$1080P = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this._$240P);
        parcel.writeString(this._$360P);
        parcel.writeString(this._$480P);
        parcel.writeString(this._$720P);
        parcel.writeString(this._$1080P);
    }

    public String get_$240P() {
        return this._$240P;
    }

    public void set_$240P(String str) {
        this._$240P = str;
    }

    public String get_$360P() {
        return this._$360P;
    }

    public void set_$360P(String str) {
        this._$360P = str;
    }

    public String get_$480P() {
        return this._$480P;
    }

    public void set_$480P(String str) {
        this._$480P = str;
    }

    public String get_$720P() {
        return this._$720P;
    }

    public void set_$720P(String str) {
        this._$720P = str;
    }

    public String get_$1080P() {
        return this._$1080P;
    }

    public void set_$1080P(String str) {
        this._$1080P = str;
    }

    public String getShareUrl() {
        if (!C11999d.m31839a(this._$360P)) {
            return this._$360P;
        }
        if (!C11999d.m31839a(this._$480P)) {
            return this._$480P;
        }
        if (!C11999d.m31839a(this._$720P)) {
            return this._$720P;
        }
        if (!C11999d.m31839a(this._$1080P)) {
            return this._$1080P;
        }
        if (!C11999d.m31839a(this._$240P)) {
            return this._$240P;
        }
        return null;
    }

    public String getShortVideoPlayUrl() {
        if (!C11999d.m31839a(this._$480P)) {
            return this._$480P;
        }
        if (!C11999d.m31839a(this._$360P)) {
            return this._$360P;
        }
        return !C11999d.m31839a(this._$720P) ? this._$720P : "";
    }
}
