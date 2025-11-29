package com.ss.android.socialbase.downloader.downloader;

import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.d.g;
import com.ss.android.socialbase.downloader.f.d;
import d.k.a.d.a.b.h;
import d.k.a.d.a.b.i;
import d.k.a.d.a.d.d0;
import d.k.a.d.a.d.e0;
import d.k.a.d.a.d.f;
import d.k.a.d.a.d.j;
import d.k.a.d.a.d.s;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: DownloadStatusHandler.java */
/* loaded from: classes.dex */
public class e {
    private static final String p = "e";

    /* renamed from: a  reason: collision with root package name */
    private com.ss.android.socialbase.downloader.f.c f5893a;

    /* renamed from: c  reason: collision with root package name */
    private final Handler f5895c;

    /* renamed from: d  reason: collision with root package name */
    private d f5896d;

    /* renamed from: e  reason: collision with root package name */
    private SparseArray<d0> f5897e;

    /* renamed from: f  reason: collision with root package name */
    private SparseArray<d0> f5898f;

    /* renamed from: g  reason: collision with root package name */
    private SparseArray<d0> f5899g;
    private int l;
    private long m;
    private s n;
    private e0 o;

    /* renamed from: h  reason: collision with root package name */
    private boolean f5900h = false;

    /* renamed from: i  reason: collision with root package name */
    private volatile long f5901i = 0;

    /* renamed from: j  reason: collision with root package name */
    private final AtomicLong f5902j = new AtomicLong();

    /* renamed from: k  reason: collision with root package name */
    private boolean f5903k = false;

    /* renamed from: b  reason: collision with root package name */
    private final k f5894b = com.ss.android.socialbase.downloader.downloader.b.p();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadStatusHandler.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        /* renamed from: ًًٍٍٍََّّْْْْٕٖٟٜٜٖٜٕٕٕٜٞٝٝٞٙٔٚٙٗٞٔٝٞٚٙٗ  reason: not valid java name and contains not printable characters */
        private static String m5016(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61131));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 11883));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 29985));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٍٍٍَُُِِّّْْٟٖٜٟٖٕٟٟٕٝٔٓٛٔٓٞٛ٘ٚٗٛ٘ٝٔٞ  reason: not valid java name and contains not printable characters */
        private static int m5017(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2037383382;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.f5894b.g(e.this.f5893a.q0());
            e.this.a(1, (com.ss.android.socialbase.downloader.d.a) null);
        }
    }

    /* compiled from: DownloadStatusHandler.java */
    /* loaded from: classes.dex */
    class b implements f {
        b() {
        }

        /* renamed from: ًًٍٍٍٍََُُُِّّّّّْٕٟٕٕٕٕٖٜٟٕٖٙٞٓٞٛ٘ٝ٘٘ٗٔ  reason: not valid java name and contains not printable characters */
        private static String m5018(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 24718));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 61990));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20715));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٍَِْْٖٖٖٟٟٖٕٖٛٞٝٝٗٗٚٓٓٝ٘ٙٗٚٔٓٙٓٔٓٚٓٚ  reason: not valid java name and contains not printable characters */
        private static int m5019(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 140949667;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // d.k.a.d.a.d.f
        public void a() {
            e.this.l();
        }

        @Override // d.k.a.d.a.d.f
        public void a(com.ss.android.socialbase.downloader.d.a aVar) {
            String str = e.p;
            StringBuilder sb = new StringBuilder();
            sb.append(m5018("惽\uf247傝ﾚ惈\uf24f傇ﾚ惏\uf255傿ﾞ惼\uf241傎ﾋ惀\uf247傆ﾚ悮\uf249傅ﾹ惯\uf24f傇ﾚ惪\uf206僑\uffdf").intern());
            sb.append(aVar != null ? aVar.b() : "");
            d.k.a.d.a.e.a.b(str, sb.toString());
            e.this.a(aVar);
        }
    }

    /* compiled from: DownloadStatusHandler.java */
    /* loaded from: classes.dex */
    class c implements f {
        c() {
        }

        /* renamed from: ٌٌٌٍٍََِِْْٖٜٟٜٕٖٕٜٕٖ٘ٚٙٗٞٔٔ٘ٝٛٔٓٙٗٝٓٔٛٝ  reason: not valid java name and contains not printable characters */
        private static int m5020(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 170143883;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٍٍٍََُُِِّْْْْٕٟٖٜٕٟٕٜٕٕٞٔٗ٘ٓ٘ٔٞٞٞٚ٘٘ٞ  reason: not valid java name and contains not printable characters */
        private static String m5021(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 64899));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 42662));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 34752));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.k.a.d.a.d.f
        public void a() {
            e.this.l();
        }

        @Override // d.k.a.d.a.d.f
        public void a(com.ss.android.socialbase.downloader.d.a aVar) {
            String str = e.p;
            StringBuilder sb = new StringBuilder();
            sb.append(m5021("ﷰꛇ螶ﾚﷅꛏ螬ﾚﷂꛕ螔ﾞﷱꛁ螥ﾋ\ufdcdꛇ螭ﾚﶣꛉ螮ﾹ\ufde2ꛏ螬ﾚ\ufde7Ꚇ蟺\uffdf").intern());
            sb.append(aVar != null ? aVar.b() : "");
            d.k.a.d.a.e.a.b(str, sb.toString());
            e.this.a(aVar);
        }
    }

    public e(d dVar, Handler handler) {
        this.f5896d = dVar;
        j();
        this.f5895c = handler;
    }

    private void j() {
        d dVar = this.f5896d;
        if (dVar != null) {
            this.f5893a = dVar.a();
            this.f5897e = this.f5896d.a(h.MAIN);
            this.f5899g = this.f5896d.a(h.NOTIFICATION);
            this.f5898f = this.f5896d.a(h.SUB);
            this.n = this.f5896d.d();
            this.o = this.f5896d.e();
        }
    }

    private void k() {
        ExecutorService l = com.ss.android.socialbase.downloader.downloader.b.l();
        if (l != null) {
            l.execute(new a());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        try {
            d.k.a.d.a.e.a.b(p, m5015("☨绋ᯬﾚ☝练\u1bf6ﾚ☚给ᯎﾞ☩绍᯿ﾋ☕绋\u1bf7ﾚ♻绅\u1bf4ﾬ☮绉\u1bf9ﾚ☨给").intern());
            i H = this.f5893a.H();
            if (H != i.VALID) {
                String str = "";
                if (H == i.INVALID_FILE_NO_EXIST) {
                    str = m5015("☶绎ᮯ\uffdf☲组ᯬﾞ☷练᯾\uffdf☹经\u1bf9ﾞ☮给᯿\uffdf☴绌ᮺﾙ☲细᯿\uffdf☵绅ᯮ\uffdf☾绒᯳ﾌ☯").intern();
                } else if (H == i.INVALID_FILE_MD5_EMPTY) {
                    str = m5015("☶绎ᮯ\uffdf☲组ᯬﾞ☷练᯾\uffdf☹经\u1bf9ﾞ☮给᯿\uffdf☴绌ᮺﾙ☲细᯿\uffdf☶绎ᮯ\uffdf☲给ᮺﾚ☶绚ᯮﾆ").intern();
                } else if (H == i.INVALID_MD5_NOT_EQUALS) {
                    str = m5015("☶绎ᮯ\uffdf☲组ᯬﾞ☷练᯾\uffdf☹经\u1bf9ﾞ☮给᯿\uffdf☴绌ᮺﾙ☲细᯿\uffdf☶绎ᮯ\uffdf☲给ᮺﾑ☴绞ᮺﾚ☪统\u1bfbﾓ☨纊ᯮﾐ♻绞\u1bfbﾌ☰纊\u1bf7ﾛ♮").intern();
                }
                a(new com.ss.android.socialbase.downloader.d.a(1034, str));
                d.k.a.d.a.i.d.a(this.f5893a);
                return;
            }
            this.f5893a.d(false);
            a(-3, (com.ss.android.socialbase.downloader.d.a) null);
            this.f5894b.b(this.f5893a.q0(), this.f5893a.s());
            this.f5894b.e(this.f5893a.q0());
        } catch (Throwable th) {
            a(new com.ss.android.socialbase.downloader.d.a(1008, d.k.a.d.a.i.d.b(th, m5015("☴组ᯙﾐ☶绚\u1bf6ﾚ☯经᯾").intern())));
        }
    }

    /* renamed from: ًًٌٍٍََََُُُِِّّٜٟٟٟٕٛٝٛٞٙٗٞ٘ٞٛٞٝٞٝٔٓٓٙٗ  reason: not valid java name and contains not printable characters */
    private static int m5014(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 778915518;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٍٍَُُِّّّّْٟٖٕٜٜٟٟٕٙ٘ٔٓ٘ٛٗٓ٘ٝٓ٘٘ٔٞٙٗ  reason: not valid java name and contains not printable characters */
    private static String m5015(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 9819));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 32426));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 7066));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void d() {
        this.f5893a.a(-2);
        try {
            this.f5894b.c(this.f5893a.q0(), this.f5893a.q());
        } catch (SQLiteException e2) {
            e2.printStackTrace();
        }
        a(-2, (com.ss.android.socialbase.downloader.d.a) null);
    }

    public void e() {
        this.f5893a.a(-7);
        try {
            this.f5894b.h(this.f5893a.q0());
        } catch (SQLiteException e2) {
            e2.printStackTrace();
        }
        a(-7, (com.ss.android.socialbase.downloader.d.a) null);
    }

    public void f() {
        this.f5893a.c(false);
        if (!this.f5893a.m() && this.f5893a.q() != this.f5893a.s()) {
            d.k.a.d.a.e.a.b(p, this.f5893a.n0());
            a(new g(1027, m5015("☸统ᯨﾍ☾组ᯮ\uffdf☹结ᯮﾚ☨纊᯳ﾌ♻组\u1bf5ﾋ♻经ᯫﾊ☺细ᯩ\uffdf☯绅ᮺﾋ☴绞\u1bfbﾓ♻终ᯣﾋ☾给᮶\uffdf☹结ᯮﾚ☨纊\u1bf9ﾗ☺组᯽ﾚ☿纊ᯭﾖ☯绂ᮺﾏ☩绅\u1bf9ﾚ☨给ᮺￅ♻").intern() + this.f5893a.r()));
        } else if (this.f5893a.q() <= 0) {
            d.k.a.d.a.e.a.b(p, this.f5893a.n0());
            a(new g(1026, m5015("☸统ᯨﾽ☢绞᯿ﾌ♻练ᯩ\uffdf♫纆ᮺﾝ☢绞᯿ﾌ♻绉᯲ﾞ☵绍᯿ﾛ♻绝᯳ﾋ☳纊ᯪﾍ☴绉᯿ﾌ☨纊ᮠ\uffdf").intern() + this.f5893a.r()));
        } else if (this.f5893a.m() || this.f5893a.s() > 0) {
            String str = p;
            d.k.a.d.a.e.a.b(str, "" + this.f5893a.r0() + m5015("♻绅\u1bf4ﾼ☴织ᯪﾓ☾绞᯿ﾛ♻给ᯮﾞ☩绞ᮺﾌ☺络᯿\uffdf☽练\u1bf6ﾚ♻绋ᯩ\uffdf☯绋ᯨﾘ☾绞ᮺﾑ☺织᯿").intern());
            e0 e0Var = this.o;
            d dVar = this.f5896d;
            if (dVar != null) {
                e0Var = dVar.e();
            }
            if (this.f5893a.n()) {
                d.k.a.d.a.i.d.a(this.f5893a, e0Var, new b());
            } else {
                d.k.a.d.a.i.d.a(this.f5893a, new c());
            }
        } else {
            d.k.a.d.a.e.a.b(p, this.f5893a.n0());
            a(new g(1044, m5015("☏绅ᯮﾞ☷绨ᯣﾋ☾给ᮺﾖ☨纊᮪ￓ♻终ᯣﾋ☾给ᮺﾜ☳绋\u1bf4ﾘ☾绎ᮺﾈ☲绞᯲\uffdf☫绘\u1bf5ﾜ☾给ᯩ\uffdf♡纊").intern() + this.f5893a.r()));
        }
    }

    public void g() {
        d.k.a.d.a.e.a.b(p, m5015("☴组ᯙﾐ☶绚\u1bf6ﾚ☯经ᯜﾐ☩绬᯳ﾓ☾绯ᯢﾖ☨绞").intern());
        a(-3, (com.ss.android.socialbase.downloader.d.a) null);
        this.f5894b.b(this.f5893a.q0(), this.f5893a.s());
        this.f5894b.e(this.f5893a.q0());
    }

    public void h() {
        this.f5893a.a(8);
        this.f5893a.a(d.k.a.d.a.b.a.ASYNC_HANDLE_WAITING);
        com.ss.android.socialbase.downloader.impls.a t = com.ss.android.socialbase.downloader.downloader.b.t();
        if (t != null) {
            t.a(this.f5893a.q0(), 8);
        }
    }

    public void b() {
        if (this.f5893a.S()) {
            this.f5893a.T();
            return;
        }
        this.f5894b.a(this.f5893a.q0());
        if (this.f5893a.G()) {
            a(6, (com.ss.android.socialbase.downloader.d.a) null);
        }
        a(2, (com.ss.android.socialbase.downloader.d.a) null);
    }

    public void c() {
        a(-4, (com.ss.android.socialbase.downloader.d.a) null);
    }

    public void a() {
        if (!this.f5893a.S()) {
            this.f5893a.a(1);
            k();
        }
    }

    public void a(long j2, String str, String str2) {
        this.f5893a.c(j2);
        this.f5893a.b(str);
        if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(this.f5893a.r0())) {
            this.f5893a.c(str2);
        }
        try {
            this.f5894b.a(this.f5893a.q0(), j2, str, str2);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        a(3, (com.ss.android.socialbase.downloader.d.a) null);
        this.m = this.f5893a.d(j2);
        this.l = this.f5893a.f0();
        this.f5900h = true;
    }

    private void b(com.ss.android.socialbase.downloader.d.a aVar) {
        if (aVar == null || aVar.getCause() == null || !(aVar.getCause() instanceof SQLiteFullException)) {
            try {
                try {
                    this.f5894b.d(this.f5893a.q0(), this.f5893a.q());
                } catch (SQLiteException unused) {
                    this.f5894b.d(this.f5893a.q0());
                }
            } catch (SQLiteException e2) {
                e2.printStackTrace();
            }
        } else {
            try {
                this.f5894b.d(this.f5893a.q0());
            } catch (SQLiteException e3) {
                e3.printStackTrace();
            }
        }
        a(-1, aVar);
    }

    private boolean b(long j2) {
        boolean z = true;
        if (!this.f5903k) {
            this.f5903k = true;
            return true;
        }
        long j3 = j2 - this.f5901i;
        if (this.f5902j.get() < this.m && j3 < this.l) {
            z = false;
        }
        if (z) {
            this.f5901i = j2;
            this.f5902j.set(0L);
        }
        return z;
    }

    public synchronized boolean a(long j2) {
        long uptimeMillis;
        this.f5902j.addAndGet(j2);
        this.f5893a.b(j2);
        uptimeMillis = SystemClock.uptimeMillis();
        return a(uptimeMillis, b(uptimeMillis));
    }

    private void b(com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        this.f5894b.f(this.f5893a.q0());
        a(z ? 7 : 5, aVar);
    }

    public void a(com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        this.f5893a.c(false);
        this.f5902j.set(0L);
        b(aVar, z);
    }

    public void a(com.ss.android.socialbase.downloader.d.a aVar) {
        this.f5893a.c(false);
        b(aVar);
    }

    public void a(String str) throws com.ss.android.socialbase.downloader.d.a {
        String str2 = p;
        d.k.a.d.a.e.a.b(str2, m5015("☴组ᯙﾐ☶绚\u1bf6ﾚ☯经ᯜﾐ☩绬᯳ﾓ☾绯ᯢﾖ☨绞ᮺﾚ☣练ᯩﾋ☏绋ᯨﾘ☾绞ᯜﾖ☷经ᯔﾞ☶经ᮺﾖ☨纊").intern() + str + m5015("♻终ᯯﾋ♻绉ᯯﾍ☕绋\u1bf7ﾚ♻练ᯩ\uffdf").intern() + this.f5893a.r0());
        this.f5894b.a(this.f5893a);
        d.k.a.d.a.i.d.a(this.f5893a, str);
        a(-3, (com.ss.android.socialbase.downloader.d.a) null);
    }

    private boolean a(long j2, boolean z) {
        boolean z2 = false;
        if (this.f5893a.q() == this.f5893a.s()) {
            try {
                this.f5894b.a(this.f5893a.q0(), this.f5893a.q());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            return false;
        }
        if (this.f5900h) {
            this.f5900h = false;
            this.f5893a.a(4);
        }
        if (this.f5893a.d0() && z) {
            z2 = true;
        }
        a(4, (com.ss.android.socialbase.downloader.d.a) null, z2);
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, com.ss.android.socialbase.downloader.d.a aVar) {
        a(i2, aVar, true);
    }

    private void a(int i2, com.ss.android.socialbase.downloader.d.a aVar, boolean z) {
        boolean z2;
        SparseArray<d0> sparseArray;
        Handler handler;
        SparseArray<d0> sparseArray2;
        int[] a2;
        if (!(this.f5893a.A0() == -3 && i2 == 4)) {
            j();
            if (d.k.a.d.a.b.f.d(i2)) {
                this.f5893a.i();
            }
            e0 e0Var = this.o;
            if (e0Var != null && (e0Var instanceof j) && (a2 = ((j) e0Var).a()) != null && a2.length > 0) {
                for (int i3 : a2) {
                    if (i2 == i3) {
                        z2 = true;
                        break;
                    }
                }
            }
            z2 = false;
            if (d.k.a.d.a.b.f.c(i2) || z2) {
                try {
                    if (this.n != null) {
                        this.n.a(this.f5893a, aVar, i2);
                    }
                } catch (Throwable unused) {
                }
                d.k.a.d.a.f.a.a(this.o, this.f5893a, aVar, i2);
            }
            if (i2 == 6) {
                this.f5893a.a(2);
            } else if (i2 == -6) {
                this.f5893a.a(-3);
            } else {
                this.f5893a.a(i2);
            }
            if (this.f5893a.A0() == -3 || this.f5893a.A0() == -1) {
                if (this.f5893a.Q() == d.k.a.d.a.b.j.DELAY_RETRY_DOWNLOADING) {
                    this.f5893a.a(d.k.a.d.a.b.j.DELAY_RETRY_DOWNLOADED);
                }
                if (this.f5893a.R() == d.k.a.d.a.b.a.ASYNC_HANDLE_DOWNLOADING) {
                    this.f5893a.a(d.k.a.d.a.b.a.ASYNC_HANDLE_DOWNLOADED);
                }
                if (this.f5893a.r() == d.k.a.d.a.b.b.BYTE_INVALID_RETRY_STATUS_DOWNLOADING) {
                    this.f5893a.a(d.k.a.d.a.b.b.BYTE_INVALID_RETRY_STATUS_DOWNLOADED);
                }
            }
            d.k.a.d.a.i.c.a(i2, this.f5898f, true, this.f5893a, aVar);
            if (i2 != -4) {
                if (!z || ((((sparseArray = this.f5897e) == null || sparseArray.size() <= 0) && ((sparseArray2 = this.f5899g) == null || sparseArray2.size() <= 0 || !this.f5893a.x())) || (handler = this.f5895c) == null)) {
                    com.ss.android.socialbase.downloader.impls.a t = com.ss.android.socialbase.downloader.downloader.b.t();
                    if (t != null) {
                        t.a(this.f5893a.q0(), i2);
                        return;
                    }
                    return;
                }
                handler.obtainMessage(i2, this.f5893a.q0(), 0, aVar).sendToTarget();
            }
        }
    }
}
