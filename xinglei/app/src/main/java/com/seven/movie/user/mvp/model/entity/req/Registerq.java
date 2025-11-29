package com.seven.movie.user.mvp.model.entity.req;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public class Registerq implements Parcelable {
    public static final Parcelable.Creator<Registerq> CREATOR = new Parcelable.Creator<Registerq>() { // from class: com.seven.movie.user.mvp.model.entity.req.Registerq.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Registerq createFromParcel(Parcel parcel) {
            return new Registerq(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Registerq[] newArray(int i) {
            return new Registerq[i];
        }
    };
    private String account;
    private String captcha;
    private String code;
    private String country;
    private String password;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getAccount() {
        return this.account;
    }

    public void setAccount(String str) {
        this.account = str;
    }

    public String getCaptcha() {
        return this.captcha;
    }

    public void setCaptcha(String str) {
        this.captcha = str;
    }

    public String getCode() {
        return this.code;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public String getCountry() {
        return this.country;
    }

    public void setCountry(String str) {
        this.country = str;
    }

    public String getPassword() {
        return this.password;
    }

    public void setPassword(String str) {
        this.password = str;
    }

    public Registerq() {
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.account);
        parcel.writeString(this.captcha);
        parcel.writeString(this.code);
        parcel.writeString(this.country);
        parcel.writeString(this.password);
    }

    protected Registerq(Parcel parcel) {
        this.account = parcel.readString();
        this.captcha = parcel.readString();
        this.code = parcel.readString();
        this.country = parcel.readString();
        this.password = parcel.readString();
    }
}
