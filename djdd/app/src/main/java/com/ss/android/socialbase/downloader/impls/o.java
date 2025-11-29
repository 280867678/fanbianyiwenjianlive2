package com.ss.android.socialbase.downloader.impls;

import android.app.Notification;
import android.os.IBinder;
import android.os.RemoteException;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.IndependentProcessDownloadService;
import com.ss.android.socialbase.downloader.downloader.b;
import com.ss.android.socialbase.downloader.downloader.f;
import com.ss.android.socialbase.downloader.downloader.j;
import com.ss.android.socialbase.downloader.downloader.n;
import com.ss.android.socialbase.downloader.downloader.p;
import com.ss.android.socialbase.downloader.f.c;
import d.k.a.d.a.d.d0;
import d.k.a.d.a.d.g0;
import d.k.a.d.a.d.h;
import d.k.a.d.a.d.x;
import d.k.a.d.a.i.d;
import d.k.a.d.a.i.e;
import java.util.List;

/* compiled from: IndependentProcessDownloadHandler.java */
/* loaded from: classes.dex */
public class o implements n, com.ss.android.socialbase.downloader.downloader.o {

    /* renamed from: d  reason: collision with root package name */
    private static final String f6030d = "o";

    /* renamed from: a  reason: collision with root package name */
    private volatile j f6031a;

    /* renamed from: c  reason: collision with root package name */
    private n f6033c = new p();

    /* renamed from: b  reason: collision with root package name */
    private p<IndependentProcessDownloadService> f6032b = b.r();

    /* compiled from: IndependentProcessDownloadHandler.java */
    /* loaded from: classes.dex */
    class a implements h {
        a() {
        }

        /* renamed from: ًًًًٍٍُِِّّْٟٕٟٜٜٕٖٖٗٛٚٞٓٞٚٝٓٓٙٓٓٗٛٔٔ٘ٞٓ  reason: not valid java name and contains not printable characters */
        private static int m5132(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1976838346;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٍٍٍََُُِّْٟٖٜٟٟٜٓٝٛ٘ٝٓٞٓٙٓٓ٘ٛ٘ٙٙٙٔ٘ٝ  reason: not valid java name and contains not printable characters */
        private static String m5133(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 60988));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44060));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33423));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.k.a.d.a.d.h
        public void a(int i2, int i3) {
            if (i3 == 1) {
                f.a(b.y()).a(i2);
                List<com.ss.android.socialbase.downloader.f.b> h2 = l.a(false).h(i2);
                if (h2 != null) {
                    l.a(true).b(i2, d.a(h2));
                }
            } else if (i3 == 2) {
                f.a(b.y()).b(i2);
            }
        }
    }

    public o() {
        this.f6032b.a(this);
    }

    /* renamed from: ٌٍَََََُِّٕٖٕٜٕٟٕٟٜٕٜٜٞٔ٘٘ٛٞٗٗٚٝٛٓٚٝٓٗٙٔ  reason: not valid java name and contains not printable characters */
    private static int m5130(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-959151953);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌَِِِّّْْْْٖٜٖٖٟٕٖ٘ٗٞٙٔٛٝٗٓٛٔٔٗٙٙٙٗ٘  reason: not valid java name and contains not printable characters */
    private static String m5131(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 59584));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 55755));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 50856));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2) {
        if (this.f6031a != null) {
            try {
                this.f6031a.a(i2);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public long b(int i2) {
        if (this.f6031a == null) {
            return 0L;
        }
        try {
            return this.f6031a.b(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(c cVar) {
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean c(int i2) {
        if (this.f6031a == null) {
            return false;
        }
        try {
            return this.f6031a.c(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public int d(int i2) {
        if (this.f6031a == null) {
            return 0;
        }
        try {
            return this.f6031a.d(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void e(int i2) {
        if (this.f6031a != null) {
            try {
                this.f6031a.e(i2);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean f(int i2) {
        if (this.f6031a == null) {
            return false;
        }
        try {
            return this.f6031a.f(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public c g(int i2) {
        if (this.f6031a == null) {
            return this.f6033c.g(i2);
        }
        try {
            return this.f6031a.g(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<com.ss.android.socialbase.downloader.f.b> h(int i2) {
        if (this.f6031a == null) {
            return this.f6033c.h(i2);
        }
        try {
            return this.f6031a.h(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void i(int i2) {
        if (this.f6031a != null) {
            try {
                this.f6031a.i(i2);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void j(int i2) {
        if (this.f6031a == null) {
            this.f6033c.j(i2);
            return;
        }
        try {
            this.f6031a.j(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public int k(int i2) {
        if (this.f6031a == null) {
            return com.ss.android.socialbase.downloader.downloader.c.c().b(i2);
        }
        try {
            return this.f6031a.k(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean l(int i2) {
        if (this.f6031a == null) {
            return this.f6033c.l(i2);
        }
        try {
            return this.f6031a.l(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void m(int i2) {
        if (this.f6031a == null) {
            this.f6033c.m(i2);
            return;
        }
        try {
            this.f6031a.m(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean n(int i2) {
        if (this.f6031a == null) {
            return this.f6033c.n(i2);
        }
        try {
            return this.f6031a.n(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public g0 o(int i2) {
        if (this.f6031a == null) {
            return null;
        }
        try {
            return e.a(this.f6031a.o(i2));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void p(int i2) {
        if (this.f6031a == null) {
            this.f6033c.p(i2);
            return;
        }
        try {
            this.f6031a.p(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public d.k.a.d.a.d.d q(int i2) {
        if (this.f6031a == null) {
            return null;
        }
        try {
            return e.a(this.f6031a.q(i2));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void r(int i2) {
        if (this.f6031a == null) {
            this.f6033c.r(i2);
            return;
        }
        try {
            this.f6031a.r(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public x t(int i2) {
        if (this.f6031a == null) {
            return null;
        }
        try {
            return e.a(this.f6031a.t(i2));
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void u(int i2) {
        p<IndependentProcessDownloadService> pVar = this.f6032b;
        if (pVar != null) {
            pVar.a(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean w(int i2) {
        if (this.f6031a == null) {
            return false;
        }
        try {
            return this.f6031a.u(i2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a() {
        if (this.f6031a != null) {
            try {
                this.f6031a.a();
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public c b(String str, String str2) {
        return g(a(str, str2));
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<c> c(String str) {
        if (this.f6031a == null) {
            return this.f6033c.c(str);
        }
        try {
            return this.f6031a.d(str);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<c> d(String str) {
        if (this.f6031a == null) {
            return null;
        }
        try {
            return this.f6031a.c(str);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void e() {
        if (this.f6031a == null) {
            this.f6033c.e();
            return;
        }
        try {
            this.f6031a.d();
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean f() {
        return this.f6031a != null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.o
    public void g() {
        this.f6031a = null;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<c> b(String str) {
        if (this.f6031a == null) {
            return this.f6033c.b(str);
        }
        try {
            return this.f6031a.b(str);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public int a(String str, String str2) {
        return b.a(str, str2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean d() {
        if (this.f6031a == null) {
            return this.f6033c.d();
        }
        try {
            return this.f6031a.c();
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public List<c> a(String str) {
        if (this.f6031a == null) {
            return this.f6033c.a(str);
        }
        try {
            return this.f6031a.a(str);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void c() {
        p<IndependentProcessDownloadService> pVar = this.f6032b;
        if (pVar != null) {
            pVar.c();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(int i2, int i3, d0 d0Var, d.k.a.d.a.b.h hVar, boolean z) {
        if (this.f6031a != null) {
            try {
                this.f6031a.a(i2, i3, e.a(d0Var, hVar != d.k.a.d.a.b.h.SUB), hVar.ordinal(), z);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean c(c cVar) {
        if (this.f6031a == null) {
            return this.f6033c.c(cVar);
        }
        try {
            return this.f6031a.b(cVar);
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(List<String> list) {
        if (this.f6031a == null) {
            this.f6033c.a(list);
            return;
        }
        try {
            this.f6031a.a(list);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean b() {
        return b.z();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(com.ss.android.socialbase.downloader.f.d dVar) {
        p<IndependentProcessDownloadService> pVar;
        if (dVar != null && (pVar = this.f6032b) != null) {
            pVar.a(dVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, int i3, d0 d0Var, d.k.a.d.a.b.h hVar, boolean z) {
        if (this.f6031a != null) {
            try {
                this.f6031a.b(i2, i3, e.a(d0Var, hVar != d.k.a.d.a.b.h.SUB), hVar.ordinal(), z);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void b(int i2, List<com.ss.android.socialbase.downloader.f.b> list) {
        if (this.f6031a != null) {
            try {
                this.f6031a.a(i2, list);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public boolean a(c cVar) {
        if (this.f6031a == null) {
            return this.f6033c.a(cVar);
        }
        try {
            this.f6031a.a(cVar);
            return false;
        } catch (RemoteException e2) {
            e2.printStackTrace();
            return false;
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, Notification notification) {
        if (this.f6031a == null) {
            this.f6033c.a(i2, notification);
            return;
        }
        try {
            this.f6031a.a(i2, notification);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(boolean z, boolean z2) {
        if (this.f6031a == null) {
            this.f6033c.a(z, z2);
            return;
        }
        try {
            this.f6031a.a(z2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(com.ss.android.socialbase.downloader.f.d dVar) {
        p<IndependentProcessDownloadService> pVar;
        if (dVar != null && (pVar = this.f6032b) != null) {
            pVar.b(dVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, boolean z) {
        if (this.f6031a != null) {
            try {
                this.f6031a.a(i2, z);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(com.ss.android.socialbase.downloader.f.b bVar) {
        if (this.f6031a == null) {
            this.f6033c.a(bVar);
            return;
        }
        try {
            this.f6031a.a(bVar);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, int i3, long j2) {
        if (this.f6031a == null) {
            this.f6033c.a(i2, i3, j2);
            return;
        }
        try {
            this.f6031a.a(i2, i3, j2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, int i3, int i4, long j2) {
        if (this.f6031a == null) {
            this.f6033c.a(i2, i3, i4, j2);
            return;
        }
        try {
            this.f6031a.a(i2, i3, i4, j2);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, int i3, int i4, int i5) {
        if (this.f6031a == null) {
            this.f6033c.a(i2, i3, i4, i5);
            return;
        }
        try {
            this.f6031a.a(i2, i3, i4, i5);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, List<com.ss.android.socialbase.downloader.f.b> list) {
        if (this.f6031a == null) {
            this.f6033c.a(i2, list);
            return;
        }
        try {
            this.f6031a.b(i2, list);
        } catch (RemoteException e2) {
            e2.printStackTrace();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(h hVar) {
        if (this.f6031a != null) {
            try {
                this.f6031a.a(e.a(hVar));
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, int i3) {
        if (this.f6031a != null) {
            try {
                this.f6031a.a(i2, i3);
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.n
    public void a(int i2, g0 g0Var) {
        if (this.f6031a != null) {
            try {
                this.f6031a.a(i2, e.a(g0Var));
            } catch (RemoteException e2) {
                e2.printStackTrace();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.o
    public void a(IBinder iBinder) {
        this.f6031a = j.a.a(iBinder);
        if (d.b()) {
            a(new a());
        }
    }
}
