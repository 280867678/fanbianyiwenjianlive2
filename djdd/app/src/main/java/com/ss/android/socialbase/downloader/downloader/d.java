package com.ss.android.socialbase.downloader.downloader;

import android.os.SystemClock;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.d.g;
import com.ss.android.socialbase.downloader.f.b;
import com.ss.android.socialbase.downloader.f.c;
import com.ss.android.socialbase.downloader.f.f;
import com.ss.android.socialbase.downloader.impls.k;
import com.ss.android.socialbase.downloader.impls.l;
import d.k.a.d.a.g.e;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.ExecutorService;

/* compiled from: DownloadResponseHandler.java */
/* loaded from: classes.dex */
public class d {
    private static String r = "d";

    /* renamed from: a  reason: collision with root package name */
    private final c f5881a;

    /* renamed from: b  reason: collision with root package name */
    private final b f5882b;

    /* renamed from: c  reason: collision with root package name */
    private final e f5883c;

    /* renamed from: e  reason: collision with root package name */
    private k f5885e;

    /* renamed from: f  reason: collision with root package name */
    private d.k.a.d.a.c.c f5886f;

    /* renamed from: g  reason: collision with root package name */
    private f f5887g;

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f5888h;

    /* renamed from: i  reason: collision with root package name */
    private volatile boolean f5889i;

    /* renamed from: j  reason: collision with root package name */
    private final d.k.a.d.a.h.e f5890j;

    /* renamed from: k  reason: collision with root package name */
    private long f5891k;
    private int l;
    private long m;
    private volatile long n;
    private volatile long o;
    private volatile long p = 0;
    private volatile long q = 0;

    /* renamed from: d  reason: collision with root package name */
    private k f5884d = b.p();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadResponseHandler.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        a() {
        }

        /* renamed from: ًٍَََُُُُِِِّْٖٜٜٕٟٟٕٙٔٝٝٔٞٗٓٔٙ٘ٙٞٞٙٞٔٛٝ  reason: not valid java name and contains not printable characters */
        private static String m5012(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26369));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 46373));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36995));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٌٍٍَََُِِِِّّّْٕٖٜٖٖٔ٘ٞٗٔٗٞٝٞٞٙٔ٘٘ٞٚٚ  reason: not valid java name and contains not printable characters */
        private static int m5013(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1402313318);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                d.this.f5883c.d();
            } catch (Throwable unused) {
            }
        }
    }

    public d(c cVar, e eVar, b bVar, d.k.a.d.a.h.e eVar2) {
        this.f5881a = cVar;
        k kVar = this.f5884d;
        if (kVar instanceof com.ss.android.socialbase.downloader.impls.d) {
            com.ss.android.socialbase.downloader.impls.d dVar = (com.ss.android.socialbase.downloader.impls.d) kVar;
            this.f5885e = dVar.a();
            this.f5886f = dVar.d();
        }
        this.f5883c = eVar;
        this.f5882b = bVar;
        this.f5890j = eVar2;
        this.l = b.u();
        this.f5891k = bVar.o();
        this.m = this.f5891k;
        String str = r;
        StringBuilder sb = new StringBuilder();
        sb.append(m5010("\ueac7\uf374䃮ﾑ\ueaef\uf374䃸ﾛ\uead1\uf37e䃪ﾏ\ueaec\uf375䃪ﾚ\ueacb\uf37a䃷ﾛ\ueaef\uf37e䃫\uffdf\ueaea\uf368䃑ﾐ\ueaf0\uf36f䃚ﾗ\ueaf6\uf375䃲ￗ\ueaaa\uf321").intern());
        sb.append(bVar.e());
        sb.append(m5010("\ueaa3\uf37f䃶ﾈ\ueaed\uf377䃶ﾞ\ueae7\uf358䃱ﾊ\ueaed\uf370䂸ￂ\ueaed\uf36e䃵ﾓ\ueab9").intern());
        sb.append(bVar.d() != null);
        d.k.a.d.a.e.a.b(str, sb.toString());
        if (bVar.e()) {
            this.o = bVar.r();
        } else {
            this.o = bVar.c(false);
        }
        this.n = bVar.q();
    }

    private boolean e() {
        return this.f5888h || this.f5889i;
    }

    private void f() {
        ExecutorService l;
        if (this.f5883c != null && (l = b.l()) != null) {
            l.execute(new a());
        }
    }

    private synchronized void g() {
        boolean z;
        boolean z2 = false;
        try {
            this.f5887g.a();
            z = true;
        } catch (IOException unused) {
            z = false;
        }
        if (z) {
            if (this.f5881a.K() > 1) {
                z2 = true;
            }
            n a2 = l.a(d.k.a.d.a.i.d.c());
            if (z2) {
                a(this.f5886f);
                if (a2 != null) {
                    a2.c(this.f5881a);
                } else {
                    this.f5886f.a(this.f5881a.q0(), this.f5881a.q());
                }
            } else if (a2 != null) {
                a2.c(this.f5881a);
            } else {
                this.f5886f.a(this.f5882b.l(), this.f5891k);
            }
        }
    }

    /* renamed from: ًٌٌٌٍَََُُُِِّّّّْٖٕٖٖٙٔٔٗٞٝٙٓ٘ٞٞٝٞٓٝٛٚٚ  reason: not valid java name and contains not printable characters */
    private static String m5010(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 60035));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 62235));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16537));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٍٍٍََُُُِْْْٕٟٕٜٖٕٖٕٟٟٓٙٛٗٞٝٛٔٝٛٝٚٔٚٞٓٞٛ  reason: not valid java name and contains not printable characters */
    private static int m5011(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1739136952);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void b() {
        if (!this.f5888h) {
            this.f5888h = true;
            f();
        }
    }

    public void c() {
        if (!this.f5889i) {
            this.f5889i = true;
            f();
        }
    }

    /* JADX WARN: Finally extract failed */
    public void d() throws com.ss.android.socialbase.downloader.d.a {
        if (!e() && this.f5882b != null) {
            long a2 = d.k.a.d.a.i.d.a(this.f5883c);
            if (a2 != 0) {
                long m = this.f5882b.m();
                try {
                    try {
                        this.f5887g = d.k.a.d.a.i.d.a(this.f5881a.v0(), this.f5881a.w0());
                        this.f5887g.a(this.f5891k);
                        InputStream a3 = this.f5883c.a();
                        if (a3 != null) {
                            byte[] bArr = new byte[this.l];
                            if (e()) {
                                if (a3 != null) {
                                    try {
                                        a3.close();
                                    } catch (IOException e2) {
                                        e2.printStackTrace();
                                    }
                                }
                                try {
                                    a(this.f5885e);
                                    if (this.f5887g != null) {
                                        g();
                                    }
                                    f fVar = this.f5887g;
                                    if (fVar != null) {
                                        try {
                                            fVar.b();
                                        } catch (IOException e3) {
                                            e3.printStackTrace();
                                        }
                                    }
                                } catch (Throwable th) {
                                    f fVar2 = this.f5887g;
                                    if (fVar2 != null) {
                                        try {
                                            fVar2.b();
                                        } catch (IOException e4) {
                                            e4.printStackTrace();
                                        }
                                    }
                                    throw th;
                                }
                            } else {
                                while (!e()) {
                                    int read = a3.read(bArr);
                                    if (read != -1) {
                                        if (!this.f5881a.m() && this.o > this.f5891k - this.m && this.o < (this.f5891k - this.m) + read) {
                                            read = (int) (this.o - (this.f5891k - this.m));
                                        }
                                        this.f5887g.a(bArr, 0, read);
                                        long j2 = read;
                                        this.f5891k += j2;
                                        boolean a4 = this.f5890j.a(j2);
                                        a(this.f5885e);
                                        a(a4);
                                        if (e()) {
                                            if (a3 != null) {
                                                try {
                                                    a3.close();
                                                } catch (IOException e5) {
                                                    e5.printStackTrace();
                                                }
                                            }
                                            try {
                                                a(this.f5885e);
                                                if (this.f5887g != null) {
                                                    g();
                                                }
                                                f fVar3 = this.f5887g;
                                                if (fVar3 != null) {
                                                    try {
                                                        fVar3.b();
                                                        return;
                                                    } catch (IOException e6) {
                                                        e6.printStackTrace();
                                                        return;
                                                    }
                                                } else {
                                                    return;
                                                }
                                            } catch (Throwable th2) {
                                                f fVar4 = this.f5887g;
                                                if (fVar4 != null) {
                                                    try {
                                                        fVar4.b();
                                                    } catch (IOException e7) {
                                                        e7.printStackTrace();
                                                    }
                                                }
                                                throw th2;
                                            }
                                        } else if (!this.f5881a.Z()) {
                                            throw new com.ss.android.socialbase.downloader.d.d();
                                        } else if (this.f5881a.m() || this.o < 0 || this.o > this.f5891k - this.m) {
                                        }
                                    }
                                    if (a3 != null) {
                                        try {
                                            a3.close();
                                        } catch (IOException e8) {
                                            e8.printStackTrace();
                                        }
                                    }
                                    try {
                                        a(this.f5885e);
                                        if (this.f5887g != null) {
                                            g();
                                        }
                                        f fVar5 = this.f5887g;
                                        if (fVar5 != null) {
                                            try {
                                                fVar5.b();
                                            } catch (IOException e9) {
                                                e9.printStackTrace();
                                            }
                                        }
                                        if (!this.f5881a.m()) {
                                            long j3 = this.f5891k - this.m;
                                            if (j3 >= 0 && this.o >= 0 && this.o != j3) {
                                                throw new com.ss.android.socialbase.downloader.d.a(1051, String.format(m5010("\ueaeb\uf37a䃷ﾛ\ueaef\uf37e䂹ﾛ\ueae2\uf36f䃸\uffdf\ueaef\uf37e䃷ﾘ\ueaf7\uf373䃂ￚ\ueae7\uf346䂹\uffde\ueabe\uf33b䃺ﾐ\ueaed\uf36f䃼ﾑ\ueaf7\uf33b䃵ﾚ\ueaed\uf37c䃭ﾗ\uead8\uf33e䃽ﾢ\ueaa3\uf37f䃶ﾈ\ueaed\uf377䃶ﾞ\ueae7\uf358䃱ﾊ\ueaed\uf370䃚ﾐ\ueaed\uf36f䃼ﾑ\ueaf7\uf357䃼ﾑ\uead8\uf33e䃽ﾢ\ueaaf\uf33b䃫ﾞ\ueaed\uf37c䃼ﾤ\ueaa6\uf37f䂵\uffdf\ueaa6\uf37f䂰\uffdf\ueaaf\uf33b䃺ﾊ\ueaf1\uf369䃼ﾑ\ueaf7\uf33b䃶ﾙ\ueae5\uf368䃼ﾋ\uead8\uf33e䃽ﾢ\ueaa3\uf337䂹ﾗ\ueae2\uf375䃽ﾓ\ueae6\uf33b䃪ﾋ\ueae2\uf369䃭\uffdf\ueae5\uf369䃶ﾒ\ueaa3\uf33e䃽").intern(), Long.valueOf(j3), Long.valueOf(a2), Long.valueOf(this.o), Long.valueOf(m), Long.valueOf(this.n), Long.valueOf(this.f5891k), Long.valueOf(this.m)));
                                            }
                                            return;
                                        }
                                        return;
                                    } catch (Throwable th3) {
                                        f fVar6 = this.f5887g;
                                        if (fVar6 != null) {
                                            try {
                                                fVar6.b();
                                            } catch (IOException e10) {
                                                e10.printStackTrace();
                                            }
                                        }
                                        throw th3;
                                    }
                                }
                                if (a3 != null) {
                                    try {
                                        a3.close();
                                    } catch (IOException e11) {
                                        e11.printStackTrace();
                                    }
                                }
                                try {
                                    a(this.f5885e);
                                    if (this.f5887g != null) {
                                        g();
                                    }
                                    f fVar7 = this.f5887g;
                                    if (fVar7 != null) {
                                        try {
                                            fVar7.b();
                                        } catch (IOException e12) {
                                            e12.printStackTrace();
                                        }
                                    }
                                } catch (Throwable th4) {
                                    f fVar8 = this.f5887g;
                                    if (fVar8 != null) {
                                        try {
                                            fVar8.b();
                                        } catch (IOException e13) {
                                            e13.printStackTrace();
                                        }
                                    }
                                    throw th4;
                                }
                            }
                        } else {
                            throw new com.ss.android.socialbase.downloader.d.a(1042, new IOException(m5010("\ueaea\uf375䃩ﾊ\ueaf7\uf348䃭ﾍ\ueae6\uf37a䃴\uffdf\ueaea\uf368䂹ﾑ\ueaf6\uf377䃵").intern()));
                        }
                    }
                } catch (com.ss.android.socialbase.downloader.d.a e14) {
                    throw e14;
                }
            } else {
                throw new g(1004, m5010("\ueaf7\uf373䃼\uffdf\ueae0\uf374䃷ﾋ\ueae6\uf375䃭ￒ\ueaef\uf37e䃷ﾘ\ueaf7\uf373䂹ﾖ\ueaf0\uf33b䂩").intern());
            }
        }
    }

    public long a() {
        return this.f5891k;
    }

    public void a(long j2, long j3, long j4) {
        this.f5891k = j2;
        this.m = j2;
        this.n = j3;
        this.o = j4;
    }

    public synchronized void a(long j2, long j3) {
        this.n = j2;
        this.o = j3;
    }

    private void a(boolean z) {
        long uptimeMillis = SystemClock.uptimeMillis();
        long j2 = this.f5891k - this.p;
        long j3 = uptimeMillis - this.q;
        if (z || d.k.a.d.a.i.d.a(j2, j3)) {
            g();
            this.p = this.f5891k;
            this.q = uptimeMillis;
        }
    }

    private void a(k kVar) {
        b bVar;
        b bVar2;
        if (kVar != null) {
            n nVar = null;
            boolean z = kVar instanceof d.k.a.d.a.c.c;
            if (!z || (nVar = l.a(d.k.a.d.a.i.d.c())) != null) {
                if (this.f5882b.e()) {
                    bVar = this.f5882b.f();
                } else {
                    bVar = this.f5882b;
                }
                if (bVar != null) {
                    bVar.b(this.f5891k);
                    if (!z || nVar == null) {
                        bVar2 = bVar;
                        kVar.a(bVar.l(), bVar.t(), bVar.b(), this.f5891k);
                    } else {
                        nVar.a(bVar.l(), bVar.t(), bVar.b(), this.f5891k);
                        bVar2 = bVar;
                    }
                    if (bVar2.i()) {
                        boolean z2 = false;
                        if (bVar2.j()) {
                            long k2 = bVar2.k();
                            if (k2 > this.f5891k) {
                                if (!z || nVar == null) {
                                    kVar.a(bVar2.l(), bVar2.b(), k2);
                                } else {
                                    nVar.a(bVar2.l(), bVar2.b(), k2);
                                }
                                z2 = true;
                            }
                        }
                        if (z2) {
                            return;
                        }
                        if (!z || nVar == null) {
                            kVar.a(bVar2.l(), bVar2.b(), this.f5891k);
                        } else {
                            nVar.a(bVar2.l(), bVar2.b(), this.f5891k);
                        }
                    }
                } else if (!this.f5882b.e()) {
                } else {
                    if (!z || nVar == null) {
                        kVar.a(this.f5882b.l(), this.f5882b.t(), this.f5891k);
                    } else {
                        nVar.a(this.f5882b.l(), this.f5882b.t(), this.f5891k);
                    }
                }
            }
        }
    }
}
