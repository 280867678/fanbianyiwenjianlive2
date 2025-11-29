package com.tencent.bugly.crashreport.common.strategy;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.bugly.proguard.C3975z;
import com.tencent.imsdk.BaseConstants;
import java.util.Map;

/* compiled from: BUGLY */
/* loaded from: classes.dex */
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
    public static String f18128a = "https://android.bugly.qq.com/rqd/async";

    /* renamed from: b */
    public static String f18129b = "https://android.bugly.qq.com/rqd/async";

    /* renamed from: c */
    public long f18130c;

    /* renamed from: d */
    public long f18131d;

    /* renamed from: e */
    public boolean f18132e;

    /* renamed from: f */
    public boolean f18133f;

    /* renamed from: g */
    public boolean f18134g;

    /* renamed from: h */
    public boolean f18135h;

    /* renamed from: i */
    public boolean f18136i;

    /* renamed from: j */
    public boolean f18137j;

    /* renamed from: k */
    public boolean f18138k;

    /* renamed from: l */
    public boolean f18139l;

    /* renamed from: m */
    public boolean f18140m;

    /* renamed from: n */
    public long f18141n;

    /* renamed from: o */
    public long f18142o;

    /* renamed from: p */
    public String f18143p;

    /* renamed from: q */
    public String f18144q;

    /* renamed from: r */
    public String f18145r;

    /* renamed from: s */
    public Map<String, String> f18146s;

    /* renamed from: t */
    public int f18147t;

    /* renamed from: u */
    public long f18148u;

    /* renamed from: v */
    public long f18149v;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public StrategyBean() {
        this.f18130c = -1L;
        this.f18131d = -1L;
        this.f18132e = true;
        this.f18133f = true;
        this.f18134g = true;
        this.f18135h = true;
        this.f18136i = false;
        this.f18137j = true;
        this.f18138k = true;
        this.f18139l = true;
        this.f18140m = true;
        this.f18142o = BaseConstants.DEFAULT_MSG_TIMEOUT;
        this.f18143p = f18128a;
        this.f18144q = f18129b;
        this.f18147t = 10;
        this.f18148u = 300000L;
        this.f18149v = -1L;
        this.f18131d = System.currentTimeMillis();
        StringBuilder sb = new StringBuilder();
        sb.append("S(@L@L");
        sb.append("@)");
        sb.toString();
        sb.setLength(0);
        sb.append("*^@K#K");
        sb.append("@!");
        this.f18145r = sb.toString();
    }

    public StrategyBean(Parcel parcel) {
        this.f18130c = -1L;
        this.f18131d = -1L;
        boolean z = true;
        this.f18132e = true;
        this.f18133f = true;
        this.f18134g = true;
        this.f18135h = true;
        this.f18136i = false;
        this.f18137j = true;
        this.f18138k = true;
        this.f18139l = true;
        this.f18140m = true;
        this.f18142o = BaseConstants.DEFAULT_MSG_TIMEOUT;
        this.f18143p = f18128a;
        this.f18144q = f18129b;
        this.f18147t = 10;
        this.f18148u = 300000L;
        this.f18149v = -1L;
        try {
            String str = "S(@L@L@)";
            this.f18131d = parcel.readLong();
            this.f18132e = parcel.readByte() == 1;
            this.f18133f = parcel.readByte() == 1;
            this.f18134g = parcel.readByte() == 1;
            this.f18143p = parcel.readString();
            this.f18144q = parcel.readString();
            this.f18145r = parcel.readString();
            this.f18146s = C3975z.m5816b(parcel);
            this.f18135h = parcel.readByte() == 1;
            this.f18136i = parcel.readByte() == 1;
            this.f18139l = parcel.readByte() == 1;
            this.f18140m = parcel.readByte() == 1;
            this.f18142o = parcel.readLong();
            this.f18137j = parcel.readByte() == 1;
            if (parcel.readByte() != 1) {
                z = false;
            }
            this.f18138k = z;
            this.f18141n = parcel.readLong();
            this.f18147t = parcel.readInt();
            this.f18148u = parcel.readLong();
            this.f18149v = parcel.readLong();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.f18131d);
        parcel.writeByte(this.f18132e ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18133f ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18134g ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f18143p);
        parcel.writeString(this.f18144q);
        parcel.writeString(this.f18145r);
        C3975z.m5815b(parcel, this.f18146s);
        parcel.writeByte(this.f18135h ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18136i ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18139l ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18140m ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f18142o);
        parcel.writeByte(this.f18137j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18138k ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.f18141n);
        parcel.writeInt(this.f18147t);
        parcel.writeLong(this.f18148u);
        parcel.writeLong(this.f18149v);
    }
}
