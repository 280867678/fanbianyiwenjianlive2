package com.ss.android.socialbase.downloader.impls;

import android.database.sqlite.SQLiteException;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.util.SparseArray;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.k;
import com.ss.android.socialbase.downloader.downloader.m;
import com.ss.android.socialbase.downloader.downloader.n;
import d.k.a.d.a.c.c;
import d.k.a.d.a.h.f;
import java.util.ArrayList;
import java.util.List;

/* compiled from: DefaultDownloadCache.java */
/* loaded from: classes.dex */
public class d implements k {

    /* renamed from: e  reason: collision with root package name */
    private f f6005e;

    /* renamed from: d  reason: collision with root package name */
    private f.a f6004d = new a();

    /* renamed from: a  reason: collision with root package name */
    private final k f6001a = new k();

    /* renamed from: b  reason: collision with root package name */
    private final c f6002b = new c();

    /* renamed from: c  reason: collision with root package name */
    private volatile boolean f6003c = false;

    /* compiled from: DefaultDownloadCache.java */
    /* loaded from: classes.dex */
    class a implements f.a {

        /* compiled from: DefaultDownloadCache.java */
        /* renamed from: com.ss.android.socialbase.downloader.impls.d$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        class RunnableC0148a implements Runnable {
            RunnableC0148a() {
            }

            /* renamed from: ًًًٌٍٍٍََُِِّٟٕٟٖٜٕٕٜٟٕٝٓٛٔٔٛٓٝ٘ٗٚٗٚٔٗٝٞ  reason: not valid java name and contains not printable characters */
            private static String m5100(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 64389));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 62251));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 57008));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٌٌَُُِِّْْٕٟٖٕٕٕٕٕٖٕٟٙ٘ٝٛٝٗٗٞٓ٘٘ٓٞٝ٘ٚ  reason: not valid java name and contains not printable characters */
            private static int m5101(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1523173070);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    d.this.g();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }

        a() {
        }

        /* renamed from: ًًًٌٌٌٍٍٍٍَُُِِّْٖٕٜٕٜٟٟٕٖٕٓٙ٘ٛٙ٘ٔٓ٘ٔٛٚٚ  reason: not valid java name and contains not printable characters */
        private static int m5098(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1280603252;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٍٍُّّْْْْٕٜٜٜٖٜٕٕٜ٘ٛٙٞٛٔٙٙٙٝٝٞٚٔٝٓٚٞ  reason: not valid java name and contains not printable characters */
        private static String m5099(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 25521));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 17700));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 51708));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.k.a.d.a.h.f.a
        public void a(Message message) {
            if (message.what == 1) {
                com.ss.android.socialbase.downloader.downloader.b.l().execute(new RunnableC0148a());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: DefaultDownloadCache.java */
    /* loaded from: classes.dex */
    public class b implements d.k.a.d.a.c.b {
        b() {
        }

        /* renamed from: ًٌٍٍٍَُُِّْْْٖٜٖٕٜٖٜٖٟٕٜٖٝٔٛٔٗٓٓٛٔٙٚ٘ٔٚٗ  reason: not valid java name and contains not printable characters */
        private static int m5102(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1469876656;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٍٍَََُّْْْْْٟٖٖٜٕٕٜٖٕٖٙٚٚ٘ٙ٘ٗٚٚٗٓٛٓٔٚ  reason: not valid java name and contains not printable characters */
        private static String m5103(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 51993));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33923));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33539));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // d.k.a.d.a.c.b
        public void a() {
            d.this.f6003c = true;
            d.this.f();
            com.ss.android.socialbase.downloader.downloader.b.a(d.k.a.d.a.b.d.SYNC_SUCCESS);
        }
    }

    public d() {
        this.f6005e = null;
        this.f6005e = new f(Looper.getMainLooper(), this.f6004d);
        e();
    }

    /* renamed from: ًٌٍٍٍُُِِِِّّٟٟٖٖٖٕٖٜٟٕٟٜٟٟٗٔٝٗٙ٘ٝٔٝٔ٘ٞ٘  reason: not valid java name and contains not printable characters */
    private static int m5096(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1353795418;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍَََُُُُِِّّٖٖٜٟٞٓٔٗٗٙٗٛٓٔٞٝٔٞٛٗ٘ٙٓ  reason: not valid java name and contains not printable characters */
    private static String m5097(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52428));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 38537));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 47613));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> b(String str) {
        return this.f6001a.b(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c c(int i2) {
        return this.f6001a.c(i2);
    }

    public c d() {
        return this.f6002b;
    }

    public void e() {
        com.ss.android.socialbase.downloader.downloader.b.a(d.k.a.d.a.b.d.SYNC_START);
        this.f6002b.a(this.f6001a.a(), this.f6001a.d(), new b());
    }

    public void f() {
        if (Build.VERSION.SDK_INT >= 23) {
            this.f6005e.sendMessageDelayed(this.f6005e.obtainMessage(1), 1000L);
            return;
        }
        this.f6005e.sendMessageDelayed(this.f6005e.obtainMessage(1), 5000L);
    }

    public void g() {
        m o;
        List<String> a2;
        SparseArray<com.ss.android.socialbase.downloader.f.c> a3;
        com.ss.android.socialbase.downloader.f.c cVar;
        if (!(!this.f6003c || (o = com.ss.android.socialbase.downloader.downloader.b.o()) == null || (a2 = o.a()) == null || a2.isEmpty() || (a3 = this.f6001a.a()) == null)) {
            ArrayList arrayList = new ArrayList();
            synchronized (a3) {
                for (int i2 = 0; i2 < a3.size(); i2++) {
                    int keyAt = a3.keyAt(i2);
                    if (!(keyAt == 0 || (cVar = a3.get(keyAt)) == null || !a2.contains(cVar.z()) || cVar.G0() == -2)) {
                        arrayList.add(cVar);
                    }
                }
            }
            if (!arrayList.isEmpty()) {
                o.a(arrayList);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c h(int i2) {
        com.ss.android.socialbase.downloader.f.c h2 = this.f6001a.h(i2);
        c(h2);
        return h2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.b> i(int i2) {
        return this.f6001a.i(i2);
    }

    public k a() {
        return this.f6001a;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(com.ss.android.socialbase.downloader.f.b bVar) {
        if (d.k.a.d.a.i.d.c()) {
            n a2 = l.a(true);
            if (a2 != null) {
                a2.a(bVar);
            } else {
                this.f6002b.a(bVar);
            }
        } else {
            this.f6002b.a(bVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> c(String str) {
        return this.f6001a.c(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean d(int i2) {
        if (d.k.a.d.a.i.d.c()) {
            n a2 = l.a(true);
            if (a2 != null) {
                a2.n(i2);
            } else {
                this.f6002b.d(i2);
            }
        } else {
            this.f6002b.d(i2);
        }
        return this.f6001a.d(i2);
    }

    private void c(com.ss.android.socialbase.downloader.f.c cVar) {
        a(cVar, true);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c a(int i2) {
        com.ss.android.socialbase.downloader.f.c a2 = this.f6001a.a(i2);
        c(a2);
        return a2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void e(int i2) {
        this.f6001a.e(i2);
        if (d.k.a.d.a.i.d.c()) {
            n a2 = l.a(true);
            if (a2 != null) {
                a2.m(i2);
            } else {
                this.f6002b.e(i2);
            }
        } else {
            this.f6002b.e(i2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c c(int i2, long j2) {
        com.ss.android.socialbase.downloader.f.c c2 = this.f6001a.c(i2, j2);
        a(i2, (List<com.ss.android.socialbase.downloader.f.b>) null);
        return c2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public List<com.ss.android.socialbase.downloader.f.c> a(String str) {
        return this.f6001a.a(str);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(com.ss.android.socialbase.downloader.f.b bVar) {
        this.f6001a.a(bVar);
        if (d.k.a.d.a.i.d.c()) {
            n a2 = l.a(true);
            if (a2 != null) {
                a2.a(bVar);
            } else {
                this.f6002b.a(bVar);
            }
        } else {
            this.f6002b.a(bVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean c() {
        return this.f6003c;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c f(int i2) {
        com.ss.android.socialbase.downloader.f.c f2 = this.f6001a.f(i2);
        c(f2);
        return f2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean b(int i2) {
        try {
            if (d.k.a.d.a.i.d.c()) {
                n a2 = l.a(true);
                if (a2 != null) {
                    a2.l(i2);
                } else {
                    this.f6002b.b(i2);
                }
            } else {
                this.f6002b.b(i2);
            }
        } catch (SQLiteException e2) {
            e2.printStackTrace();
        }
        return this.f6001a.b(i2);
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c d(int i2, long j2) {
        com.ss.android.socialbase.downloader.f.c d2 = this.f6001a.d(i2, j2);
        a(i2, (List<com.ss.android.socialbase.downloader.f.b>) null);
        return d2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i2, int i3, long j2) {
        this.f6001a.a(i2, i3, j2);
        if (d.k.a.d.a.i.d.c()) {
            n a2 = l.a(true);
            if (a2 != null) {
                a2.a(i2, i3, j2);
            } else {
                this.f6002b.a(i2, i3, j2);
            }
        } else {
            this.f6002b.a(i2, i3, j2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b() {
        try {
            this.f6001a.b();
        } catch (SQLiteException e2) {
            e2.printStackTrace();
        }
        if (d.k.a.d.a.i.d.c()) {
            n a2 = l.a(true);
            if (a2 != null) {
                a2.e();
            } else {
                this.f6002b.b();
            }
        } else {
            this.f6002b.b();
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c g(int i2) {
        com.ss.android.socialbase.downloader.f.c g2 = this.f6001a.g(i2);
        c(g2);
        return g2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i2, int i3, int i4, long j2) {
        if (d.k.a.d.a.i.d.c()) {
            n a2 = l.a(true);
            if (a2 != null) {
                a2.a(i2, i3, i4, j2);
            } else {
                this.f6002b.a(i2, i3, i4, j2);
            }
        } else {
            this.f6002b.a(i2, i3, i4, j2);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c b(int i2, long j2) {
        com.ss.android.socialbase.downloader.f.c b2 = this.f6001a.b(i2, j2);
        a(i2, (List<com.ss.android.socialbase.downloader.f.b>) null);
        return b2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i2, int i3, int i4, int i5) {
        if (d.k.a.d.a.i.d.c()) {
            n a2 = l.a(true);
            if (a2 != null) {
                a2.a(i2, i3, i4, i5);
            } else {
                this.f6002b.a(i2, i3, i4, i5);
            }
        } else {
            this.f6002b.a(i2, i3, i4, i5);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar != null) {
            this.f6001a.a(cVar);
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void b(int i2, List<com.ss.android.socialbase.downloader.f.b> list) {
        if (list != null && list.size() != 0) {
            this.f6001a.b(i2, list);
            if (d.k.a.d.a.i.d.d()) {
                this.f6002b.a(i2, list);
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c a(int i2, int i3) {
        com.ss.android.socialbase.downloader.f.c a2 = this.f6001a.a(i2, i3);
        c(a2);
        return a2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public boolean a(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null) {
            return false;
        }
        boolean a2 = this.f6001a.a(cVar);
        c(cVar);
        return a2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c a(int i2, long j2, String str, String str2) {
        com.ss.android.socialbase.downloader.f.c a2 = this.f6001a.a(i2, j2, str, str2);
        c(a2);
        return a2;
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public com.ss.android.socialbase.downloader.f.c a(int i2, long j2) {
        com.ss.android.socialbase.downloader.f.c a2 = this.f6001a.a(i2, j2);
        a(a2, false);
        return a2;
    }

    private void a(com.ss.android.socialbase.downloader.f.c cVar, boolean z) {
        if (cVar != null) {
            if (!d.k.a.d.a.i.d.c()) {
                this.f6002b.a(cVar);
            } else if (z) {
                n a2 = l.a(true);
                if (a2 != null) {
                    a2.c(cVar);
                } else {
                    this.f6002b.a(cVar);
                }
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.downloader.k
    public void a(int i2, List<com.ss.android.socialbase.downloader.f.b> list) {
        try {
            a(this.f6001a.c(i2));
            if (list == null) {
                list = this.f6001a.i(i2);
            }
            if (d.k.a.d.a.i.d.c()) {
                n a2 = l.a(true);
                if (a2 != null) {
                    a2.a(i2, list);
                } else {
                    this.f6002b.a(i2, list);
                }
            } else {
                this.f6002b.a(i2, list);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
