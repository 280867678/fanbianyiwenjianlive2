package com.tencent.bugly.crashreport.common.info;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes5.dex */
public class PlugInBean implements Parcelable {
    public static final Parcelable.Creator<PlugInBean> CREATOR = new Parcelable.Creator<PlugInBean>() { // from class: com.tencent.bugly.crashreport.common.info.PlugInBean.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ PlugInBean createFromParcel(Parcel parcel) {
            return new PlugInBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ PlugInBean[] newArray(int i) {
            return new PlugInBean[i];
        }
    };

    /* renamed from: a */
    public final String f41377a;

    /* renamed from: b */
    public final String f41378b;

    /* renamed from: c */
    public final String f41379c;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public PlugInBean(String str, String str2, String str3) {
        this.f41377a = str;
        this.f41378b = str2;
        this.f41379c = str3;
    }

    public String toString() {
        return "plid:" + this.f41377a + " plV:" + this.f41378b + " plUUID:" + this.f41379c;
    }

    public PlugInBean(Parcel parcel) {
        this.f41377a = parcel.readString();
        this.f41378b = parcel.readString();
        this.f41379c = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f41377a);
        parcel.writeString(this.f41378b);
        parcel.writeString(this.f41379c);
    }
}
