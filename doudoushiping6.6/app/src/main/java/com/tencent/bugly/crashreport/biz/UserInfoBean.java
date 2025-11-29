package com.tencent.bugly.crashreport.biz;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.bugly.proguard.C12300z;
import java.util.Map;

/* loaded from: classes5.dex */
public class UserInfoBean implements Parcelable {
    public static final Parcelable.Creator<UserInfoBean> CREATOR = new Parcelable.Creator<UserInfoBean>() { // from class: com.tencent.bugly.crashreport.biz.UserInfoBean.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ UserInfoBean createFromParcel(Parcel parcel) {
            return new UserInfoBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ UserInfoBean[] newArray(int i) {
            return new UserInfoBean[i];
        }
    };

    /* renamed from: a */
    public long f41329a;

    /* renamed from: b */
    public int f41330b;

    /* renamed from: c */
    public String f41331c;

    /* renamed from: d */
    public String f41332d;

    /* renamed from: e */
    public long f41333e;

    /* renamed from: f */
    public long f41334f;

    /* renamed from: g */
    public long f41335g;

    /* renamed from: h */
    public long f41336h;

    /* renamed from: i */
    public long f41337i;

    /* renamed from: j */
    public String f41338j;

    /* renamed from: k */
    public long f41339k;

    /* renamed from: l */
    public boolean f41340l;

    /* renamed from: m */
    public String f41341m;

    /* renamed from: n */
    public String f41342n;

    /* renamed from: o */
    public int f41343o;

    /* renamed from: p */
    public int f41344p;

    /* renamed from: q */
    public int f41345q;

    /* renamed from: r */
    public Map<String, String> f41346r;

    /* renamed from: s */
    public Map<String, String> f41347s;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserInfoBean() {
        this.f41339k = 0L;
        this.f41340l = false;
        this.f41341m = "unknown";
        this.f41344p = -1;
        this.f41345q = -1;
        this.f41346r = null;
        this.f41347s = null;
    }

    public UserInfoBean(Parcel parcel) {
        this.f41339k = 0L;
        boolean z = false;
        this.f41340l = false;
        this.f41341m = "unknown";
        this.f41344p = -1;
        this.f41345q = -1;
        this.f41346r = null;
        this.f41347s = null;
        this.f41330b = parcel.readInt();
        this.f41331c = parcel.readString();
        this.f41332d = parcel.readString();
        this.f41333e = parcel.readLong();
        this.f41334f = parcel.readLong();
        this.f41335g = parcel.readLong();
        this.f41336h = parcel.readLong();
        this.f41337i = parcel.readLong();
        this.f41338j = parcel.readString();
        this.f41339k = parcel.readLong();
        this.f41340l = parcel.readByte() == 1 ? true : z;
        this.f41341m = parcel.readString();
        this.f41344p = parcel.readInt();
        this.f41345q = parcel.readInt();
        this.f41346r = C12300z.m30517b(parcel);
        this.f41347s = C12300z.m30517b(parcel);
        this.f41342n = parcel.readString();
        this.f41343o = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f41330b);
        parcel.writeString(this.f41331c);
        parcel.writeString(this.f41332d);
        parcel.writeLong(this.f41333e);
        parcel.writeLong(this.f41334f);
        parcel.writeLong(this.f41335g);
        parcel.writeLong(this.f41336h);
        parcel.writeLong(this.f41337i);
        parcel.writeString(this.f41338j);
        parcel.writeLong(this.f41339k);
        parcel.writeByte(this.f41340l ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f41341m);
        parcel.writeInt(this.f41344p);
        parcel.writeInt(this.f41345q);
        C12300z.m30516b(parcel, this.f41346r);
        C12300z.m30516b(parcel, this.f41347s);
        parcel.writeString(this.f41342n);
        parcel.writeInt(this.f41343o);
    }
}
