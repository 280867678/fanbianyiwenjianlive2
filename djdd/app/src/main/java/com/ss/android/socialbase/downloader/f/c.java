package com.ss.android.socialbase.downloader.f;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteStatement;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.k;
import d.k.a.d.a.b.g;
import d.k.a.d.a.b.i;
import d.k.a.d.a.b.j;
import d.k.a.d.a.d.f;
import d.k.a.d.a.i.d;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: DownloadInfo.java */
/* loaded from: classes.dex */
public class c implements Parcelable {
    public static final Parcelable.Creator<c> CREATOR = new a();
    private String A;
    private int B;
    private j C;
    private boolean D;
    private d.k.a.d.a.b.a E;
    private boolean F;
    private boolean G;
    private boolean H;
    private String I;
    private int J;
    private int K;
    private int L;
    private AtomicLong M;
    private long N;
    private AtomicInteger O;
    private boolean P;
    private boolean Q;
    private long R;
    private boolean S;
    private boolean T;
    private long U;
    private StringBuffer V;
    private int W;
    private boolean X;
    private boolean Y;
    private boolean Z;

    /* renamed from: a  reason: collision with root package name */
    private int f5940a;
    private List<String> a0;

    /* renamed from: b  reason: collision with root package name */
    private String f5941b;
    private d.k.a.d.a.b.b b0;

    /* renamed from: c  reason: collision with root package name */
    private String f5942c;
    private boolean c0;

    /* renamed from: d  reason: collision with root package name */
    private String f5943d;
    private g d0;

    /* renamed from: e  reason: collision with root package name */
    private String f5944e;
    private String e0;

    /* renamed from: f  reason: collision with root package name */
    private String f5945f;
    private int f0;

    /* renamed from: g  reason: collision with root package name */
    private boolean f5946g;
    private String g0;

    /* renamed from: h  reason: collision with root package name */
    private String f5947h;
    private AtomicLong h0;

    /* renamed from: i  reason: collision with root package name */
    private List<e> f5948i;
    private volatile boolean i0;

    /* renamed from: j  reason: collision with root package name */
    private int f5949j;
    private volatile List<f> j0;

    /* renamed from: k  reason: collision with root package name */
    private String[] f5950k;
    private boolean k0;
    private int[] l;
    private boolean l0;
    private int m;
    private boolean m0;
    private boolean n;
    private boolean o;
    private int p;
    private int q;
    private List<String> r;
    private boolean s;
    private String t;
    private boolean u;
    private String v;
    private String w;
    private boolean x;
    private boolean y;
    private boolean z;

    /* compiled from: DownloadInfo.java */
    /* loaded from: classes.dex */
    static class a implements Parcelable.Creator<c> {
        a() {
        }

        /* renamed from: ًًًٍََُُِِّْْٕٟٜٜٖٟٕٔٝٔٙٛٙٝٙٓ٘ٗٗٙٛٞٓ٘ٙٙٙ  reason: not valid java name and contains not printable characters */
        private static String m5066(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 32465));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 65234));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58600));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍََُُِٕٟٟٜٕٖٖٕٜٖٗٗ٘ٝٓ٘ٝٞٗٞٛ٘ٙ٘٘ٔٔٔٝٔٚ  reason: not valid java name and contains not printable characters */
        private static int m5067(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-41543399);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: a */
        public c createFromParcel(Parcel parcel) {
            return new c(parcel);
        }

        /* renamed from: a */
        public c[] newArray(int i2) {
            return new c[i2];
        }
    }

    /* compiled from: DownloadInfo.java */
    /* loaded from: classes.dex */
    public static class b {
        private boolean A;
        private boolean B;
        private boolean C;
        private boolean E;
        private boolean F;
        private boolean H;

        /* renamed from: a  reason: collision with root package name */
        private String f5951a;

        /* renamed from: b  reason: collision with root package name */
        private String f5952b;

        /* renamed from: c  reason: collision with root package name */
        private String f5953c;

        /* renamed from: d  reason: collision with root package name */
        private String f5954d;

        /* renamed from: e  reason: collision with root package name */
        private String f5955e;

        /* renamed from: f  reason: collision with root package name */
        private boolean f5956f;

        /* renamed from: g  reason: collision with root package name */
        private String f5957g;

        /* renamed from: h  reason: collision with root package name */
        private List<e> f5958h;

        /* renamed from: i  reason: collision with root package name */
        private int f5959i;

        /* renamed from: j  reason: collision with root package name */
        private String[] f5960j;

        /* renamed from: k  reason: collision with root package name */
        private int[] f5961k;
        private int l;
        private boolean m;
        private int o;
        private int p;
        private List<String> q;
        private boolean r;
        private String s;
        private boolean t;
        private boolean u;
        private boolean v;
        private boolean w;
        private boolean x;
        private String y;
        private String z;
        private boolean n = true;
        private g D = g.ENQUEUE_NONE;
        private boolean G = true;

        public b() {
        }

        /* renamed from: ًٌٍٍَُُُِِّّْْْٖٖٕٖٟٖٟٜٗٗٝٞ٘ٝٛ٘ٝٚٝ٘ٓٗٝٛٙ  reason: not valid java name and contains not printable characters */
        private static int m5068(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1607321109;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍَِّّْْْْٕٟٕٕٕٜٜٕٕ٘ٞٔٚٛٙ٘ٙٛ٘ٔٛٙٞٗٗٔٛٛٙٛ  reason: not valid java name and contains not printable characters */
        private static String m5069(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1752));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19590));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 50740));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public b a(String str) {
            this.f5951a = str;
            return this;
        }

        public b b(String str) {
            this.f5952b = str;
            return this;
        }

        public b c(String str) {
            this.f5953c = str;
            return this;
        }

        public b d(String str) {
            this.f5954d = str;
            return this;
        }

        public b e(String str) {
            this.f5957g = str;
            return this;
        }

        public b f(String str) {
            this.s = str;
            return this;
        }

        public b g(boolean z) {
            this.w = z;
            return this;
        }

        public b h(boolean z) {
            this.x = z;
            return this;
        }

        public b i(boolean z) {
            this.A = z;
            return this;
        }

        public b j(boolean z) {
            this.B = z;
            return this;
        }

        public b k(boolean z) {
            this.C = z;
            return this;
        }

        public b l(boolean z) {
            this.E = z;
            return this;
        }

        public b a(boolean z) {
            this.f5956f = z;
            return this;
        }

        public b b(boolean z) {
            this.m = z;
            return this;
        }

        public b c(int i2) {
            this.p = i2;
            return this;
        }

        public b d(boolean z) {
            this.r = z;
            return this;
        }

        public b e(boolean z) {
            this.u = z;
            return this;
        }

        public b f(boolean z) {
            this.v = z;
            return this;
        }

        public b g(String str) {
            this.y = str;
            return this;
        }

        public b h(String str) {
            this.z = str;
            return this;
        }

        public b a(List<e> list) {
            this.f5958h = list;
            return this;
        }

        public b b(int i2) {
            this.o = i2;
            return this;
        }

        public b c(boolean z) {
            this.t = z;
            return this;
        }

        public b(String str) {
            this.f5953c = str;
        }

        public b a(int i2) {
            this.l = i2;
            return this;
        }

        public b a(g gVar) {
            this.D = gVar;
            return this;
        }

        public c a() {
            return new c(this, null);
        }
    }

    /* synthetic */ c(b bVar, a aVar) {
        this(bVar);
    }

    private void K0() {
        List<String> list = this.a0;
        if (list != null) {
            if (list.size() > 1) {
                List<String> list2 = this.r;
                if (list2 == null) {
                    this.r = new ArrayList();
                } else {
                    list2.clear();
                }
                this.S = false;
                this.J = 0;
                for (int i2 = 1; i2 < this.a0.size(); i2++) {
                    this.r.add(this.a0.get(i2));
                }
            }
        }
    }

    private void g(int i2) {
        if (i2 == g.ENQUEUE_HEAD.ordinal()) {
            this.d0 = g.ENQUEUE_HEAD;
        } else if (i2 == g.ENQUEUE_TAIL.ordinal()) {
            this.d0 = g.ENQUEUE_TAIL;
        } else {
            this.d0 = g.ENQUEUE_NONE;
        }
    }

    private void h(int i2) {
        if (i2 == j.DELAY_RETRY_WAITING.ordinal()) {
            this.C = j.DELAY_RETRY_WAITING;
        } else if (i2 == j.DELAY_RETRY_DOWNLOADING.ordinal()) {
            this.C = j.DELAY_RETRY_DOWNLOADING;
        } else if (i2 == j.DELAY_RETRY_DOWNLOADED.ordinal()) {
            this.C = j.DELAY_RETRY_DOWNLOADED;
        } else {
            this.C = j.DELAY_RETRY_NONE;
        }
    }

    /* renamed from: ًًًًٍٍَََُُِِّْْٖٖٖٕٜٜٙٝ٘٘ٔ٘ٝٝٙٞ٘ٗٗٚٙٙٞٛ  reason: not valid java name and contains not printable characters */
    private static String m5064(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13648));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 25314));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 9892));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٍٍٍٍََِِّّْْْْٜٖٕٖٖٖٛٞ٘ٗٝٓٓٓٗٗٗٗٗٙٓٞ٘  reason: not valid java name and contains not printable characters */
    private static int m5065(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1716021073;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public boolean A() {
        long j2 = this.h0.get();
        return j2 == 0 || SystemClock.uptimeMillis() - j2 > 20;
    }

    public int A0() {
        AtomicInteger atomicInteger = this.O;
        if (atomicInteger == null) {
            return 0;
        }
        int i2 = atomicInteger.get();
        if (i2 == -5) {
            return -2;
        }
        return i2;
    }

    public void B() {
        a(0L, true);
        this.N = 0L;
        this.L = 1;
        this.R = 0L;
    }

    public g B0() {
        return this.d0;
    }

    public boolean C() {
        if (g0()) {
            return false;
        }
        File file = new File(v0(), w0());
        boolean exists = file.exists();
        boolean isDirectory = file.isDirectory();
        if (exists && !isDirectory) {
            long length = file.length();
            long q = q();
            if (length > 0 && q > 0) {
                long j2 = this.N;
                if (j2 > 0 && this.L > 0 && length >= q && length <= j2 && q < j2) {
                    return true;
                }
            }
        }
        return false;
    }

    public int C0() {
        return this.J;
    }

    public boolean D() {
        k p;
        if (this.L > 1 && (p = com.ss.android.socialbase.downloader.downloader.b.p()) != null) {
            List<com.ss.android.socialbase.downloader.f.b> i2 = p.i(q0());
            if (i2 == null || i2.size() != this.L) {
                return false;
            }
            long j2 = 0;
            for (com.ss.android.socialbase.downloader.f.b bVar : i2) {
                if (bVar != null) {
                    j2 += bVar.p();
                }
            }
            if (j2 != q()) {
                a(j2);
            }
        }
        return true;
    }

    public boolean D0() {
        return this.T;
    }

    public synchronized boolean E() {
        return this.i0;
    }

    public boolean E0() {
        return this.X;
    }

    public boolean F() {
        if (!C()) {
            return false;
        }
        return D();
    }

    public boolean F0() {
        return this.Z;
    }

    public boolean G() {
        if (this.P && !TextUtils.isEmpty(v0()) && !TextUtils.isEmpty(w0())) {
            return !new File(v0(), w0()).exists();
        }
        return false;
    }

    public int G0() {
        AtomicInteger atomicInteger = this.O;
        if (atomicInteger != null) {
            return atomicInteger.get();
        }
        return 0;
    }

    public i H() {
        return d.a(u0(), r0(), this.w);
    }

    public boolean H0() {
        return this.f5946g;
    }

    public boolean I() {
        int A0 = A0();
        if (A0 == 4 || A0 == 3 || A0 == -1 || A0 == 5) {
            return true;
        }
        return (A0 == 1 || A0 == 2) && q() > 0;
    }

    public String I0() {
        return this.f5947h;
    }

    public boolean J() {
        return A0() == 0;
    }

    public String J0() {
        return this.v;
    }

    public int K() {
        return this.L;
    }

    public boolean L() {
        return this.u;
    }

    public boolean M() {
        return this.x;
    }

    public int N() {
        return this.B;
    }

    public boolean O() {
        return this.k0;
    }

    public void P() {
        this.k0 = true;
    }

    public j Q() {
        return this.C;
    }

    public d.k.a.d.a.b.a R() {
        return this.E;
    }

    public boolean S() {
        d.k.a.d.a.b.a aVar;
        int A0 = A0();
        return A0 == 7 || this.C == j.DELAY_RETRY_WAITING || A0 == 8 || (aVar = this.E) == d.k.a.d.a.b.a.ASYNC_HANDLE_WAITING || aVar == d.k.a.d.a.b.a.ASYNC_HANDLE_RESTART || this.b0 == d.k.a.d.a.b.b.BYTE_INVALID_RETRY_STATUS_RESTART;
    }

    public void T() {
        d.k.a.d.a.b.a aVar;
        int A0 = A0();
        if (A0 == 7 || this.C == j.DELAY_RETRY_WAITING) {
            a(j.DELAY_RETRY_DOWNLOADING);
        }
        if (A0 == 8 || (aVar = this.E) == d.k.a.d.a.b.a.ASYNC_HANDLE_WAITING || aVar == d.k.a.d.a.b.a.ASYNC_HANDLE_RESTART) {
            a(d.k.a.d.a.b.a.ASYNC_HANDLE_DOWNLOADING);
        }
        if (this.b0 == d.k.a.d.a.b.b.BYTE_INVALID_RETRY_STATUS_RESTART) {
            a(d.k.a.d.a.b.b.BYTE_INVALID_RETRY_STATUS_DOWNLOADING);
        }
    }

    public boolean U() {
        return this.x && A0() != -3 && this.C == j.DELAY_RETRY_WAITING;
    }

    public boolean V() {
        return A0() != -3 && this.E == d.k.a.d.a.b.a.ASYNC_HANDLE_WAITING;
    }

    public long W() {
        return this.R;
    }

    public boolean X() {
        return this.P;
    }

    public boolean Y() {
        return this.Q;
    }

    public boolean Z() {
        return !H0() || d.a(com.ss.android.socialbase.downloader.downloader.b.y());
    }

    public void a(Parcel parcel) {
        this.f5940a = parcel.readInt();
        this.f5941b = parcel.readString();
        this.f5942c = parcel.readString();
        this.f5943d = parcel.readString();
        this.f5944e = parcel.readString();
        this.f5945f = parcel.readString();
        boolean z = true;
        this.f5946g = parcel.readByte() != 0;
        this.f5947h = parcel.readString();
        this.f5948i = parcel.createTypedArrayList(e.CREATOR);
        this.f5949j = parcel.readInt();
        this.f5950k = parcel.createStringArray();
        this.l = parcel.createIntArray();
        this.m = parcel.readInt();
        this.n = parcel.readByte() != 0;
        this.o = parcel.readByte() != 0;
        this.p = parcel.readInt();
        this.q = parcel.readInt();
        this.r = parcel.createStringArrayList();
        this.s = parcel.readByte() != 0;
        this.t = parcel.readString();
        this.u = parcel.readByte() != 0;
        this.v = parcel.readString();
        this.w = parcel.readString();
        this.x = parcel.readByte() != 0;
        this.y = parcel.readByte() != 0;
        this.z = parcel.readByte() != 0;
        this.A = parcel.readString();
        this.B = parcel.readInt();
        h(parcel.readInt());
        this.D = parcel.readByte() != 0;
        this.H = parcel.readByte() != 0;
        this.I = parcel.readString();
        this.J = parcel.readInt();
        this.K = parcel.readInt();
        this.L = parcel.readInt();
        a(parcel.readLong());
        this.N = parcel.readLong();
        a(parcel.readInt());
        this.R = parcel.readLong();
        this.S = parcel.readByte() != 0;
        this.T = parcel.readByte() != 0;
        try {
            if (this.V == null) {
                this.V = new StringBuffer(parcel.readString());
            } else {
                this.V.delete(0, this.V.length()).append(parcel.readString());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        this.X = parcel.readByte() != 0;
        this.Y = parcel.readByte() != 0;
        this.Z = parcel.readByte() != 0;
        this.a0 = parcel.createStringArrayList();
        this.c0 = parcel.readByte() != 0;
        g(parcel.readInt());
        this.F = parcel.readByte() != 0;
        this.f0 = parcel.readInt();
        this.g0 = parcel.readString();
        this.i0 = parcel.readByte() != 0;
        this.k0 = parcel.readByte() != 0;
        this.l0 = parcel.readByte() != 0;
        if (parcel.readByte() == 0) {
            z = false;
        }
        this.m0 = z;
    }

    public boolean a0() {
        return d.k.a.d.a.b.f.a(A0());
    }

    public void b(boolean z) {
        this.Z = z;
    }

    public List<String> b0() {
        return this.r;
    }

    public int c() {
        return this.f5949j;
    }

    public boolean c0() {
        return d.a(this.N);
    }

    public int d() {
        return this.m;
    }

    public boolean d0() {
        return this.o;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<String> e() {
        return this.a0;
    }

    public int e0() {
        return this.p;
    }

    public String f() {
        List<String> list;
        int i2;
        List<String> list2;
        String str = this.f5943d;
        if (A0() == 8 && (list2 = this.a0) != null && !list2.isEmpty() && !this.S) {
            return this.a0.get(0);
        }
        if (this.S && (list = this.r) != null && list.size() > 0 && (i2 = this.J) >= 0 && i2 < this.r.size()) {
            String str2 = this.r.get(this.J);
            return !TextUtils.isEmpty(str2) ? str2 : str;
        } else if (TextUtils.isEmpty(this.f5943d)) {
            return str;
        } else {
            String str3 = this.f5943d;
            String intern = m5064("㔸抖⛐ﾏ㔣").intern();
            return (!str3.startsWith(intern) || !this.u || !this.T) ? str : this.f5943d.replaceFirst(intern, m5064("㔸抖⛐ﾏ").intern());
        }
    }

    public int f0() {
        int i2 = this.q;
        if (i2 < 1000) {
            return 1000;
        }
        return i2;
    }

    public boolean g0() {
        return TextUtils.isEmpty(this.f5943d) || TextUtils.isEmpty(this.f5941b) || TextUtils.isEmpty(this.f5944e);
    }

    public boolean h0() {
        return d.b(this);
    }

    public void i() {
        if (this.U != 0) {
            long uptimeMillis = SystemClock.uptimeMillis() - this.U;
            if (this.R < 0) {
                this.R = 0L;
            }
            if (uptimeMillis > 0) {
                this.R = uptimeMillis;
            }
        }
    }

    public boolean i0() {
        if (this.S) {
            this.J++;
        }
        List<String> list = this.r;
        if (!(list == null || list.size() == 0 || this.J < 0)) {
            while (this.J < this.r.size()) {
                if (!TextUtils.isEmpty(this.r.get(this.J))) {
                    this.S = true;
                    return true;
                }
                this.J++;
            }
        }
        return false;
    }

    public boolean j() {
        return this.D;
    }

    public boolean j0() {
        int i2;
        List<String> list = this.r;
        return list != null && list.size() > 0 && (!this.S || ((i2 = this.J) >= 0 && i2 < this.r.size()));
    }

    public boolean k() {
        return this.c0;
    }

    public boolean k0() {
        return !TextUtils.isEmpty(this.f5943d) && this.f5943d.startsWith(m5064("㔸抖⛐ﾏ㔣").intern()) && this.u && !this.T;
    }

    public boolean l() {
        return this.F;
    }

    public void l0() {
        this.h0.set(SystemClock.uptimeMillis());
    }

    public boolean m() {
        return this.G;
    }

    public String m0() {
        return this.e0;
    }

    public boolean n() {
        return this.l0;
    }

    public String n0() {
        StringBuffer stringBuffer = this.V;
        return (stringBuffer == null || stringBuffer.length() == 0) ? "" : this.V.toString();
    }

    public boolean o() {
        return this.m0;
    }

    public ContentValues o0() {
        ContentValues contentValues = new ContentValues();
        contentValues.put(m5064("㔏抋⛀").intern(), Integer.valueOf(this.f5940a));
        contentValues.put(m5064("㔥抐⛈").intern(), this.f5943d);
        contentValues.put(m5064("㔣抃⛒ﾚ㔀抃⛐ﾗ").intern(), this.f5944e);
        contentValues.put(m5064("㔤抇⛉ﾏ㔀抃⛐ﾗ").intern(), this.f5945f);
        contentValues.put(m5064("㔾抃⛉ﾚ").intern(), this.f5941b);
        contentValues.put(m5064("㔳把⛑ﾑ㔻抡⛋ﾊ㔾抖").intern(), Integer.valueOf(this.L));
        contentValues.put(m5064("㔣抖⛅ﾋ㔥抑").intern(), Integer.valueOf(A0()));
        contentValues.put(m5064("㔳抗⛖ﾽ㔩抖⛁ﾌ").intern(), Long.valueOf(q()));
        contentValues.put(m5064("㔤抍⛐ﾞ㔼抠⛝ﾋ㔵抑").intern(), Long.valueOf(this.N));
        contentValues.put(m5064("㔵抶⛅ﾘ").intern(), this.A);
        contentValues.put(m5064("㔿抌⛈ﾆ㔇抋⛂ﾖ").intern(), Integer.valueOf(this.f5946g ? 1 : 0));
        contentValues.put(m5064("㔶抍⛖ﾜ㔵").intern(), Integer.valueOf(this.n ? 1 : 0));
        contentValues.put(m5064("㔢抇⛐ﾍ㔩抡⛋ﾊ㔾抖").intern(), Integer.valueOf(this.m));
        contentValues.put(m5064("㔵抚⛐ﾍ㔱").intern(), this.f5947h);
        contentValues.put(m5064("㔽抋⛉ﾚ㔄抛⛔ﾚ").intern(), this.t);
        contentValues.put(m5064("㔤抋⛐ﾓ㔵").intern(), this.f5942c);
        contentValues.put(m5064("㔾抍⛐ﾖ㔶抋⛇ﾞ㔤抋⛋ﾑ㔕抌⛅ﾝ㔼抇").intern(), Integer.valueOf(this.s ? 1 : 0));
        contentValues.put(m5064("㔾抍⛐ﾖ㔶抋⛇ﾞ㔤抋⛋ﾑ㔆抋⛗ﾖ㔲抋⛈ﾖ㔤抛").intern(), Integer.valueOf(this.K));
        contentValues.put(m5064("㔹抑⛢ﾖ㔢抑⛐ﾻ㔿投⛊ﾓ㔿抃⛀").intern(), Integer.valueOf(this.P ? 1 : 0));
        contentValues.put(m5064("㔹抑⛢ﾖ㔢抑⛐ﾬ㔥抁⛇ﾚ㔣抑").intern(), Integer.valueOf(this.Q ? 1 : 0));
        contentValues.put(m5064("㔾抇⛁ﾛ㔘抖⛐ﾏ㔣抶⛋ﾷ㔤抖⛔ﾭ㔵抖⛖ﾆ").intern(), Integer.valueOf(this.u ? 1 : 0));
        contentValues.put(m5064("㔴抍⛓ﾑ㔼抍⛅ﾛ㔄抋⛉ﾚ").intern(), Long.valueOf(this.R));
        contentValues.put(m5064("㔠抃⛇ﾔ㔱抅⛁ﾱ㔱抏⛁").intern(), this.v);
        contentValues.put(m5064("㔽抆⚑").intern(), this.w);
        contentValues.put(m5064("㔢抇⛐ﾍ㔩抦⛁ﾓ㔱抛").intern(), Integer.valueOf(this.x ? 1 : 0));
        contentValues.put(m5064("㔳抗⛖ﾭ㔵抖⛖ﾆ㔄抋⛉ﾚ").intern(), Integer.valueOf(this.B));
        contentValues.put(m5064("㔢抇⛐ﾍ㔩抦⛁ﾓ㔱抛⛷ﾋ㔱抖⛑ﾌ").intern(), Integer.valueOf(this.C.ordinal()));
        contentValues.put(m5064("㔴抇⛂ﾞ㔥抎⛐ﾷ㔤抖⛔ﾬ㔵抐⛒ﾖ㔳抇⛦ﾞ㔳抉⛱ﾏ").intern(), Integer.valueOf(this.y ? 1 : 0));
        contentValues.put(m5064("㔳把⛑ﾑ㔻抰⛑ﾑ㔾抃⛆ﾓ㔵抰⛁ﾊ㔣抇").intern(), Integer.valueOf(this.z ? 1 : 0));
        return contentValues;
    }

    public boolean p() {
        return this.n;
    }

    public int p0() {
        return this.W;
    }

    public long q() {
        AtomicLong atomicLong = this.M;
        if (atomicLong != null) {
            return atomicLong.get();
        }
        return 0L;
    }

    public int q0() {
        if (this.f5940a == 0) {
            this.f5940a = com.ss.android.socialbase.downloader.downloader.b.a(this);
        }
        return this.f5940a;
    }

    public d.k.a.d.a.b.b r() {
        return this.b0;
    }

    public String r0() {
        return this.f5941b;
    }

    public long s() {
        return this.N;
    }

    public String s0() {
        if (TextUtils.isEmpty(this.f5942c)) {
            return this.f5941b;
        }
        return this.f5942c;
    }

    public String t() {
        return this.A;
    }

    public String t0() {
        return this.f5943d;
    }

    public String u() {
        return this.I;
    }

    public String u0() {
        return this.f5944e;
    }

    public int v() {
        return this.K;
    }

    public String v0() {
        return d.c(this.f5944e, this.f5945f);
    }

    public boolean w() {
        return this.H;
    }

    public String w0() {
        return d.a(this.f5941b);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i2) {
        parcel.writeInt(this.f5940a);
        parcel.writeString(this.f5941b);
        parcel.writeString(this.f5942c);
        parcel.writeString(this.f5943d);
        parcel.writeString(this.f5944e);
        parcel.writeString(this.f5945f);
        parcel.writeByte(this.f5946g ? (byte) 1 : (byte) 0);
        parcel.writeString(this.f5947h);
        parcel.writeTypedList(this.f5948i);
        parcel.writeInt(this.f5949j);
        parcel.writeStringArray(this.f5950k);
        parcel.writeIntArray(this.l);
        parcel.writeInt(this.m);
        parcel.writeByte(this.n ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.o ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.p);
        parcel.writeInt(this.q);
        parcel.writeStringList(this.r);
        parcel.writeByte(this.s ? (byte) 1 : (byte) 0);
        parcel.writeString(this.t);
        parcel.writeByte(this.u ? (byte) 1 : (byte) 0);
        parcel.writeString(this.v);
        parcel.writeString(this.w);
        parcel.writeByte(this.x ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.y ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.z ? (byte) 1 : (byte) 0);
        parcel.writeString(this.A);
        parcel.writeInt(this.B);
        parcel.writeInt(this.C.ordinal());
        parcel.writeByte(this.D ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.H ? (byte) 1 : (byte) 0);
        parcel.writeString(this.I);
        parcel.writeInt(this.J);
        parcel.writeInt(this.K);
        parcel.writeInt(this.L);
        parcel.writeLong(q());
        parcel.writeLong(this.N);
        parcel.writeInt(G0());
        parcel.writeLong(this.R);
        parcel.writeByte(this.S ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.T ? (byte) 1 : (byte) 0);
        StringBuffer stringBuffer = this.V;
        parcel.writeString(stringBuffer != null ? stringBuffer.toString() : "");
        parcel.writeByte(this.X ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.Y ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.Z ? (byte) 1 : (byte) 0);
        parcel.writeStringList(this.a0);
        parcel.writeByte(this.c0 ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.d0.ordinal());
        parcel.writeByte(this.F ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.f0);
        parcel.writeString(this.g0);
        parcel.writeByte(this.i0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.k0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.l0 ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.m0 ? (byte) 1 : (byte) 0);
    }

    public boolean x() {
        return (!this.X && this.s) || (this.X && (this.Y || this.Z));
    }

    public String x0() {
        return d.b(this.f5944e, this.f5941b);
    }

    public boolean y() {
        return this.s;
    }

    public boolean y0() {
        return this.y;
    }

    public String z() {
        return this.t;
    }

    public boolean z0() {
        return this.z;
    }

    public c() {
        this.C = j.DELAY_RETRY_NONE;
        this.D = false;
        this.E = d.k.a.d.a.b.a.ASYNC_HANDLE_NONE;
        this.L = 1;
        this.P = true;
        this.Q = true;
        this.b0 = d.k.a.d.a.b.b.BYTE_INVALID_RETRY_STATUS_NONE;
        this.d0 = g.ENQUEUE_NONE;
        this.h0 = new AtomicLong(0L);
        this.l0 = true;
    }

    public List<e> b() {
        return this.f5948i;
    }

    public void c(boolean z) {
        this.P = z;
    }

    public void d(boolean z) {
        this.Q = z;
    }

    public void e(boolean z) {
        this.H = z;
    }

    public void b(long j2) {
        this.M.addAndGet(j2);
    }

    public void c(String str) {
        this.f5941b = str;
    }

    public void d(String str) {
        this.I = str;
    }

    public void e(String str) {
        this.g0 = str;
    }

    public void b(String str) {
        this.A = str;
    }

    public void c(long j2) {
        this.N = j2;
    }

    public void d(int i2) {
        this.f0 = i2;
    }

    public void e(int i2) {
        this.B = this.m - i2;
        if (this.B < 0) {
            this.B = 0;
        }
    }

    public void b(int i2) {
        this.L = i2;
    }

    public void c(int i2) {
        this.K = i2;
    }

    public long d(long j2) {
        int i2 = this.p;
        if (i2 <= 0) {
            i2 = 100;
        }
        long j3 = j2 / (i2 + 1);
        return j3 <= 0 ? d.l.b.a.a.DEFAULT_MAX_FILE_LENGTH : j3;
    }

    public boolean g() {
        return this.S;
    }

    public synchronized void g(boolean z) {
        this.i0 = z;
    }

    public void h() {
        this.U = SystemClock.uptimeMillis();
    }

    public void f(int i2) {
        this.f5940a = i2;
    }

    public void f(boolean z) {
        this.T = z;
    }

    public void f(String str) {
        a(0L, true);
        c(0L);
        b(str);
        b(1);
        this.R = 0L;
    }

    private c(b bVar) {
        this.C = j.DELAY_RETRY_NONE;
        this.D = false;
        this.E = d.k.a.d.a.b.a.ASYNC_HANDLE_NONE;
        this.L = 1;
        this.P = true;
        this.Q = true;
        this.b0 = d.k.a.d.a.b.b.BYTE_INVALID_RETRY_STATUS_NONE;
        this.d0 = g.ENQUEUE_NONE;
        this.h0 = new AtomicLong(0L);
        this.l0 = true;
        if (bVar != null) {
            this.f5941b = bVar.f5951a;
            this.f5942c = bVar.f5952b;
            this.f5943d = bVar.f5953c;
            this.f5944e = bVar.f5954d;
            this.f5945f = bVar.f5955e;
            this.O = new AtomicInteger(0);
            this.M = new AtomicLong(0L);
            this.f5947h = bVar.f5957g;
            this.f5946g = bVar.f5956f;
            this.f5948i = bVar.f5958h;
            this.f5949j = bVar.f5959i;
            this.m = bVar.l;
            this.n = bVar.m;
            this.f5950k = bVar.f5960j;
            this.l = bVar.f5961k;
            this.o = bVar.n;
            this.p = bVar.o;
            this.q = bVar.p;
            this.r = bVar.q;
            this.s = bVar.r;
            this.t = bVar.s;
            this.u = bVar.t;
            this.x = bVar.A;
            this.X = bVar.u;
            this.Y = bVar.v;
            this.y = bVar.w;
            this.z = bVar.x;
            this.v = bVar.y;
            this.w = bVar.z;
            this.D = bVar.B;
            this.c0 = bVar.C;
            this.d0 = bVar.D;
            this.F = bVar.E;
            this.G = bVar.F;
            this.l0 = bVar.G;
            this.m0 = bVar.H;
        }
    }

    public void a(String str) {
        this.e0 = str;
    }

    protected c(Parcel parcel) {
        this.C = j.DELAY_RETRY_NONE;
        this.D = false;
        this.E = d.k.a.d.a.b.a.ASYNC_HANDLE_NONE;
        this.L = 1;
        this.P = true;
        this.Q = true;
        this.b0 = d.k.a.d.a.b.b.BYTE_INVALID_RETRY_STATUS_NONE;
        this.d0 = g.ENQUEUE_NONE;
        this.h0 = new AtomicLong(0L);
        this.l0 = true;
        a(parcel);
    }

    public void a(SQLiteStatement sQLiteStatement) {
        if (sQLiteStatement != null) {
            this.W = 0;
            sQLiteStatement.clearBindings();
            int i2 = this.W + 1;
            this.W = i2;
            sQLiteStatement.bindLong(i2, this.f5940a);
            int i3 = this.W + 1;
            this.W = i3;
            String str = this.f5943d;
            if (str == null) {
                str = "";
            }
            sQLiteStatement.bindString(i3, str);
            int i4 = this.W + 1;
            this.W = i4;
            String str2 = this.f5944e;
            if (str2 == null) {
                str2 = "";
            }
            sQLiteStatement.bindString(i4, str2);
            int i5 = this.W + 1;
            this.W = i5;
            String str3 = this.f5945f;
            if (str3 == null) {
                str3 = "";
            }
            sQLiteStatement.bindString(i5, str3);
            int i6 = this.W + 1;
            this.W = i6;
            String str4 = this.f5941b;
            if (str4 == null) {
                str4 = "";
            }
            sQLiteStatement.bindString(i6, str4);
            int i7 = this.W + 1;
            this.W = i7;
            sQLiteStatement.bindLong(i7, this.L);
            int i8 = this.W + 1;
            this.W = i8;
            sQLiteStatement.bindLong(i8, A0());
            int i9 = this.W + 1;
            this.W = i9;
            sQLiteStatement.bindLong(i9, q());
            int i10 = this.W + 1;
            this.W = i10;
            sQLiteStatement.bindLong(i10, this.N);
            int i11 = this.W + 1;
            this.W = i11;
            String str5 = this.A;
            if (str5 == null) {
                str5 = "";
            }
            sQLiteStatement.bindString(i11, str5);
            int i12 = this.W + 1;
            this.W = i12;
            long j2 = 1;
            sQLiteStatement.bindLong(i12, this.f5946g ? 1L : 0L);
            int i13 = this.W + 1;
            this.W = i13;
            sQLiteStatement.bindLong(i13, this.n ? 1L : 0L);
            int i14 = this.W + 1;
            this.W = i14;
            sQLiteStatement.bindLong(i14, this.m);
            int i15 = this.W + 1;
            this.W = i15;
            String str6 = this.f5947h;
            if (str6 == null) {
                str6 = "";
            }
            sQLiteStatement.bindString(i15, str6);
            int i16 = this.W + 1;
            this.W = i16;
            String str7 = this.t;
            if (str7 == null) {
                str7 = "";
            }
            sQLiteStatement.bindString(i16, str7);
            int i17 = this.W + 1;
            this.W = i17;
            String str8 = this.f5942c;
            if (str8 == null) {
                str8 = "";
            }
            sQLiteStatement.bindString(i17, str8);
            int i18 = this.W + 1;
            this.W = i18;
            sQLiteStatement.bindLong(i18, this.s ? 1L : 0L);
            int i19 = this.W + 1;
            this.W = i19;
            sQLiteStatement.bindLong(i19, this.K);
            int i20 = this.W + 1;
            this.W = i20;
            sQLiteStatement.bindLong(i20, this.P ? 1L : 0L);
            int i21 = this.W + 1;
            this.W = i21;
            sQLiteStatement.bindLong(i21, this.Q ? 1L : 0L);
            int i22 = this.W + 1;
            this.W = i22;
            sQLiteStatement.bindLong(i22, this.u ? 1L : 0L);
            int i23 = this.W + 1;
            this.W = i23;
            sQLiteStatement.bindLong(i23, this.R);
            int i24 = this.W + 1;
            this.W = i24;
            String str9 = this.v;
            if (str9 == null) {
                str9 = "";
            }
            sQLiteStatement.bindString(i24, str9);
            int i25 = this.W + 1;
            this.W = i25;
            String str10 = this.w;
            if (str10 == null) {
                str10 = "";
            }
            sQLiteStatement.bindString(i25, str10);
            int i26 = this.W + 1;
            this.W = i26;
            sQLiteStatement.bindLong(i26, this.x ? 1L : 0L);
            int i27 = this.W + 1;
            this.W = i27;
            sQLiteStatement.bindLong(i27, this.B);
            int i28 = this.W + 1;
            this.W = i28;
            sQLiteStatement.bindLong(i28, this.C.ordinal());
            int i29 = this.W + 1;
            this.W = i29;
            sQLiteStatement.bindLong(i29, this.y ? 1L : 0L);
            int i30 = this.W + 1;
            this.W = i30;
            if (!this.z) {
                j2 = 0;
            }
            sQLiteStatement.bindLong(i30, j2);
        }
    }

    public c(Cursor cursor) {
        this.C = j.DELAY_RETRY_NONE;
        boolean z = false;
        this.D = false;
        this.E = d.k.a.d.a.b.a.ASYNC_HANDLE_NONE;
        this.L = 1;
        this.P = true;
        this.Q = true;
        this.b0 = d.k.a.d.a.b.b.BYTE_INVALID_RETRY_STATUS_NONE;
        this.d0 = g.ENQUEUE_NONE;
        this.h0 = new AtomicLong(0L);
        this.l0 = true;
        if (cursor != null) {
            try {
                int columnIndex = cursor.getColumnIndex(m5064("㔏抋⛀").intern());
                if (columnIndex != -1) {
                    this.f5940a = cursor.getInt(columnIndex);
                }
                int columnIndex2 = cursor.getColumnIndex(m5064("㔾抃⛉ﾚ").intern());
                if (columnIndex2 != -1) {
                    this.f5941b = cursor.getString(columnIndex2);
                }
                int columnIndex3 = cursor.getColumnIndex(m5064("㔤抋⛐ﾓ㔵").intern());
                if (columnIndex3 != -1) {
                    this.f5942c = cursor.getString(columnIndex3);
                }
                int columnIndex4 = cursor.getColumnIndex(m5064("㔥抐⛈").intern());
                if (columnIndex4 != -1) {
                    this.f5943d = cursor.getString(columnIndex4);
                }
                int columnIndex5 = cursor.getColumnIndex(m5064("㔣抃⛒ﾚ㔀抃⛐ﾗ").intern());
                if (columnIndex5 != -1) {
                    this.f5944e = cursor.getString(columnIndex5);
                }
                int columnIndex6 = cursor.getColumnIndex(m5064("㔤抇⛉ﾏ㔀抃⛐ﾗ").intern());
                if (columnIndex6 != -1) {
                    this.f5945f = cursor.getString(columnIndex6);
                }
                int columnIndex7 = cursor.getColumnIndex(m5064("㔳把⛑ﾑ㔻抡⛋ﾊ㔾抖").intern());
                if (columnIndex7 != -1) {
                    this.L = cursor.getInt(columnIndex7);
                }
                int columnIndex8 = cursor.getColumnIndex(m5064("㔣抖⛅ﾋ㔥抑").intern());
                if (columnIndex8 != -1) {
                    this.O = new AtomicInteger(cursor.getInt(columnIndex8));
                } else {
                    this.O = new AtomicInteger(0);
                }
                int columnIndex9 = cursor.getColumnIndex(m5064("㔳抗⛖ﾽ㔩抖⛁ﾌ").intern());
                if (columnIndex9 != -1) {
                    this.M = new AtomicLong(cursor.getLong(columnIndex9));
                } else {
                    this.M = new AtomicLong(0L);
                }
                int columnIndex10 = cursor.getColumnIndex(m5064("㔤抍⛐ﾞ㔼抠⛝ﾋ㔵抑").intern());
                if (columnIndex10 != -1) {
                    this.N = cursor.getLong(columnIndex10);
                }
                int columnIndex11 = cursor.getColumnIndex(m5064("㔵抶⛅ﾘ").intern());
                if (columnIndex11 != -1) {
                    this.A = cursor.getString(columnIndex11);
                }
                int columnIndex12 = cursor.getColumnIndex(m5064("㔿抌⛈ﾆ㔇抋⛂ﾖ").intern());
                if (columnIndex12 != -1) {
                    this.f5946g = cursor.getInt(columnIndex12) != 0;
                }
                int columnIndex13 = cursor.getColumnIndex(m5064("㔶抍⛖ﾜ㔵").intern());
                if (columnIndex13 != -1) {
                    this.n = cursor.getInt(columnIndex13) != 0;
                }
                int columnIndex14 = cursor.getColumnIndex(m5064("㔢抇⛐ﾍ㔩抡⛋ﾊ㔾抖").intern());
                if (columnIndex14 != -1) {
                    this.m = cursor.getInt(columnIndex14);
                }
                int columnIndex15 = cursor.getColumnIndex(m5064("㔵抚⛐ﾍ㔱").intern());
                if (columnIndex15 != -1) {
                    this.f5947h = cursor.getString(columnIndex15);
                }
                int columnIndex16 = cursor.getColumnIndex(m5064("㔽抋⛉ﾚ㔄抛⛔ﾚ").intern());
                if (columnIndex16 != -1) {
                    this.t = cursor.getString(columnIndex16);
                }
                int columnIndex17 = cursor.getColumnIndex(m5064("㔾抍⛐ﾖ㔶抋⛇ﾞ㔤抋⛋ﾑ㔕抌⛅ﾝ㔼抇").intern());
                if (columnIndex17 != -1) {
                    this.s = cursor.getInt(columnIndex17) != 0;
                }
                int columnIndex18 = cursor.getColumnIndex(m5064("㔾抍⛐ﾖ㔶抋⛇ﾞ㔤抋⛋ﾑ㔆抋⛗ﾖ㔲抋⛈ﾖ㔤抛").intern());
                if (columnIndex18 != -1) {
                    this.K = cursor.getInt(columnIndex18);
                }
                int columnIndex19 = cursor.getColumnIndex(m5064("㔹抑⛢ﾖ㔢抑⛐ﾻ㔿投⛊ﾓ㔿抃⛀").intern());
                if (columnIndex19 != -1) {
                    this.P = cursor.getInt(columnIndex19) == 1;
                }
                int columnIndex20 = cursor.getColumnIndex(m5064("㔹抑⛢ﾖ㔢抑⛐ﾬ㔥抁⛇ﾚ㔣抑").intern());
                if (columnIndex20 != -1) {
                    this.Q = cursor.getInt(columnIndex20) == 1;
                }
                int columnIndex21 = cursor.getColumnIndex(m5064("㔾抇⛁ﾛ㔘抖⛐ﾏ㔣抶⛋ﾷ㔤抖⛔ﾭ㔵抖⛖ﾆ").intern());
                if (columnIndex21 != -1) {
                    this.u = cursor.getInt(columnIndex21) == 1;
                }
                int columnIndex22 = cursor.getColumnIndex(m5064("㔴抍⛓ﾑ㔼抍⛅ﾛ㔄抋⛉ﾚ").intern());
                if (columnIndex22 != -1) {
                    this.R = cursor.getLong(columnIndex22);
                }
                int columnIndex23 = cursor.getColumnIndex(m5064("㔠抃⛇ﾔ㔱抅⛁ﾱ㔱抏⛁").intern());
                if (columnIndex23 != -1) {
                    this.v = cursor.getString(columnIndex23);
                }
                int columnIndex24 = cursor.getColumnIndex(m5064("㔽抆⚑").intern());
                if (columnIndex24 != -1) {
                    this.w = cursor.getString(columnIndex24);
                }
                int columnIndex25 = cursor.getColumnIndex(m5064("㔢抇⛐ﾍ㔩抦⛁ﾓ㔱抛").intern());
                if (columnIndex25 != -1) {
                    this.x = cursor.getInt(columnIndex25) == 1;
                }
                int columnIndex26 = cursor.getColumnIndex(m5064("㔳抗⛖ﾭ㔵抖⛖ﾆ㔄抋⛉ﾚ").intern());
                if (columnIndex26 != -1) {
                    this.B = cursor.getInt(columnIndex26);
                }
                int columnIndex27 = cursor.getColumnIndex(m5064("㔢抇⛐ﾍ㔩抦⛁ﾓ㔱抛⛷ﾋ㔱抖⛑ﾌ").intern());
                if (columnIndex27 != -1) {
                    int i2 = cursor.getInt(columnIndex27);
                    if (i2 == j.DELAY_RETRY_WAITING.ordinal()) {
                        this.C = j.DELAY_RETRY_WAITING;
                    } else if (i2 == j.DELAY_RETRY_DOWNLOADING.ordinal()) {
                        this.C = j.DELAY_RETRY_DOWNLOADING;
                    } else if (i2 == j.DELAY_RETRY_DOWNLOADED.ordinal()) {
                        this.C = j.DELAY_RETRY_DOWNLOADED;
                    } else {
                        this.C = j.DELAY_RETRY_NONE;
                    }
                }
                int columnIndex28 = cursor.getColumnIndex(m5064("㔴抇⛂ﾞ㔥抎⛐ﾷ㔤抖⛔ﾬ㔵抐⛒ﾖ㔳抇⛦ﾞ㔳抉⛱ﾏ").intern());
                if (columnIndex28 != -1) {
                    this.y = cursor.getInt(columnIndex28) == 1;
                }
                int columnIndex29 = cursor.getColumnIndex(m5064("㔳把⛑ﾑ㔻抰⛑ﾑ㔾抃⛆ﾓ㔵抰⛁ﾊ㔣抇").intern());
                if (columnIndex29 != -1) {
                    this.z = cursor.getInt(columnIndex29) == 1 ? true : z;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public void a(boolean z) {
        this.X = z;
    }

    public String a() {
        return this.w;
    }

    public void a(List<String> list) {
        this.a0 = list;
        K0();
    }

    public void a(long j2) {
        AtomicLong atomicLong = this.M;
        if (atomicLong != null) {
            atomicLong.set(j2);
        } else {
            this.M = new AtomicLong(j2);
        }
    }

    public void a(long j2, boolean z) {
        if (z) {
            a(j2);
        } else if (j2 > q()) {
            a(j2);
        }
    }

    public void a(d.k.a.d.a.b.b bVar) {
        this.b0 = bVar;
    }

    public void a(int i2) {
        AtomicInteger atomicInteger = this.O;
        if (atomicInteger != null) {
            atomicInteger.set(i2);
        } else {
            this.O = new AtomicInteger(i2);
        }
    }

    public void a(j jVar) {
        this.C = jVar;
    }

    public void a(d.k.a.d.a.b.a aVar) {
        this.E = aVar;
    }

    public void a(c cVar, boolean z) {
        if (cVar != null) {
            b(cVar.K());
            c(cVar.s());
            a(cVar.q(), true);
            if (cVar.S() || S()) {
                this.B = cVar.N();
            } else {
                this.B = 0;
                this.k0 = false;
            }
            b(cVar.t());
            if (z) {
                a(cVar.A0());
            }
            this.P = cVar.X();
            this.Q = cVar.Y();
            this.C = cVar.Q();
        }
    }

    public boolean a(c cVar) {
        String str;
        String str2;
        return (cVar == null || (str = this.f5943d) == null || !str.equals(cVar.t0()) || (str2 = this.f5944e) == null || !str2.equals(cVar.u0())) ? false : true;
    }

    public synchronized void a(f fVar) {
        if (fVar != null) {
            try {
                d.k.a.d.a.e.a.b(m5064("㔔抍⛓ﾑ㔼抍⛅ﾛ㔙抌⛂ﾐ").intern(), m5064("㔢抇⛃ﾖ㔣抖⛁ﾍ㔄抇⛉ﾏ㔖抋⛈ﾚ㔃抃⛒ﾚ㔓抃⛈ﾓ㔲抃⛇ﾔ").intern());
                if (this.j0 == null) {
                    this.j0 = new ArrayList();
                }
                if (!this.j0.contains(fVar)) {
                    this.j0.add(fVar);
                }
            } catch (Throwable th) {
                th.printStackTrace();
                fVar.a(new com.ss.android.socialbase.downloader.d.a(1038, d.b(th, m5064("㔢抇⛃ﾖ㔣抖⛁ﾍ㔄抇⛉ﾏ㔖抋⛈ﾚ㔃抃⛒ﾚ㔓抃⛈ﾓ㔲抃⛇ﾔ").intern())));
            }
        }
    }

    public synchronized void a(boolean z, com.ss.android.socialbase.downloader.d.a aVar) {
        this.i0 = false;
        if (this.j0 != null) {
            String intern = m5064("㔔抍⛓ﾑ㔼抍⛅ﾛ㔙抌⛂ﾐ").intern();
            d.k.a.d.a.e.a.b(intern, m5064("㔸抃⛊ﾛ㔼抇⛰ﾚ㔽抒⛷ﾞ㔦抇⛧ﾞ㔼抎⛆ﾞ㔳抉⚄ﾖ㔣抱⛑ﾜ㔳抇⛗ﾌ㕰").intern() + z + m5064("㕰抁⛅ﾓ㔼技⛅ﾜ㔻拂⛗ﾖ㔪抇⚞").intern() + this.j0.size());
            for (f fVar : this.j0) {
                if (fVar != null) {
                    if (z) {
                        fVar.a();
                    } else {
                        fVar.a(aVar);
                    }
                }
            }
        }
    }
}
