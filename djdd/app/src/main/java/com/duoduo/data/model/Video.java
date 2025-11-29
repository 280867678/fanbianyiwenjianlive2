package com.duoduo.data.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.duoduo.util.k0;
import com.pgl.sys.ces.out.ISdkLite;
import d.e.b.h.j;
import d.e.b.h.r;
import java.util.List;
import java.util.Locale;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class Video implements Parcelable {
    public static final Parcelable.Creator<Video> CREATOR = new a();

    /* renamed from: a  reason: collision with root package name */
    public int f3577a;

    /* renamed from: b  reason: collision with root package name */
    public String f3578b;

    /* renamed from: c  reason: collision with root package name */
    public int f3579c;

    /* renamed from: d  reason: collision with root package name */
    public String f3580d;

    /* renamed from: e  reason: collision with root package name */
    public String f3581e;

    /* renamed from: f  reason: collision with root package name */
    public int f3582f;

    /* renamed from: g  reason: collision with root package name */
    public long f3583g;

    /* renamed from: h  reason: collision with root package name */
    public int f3584h;

    /* renamed from: i  reason: collision with root package name */
    public int f3585i;

    /* renamed from: j  reason: collision with root package name */
    public double f3586j;

    /* renamed from: k  reason: collision with root package name */
    public String f3587k;
    public int l;
    public int m;
    public int n;
    public int o;
    public int p;
    public String q;
    public String r;
    public String s;
    public int t;
    public String u;
    public String v;
    public int w;
    public Object x;
    public int y;

    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<Video> {
        a() {
        }

        /* renamed from: ًًًٌٍٍٍََُِْْٟٖٖٜٟٚٙ٘ٔٚٙٚٚٔٛٞٛٚٙٗٔٙٔٝٔٔٙ  reason: not valid java name and contains not printable characters */
        private static int m2561(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1951493283);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌََُِِِّْْْْٟٟٕٖٚ٘٘ٝٞٗٚٗٔٓٚٙٞٙٝٔٙٙٞٓ  reason: not valid java name and contains not printable characters */
        private static String m2562(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 35920));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 7302));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47684));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Video createFromParcel(Parcel parcel) {
            return new Video(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public Video[] newArray(int i2) {
            return new Video[i2];
        }
    }

    public Video() {
    }

    /* renamed from: ًًٌٌٍٍََُُِِّْْٜٟٟٜٜٗٔٞٗٔٙٛٞٓٚٓٝٔٞٞ٘ٛٞ٘٘  reason: not valid java name and contains not printable characters */
    private static String m2559(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20892));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12409));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62991));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٍََََُِِِّْْٜٜٕٕٟٟٜٖ٘ٛٓٝ٘ٔٛٛٓٓٚ٘ٓٛٛٝٚٗ  reason: not valid java name and contains not printable characters */
    private static int m2560(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 537204959;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public String a() {
        return r.a(this.f3582f);
    }

    public double b() {
        double d2 = this.f3586j;
        if (d2 == 0.0d) {
            return 1.67d;
        }
        return d2;
    }

    public String c() {
        return a(500);
    }

    public String d() {
        return a(300);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String e() {
        String str = this.q;
        if (str != null && str.startsWith(m2559("凴」\uf67bﾏ").intern())) {
            return this.q;
        }
        String str2 = this.q;
        if (str2 == null || !str2.startsWith(m2559("决").intern())) {
            return d.e.b.a.a() + String.format(Locale.CHINA, m2559("决』\uf620ￋ冤ぉ\uf67f\uffd0冹ぉ\uf63cﾛ决").intern(), Integer.valueOf(this.f3577a % 1000)) + this.q;
        }
        return d.e.b.a.a() + this.q;
    }

    public boolean equals(Object obj) {
        return this.f3577a == ((Video) obj).f3577a;
    }

    public String f() {
        return a(150);
    }

    public String g() {
        return v.a(this.f3579c, this.f3581e, 80);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f3577a);
        parcel.writeString(this.f3578b);
        parcel.writeInt(this.f3579c);
        parcel.writeString(this.f3580d);
        parcel.writeString(this.f3581e);
        parcel.writeInt(this.f3582f);
        parcel.writeLong(this.f3583g);
        parcel.writeInt(this.f3584h);
        parcel.writeInt(this.f3585i);
        parcel.writeDouble(this.f3586j);
        parcel.writeString(this.f3587k);
        parcel.writeInt(this.l);
        parcel.writeInt(this.m);
        parcel.writeInt(this.n);
        parcel.writeInt(this.o);
        parcel.writeInt(this.p);
        parcel.writeString(this.q);
        parcel.writeString(this.r);
        parcel.writeString(this.s);
        parcel.writeString(this.u);
        parcel.writeString(this.v);
        parcel.writeInt(this.w);
        parcel.writeInt(this.t);
        parcel.writeInt(this.y);
    }

    protected Video(Parcel parcel) {
        this.f3577a = parcel.readInt();
        this.f3578b = parcel.readString();
        this.f3579c = parcel.readInt();
        this.f3580d = parcel.readString();
        this.f3581e = parcel.readString();
        this.f3582f = parcel.readInt();
        this.f3583g = parcel.readLong();
        this.f3584h = parcel.readInt();
        this.f3585i = parcel.readInt();
        this.f3586j = parcel.readDouble();
        this.f3587k = parcel.readString();
        this.l = parcel.readInt();
        this.m = parcel.readInt();
        this.n = parcel.readInt();
        this.o = parcel.readInt();
        this.p = parcel.readInt();
        this.q = parcel.readString();
        this.r = parcel.readString();
        this.s = parcel.readString();
        this.u = parcel.readString();
        this.v = parcel.readString();
        this.w = parcel.readInt();
        this.t = parcel.readInt();
        this.y = parcel.readInt();
    }

    private String a(int i2) {
        String str = this.r;
        String intern = m2559("决が\uf63fￏ决").intern();
        String intern2 = m2559("决").intern();
        if (str == null || !str.startsWith(m2559("凴」\uf67bﾏ").intern())) {
            String str2 = this.r;
            if (str2 == null || !str2.startsWith(intern2)) {
                return d.e.b.a.a() + String.format(Locale.CHINA, m2559("决』\uf620ﾜ凳』\uf66aﾍ决ぜ\uf63fￌ凸ざ\uf62aﾛ决").intern(), Integer.valueOf(this.f3577a % 1000), Integer.valueOf(i2)) + this.r;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(d.e.b.a.a());
            String str3 = this.r;
            sb.append(k0.c(str3, intern, intern2 + i2 + intern2));
            return sb.toString();
        }
        String str4 = this.r;
        return k0.c(str4, intern, intern2 + i2 + intern2);
    }

    public static List<Video> b(JSONObject jSONObject) {
        try {
            List<Video> a2 = j.a(jSONObject, m2559("凐【\uf67cﾋ").intern(), r.Network);
            if (a2 == null) {
                return null;
            }
            if (a2.size() > 0) {
                return a2;
            }
            return null;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Video a(JSONObject jSONObject) {
        try {
            return r.Network.parse(jSONObject.getJSONObject(m2559("凕」\uf66aﾒ").intern()));
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }
}
