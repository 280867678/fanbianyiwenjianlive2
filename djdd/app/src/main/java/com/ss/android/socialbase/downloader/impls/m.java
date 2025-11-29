package com.ss.android.socialbase.downloader.impls;

import android.app.Notification;
import android.os.RemoteException;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.j;
import com.ss.android.socialbase.downloader.downloader.n;
import com.ss.android.socialbase.downloader.f.a;
import com.ss.android.socialbase.downloader.f.b;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.d.f0;
import d.k.a.d.a.d.g;
import d.k.a.d.a.d.p;
import d.k.a.d.a.i.d;
import d.k.a.d.a.i.e;
import java.util.List;

/* compiled from: IndependentDownloadBinder.java */
/* loaded from: classes.dex */
public class m extends j.a {

    /* renamed from: b  reason: collision with root package name */
    private static final String f6024b = m.class.getSimpleName();

    /* renamed from: a  reason: collision with root package name */
    private final n f6025a = new p(true);

    /* renamed from: ًًًٌٌٌٍَََُُُِِِّّْٟٟٖٕٟٜٕٛٝٓٙٛٞٛٙٔٔٙٗٚٚ  reason: not valid java name and contains not printable characters */
    private static String m5126(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 64588));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 18817));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 64051));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٍَُُِِِِّّْْْٕٜٟٟٜٞٛٔٙٙٓٞ٘ٙٗٙٓٗ٘ٔٚٙٗٗٙٔ  reason: not valid java name and contains not printable characters */
    private static int m5127(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1357285772;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(a aVar) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(e.a(aVar));
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public long b(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return 0L;
        }
        return nVar.b(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public boolean c(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return false;
        }
        return nVar.c(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public int d(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return 0;
        }
        return nVar.d(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void e(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.e(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public boolean f(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return false;
        }
        return nVar.f(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public c g(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return null;
        }
        return nVar.g(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public List<b> h(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return null;
        }
        return nVar.h(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void i(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.i(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void j(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.j(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public int k(int i2) throws RemoteException {
        return com.ss.android.socialbase.downloader.downloader.c.c().b(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public boolean l(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return false;
        }
        return nVar.l(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void m(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.m(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public boolean n(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return false;
        }
        return nVar.n(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public f0 o(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return null;
        }
        return e.a(nVar.o(i2));
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void p(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.p(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public d.k.a.d.a.d.c q(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return null;
        }
        return e.a(nVar.q(i2));
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void r(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.r(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public d.k.a.d.a.d.n t(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return null;
        }
        return e.a(nVar.t(i2));
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public boolean u(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return false;
        }
        return nVar.w(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void w(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.u(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(int i2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public c b(String str, String str2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return null;
        }
        return nVar.b(str, str2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public List<c> c(String str) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return null;
        }
        return nVar.d(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public List<c> d(String str) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return null;
        }
        return nVar.c(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a() throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public List<c> b(String str) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return null;
        }
        return nVar.b(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public boolean c() throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return false;
        }
        return nVar.d();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void d() throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.e();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public int a(String str, String str2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return 0;
        }
        return nVar.a(str, str2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void b(int i2, int i3, p pVar, int i4, boolean z) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(i2, i3, e.a(pVar), d.d(i4), z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public List<c> a(String str) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return null;
        }
        return nVar.a(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public boolean b() throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return false;
        }
        return nVar.b();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(List<String> list) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(list);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public boolean b(c cVar) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return false;
        }
        return nVar.c(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(int i2, int i3, p pVar, int i4, boolean z) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.b(i2, i3, e.a(pVar), d.d(i4), z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void b(int i2, List<b> list) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(i2, list);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public boolean a(c cVar) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar == null) {
            return false;
        }
        return nVar.a(cVar);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(int i2, Notification notification) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(i2, notification);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(boolean z) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(true, z);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(int i2, boolean z) throws RemoteException {
        com.ss.android.socialbase.downloader.downloader.c.c().b(i2, z);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(b bVar) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(bVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(int i2, int i3, long j2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(i2, i3, j2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(int i2, int i3, int i4, long j2) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(i2, i3, i4, j2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(int i2, int i3, int i4, int i5) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(i2, i3, i4, i5);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(int i2, List<b> list) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.b(i2, list);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(g gVar) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(e.a(gVar));
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(int i2, int i3) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(i2, i3);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.j
    public void a(int i2, f0 f0Var) throws RemoteException {
        n nVar = this.f6025a;
        if (nVar != null) {
            nVar.a(i2, e.a(f0Var));
        }
    }
}
