package com.tencent.bugly.crashreport.biz;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.bugly.proguard.C3975z;
import java.util.Map;

/* compiled from: BUGLY */
/* loaded from: classes.dex */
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
    public long f18007a;

    /* renamed from: b */
    public int f18008b;

    /* renamed from: c */
    public String f18009c;

    /* renamed from: d */
    public String f18010d;

    /* renamed from: e */
    public long f18011e;

    /* renamed from: f */
    public long f18012f;

    /* renamed from: g */
    public long f18013g;

    /* renamed from: h */
    public long f18014h;

    /* renamed from: i */
    public long f18015i;

    /* renamed from: j */
    public String f18016j;

    /* renamed from: k */
    public long f18017k;

    /* renamed from: l */
    public boolean f18018l;

    /* renamed from: m */
    public String f18019m;

    /* renamed from: n */
    public String f18020n;

    /* renamed from: o */
    public int f18021o;

    /* renamed from: p */
    public int f18022p;

    /* renamed from: q */
    public int f18023q;

    /* renamed from: r */
    public Map<String, String> f18024r;

    /* renamed from: s */
    public Map<String, String> f18025s;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public UserInfoBean() {
        this.f18017k = 0L;
        this.f18018l = false;
        this.f18019m = "unknown";
        this.f18022p = -1;
        this.f18023q = -1;
        this.f18024r = null;
        this.f18025s = null;
    }

    public UserInfoBean(Parcel parcel) {
        this.f18017k = 0L;
        boolean z = false;
        this.f18018l = false;
        this.f18019m = "unknown";
        this.f18022p = -1;
        this.f18023q = -1;
        this.f18024r = null;
        this.f18025s = null;
        this.f18008b = parcel.readInt();
        this.f18009c = parcel.readString();
        this.f18010d = parcel.readString();
        this.f18011e = parcel.readLong();
        this.f18012f = parcel.readLong();
        this.f18013g = parcel.readLong();
        this.f18014h = parcel.readLong();
        this.f18015i = parcel.readLong();
        this.f18016j = parcel.readString();
        this.f18017k = parcel.readLong();
        this.f18018l = parcel.readByte() == 1 ? true : z;
        this.f18019m = parcel.readString();
        this.f18022p = parcel.readInt();
        this.f18023q = parcel.readInt();
        this.f18024r = C3975z.m5816b(parcel);
        this.f18025s = C3975z.m5816b(parcel);
        this.f18020n = parcel.readString();
        this.f18021o = parcel.readInt();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f18008b);
        parcel.writeString(this.f18009c);
        parcel.writeString(this.f18010d);
        parcel.writeLong(this.f18011e);
        parcel.writeLong(this.f18012f);
        parcel.writeLong(this.f18013g);
        parcel.writeLong(this.f18014h);
        parcel.writeLong(this.f18015i);
        parcel.writeString(this.f18016j);
        parcel.writeLong(this.f18017k);
        parcel.writeByte(this.f18018l ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f18019m);
        parcel.writeInt(this.f18022p);
        parcel.writeInt(this.f18023q);
        C3975z.m5815b(parcel, this.f18024r);
        C3975z.m5815b(parcel, this.f18025s);
        parcel.writeString(this.f18020n);
        parcel.writeInt(this.f18021o);
    }
}
