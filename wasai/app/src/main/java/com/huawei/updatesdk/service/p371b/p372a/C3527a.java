package com.huawei.updatesdk.service.p371b.p372a;

import android.os.Parcel;
import android.os.Parcelable;
import com.huawei.updatesdk.p353a.p363b.p368d.p369a.AbstractC3515b;
import java.io.Serializable;

/* renamed from: com.huawei.updatesdk.service.b.a.a */
/* loaded from: classes.dex */
public class C3527a extends AbstractC3515b implements Parcelable, Serializable {
    public static final Parcelable.Creator<C3527a> CREATOR = new Parcelable.Creator<C3527a>() { // from class: com.huawei.updatesdk.service.b.a.a.1
        /* renamed from: a */
        public C3527a createFromParcel(Parcel parcel) {
            return new C3527a(parcel);
        }

        /* renamed from: a */
        public C3527a[] newArray(int i) {
            return new C3527a[i];
        }
    };

    /* renamed from: A */
    private int f16500A;

    /* renamed from: B */
    private int f16501B;

    /* renamed from: C */
    private long f16502C;

    /* renamed from: a */
    private String f16503a;

    /* renamed from: b */
    private String f16504b;

    /* renamed from: c */
    private String f16505c;

    /* renamed from: d */
    private String f16506d;

    /* renamed from: e */
    private String f16507e;

    /* renamed from: f */
    private int f16508f;

    /* renamed from: g */
    private String f16509g;

    /* renamed from: h */
    private String f16510h;

    /* renamed from: i */
    private String f16511i;

    /* renamed from: j */
    private int f16512j;

    /* renamed from: k */
    private long f16513k;

    /* renamed from: l */
    private String f16514l;

    /* renamed from: m */
    private String f16515m;

    /* renamed from: n */
    private int f16516n;

    /* renamed from: o */
    private int f16517o;

    /* renamed from: p */
    private String f16518p;

    /* renamed from: q */
    private String f16519q;

    /* renamed from: r */
    private String f16520r;

    /* renamed from: s */
    private String f16521s;

    /* renamed from: t */
    private int f16522t;

    /* renamed from: u */
    private String f16523u;

    /* renamed from: v */
    private int f16524v;

    /* renamed from: w */
    private int f16525w;

    /* renamed from: x */
    private String f16526x;

    /* renamed from: y */
    private int f16527y;

    /* renamed from: z */
    private String f16528z;

    public C3527a() {
        this.f16512j = 0;
        this.f16522t = 2;
        this.f16524v = 0;
        this.f16525w = 0;
        this.f16527y = 0;
    }

    protected C3527a(Parcel parcel) {
        this.f16512j = 0;
        this.f16522t = 2;
        this.f16524v = 0;
        this.f16525w = 0;
        this.f16527y = 0;
        this.f16503a = parcel.readString();
        this.f16504b = parcel.readString();
        this.f16505c = parcel.readString();
        this.f16506d = parcel.readString();
        this.f16507e = parcel.readString();
        this.f16508f = parcel.readInt();
        this.f16509g = parcel.readString();
        this.f16510h = parcel.readString();
        this.f16511i = parcel.readString();
        this.f16512j = parcel.readInt();
        this.f16513k = parcel.readLong();
        this.f16514l = parcel.readString();
        this.f16515m = parcel.readString();
        this.f16516n = parcel.readInt();
        this.f16517o = parcel.readInt();
        this.f16518p = parcel.readString();
        this.f16519q = parcel.readString();
        this.f16520r = parcel.readString();
        this.f16521s = parcel.readString();
        this.f16522t = parcel.readInt();
        this.f16523u = parcel.readString();
        this.f16524v = parcel.readInt();
        this.f16525w = parcel.readInt();
        this.f16526x = parcel.readString();
        this.f16527y = parcel.readInt();
        this.f16528z = parcel.readString();
        this.f16500A = parcel.readInt();
        this.f16501B = parcel.readInt();
        this.f16502C = parcel.readLong();
    }

    /* renamed from: A */
    public int m7584A() {
        return this.f16527y;
    }

    /* renamed from: B */
    public String m7583B() {
        return this.f16519q;
    }

    /* renamed from: a */
    public void m7582a(String str) {
        this.f16518p = str;
    }

    /* renamed from: b */
    public int m7581b() {
        return this.f16501B;
    }

    /* renamed from: c */
    public long m7580c() {
        return this.f16502C;
    }

    /* renamed from: d */
    public String m7579d() {
        return this.f16528z;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    /* renamed from: e */
    public String m7578e() {
        return this.f16503a;
    }

    /* renamed from: f */
    public String m7577f() {
        return this.f16504b;
    }

    /* renamed from: g */
    public String m7576g() {
        return this.f16505c;
    }

    /* renamed from: h */
    public String m7575h() {
        return this.f16507e;
    }

    /* renamed from: i */
    public int m7574i() {
        return this.f16508f;
    }

    /* renamed from: j */
    public String m7573j() {
        return this.f16509g;
    }

    /* renamed from: k */
    public String m7572k() {
        return this.f16510h;
    }

    /* renamed from: l */
    public String m7571l() {
        return this.f16511i;
    }

    /* renamed from: m */
    public int m7570m() {
        return this.f16512j;
    }

    @Deprecated
    /* renamed from: n */
    public int m7569n() {
        return (int) this.f16513k;
    }

    /* renamed from: o */
    public long m7568o() {
        return this.f16513k;
    }

    /* renamed from: p */
    public String m7567p() {
        return this.f16514l;
    }

    /* renamed from: q */
    public String m7566q() {
        return this.f16515m;
    }

    /* renamed from: r */
    public int m7565r() {
        return this.f16516n;
    }

    /* renamed from: s */
    public int m7564s() {
        return this.f16517o;
    }

    /* renamed from: t */
    public String m7563t() {
        return this.f16518p;
    }

    public String toString() {
        return getClass().getName() + " {\n\tid_: " + m7578e() + "\n\tname_: " + m7577f() + "\n\tpackage_: " + m7576g() + "\n\tversion_: " + m7575h() + "\n\tdiffSize_: " + m7574i() + "\n\tdiffHash_: " + m7573j() + "\n\toldHashCode: " + m7572k() + "\n\thash_: " + m7571l() + "\n\tsameS_: " + m7570m() + "\n\tsize_: " + m7568o() + "\n\treleaseDate_: " + m7567p() + "\n\ticon_: " + m7566q() + "\n\toldVersionCode_: " + m7565r() + "\n\tversionCode_: " + m7564s() + "\n\tdownurl_: " + m7563t() + "\n\tnewFeatures_: " + m7562u() + "\n\treleaseDateDesc_: " + m7561v() + "\n\tstate_: " + m7560w() + "\n\tdetailId_: " + m7559x() + "\n\tfullDownUrl_: " + m7579d() + "\n\tisCompulsoryUpdate_: " + m7558y() + "\n\tnotRcmReason_: " + m7557z() + "\n\tdevType_: " + m7584A() + "\n}";
    }

    /* renamed from: u */
    public String m7562u() {
        return this.f16520r;
    }

    /* renamed from: v */
    public String m7561v() {
        return this.f16521s;
    }

    /* renamed from: w */
    public int m7560w() {
        return this.f16522t;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f16503a);
        parcel.writeString(this.f16504b);
        parcel.writeString(this.f16505c);
        parcel.writeString(this.f16506d);
        parcel.writeString(this.f16507e);
        parcel.writeInt(this.f16508f);
        parcel.writeString(this.f16509g);
        parcel.writeString(this.f16510h);
        parcel.writeString(this.f16511i);
        parcel.writeInt(this.f16512j);
        parcel.writeLong(this.f16513k);
        parcel.writeString(this.f16514l);
        parcel.writeString(this.f16515m);
        parcel.writeInt(this.f16516n);
        parcel.writeInt(this.f16517o);
        parcel.writeString(this.f16518p);
        parcel.writeString(this.f16519q);
        parcel.writeString(this.f16520r);
        parcel.writeString(this.f16521s);
        parcel.writeInt(this.f16522t);
        parcel.writeString(this.f16523u);
        parcel.writeInt(this.f16524v);
        parcel.writeInt(this.f16525w);
        parcel.writeString(this.f16526x);
        parcel.writeInt(this.f16527y);
        parcel.writeString(this.f16528z);
        parcel.writeInt(this.f16500A);
        parcel.writeInt(this.f16501B);
        parcel.writeLong(this.f16502C);
    }

    /* renamed from: x */
    public String m7559x() {
        return this.f16523u;
    }

    /* renamed from: y */
    public int m7558y() {
        return this.f16525w;
    }

    /* renamed from: z */
    public String m7557z() {
        return this.f16526x;
    }
}
