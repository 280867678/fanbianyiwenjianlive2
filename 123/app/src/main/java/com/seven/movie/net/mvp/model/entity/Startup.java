package com.seven.movie.net.mvp.model.entity;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes14.dex */
public class Startup implements Parcelable {
    public static final Parcelable.Creator<Startup> CREATOR = new Parcelable.Creator<Startup>() { // from class: com.seven.movie.net.mvp.model.entity.Startup.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Startup createFromParcel(Parcel parcel) {
            return new Startup(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Startup[] newArray(int i) {
            return new Startup[i];
        }
    };
    private String captchaCode;
    private String invitation;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public Startup() {
    }

    public String getCaptchaCode() {
        return this.captchaCode;
    }

    public void setCaptchaCode(String str) {
        this.captchaCode = str;
    }

    public String getInvitation() {
        return this.invitation;
    }

    public void setInvitation(String str) {
        this.invitation = str;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.invitation);
        parcel.writeString(this.captchaCode);
    }

    protected Startup(Parcel parcel) {
        this.invitation = parcel.readString();
        this.captchaCode = parcel.readString();
    }
}
