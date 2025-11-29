package com.ss.android.socialbase.downloader.downloader;

import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.duoduo.util.g;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.f.d;
import com.ss.android.socialbase.downloader.impls.DownloadHandleService;
import com.ss.android.socialbase.downloader.impls.l;
import d.k.a.d.a.b.h;
import d.k.a.d.a.d.b;
import d.k.a.d.a.d.d0;
import d.k.a.d.a.d.g0;
import d.k.a.d.a.d.x;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DownloadProcessDispatcher.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: d  reason: collision with root package name */
    private static volatile c f5874d;

    /* renamed from: a  reason: collision with root package name */
    private volatile SparseArray<Boolean> f5875a = new SparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    private Handler f5876b = new Handler(Looper.getMainLooper());

    /* renamed from: c  reason: collision with root package name */
    private volatile List<b> f5877c = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DownloadProcessDispatcher.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ n f5878a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d f5879b;

        a(n nVar, d dVar) {
            this.f5878a = nVar;
            this.f5879b = dVar;
        }

        /* renamed from: ًٌٌٍَُُُِّّّْْٕٟٜٜٜٜٟٙٛٓٗ٘ٔٓٞٝ٘ٚٚٝٓٛٛٙٚٚ  reason: not valid java name and contains not printable characters */
        private static int m5008(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 371414823;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍٍٍٍََُِّّّّٟٜٜٜٖٕٟٕٗٛٞٙٗٙ٘ٞٚٛٚٝٝٝٞ٘  reason: not valid java name and contains not printable characters */
        private static String m5009(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 46168));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17853));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 64870));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f5878a.b(this.f5879b);
        }
    }

    public static c c() {
        if (f5874d == null) {
            synchronized (c.class) {
                f5874d = new c();
            }
        }
        return f5874d;
    }

    /* renamed from: ٌٌٌٌٌٍَُُِِّْْٟٜٖٜٖٖٖٝٞٓٔٙٙٚ٘ٛٝٗٙٔٓٚٚٝٔٙ  reason: not valid java name and contains not printable characters */
    private static int m5006(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 669792379;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٍٍٍَُُُُِّّْْٕٖٟٕٜٟٜٛٝٙٔ٘٘ٔٓٔٚ٘ٗٙٙٗٞٗ  reason: not valid java name and contains not printable characters */
    private static String m5007(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 20119));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12165));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 62181));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public void a() {
        synchronized (this.f5877c) {
            for (b bVar : this.f5877c) {
                if (bVar != null) {
                    bVar.a();
                }
            }
        }
    }

    public synchronized void b(int i2, boolean z) {
        this.f5875a.put(i2, z ? Boolean.TRUE : Boolean.FALSE);
    }

    public void d(int i2) {
        n c2 = c(i2);
        if (c2 != null) {
            c2.a(i2);
        }
    }

    public void e(int i2) {
        if (d.k.a.d.a.i.d.b()) {
            n a2 = l.a(false);
            if (a2 != null) {
                a2.j(i2);
            }
            n a3 = l.a(true);
            if (a3 != null) {
                a3.j(i2);
                return;
            }
            return;
        }
        n c2 = c(i2);
        if (c2 != null) {
            c2.j(i2);
        }
        l.a(true).a(2, i2);
    }

    public boolean f(int i2) {
        n c2 = c(i2);
        if (c2 == null) {
            return false;
        }
        return c2.c(i2);
    }

    public void g(int i2) {
        n c2 = c(i2);
        if (c2 != null) {
            c2.i(i2);
        }
    }

    public void h(int i2) {
        n c2 = c(i2);
        if (c2 != null) {
            c2.e(i2);
        }
    }

    public boolean i(int i2) {
        n c2 = c(i2);
        if (c2 == null) {
            return false;
        }
        return c2.f(i2);
    }

    public com.ss.android.socialbase.downloader.f.c j(int i2) {
        n c2 = c(i2);
        if (c2 == null) {
            return null;
        }
        return c2.g(i2);
    }

    public g0 k(int i2) {
        n c2 = c(i2);
        if (c2 == null) {
            return null;
        }
        return c2.o(i2);
    }

    public d.k.a.d.a.d.d l(int i2) {
        n c2 = c(i2);
        if (c2 == null) {
            return null;
        }
        return c2.q(i2);
    }

    public void m(int i2) {
        n c2 = c(i2);
        if (c2 != null) {
            c2.p(i2);
        }
    }

    public void n(int i2) {
        n c2 = c(i2);
        if (c2 != null) {
            c2.r(i2);
        }
    }

    public boolean o(int i2) {
        n c2 = c(i2);
        if (c2 == null) {
            return false;
        }
        return c2.w(i2);
    }

    public void p(int i2) {
        if (i2 != 0) {
            b(i2, Boolean.TRUE.booleanValue());
            n a2 = l.a(true);
            if (a2 != null) {
                a2.c();
            }
        }
    }

    public x q(int i2) {
        n c2 = c(i2);
        if (c2 == null) {
            return null;
        }
        return c2.t(i2);
    }

    public synchronized int b(int i2) {
        if (this.f5875a.get(i2) == null) {
            return -1;
        }
        return this.f5875a.get(i2).booleanValue() ? 1 : 0;
    }

    private n b(d dVar) {
        com.ss.android.socialbase.downloader.f.c a2;
        List<com.ss.android.socialbase.downloader.f.b> h2;
        if (dVar == null || (a2 = dVar.a()) == null) {
            return null;
        }
        boolean k2 = a2.k();
        boolean z = true;
        if (d.k.a.d.a.i.d.d() || !d.k.a.d.a.i.d.b()) {
            k2 = true;
        }
        int a3 = a(a2.q0());
        if (a3 >= 0 && a3 != k2) {
            try {
                if (a3 == 1) {
                    if (d.k.a.d.a.i.d.b()) {
                        l.a(true).a(a2.q0());
                        com.ss.android.socialbase.downloader.f.c g2 = l.a(true).g(a2.q0());
                        if (g2 != null) {
                            l.a(false).b(g2);
                        }
                        if (g2.K() > 1 && (h2 = l.a(true).h(a2.q0())) != null) {
                            l.a(false).b(a2.q0(), d.k.a.d.a.i.d.a(h2));
                        }
                    }
                } else if (d.k.a.d.a.i.d.b()) {
                    l.a(false).a(a2.q0());
                    List<com.ss.android.socialbase.downloader.f.b> h3 = l.a(false).h(a2.q0());
                    if (h3 != null) {
                        l.a(true).b(a2.q0(), d.k.a.d.a.i.d.a(h3));
                    }
                } else {
                    dVar.a(true);
                    l.a(true).a(1, a2.q0());
                }
            } catch (Throwable unused) {
            }
        }
        a(a2.q0(), k2);
        if (!k2) {
            z = false;
        }
        return l.a(z);
    }

    public n c(int i2) {
        boolean z = true;
        if (a(i2) != 1 || d.k.a.d.a.i.d.d()) {
            z = false;
        }
        return l.a(z);
    }

    public void a(int i2, boolean z) {
        b(i2, z);
        if (!d.k.a.d.a.i.d.d() && l.a(true).f()) {
            l.a(true).a(i2, z);
        }
        if (!b.c() && !d.k.a.d.a.i.d.d() && !d.k.a.d.a.i.d.b()) {
            try {
                Intent intent = new Intent(b.y(), DownloadHandleService.class);
                intent.setAction(m5007("仴\u2fea\uf288\uffd1令⿶\uf2cbﾞ仹\u2fe1\uf297ﾐ仾\u2fe1\uf2cbﾛ仸⿲\uf28bﾓ仸\u2fe4\uf281ﾚ以⾫\uf284ﾜ代\u2fec\uf28aﾑ亹⿕\uf2b7ﾰ仔⿀\uf2b6ﾬ仈⿋\uf2aaﾫ仞⿃\uf2bc").intern());
                intent.putExtra(m5007("仲\u2ffd\uf291ﾍ件\u2fda\uf281ﾐ仠\u2feb\uf289ﾐ件\u2fe1\uf2baﾖ仳").intern(), i2);
                b.y().startService(intent);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public List<com.ss.android.socialbase.downloader.f.c> c(String str) {
        SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray = new SparseArray<>();
        n a2 = l.a(false);
        List<com.ss.android.socialbase.downloader.f.c> list = null;
        List<com.ss.android.socialbase.downloader.f.c> d2 = a2 != null ? a2.d(str) : null;
        n a3 = l.a(true);
        if (a3 != null) {
            list = a3.d(str);
        }
        return a(d2, list, sparseArray);
    }

    public int a(int i2) {
        if (d.k.a.d.a.i.d.d() || !l.a(true).f()) {
            return b(i2);
        }
        return l.a(true).k(i2);
    }

    public int a(String str, String str2) {
        return b.a(str, str2);
    }

    private List<com.ss.android.socialbase.downloader.f.c> a(List<com.ss.android.socialbase.downloader.f.c> list, List<com.ss.android.socialbase.downloader.f.c> list2, SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (com.ss.android.socialbase.downloader.f.c cVar : list) {
                if (cVar != null && sparseArray.get(cVar.q0()) == null) {
                    sparseArray.put(cVar.q0(), cVar);
                }
            }
        }
        if (list2 != null) {
            for (com.ss.android.socialbase.downloader.f.c cVar2 : list2) {
                if (cVar2 != null && sparseArray.get(cVar2.q0()) == null) {
                    sparseArray.put(cVar2.q0(), cVar2);
                }
            }
        }
        for (int i2 = 0; i2 < sparseArray.size(); i2++) {
            arrayList.add(sparseArray.get(sparseArray.keyAt(i2)));
        }
        return arrayList;
    }

    public void b() {
        n a2 = l.a(false);
        if (a2 != null) {
            a2.a();
        }
        n a3 = l.a(true);
        if (a3 != null) {
            a3.a();
        }
    }

    public List<com.ss.android.socialbase.downloader.f.c> a(String str) {
        SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray = new SparseArray<>();
        n a2 = l.a(false);
        List<com.ss.android.socialbase.downloader.f.c> list = null;
        List<com.ss.android.socialbase.downloader.f.c> b2 = a2 != null ? a2.b(str) : null;
        n a3 = l.a(true);
        if (a3 != null) {
            list = a3.b(str);
        }
        return a(b2, list, sparseArray);
    }

    public com.ss.android.socialbase.downloader.f.c b(String str, String str2) {
        int a2 = a(str, str2);
        n c2 = c(a2);
        if (c2 == null) {
            return null;
        }
        return c2.g(a2);
    }

    public void b(int i2, d0 d0Var, h hVar, boolean z) {
        n c2 = c(i2);
        if (c2 != null) {
            c2.b(i2, d0Var.hashCode(), d0Var, hVar, z);
        }
    }

    public List<com.ss.android.socialbase.downloader.f.c> b(String str) {
        SparseArray<com.ss.android.socialbase.downloader.f.c> sparseArray = new SparseArray<>();
        n a2 = l.a(false);
        List<com.ss.android.socialbase.downloader.f.c> list = null;
        List<com.ss.android.socialbase.downloader.f.c> c2 = a2 != null ? a2.c(str) : null;
        n a3 = l.a(true);
        if (a3 != null) {
            list = a3.c(str);
        }
        return a(c2, list, sparseArray);
    }

    public void a(List<String> list) {
        n a2 = l.a(false);
        if (a2 != null) {
            a2.a(list);
        }
        n a3 = l.a(true);
        if (a3 != null) {
            a3.a(list);
        }
    }

    public void a(int i2, d0 d0Var, h hVar, boolean z) {
        n c2 = c(i2);
        if (c2 != null) {
            c2.a(i2, d0Var == null ? 0 : d0Var.hashCode(), d0Var, hVar, z);
        }
    }

    public boolean a(com.ss.android.socialbase.downloader.f.c cVar) {
        n c2;
        if (cVar == null || (c2 = c(cVar.q0())) == null) {
            return false;
        }
        return c2.a(cVar);
    }

    public void a(d dVar) {
        n b2 = b(dVar);
        if (b2 == null) {
            if (dVar != null) {
                d.k.a.d.a.f.a.a(dVar.e(), dVar.a(), new com.ss.android.socialbase.downloader.d.a((int) g.REPORT_ABUSE_ID, m5007("代⿷\uf29cﾻ仸⿲\uf28bﾓ仸\u2fe4\uf281\uffdf仵⿰\uf291\uffdf仰\u2fe0\uf291ﾻ仸⿲\uf28bﾓ仸\u2fe4\uf281ﾷ件\u2feb\uf281ﾓ仲⿷\uf2c5ﾙ件\u2fec\uf289ﾚ仳").intern()), dVar.a() != null ? dVar.a().A0() : 0);
            }
        } else if (dVar.b()) {
            this.f5876b.postDelayed(new a(b2, dVar), 500L);
        } else {
            b2.b(dVar);
        }
    }
}
