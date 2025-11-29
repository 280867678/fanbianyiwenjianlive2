package com.ss.android.socialbase.downloader.impls;

import android.app.Notification;
import com.duoduo.util.g;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.k;
import com.ss.android.socialbase.downloader.downloader.n;
import com.ss.android.socialbase.downloader.f.b;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.b.h;
import d.k.a.d.a.d.d0;
import d.k.a.d.a.d.g0;
import d.k.a.d.a.d.x;
import d.k.a.d.a.e.a;
import d.k.a.d.a.i.d;
import java.util.List;

/* compiled from: ProcessDownloadHandler.java */
/* loaded from: classes.dex */
public class p implements n {

    /* renamed from: a  reason: collision with root package name */
    private final a f6035a;

    /* renamed from: b  reason: collision with root package name */
    private final k f6036b;

    /* renamed from: c  reason: collision with root package name */
    private final com.ss.android.socialbase.downloader.downloader.p f6037c;

    public p() {
        this(false);
    }

    /* renamed from: ًََََُُِِِْْْْٜٕٖٜٜٕٖٕٕٔٗٝٔٛ٘ٞٙٙ٘ٗٞ٘ٙٓٞٛ  reason: not valid java name and contains not printable characters */
    private static String m5134(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 7853));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 2690));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5312));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٌٍٍََُِْٖٕٟٕٛ٘ٞ٘ٗٚٓٛٓٗٞٙٔٔٞٗٝٗٓٞ٘ٚٝ  reason: not valid java name and contains not printable characters */
    private static int m5135(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1194014268);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            aVar.f(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public long b(int i2) {
        c c2;
        k kVar = this.f6036b;
        if (kVar == null || (c2 = kVar.c(i2)) == null) {
            return 0L;
        }
        int K = c2.K();
        if (K <= 1) {
            return c2.q();
        }
        List<b> i3 = this.f6036b.i(i2);
        if (i3 == null || i3.size() != K) {
            return 0L;
        }
        return d.b(i3);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void c() {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean c(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            return aVar.q(i2);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public int d(int i2) {
        c e2;
        a aVar = this.f6035a;
        if (aVar == null || (e2 = aVar.e(i2)) == null) {
            return 0;
        }
        return e2.A0();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void e(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            aVar.i(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean f() {
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean f(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            return aVar.a(i2);
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public c g(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            return aVar.e(i2);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<b> h(int i2) {
        return this.f6036b.i(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void i(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            aVar.h(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void j(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            aVar.g(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public int k(int i2) {
        return com.ss.android.socialbase.downloader.downloader.c.c().a(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean l(int i2) {
        return this.f6036b.b(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void m(int i2) {
        this.f6036b.e(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean n(int i2) {
        return this.f6036b.d(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public g0 o(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            return aVar.k(i2);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void p(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            aVar.o(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public d.k.a.d.a.d.d q(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            return aVar.j(i2);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void r(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            aVar.p(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public x t(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            return aVar.l(i2);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void u(int i2) {
        a.a(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean w(int i2) {
        a aVar = this.f6035a;
        if (aVar != null) {
            return aVar.m(i2);
        }
        return false;
    }

    public p(boolean z) {
        this.f6035a = com.ss.android.socialbase.downloader.downloader.b.t();
        this.f6036b = com.ss.android.socialbase.downloader.downloader.b.p();
        if (!z) {
            this.f6037c = com.ss.android.socialbase.downloader.downloader.b.q();
        } else {
            this.f6037c = com.ss.android.socialbase.downloader.downloader.b.r();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a() {
        a aVar = this.f6035a;
        if (aVar != null) {
            aVar.b();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<c> c(String str) {
        k kVar = this.f6036b;
        if (kVar != null) {
            return kVar.c(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void e() {
        this.f6036b.b();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<c> d(String str) {
        a aVar = this.f6035a;
        if (aVar != null) {
            return aVar.a(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<c> a(String str) {
        k kVar = this.f6036b;
        if (kVar == null) {
            return null;
        }
        kVar.a(str);
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean c(c cVar) {
        return this.f6036b.a(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean d() {
        return this.f6036b.c();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(List<String> list) {
        a aVar = this.f6035a;
        if (aVar != null) {
            aVar.a(list);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public c b(String str, String str2) {
        return g(com.ss.android.socialbase.downloader.downloader.b.a(str, str2));
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public int a(String str, String str2) {
        return com.ss.android.socialbase.downloader.downloader.b.a(str, str2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, int i3, d0 d0Var, h hVar, boolean z) {
        a aVar = this.f6035a;
        if (aVar != null) {
            aVar.a(i2, i3, d0Var, hVar, z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<c> b(String str) {
        k kVar = this.f6036b;
        if (kVar != null) {
            return kVar.b(str);
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean a(c cVar) {
        if (cVar == null) {
            return false;
        }
        boolean a2 = d.a(cVar.A0(), cVar.u0(), cVar.r0());
        if (a2) {
            p(cVar.q0());
        }
        return a2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(int i2, int i3, d0 d0Var, h hVar, boolean z) {
        a aVar = this.f6035a;
        if (aVar != null) {
            aVar.b(i2, i3, d0Var, hVar, z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, Notification notification) {
        com.ss.android.socialbase.downloader.downloader.p pVar = this.f6037c;
        if (pVar != null) {
            pVar.a(i2, notification);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean b() {
        return com.ss.android.socialbase.downloader.downloader.b.z();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(com.ss.android.socialbase.downloader.f.d dVar) {
        com.ss.android.socialbase.downloader.downloader.p pVar = this.f6037c;
        if (pVar != null) {
            pVar.a(dVar);
        } else if (dVar != null) {
            d.k.a.d.a.f.a.a(dVar.e(), dVar.a(), new com.ss.android.socialbase.downloader.d.a((int) g.REPORT_ABUSE_ID, m5134("ỉ૭ᒷﾑề૭ᒡﾛỾ૧ᒲﾉỄૡᒥﾷỌ૬ᒤﾓỈ૰ᓠﾖỞઢᒮﾊề૮").intern()), dVar.a() != null ? dVar.a().A0() : 0);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(boolean z, boolean z2) {
        com.ss.android.socialbase.downloader.downloader.p pVar = this.f6037c;
        if (pVar != null) {
            pVar.a(z2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(com.ss.android.socialbase.downloader.f.d dVar) {
        com.ss.android.socialbase.downloader.downloader.p pVar = this.f6037c;
        if (pVar != null) {
            pVar.b(dVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(c cVar) {
        this.f6036b.b(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(int i2, List<b> list) {
        this.f6036b.b(i2, list);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, boolean z) {
        com.ss.android.socialbase.downloader.downloader.c.c().a(i2, z);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(b bVar) {
        this.f6036b.a(bVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, int i3, long j2) {
        this.f6036b.a(i2, i3, j2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, int i3, int i4, long j2) {
        this.f6036b.a(i2, i3, i4, j2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, int i3, int i4, int i5) {
        this.f6036b.a(i2, i3, i4, i5);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, List<b> list) {
        this.f6036b.a(i2, list);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(d.k.a.d.a.d.h hVar) {
        com.ss.android.socialbase.downloader.downloader.b.a(hVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, int i3) {
        if (com.ss.android.socialbase.downloader.downloader.b.e() != null) {
            for (d.k.a.d.a.d.h hVar : com.ss.android.socialbase.downloader.downloader.b.e()) {
                if (hVar != null) {
                    hVar.a(i3, i2);
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, g0 g0Var) {
        a aVar = this.f6035a;
        if (aVar != null) {
            aVar.a(i2, g0Var);
        }
    }
}
