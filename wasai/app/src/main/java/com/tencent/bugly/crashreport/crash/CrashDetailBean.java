package com.tencent.bugly.crashreport.crash;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import com.tencent.bugly.proguard.C3975z;
import java.util.Map;
import java.util.UUID;

/* compiled from: BUGLY */
/* loaded from: classes.dex */
public class CrashDetailBean implements Parcelable, Comparable<CrashDetailBean> {
    public static final Parcelable.Creator<CrashDetailBean> CREATOR = new Parcelable.Creator<CrashDetailBean>() { // from class: com.tencent.bugly.crashreport.crash.CrashDetailBean.1
        @Override // android.os.Parcelable.Creator
        public final /* synthetic */ CrashDetailBean createFromParcel(Parcel parcel) {
            return new CrashDetailBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final /* bridge */ /* synthetic */ CrashDetailBean[] newArray(int i) {
            return new CrashDetailBean[i];
        }
    };

    /* renamed from: A */
    public String f18166A;

    /* renamed from: B */
    public String f18167B;

    /* renamed from: C */
    public long f18168C;

    /* renamed from: D */
    public long f18169D;

    /* renamed from: E */
    public long f18170E;

    /* renamed from: F */
    public long f18171F;

    /* renamed from: G */
    public long f18172G;

    /* renamed from: H */
    public long f18173H;

    /* renamed from: I */
    public String f18174I;

    /* renamed from: J */
    public String f18175J;

    /* renamed from: K */
    public String f18176K;

    /* renamed from: L */
    public String f18177L;

    /* renamed from: M */
    public long f18178M;

    /* renamed from: N */
    public boolean f18179N;

    /* renamed from: O */
    public Map<String, String> f18180O;

    /* renamed from: P */
    public Map<String, String> f18181P;

    /* renamed from: Q */
    public int f18182Q;

    /* renamed from: R */
    public int f18183R;

    /* renamed from: S */
    public Map<String, String> f18184S;

    /* renamed from: T */
    public Map<String, String> f18185T;

    /* renamed from: U */
    public byte[] f18186U;

    /* renamed from: V */
    public String f18187V;

    /* renamed from: W */
    public String f18188W;

    /* renamed from: X */
    private String f18189X;

    /* renamed from: a */
    public long f18190a;

    /* renamed from: b */
    public int f18191b;

    /* renamed from: c */
    public String f18192c;

    /* renamed from: d */
    public boolean f18193d;

    /* renamed from: e */
    public String f18194e;

    /* renamed from: f */
    public String f18195f;

    /* renamed from: g */
    public String f18196g;

    /* renamed from: h */
    public Map<String, PlugInBean> f18197h;

    /* renamed from: i */
    public Map<String, PlugInBean> f18198i;

    /* renamed from: j */
    public boolean f18199j;

    /* renamed from: k */
    public boolean f18200k;

    /* renamed from: l */
    public int f18201l;

    /* renamed from: m */
    public String f18202m;

    /* renamed from: n */
    public String f18203n;

    /* renamed from: o */
    public String f18204o;

    /* renamed from: p */
    public String f18205p;

    /* renamed from: q */
    public String f18206q;

    /* renamed from: r */
    public long f18207r;

    /* renamed from: s */
    public String f18208s;

    /* renamed from: t */
    public int f18209t;

    /* renamed from: u */
    public String f18210u;

    /* renamed from: v */
    public String f18211v;

    /* renamed from: w */
    public String f18212w;

    /* renamed from: x */
    public String f18213x;

    /* renamed from: y */
    public byte[] f18214y;

    /* renamed from: z */
    public Map<String, String> f18215z;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(CrashDetailBean crashDetailBean) {
        int i;
        CrashDetailBean crashDetailBean2 = crashDetailBean;
        if (crashDetailBean2 == null || this.f18207r - crashDetailBean2.f18207r > 0) {
            return 1;
        }
        return i < 0 ? -1 : 0;
    }

    public CrashDetailBean() {
        this.f18190a = -1L;
        this.f18191b = 0;
        this.f18192c = UUID.randomUUID().toString();
        this.f18193d = false;
        this.f18194e = "";
        this.f18195f = "";
        this.f18196g = "";
        this.f18197h = null;
        this.f18198i = null;
        this.f18199j = false;
        this.f18200k = false;
        this.f18201l = 0;
        this.f18202m = "";
        this.f18203n = "";
        this.f18204o = "";
        this.f18205p = "";
        this.f18206q = "";
        this.f18207r = -1L;
        this.f18208s = null;
        this.f18209t = 0;
        this.f18210u = "";
        this.f18211v = "";
        this.f18212w = null;
        this.f18213x = null;
        this.f18214y = null;
        this.f18215z = null;
        this.f18166A = "";
        this.f18167B = "";
        this.f18168C = -1L;
        this.f18169D = -1L;
        this.f18170E = -1L;
        this.f18171F = -1L;
        this.f18172G = -1L;
        this.f18173H = -1L;
        this.f18174I = "";
        this.f18189X = "";
        this.f18175J = "";
        this.f18176K = "";
        this.f18177L = "";
        this.f18178M = -1L;
        this.f18179N = false;
        this.f18180O = null;
        this.f18181P = null;
        this.f18182Q = -1;
        this.f18183R = -1;
        this.f18184S = null;
        this.f18185T = null;
        this.f18186U = null;
        this.f18187V = null;
        this.f18188W = null;
    }

    public CrashDetailBean(Parcel parcel) {
        this.f18190a = -1L;
        this.f18191b = 0;
        this.f18192c = UUID.randomUUID().toString();
        this.f18193d = false;
        this.f18194e = "";
        this.f18195f = "";
        this.f18196g = "";
        this.f18197h = null;
        this.f18198i = null;
        this.f18199j = false;
        this.f18200k = false;
        this.f18201l = 0;
        this.f18202m = "";
        this.f18203n = "";
        this.f18204o = "";
        this.f18205p = "";
        this.f18206q = "";
        this.f18207r = -1L;
        this.f18208s = null;
        this.f18209t = 0;
        this.f18210u = "";
        this.f18211v = "";
        this.f18212w = null;
        this.f18213x = null;
        this.f18214y = null;
        this.f18215z = null;
        this.f18166A = "";
        this.f18167B = "";
        this.f18168C = -1L;
        this.f18169D = -1L;
        this.f18170E = -1L;
        this.f18171F = -1L;
        this.f18172G = -1L;
        this.f18173H = -1L;
        this.f18174I = "";
        this.f18189X = "";
        this.f18175J = "";
        this.f18176K = "";
        this.f18177L = "";
        this.f18178M = -1L;
        this.f18179N = false;
        this.f18180O = null;
        this.f18181P = null;
        this.f18182Q = -1;
        this.f18183R = -1;
        this.f18184S = null;
        this.f18185T = null;
        this.f18186U = null;
        this.f18187V = null;
        this.f18188W = null;
        this.f18191b = parcel.readInt();
        this.f18192c = parcel.readString();
        boolean z = true;
        this.f18193d = parcel.readByte() == 1;
        this.f18194e = parcel.readString();
        this.f18195f = parcel.readString();
        this.f18196g = parcel.readString();
        this.f18199j = parcel.readByte() == 1;
        this.f18200k = parcel.readByte() == 1;
        this.f18201l = parcel.readInt();
        this.f18202m = parcel.readString();
        this.f18203n = parcel.readString();
        this.f18204o = parcel.readString();
        this.f18205p = parcel.readString();
        this.f18206q = parcel.readString();
        this.f18207r = parcel.readLong();
        this.f18208s = parcel.readString();
        this.f18209t = parcel.readInt();
        this.f18210u = parcel.readString();
        this.f18211v = parcel.readString();
        this.f18212w = parcel.readString();
        this.f18215z = C3975z.m5816b(parcel);
        this.f18166A = parcel.readString();
        this.f18167B = parcel.readString();
        this.f18168C = parcel.readLong();
        this.f18169D = parcel.readLong();
        this.f18170E = parcel.readLong();
        this.f18171F = parcel.readLong();
        this.f18172G = parcel.readLong();
        this.f18173H = parcel.readLong();
        this.f18174I = parcel.readString();
        this.f18189X = parcel.readString();
        this.f18175J = parcel.readString();
        this.f18176K = parcel.readString();
        this.f18177L = parcel.readString();
        this.f18178M = parcel.readLong();
        this.f18179N = parcel.readByte() != 1 ? false : z;
        this.f18180O = C3975z.m5816b(parcel);
        this.f18197h = C3975z.m5838a(parcel);
        this.f18198i = C3975z.m5838a(parcel);
        this.f18182Q = parcel.readInt();
        this.f18183R = parcel.readInt();
        this.f18184S = C3975z.m5816b(parcel);
        this.f18185T = C3975z.m5816b(parcel);
        this.f18186U = parcel.createByteArray();
        this.f18214y = parcel.createByteArray();
        this.f18187V = parcel.readString();
        this.f18188W = parcel.readString();
        this.f18213x = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f18191b);
        parcel.writeString(this.f18192c);
        parcel.writeByte(this.f18193d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f18194e);
        parcel.writeString(this.f18195f);
        parcel.writeString(this.f18196g);
        parcel.writeByte(this.f18199j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f18200k ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f18201l);
        parcel.writeString(this.f18202m);
        parcel.writeString(this.f18203n);
        parcel.writeString(this.f18204o);
        parcel.writeString(this.f18205p);
        parcel.writeString(this.f18206q);
        parcel.writeLong(this.f18207r);
        parcel.writeString(this.f18208s);
        parcel.writeInt(this.f18209t);
        parcel.writeString(this.f18210u);
        parcel.writeString(this.f18211v);
        parcel.writeString(this.f18212w);
        C3975z.m5815b(parcel, this.f18215z);
        parcel.writeString(this.f18166A);
        parcel.writeString(this.f18167B);
        parcel.writeLong(this.f18168C);
        parcel.writeLong(this.f18169D);
        parcel.writeLong(this.f18170E);
        parcel.writeLong(this.f18171F);
        parcel.writeLong(this.f18172G);
        parcel.writeLong(this.f18173H);
        parcel.writeString(this.f18174I);
        parcel.writeString(this.f18189X);
        parcel.writeString(this.f18175J);
        parcel.writeString(this.f18176K);
        parcel.writeString(this.f18177L);
        parcel.writeLong(this.f18178M);
        parcel.writeByte(this.f18179N ? (byte) 1 : (byte) 0);
        C3975z.m5815b(parcel, this.f18180O);
        C3975z.m5837a(parcel, this.f18197h);
        C3975z.m5837a(parcel, this.f18198i);
        parcel.writeInt(this.f18182Q);
        parcel.writeInt(this.f18183R);
        C3975z.m5815b(parcel, this.f18184S);
        C3975z.m5815b(parcel, this.f18185T);
        parcel.writeByteArray(this.f18186U);
        parcel.writeByteArray(this.f18214y);
        parcel.writeString(this.f18187V);
        parcel.writeString(this.f18188W);
        parcel.writeString(this.f18213x);
    }
}
