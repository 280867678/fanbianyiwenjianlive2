package com.tencent.bugly.crashreport.common.strategy;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.bugly.proguard.C12300z;
import com.xiaomi.mipush.sdk.C16737c;
import java.util.Map;

/* loaded from: classes5.dex */
public class StrategyBean implements Parcelable {
    public static final Parcelable.Creator<StrategyBean> CREATOR = new Parcelable.Creator<StrategyBean>() { // from class: com.tencent.bugly.crashreport.common.strategy.StrategyBean.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ StrategyBean createFromParcel(Parcel parcel) {
            return new StrategyBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ StrategyBean[] newArray(int i) {
            return new StrategyBean[i];
        }
    };

    /* renamed from: a */
    public static String f41465a = "http://rqd.uu.qq.com/rqd/sync";

    /* renamed from: b */
    public static String f41466b = "http://android.bugly.qq.com/rqd/async";

    /* renamed from: c */
    public static String f41467c = "http://android.bugly.qq.com/rqd/async";

    /* renamed from: d */
    public static String f41468d;

    /* renamed from: e */
    public long f41469e;

    /* renamed from: f */
    public long f41470f;

    /* renamed from: g */
    public boolean f41471g;

    /* renamed from: h */
    public boolean f41472h;

    /* renamed from: i */
    public boolean f41473i;

    /* renamed from: j */
    public boolean f41474j;

    /* renamed from: k */
    public boolean f41475k;

    /* renamed from: l */
    public boolean f41476l;

    /* renamed from: m */
    public boolean f41477m;

    /* renamed from: n */
    public boolean f41478n;

    /* renamed from: o */
    public boolean f41479o;

    /* renamed from: p */
    public long f41480p;

    /* renamed from: q */
    public long f41481q;

    /* renamed from: r */
    public String f41482r;

    /* renamed from: s */
    public String f41483s;

    /* renamed from: t */
    public String f41484t;

    /* renamed from: u */
    public String f41485u;

    /* renamed from: v */
    public Map<String, String> f41486v;

    /* renamed from: w */
    public int f41487w;

    /* renamed from: x */
    public long f41488x;

    /* renamed from: y */
    public long f41489y;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StrategyBean() {
        this.f41469e = -1L;
        this.f41470f = -1L;
        this.f41471g = true;
        this.f41472h = true;
        this.f41473i = true;
        this.f41474j = true;
        this.f41475k = false;
        this.f41476l = true;
        this.f41477m = true;
        this.f41478n = true;
        this.f41479o = true;
        this.f41481q = 30000L;
        this.f41482r = f41466b;
        this.f41483s = f41467c;
        this.f41484t = f41465a;
        this.f41487w = 10;
        this.f41488x = C16737c.f52584N;
        this.f41489y = -1L;
        this.f41470f = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append("S(@L@L");
        sb.append("@)");
        f41468d = sb.toString();
        sb.setLength(0);
        sb.append("*^@K#K");
        sb.append("@!");
        this.f41485u = sb.toString();
    }

    public StrategyBean(Parcel parcel) {
        this.f41469e = -1L;
        this.f41470f = -1L;
        boolean z = true;
        this.f41471g = true;
        this.f41472h = true;
        this.f41473i = true;
        this.f41474j = true;
        this.f41475k = false;
        this.f41476l = true;
        this.f41477m = true;
        this.f41478n = true;
        this.f41479o = true;
        this.f41481q = 30000L;
        this.f41482r = f41466b;
        this.f41483s = f41467c;
        this.f41484t = f41465a;
        this.f41487w = 10;
        this.f41488x = C16737c.f52584N;
        this.f41489y = -1L;
        try {
            f41468d = "S(@L@L@)";
            this.f41470f = parcel.readLong();
            this.f41471g = parcel.readByte() == 1;
            this.f41472h = parcel.readByte() == 1;
            this.f41473i = parcel.readByte() == 1;
            this.f41482r = parcel.readString();
            this.f41483s = parcel.readString();
            this.f41485u = parcel.readString();
            this.f41486v = C12300z.m30517b(parcel);
            this.f41474j = parcel.readByte() == 1;
            this.f41475k = parcel.readByte() == 1;
            this.f41478n = parcel.readByte() == 1;
            this.f41479o = parcel.readByte() == 1;
            this.f41481q = parcel.readLong();
            this.f41476l = parcel.readByte() == 1;
            if (parcel.readByte() != 1) {
                z = false;
            }
            this.f41477m = z;
            this.f41480p = parcel.readLong();
            this.f41487w = parcel.readInt();
            this.f41488x = parcel.readLong();
            this.f41489y = parcel.readLong();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f41470f);
        parcel.writeByte(this.f41471g ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f41472h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f41473i ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f41482r);
        parcel.writeString(this.f41483s);
        parcel.writeString(this.f41485u);
        C12300z.m30516b(parcel, this.f41486v);
        parcel.writeByte(this.f41474j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f41475k ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f41478n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f41479o ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f41481q);
        parcel.writeByte(this.f41476l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f41477m ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f41480p);
        parcel.writeInt(this.f41487w);
        parcel.writeLong(this.f41488x);
        parcel.writeLong(this.f41489y);
    }
}
