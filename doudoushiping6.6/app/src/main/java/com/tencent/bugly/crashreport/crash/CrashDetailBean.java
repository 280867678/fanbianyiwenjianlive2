package com.tencent.bugly.crashreport.crash;

import android.os.Parcel;
import android.os.Parcelable;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import com.tencent.bugly.proguard.C12300z;
import java.util.Map;
import java.util.UUID;

/* loaded from: classes5.dex */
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
    public String f41506A;

    /* renamed from: B */
    public String f41507B;

    /* renamed from: C */
    public long f41508C;

    /* renamed from: D */
    public long f41509D;

    /* renamed from: E */
    public long f41510E;

    /* renamed from: F */
    public long f41511F;

    /* renamed from: G */
    public long f41512G;

    /* renamed from: H */
    public long f41513H;

    /* renamed from: I */
    public String f41514I;

    /* renamed from: J */
    public String f41515J;

    /* renamed from: K */
    public String f41516K;

    /* renamed from: L */
    public String f41517L;

    /* renamed from: M */
    public long f41518M;

    /* renamed from: N */
    public boolean f41519N;

    /* renamed from: O */
    public Map<String, String> f41520O;

    /* renamed from: P */
    public Map<String, String> f41521P;

    /* renamed from: Q */
    public int f41522Q;

    /* renamed from: R */
    public int f41523R;

    /* renamed from: S */
    public Map<String, String> f41524S;

    /* renamed from: T */
    public Map<String, String> f41525T;

    /* renamed from: U */
    public byte[] f41526U;

    /* renamed from: V */
    public String f41527V;

    /* renamed from: W */
    public String f41528W;

    /* renamed from: X */
    private String f41529X;

    /* renamed from: a */
    public long f41530a;

    /* renamed from: b */
    public int f41531b;

    /* renamed from: c */
    public String f41532c;

    /* renamed from: d */
    public boolean f41533d;

    /* renamed from: e */
    public String f41534e;

    /* renamed from: f */
    public String f41535f;

    /* renamed from: g */
    public String f41536g;

    /* renamed from: h */
    public Map<String, PlugInBean> f41537h;

    /* renamed from: i */
    public Map<String, PlugInBean> f41538i;

    /* renamed from: j */
    public boolean f41539j;

    /* renamed from: k */
    public boolean f41540k;

    /* renamed from: l */
    public int f41541l;

    /* renamed from: m */
    public String f41542m;

    /* renamed from: n */
    public String f41543n;

    /* renamed from: o */
    public String f41544o;

    /* renamed from: p */
    public String f41545p;

    /* renamed from: q */
    public String f41546q;

    /* renamed from: r */
    public long f41547r;

    /* renamed from: s */
    public String f41548s;

    /* renamed from: t */
    public int f41549t;

    /* renamed from: u */
    public String f41550u;

    /* renamed from: v */
    public String f41551v;

    /* renamed from: w */
    public String f41552w;

    /* renamed from: x */
    public String f41553x;

    /* renamed from: y */
    public byte[] f41554y;

    /* renamed from: z */
    public Map<String, String> f41555z;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(CrashDetailBean crashDetailBean) {
        CrashDetailBean crashDetailBean2 = crashDetailBean;
        if (crashDetailBean2 == null) {
            return 1;
        }
        long j = this.f41547r - crashDetailBean2.f41547r;
        if (j <= 0) {
            return j < 0 ? -1 : 0;
        }
        return 1;
    }

    public CrashDetailBean() {
        this.f41530a = -1L;
        this.f41531b = 0;
        this.f41532c = UUID.randomUUID().toString();
        this.f41533d = false;
        this.f41534e = "";
        this.f41535f = "";
        this.f41536g = "";
        this.f41537h = null;
        this.f41538i = null;
        this.f41539j = false;
        this.f41540k = false;
        this.f41541l = 0;
        this.f41542m = "";
        this.f41543n = "";
        this.f41544o = "";
        this.f41545p = "";
        this.f41546q = "";
        this.f41547r = -1L;
        this.f41548s = null;
        this.f41549t = 0;
        this.f41550u = "";
        this.f41551v = "";
        this.f41552w = null;
        this.f41553x = null;
        this.f41554y = null;
        this.f41555z = null;
        this.f41506A = "";
        this.f41507B = "";
        this.f41508C = -1L;
        this.f41509D = -1L;
        this.f41510E = -1L;
        this.f41511F = -1L;
        this.f41512G = -1L;
        this.f41513H = -1L;
        this.f41514I = "";
        this.f41529X = "";
        this.f41515J = "";
        this.f41516K = "";
        this.f41517L = "";
        this.f41518M = -1L;
        this.f41519N = false;
        this.f41520O = null;
        this.f41521P = null;
        this.f41522Q = -1;
        this.f41523R = -1;
        this.f41524S = null;
        this.f41525T = null;
        this.f41526U = null;
        this.f41527V = null;
        this.f41528W = null;
    }

    public CrashDetailBean(Parcel parcel) {
        this.f41530a = -1L;
        this.f41531b = 0;
        this.f41532c = UUID.randomUUID().toString();
        this.f41533d = false;
        this.f41534e = "";
        this.f41535f = "";
        this.f41536g = "";
        this.f41537h = null;
        this.f41538i = null;
        this.f41539j = false;
        this.f41540k = false;
        this.f41541l = 0;
        this.f41542m = "";
        this.f41543n = "";
        this.f41544o = "";
        this.f41545p = "";
        this.f41546q = "";
        this.f41547r = -1L;
        this.f41548s = null;
        this.f41549t = 0;
        this.f41550u = "";
        this.f41551v = "";
        this.f41552w = null;
        this.f41553x = null;
        this.f41554y = null;
        this.f41555z = null;
        this.f41506A = "";
        this.f41507B = "";
        this.f41508C = -1L;
        this.f41509D = -1L;
        this.f41510E = -1L;
        this.f41511F = -1L;
        this.f41512G = -1L;
        this.f41513H = -1L;
        this.f41514I = "";
        this.f41529X = "";
        this.f41515J = "";
        this.f41516K = "";
        this.f41517L = "";
        this.f41518M = -1L;
        this.f41519N = false;
        this.f41520O = null;
        this.f41521P = null;
        this.f41522Q = -1;
        this.f41523R = -1;
        this.f41524S = null;
        this.f41525T = null;
        this.f41526U = null;
        this.f41527V = null;
        this.f41528W = null;
        this.f41531b = parcel.readInt();
        this.f41532c = parcel.readString();
        boolean z = true;
        this.f41533d = parcel.readByte() == 1;
        this.f41534e = parcel.readString();
        this.f41535f = parcel.readString();
        this.f41536g = parcel.readString();
        this.f41539j = parcel.readByte() == 1;
        this.f41540k = parcel.readByte() == 1;
        this.f41541l = parcel.readInt();
        this.f41542m = parcel.readString();
        this.f41543n = parcel.readString();
        this.f41544o = parcel.readString();
        this.f41545p = parcel.readString();
        this.f41546q = parcel.readString();
        this.f41547r = parcel.readLong();
        this.f41548s = parcel.readString();
        this.f41549t = parcel.readInt();
        this.f41550u = parcel.readString();
        this.f41551v = parcel.readString();
        this.f41552w = parcel.readString();
        this.f41555z = C12300z.m30517b(parcel);
        this.f41506A = parcel.readString();
        this.f41507B = parcel.readString();
        this.f41508C = parcel.readLong();
        this.f41509D = parcel.readLong();
        this.f41510E = parcel.readLong();
        this.f41511F = parcel.readLong();
        this.f41512G = parcel.readLong();
        this.f41513H = parcel.readLong();
        this.f41514I = parcel.readString();
        this.f41529X = parcel.readString();
        this.f41515J = parcel.readString();
        this.f41516K = parcel.readString();
        this.f41517L = parcel.readString();
        this.f41518M = parcel.readLong();
        this.f41519N = parcel.readByte() != 1 ? false : z;
        this.f41520O = C12300z.m30517b(parcel);
        this.f41537h = C12300z.m30542a(parcel);
        this.f41538i = C12300z.m30542a(parcel);
        this.f41522Q = parcel.readInt();
        this.f41523R = parcel.readInt();
        this.f41524S = C12300z.m30517b(parcel);
        this.f41525T = C12300z.m30517b(parcel);
        this.f41526U = parcel.createByteArray();
        this.f41554y = parcel.createByteArray();
        this.f41527V = parcel.readString();
        this.f41528W = parcel.readString();
        this.f41553x = parcel.readString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f41531b);
        parcel.writeString(this.f41532c);
        parcel.writeByte(this.f41533d ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f41534e);
        parcel.writeString(this.f41535f);
        parcel.writeString(this.f41536g);
        parcel.writeByte(this.f41539j ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.f41540k ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f41541l);
        parcel.writeString(this.f41542m);
        parcel.writeString(this.f41543n);
        parcel.writeString(this.f41544o);
        parcel.writeString(this.f41545p);
        parcel.writeString(this.f41546q);
        parcel.writeLong(this.f41547r);
        parcel.writeString(this.f41548s);
        parcel.writeInt(this.f41549t);
        parcel.writeString(this.f41550u);
        parcel.writeString(this.f41551v);
        parcel.writeString(this.f41552w);
        C12300z.m30516b(parcel, this.f41555z);
        parcel.writeString(this.f41506A);
        parcel.writeString(this.f41507B);
        parcel.writeLong(this.f41508C);
        parcel.writeLong(this.f41509D);
        parcel.writeLong(this.f41510E);
        parcel.writeLong(this.f41511F);
        parcel.writeLong(this.f41512G);
        parcel.writeLong(this.f41513H);
        parcel.writeString(this.f41514I);
        parcel.writeString(this.f41529X);
        parcel.writeString(this.f41515J);
        parcel.writeString(this.f41516K);
        parcel.writeString(this.f41517L);
        parcel.writeLong(this.f41518M);
        parcel.writeByte(this.f41519N ? (byte) 1 : (byte) 0);
        C12300z.m30516b(parcel, this.f41520O);
        C12300z.m30541a(parcel, this.f41537h);
        C12300z.m30541a(parcel, this.f41538i);
        parcel.writeInt(this.f41522Q);
        parcel.writeInt(this.f41523R);
        C12300z.m30516b(parcel, this.f41524S);
        C12300z.m30516b(parcel, this.f41525T);
        parcel.writeByteArray(this.f41526U);
        parcel.writeByteArray(this.f41554y);
        parcel.writeString(this.f41527V);
        parcel.writeString(this.f41528W);
        parcel.writeString(this.f41553x);
    }
}
