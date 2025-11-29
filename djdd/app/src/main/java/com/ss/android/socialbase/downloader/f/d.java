package com.ss.android.socialbase.downloader.f;

import android.util.SparseArray;
import com.duoduo.util.g;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.i;
import com.ss.android.socialbase.downloader.downloader.r;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.b.h;
import d.k.a.d.a.d.b0;
import d.k.a.d.a.d.c0;
import d.k.a.d.a.d.d0;
import d.k.a.d.a.d.e0;
import d.k.a.d.a.d.g0;
import d.k.a.d.a.d.s;
import d.k.a.d.a.d.w;
import d.k.a.d.a.d.x;
import d.k.a.d.a.e.a;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: DownloadTask.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    private c f5962a;

    /* renamed from: b  reason: collision with root package name */
    private i f5963b;

    /* renamed from: c  reason: collision with root package name */
    private Map<h, d0> f5964c;

    /* renamed from: d  reason: collision with root package name */
    private SparseArray<h> f5965d;

    /* renamed from: e  reason: collision with root package name */
    private SparseArray<d0> f5966e;

    /* renamed from: f  reason: collision with root package name */
    private SparseArray<d0> f5967f;

    /* renamed from: g  reason: collision with root package name */
    private SparseArray<d0> f5968g;

    /* renamed from: h  reason: collision with root package name */
    private g0 f5969h;

    /* renamed from: i  reason: collision with root package name */
    private c0 f5970i;

    /* renamed from: j  reason: collision with root package name */
    private s f5971j;

    /* renamed from: k  reason: collision with root package name */
    private e0 f5972k;
    private c.b l;
    private b0 m;
    private w n;
    private r o;
    private d.k.a.d.a.d.d p;
    private boolean q;
    private x r;

    public d() {
        this.f5964c = new ConcurrentHashMap();
        this.f5965d = new SparseArray<>();
        this.q = false;
        this.l = new c.b();
        this.f5966e = new SparseArray<>();
        this.f5967f = new SparseArray<>();
        this.f5968g = new SparseArray<>();
    }

    /* renamed from: ًًًًٌٌٌٍَِِّْْْْٜٖٕٖٟٜٖٖٜٜٔٞٙٗ٘ٙٛٓٙٔٗٗٙٙ  reason: not valid java name and contains not printable characters */
    private static String m5070(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59894));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 34244));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1861));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍٍََُِّّّّّّْْْْٜٕٖٜٖٚٛٝٙٗٓٗٝ٘ٙٞٚٞٝٗ٘  reason: not valid java name and contains not printable characters */
    private static int m5071(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 254656390;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public c a() {
        return this.f5962a;
    }

    public boolean b() {
        return this.q;
    }

    public c0 c() {
        return this.f5970i;
    }

    public s d() {
        return this.f5971j;
    }

    public e0 e() {
        return this.f5972k;
    }

    public i f() {
        return this.f5963b;
    }

    public r g() {
        return this.o;
    }

    public b0 h() {
        return this.m;
    }

    public w i() {
        return this.n;
    }

    public g0 j() {
        return this.f5969h;
    }

    public d.k.a.d.a.d.d k() {
        return this.p;
    }

    public x l() {
        return this.r;
    }

    public boolean m() {
        c cVar = this.f5962a;
        if (cVar != null) {
            return cVar.x();
        }
        return false;
    }

    public int n() {
        this.f5962a = this.l.a();
        com.ss.android.socialbase.downloader.downloader.c.c().a(this);
        c cVar = this.f5962a;
        if (cVar == null) {
            return 0;
        }
        return cVar.q0();
    }

    public int o() {
        c cVar = this.f5962a;
        if (cVar == null) {
            return 0;
        }
        return cVar.q0();
    }

    public void p() {
        a.b(m5070("\ue9b2薫ܲﾑ\ue99a薫ܤﾛ\ue9a2薥ܶﾔ").intern(), m5070("\ue985薥ܨﾚ\ue9d6薰ܤﾌ\ue99d藤ܯﾊ\ue985薰ݥﾋ\ue984薽܁ﾐ\ue981薪ܩﾐ\ue997薠ܬﾑ\ue991藨ݥﾌ\ue999藤ܤﾛ\ue992藤ܩﾖ\ue985薰ܠﾑ\ue993薶ݥﾖ\ue998藤ܩﾞ\ue985薰ݥﾋ\ue997薷ܮ\uffdf\ue99f薪ܶﾋ\ue993薥ܡ\uffdf\ue999薢ݥﾋ\ue984薽܁ﾐ\ue981薪ܩﾐ\ue997薠").intern());
        d(h.MAIN);
        d(h.SUB);
        d.k.a.d.a.f.a.a(this.f5972k, this.f5962a, new com.ss.android.socialbase.downloader.d.a((int) g.REPORT_ABUSE_ID, m5070("\ue99e薥ܶ\uffdf\ue997薪ܪﾋ\ue99e薡ܷ\uffdf\ue985薥ܨﾚ\ue9d6薰ܤﾌ\ue99d藨ݥﾞ\ue992薠ݥﾳ\ue99f薷ܱﾚ\ue998薡ܷ\uffdf\ue982薫ݥﾐ\ue99a薠ݥﾋ\ue997薷ܮ").intern()), 0);
    }

    public void a(boolean z) {
        this.q = z;
    }

    public d b(int i2, d0 d0Var) {
        if (d0Var != null) {
            synchronized (this.f5967f) {
                this.f5967f.put(i2, d0Var);
            }
            this.f5964c.put(h.SUB, d0Var);
            synchronized (this.f5965d) {
                this.f5965d.put(i2, h.SUB);
            }
        }
        return this;
    }

    public d c(int i2, d0 d0Var) {
        if (d0Var != null) {
            synchronized (this.f5968g) {
                this.f5968g.put(i2, d0Var);
            }
            this.f5964c.put(h.NOTIFICATION, d0Var);
            synchronized (this.f5965d) {
                this.f5965d.put(i2, h.NOTIFICATION);
            }
        }
        return this;
    }

    public d d(String str) {
        this.l.d(str);
        return this;
    }

    public d e(String str) {
        this.l.e(str);
        return this;
    }

    public d f(String str) {
        this.l.f(str);
        return this;
    }

    public d g(boolean z) {
        this.l.f(z);
        return this;
    }

    public d h(String str) {
        this.l.h(str);
        return this;
    }

    public d i(boolean z) {
        this.l.g(z);
        return this;
    }

    public d j(boolean z) {
        this.l.j(z);
        return this;
    }

    public d k(boolean z) {
        this.l.h(z);
        return this;
    }

    public d l(boolean z) {
        this.l.k(z);
        return this;
    }

    public d a(i iVar) {
        this.f5963b = iVar;
        return this;
    }

    public d d(boolean z) {
        this.l.d(z);
        return this;
    }

    public d e(boolean z) {
        this.l.c(z);
        return this;
    }

    public d f(boolean z) {
        this.l.e(z);
        return this;
    }

    public d g(String str) {
        this.l.g(str);
        return this;
    }

    public d h(boolean z) {
        this.l.i(z);
        return this;
    }

    public d m(boolean z) {
        this.l.l(z);
        return this;
    }

    private void d(h hVar) {
        SparseArray<d0> a2 = a(hVar);
        synchronized (a2) {
            for (int i2 = 0; i2 < a2.size(); i2++) {
                d0 d0Var = a2.get(a2.keyAt(i2));
                if (d0Var != null) {
                    com.ss.android.socialbase.downloader.downloader.c.c().b(o(), d0Var, hVar, false);
                }
            }
        }
    }

    public d a(r rVar) {
        this.o = rVar;
        return this;
    }

    public d a(d0 d0Var) {
        return d0Var == null ? this : a(d0Var.hashCode(), d0Var);
    }

    public d a(int i2, d0 d0Var) {
        if (d0Var != null) {
            synchronized (this.f5966e) {
                this.f5966e.put(i2, d0Var);
            }
            this.f5964c.put(h.MAIN, d0Var);
            synchronized (this.f5965d) {
                this.f5965d.put(i2, h.MAIN);
            }
        }
        return this;
    }

    public d(c cVar) {
        this();
        this.f5962a = cVar;
    }

    public d b(d0 d0Var) {
        return d0Var == null ? this : c(d0Var.hashCode(), d0Var);
    }

    public d c(String str) {
        this.l.c(str);
        return this;
    }

    public d b(String str) {
        this.l.b(str);
        return this;
    }

    public d c(boolean z) {
        this.l.b(z);
        return this;
    }

    public d b(boolean z) {
        this.l.a(z);
        return this;
    }

    public d c(int i2) {
        this.l.c(i2);
        return this;
    }

    public d b(int i2) {
        this.l.b(i2);
        return this;
    }

    public d0 c(h hVar) {
        return this.f5964c.get(hVar);
    }

    public d a(g0 g0Var) {
        this.f5969h = g0Var;
        return this;
    }

    public int b(h hVar) {
        int size;
        SparseArray<d0> a2 = a(hVar);
        if (a2 == null) {
            return 0;
        }
        synchronized (a2) {
            size = a2.size();
        }
        return size;
    }

    public d a(c0 c0Var) {
        this.f5970i = c0Var;
        return this;
    }

    public d a(s sVar) {
        this.f5971j = sVar;
        return this;
    }

    public d a(e0 e0Var) {
        this.f5972k = e0Var;
        return this;
    }

    public d a(d.k.a.d.a.d.d dVar) {
        this.p = dVar;
        return this;
    }

    public void b(int i2, d0 d0Var, h hVar, boolean z) {
        Map<h, d0> map;
        if (d0Var != null) {
            if (z && (map = this.f5964c) != null) {
                map.put(hVar, d0Var);
                synchronized (this.f5965d) {
                    this.f5965d.put(i2, hVar);
                }
            }
            SparseArray<d0> a2 = a(hVar);
            if (a2 != null) {
                synchronized (a2) {
                    a2.put(i2, d0Var);
                }
            }
        }
    }

    public d a(b0 b0Var) {
        this.m = b0Var;
        return this;
    }

    public d a(w wVar) {
        this.n = wVar;
        return this;
    }

    public d a(String str) {
        this.l.a(str);
        return this;
    }

    public d a(List<e> list) {
        this.l.a(list);
        return this;
    }

    public d a(int i2) {
        this.l.a(i2);
        return this;
    }

    public d a(d.k.a.d.a.b.g gVar) {
        this.l.a(gVar);
        return this;
    }

    public d a(x xVar) {
        this.r = xVar;
        return this;
    }

    public SparseArray<d0> a(h hVar) {
        if (hVar == h.MAIN) {
            return this.f5966e;
        }
        if (hVar == h.SUB) {
            return this.f5967f;
        }
        if (hVar == h.NOTIFICATION) {
            return this.f5968g;
        }
        return null;
    }

    public void b(g0 g0Var) {
        this.f5969h = g0Var;
    }

    public d0 a(h hVar, int i2) {
        SparseArray<d0> a2 = a(hVar);
        if (a2 == null || i2 < 0) {
            return null;
        }
        synchronized (a2) {
            if (i2 >= a2.size()) {
                return null;
            }
            return a2.get(a2.keyAt(i2));
        }
    }

    public void a(int i2, d0 d0Var, h hVar, boolean z) {
        int indexOfValue;
        SparseArray<d0> a2 = a(hVar);
        if (a2 != null) {
            synchronized (a2) {
                if (z) {
                    if (this.f5964c.containsKey(hVar)) {
                        d0Var = this.f5964c.get(hVar);
                        this.f5964c.remove(hVar);
                    }
                    if (d0Var != null && (indexOfValue = a2.indexOfValue(d0Var)) >= 0 && indexOfValue < a2.size()) {
                        a2.removeAt(indexOfValue);
                    }
                } else {
                    a2.remove(i2);
                    synchronized (this.f5965d) {
                        h hVar2 = this.f5965d.get(i2);
                        if (hVar2 != null && this.f5964c.containsKey(hVar2)) {
                            this.f5964c.remove(hVar2);
                            this.f5965d.remove(i2);
                        }
                    }
                }
            }
        } else if (z && this.f5964c.containsKey(hVar)) {
            this.f5964c.remove(hVar);
        }
    }

    private void a(SparseArray<d0> sparseArray, SparseArray<d0> sparseArray2) {
        sparseArray.clear();
        for (int i2 = 0; i2 < sparseArray2.size(); i2++) {
            int keyAt = sparseArray2.keyAt(i2);
            d0 d0Var = sparseArray2.get(keyAt);
            if (d0Var != null) {
                sparseArray.put(keyAt, d0Var);
            }
        }
    }

    public void a(SparseArray<d0> sparseArray, h hVar) {
        if (sparseArray != null) {
            try {
                if (hVar == h.MAIN) {
                    synchronized (this.f5966e) {
                        a(this.f5966e, sparseArray);
                    }
                } else if (hVar == h.SUB) {
                    synchronized (this.f5967f) {
                        a(this.f5967f, sparseArray);
                    }
                } else if (hVar == h.NOTIFICATION) {
                    synchronized (this.f5968g) {
                        a(this.f5968g, sparseArray);
                    }
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}
