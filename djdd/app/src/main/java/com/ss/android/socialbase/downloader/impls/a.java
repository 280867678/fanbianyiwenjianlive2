package com.ss.android.socialbase.downloader.impls;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Intent;
import android.database.sqlite.SQLiteException;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.SparseArray;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.e;
import com.ss.android.socialbase.downloader.downloader.k;
import d.k.a.d.a.b.g;
import d.k.a.d.a.b.h;
import d.k.a.d.a.b.j;
import d.k.a.d.a.d.d0;
import d.k.a.d.a.d.g0;
import d.k.a.d.a.d.x;
import d.k.a.d.a.h.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;

/* compiled from: AbsDownloadEngine.java */
/* loaded from: classes.dex */
public abstract class a implements f.a {

    /* renamed from: a  reason: collision with root package name */
    private final SparseArray<com.ss.android.socialbase.downloader.f.d> f5981a = new SparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    private final SparseArray<com.ss.android.socialbase.downloader.f.d> f5982b = new SparseArray<>();

    /* renamed from: c  reason: collision with root package name */
    private final SparseArray<com.ss.android.socialbase.downloader.f.d> f5983c = new SparseArray<>();

    /* renamed from: d  reason: collision with root package name */
    private final SparseArray<com.ss.android.socialbase.downloader.f.d> f5984d = new SparseArray<>();

    /* renamed from: e  reason: collision with root package name */
    private final SparseArray<com.ss.android.socialbase.downloader.f.d> f5985e = new SparseArray<>();

    /* renamed from: f  reason: collision with root package name */
    private final SparseArray<Long> f5986f = new SparseArray<>();

    /* renamed from: g  reason: collision with root package name */
    private final LinkedBlockingDeque<com.ss.android.socialbase.downloader.f.d> f5987g = new LinkedBlockingDeque<>();

    /* renamed from: i  reason: collision with root package name */
    protected final f f5989i = new f(Looper.getMainLooper(), this);

    /* renamed from: h  reason: collision with root package name */
    private final k f5988h = com.ss.android.socialbase.downloader.downloader.b.p();

    /* compiled from: AbsDownloadEngine.java */
    /* renamed from: com.ss.android.socialbase.downloader.impls.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0147a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ SparseArray f5990a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.ss.android.socialbase.downloader.f.c f5991b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ SparseArray f5992c;

        RunnableC0147a(SparseArray sparseArray, com.ss.android.socialbase.downloader.f.c cVar, SparseArray sparseArray2) {
            this.f5990a = sparseArray;
            this.f5991b = cVar;
            this.f5992c = sparseArray2;
        }

        /* renamed from: ًٌٌٌٍٍٍُُُِِّّْْْٜٜٜٜٕٓٓٔٓٗٓٓٗٚٛٙٛٝٚٞٛٗٚ  reason: not valid java name and contains not printable characters */
        private static String m5084(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 37304));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 15782));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 20123));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٍٍٍُِِِّْْٖٖٖٕٖٜٟٞٚ٘٘ٝٙٞٗ٘ٙ٘ٔٗٞٞٓٔٚٓ  reason: not valid java name and contains not printable characters */
        private static int m5085(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1191648245);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            SparseArray sparseArray;
            SparseArray sparseArray2 = this.f5990a;
            if (sparseArray2 != null) {
                synchronized (sparseArray2) {
                    for (int i2 = 0; i2 < this.f5990a.size(); i2++) {
                        d0 d0Var = (d0) this.f5990a.get(this.f5990a.keyAt(i2));
                        if (d0Var != null) {
                            d0Var.e(this.f5991b);
                        }
                    }
                }
            }
            com.ss.android.socialbase.downloader.f.c cVar = this.f5991b;
            if (!(cVar == null || !cVar.x() || (sparseArray = this.f5992c) == null)) {
                synchronized (sparseArray) {
                    for (int i3 = 0; i3 < this.f5992c.size(); i3++) {
                        d0 d0Var2 = (d0) this.f5992c.get(this.f5992c.keyAt(i3));
                        if (d0Var2 != null) {
                            d0Var2.e(this.f5991b);
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsDownloadEngine.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f5994a;

        b(int i2) {
            this.f5994a = i2;
        }

        /* renamed from: ًًٌٌٍٍٍُُّّْْٖٟٕٜٜٜٟٜٖٕٙٝٔٗٓٙٝٓٔٚٓٚٛٙٔٛٚ  reason: not valid java name and contains not printable characters */
        private static int m5086(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 580647113;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٍٍََََََُُِِِْْٖٕٖٜٟٗٝٓٔٚٓٓٝ٘ٛٓٛٝٞٔٝٝ٘ٝ  reason: not valid java name and contains not printable characters */
        private static String m5087(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 26857));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 5790));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 31645));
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
            com.ss.android.socialbase.downloader.notification.b.a().e(this.f5994a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: AbsDownloadEngine.java */
    /* loaded from: classes.dex */
    public class c implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f5996a;

        c(int i2) {
            this.f5996a = i2;
        }

        /* renamed from: ٌٌٍٍٍََُُِْٕٟٟٜٕٜٟٕٕ٘ٝٞٚٝ٘ٞ٘ٚٞٚٓٙٚٓٔٚٙٚٙ  reason: not valid java name and contains not printable characters */
        private static String m5088(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 3272));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 9544));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 58127));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٌٍٍََُِْْْْٕٖٟٕٟٖٚٗٛٔٝٔٝ٘ٞٛٝٛٔٗٙ٘ٚٙ  reason: not valid java name and contains not printable characters */
        private static int m5089(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 716863855;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.r(this.f5996a);
        }
    }

    /* compiled from: AbsDownloadEngine.java */
    /* loaded from: classes.dex */
    class d implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ com.ss.android.socialbase.downloader.f.c f5998a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ d0 f5999b;

        d(com.ss.android.socialbase.downloader.f.c cVar, d0 d0Var) {
            this.f5998a = cVar;
            this.f5999b = d0Var;
        }

        /* renamed from: ًٍٍٍٍُِِّّّْٜٕٜٜٖٖٜٔٓٙٞٗ٘٘٘ٚ٘ٓٗٙٚٙٛٓٛٞٛٗ  reason: not valid java name and contains not printable characters */
        private static String m5090(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 57252));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 22293));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 48177));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًًٌٍٍَُِّّْْْٜٖٟٟٟٗٓٙٙٗٙٔٛٞٝٓ٘٘ٗٔٛٚٛٛ  reason: not valid java name and contains not printable characters */
        private static int m5091(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-124594957);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.Runnable
        public void run() {
            com.ss.android.socialbase.downloader.f.c cVar = this.f5998a;
            if (cVar != null && this.f5999b != null) {
                if (cVar.A0() == -3) {
                    this.f5999b.h(this.f5998a);
                } else if (this.f5998a.A0() == -1) {
                    this.f5999b.a(this.f5998a, null);
                }
            }
        }
    }

    private void b(com.ss.android.socialbase.downloader.f.d dVar) {
        com.ss.android.socialbase.downloader.f.c a2;
        if (dVar != null && (a2 = dVar.a()) != null) {
            try {
                synchronized (this.f5987g) {
                    if (this.f5987g.isEmpty()) {
                        a(dVar, true);
                        this.f5987g.put(dVar);
                    } else if (a2.B0() != g.ENQUEUE_TAIL) {
                        com.ss.android.socialbase.downloader.f.d first = this.f5987g.getFirst();
                        if (first.o() != dVar.o() || !a(dVar.o())) {
                            f(first.o());
                            a(dVar, true);
                            if (first.o() != dVar.o()) {
                                this.f5987g.putFirst(dVar);
                            }
                        }
                    } else if (this.f5987g.getFirst().o() != dVar.o() || !a(dVar.o())) {
                        Iterator<com.ss.android.socialbase.downloader.f.d> it = this.f5987g.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                com.ss.android.socialbase.downloader.f.d next = it.next();
                                if (next != null && next.o() == dVar.o()) {
                                    it.remove();
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        this.f5987g.put(dVar);
                        new e(dVar, this.f5989i).a();
                    }
                }
            } catch (InterruptedException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void r(int i2) {
        try {
            com.ss.android.socialbase.downloader.f.c c2 = this.f5988h.c(i2);
            if (c2 != null) {
                d.k.a.d.a.i.d.a(c2);
            }
            try {
                this.f5988h.d(i2);
            } catch (SQLiteException e2) {
                e2.printStackTrace();
            }
            a(i2, -4);
            if (this.f5983c.get(i2) != null) {
                this.f5983c.remove(i2);
            }
            if (this.f5982b.get(i2) != null) {
                this.f5982b.remove(i2);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void s(int i2) {
        if (!this.f5987g.isEmpty()) {
            synchronized (this.f5987g) {
                com.ss.android.socialbase.downloader.f.d first = this.f5987g.getFirst();
                if (first != null && first.o() == i2) {
                    this.f5987g.poll();
                }
                if (!this.f5987g.isEmpty()) {
                    com.ss.android.socialbase.downloader.f.d first2 = this.f5987g.getFirst();
                    if (first2 != null) {
                        a(first2, true);
                    }
                }
            }
        }
    }

    /* renamed from: ٌٌٍٍٍٍٍََُِّْٟٖٜٟٜٜٕٕٖٟٓٞٚٚٚٗٔٞٓٔٔٚ٘ٔٝٞٝ  reason: not valid java name and contains not printable characters */
    private static int m5082(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 118723951;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٌٍَََِِّّّّّْْْٟٕٛٚٙٚٞٞٗٚٚٗٛٙٛٓٔٙٓٞٝ  reason: not valid java name and contains not printable characters */
    private static String m5083(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 37898));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 28168));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48580));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    protected abstract List<Integer> a();

    protected abstract void a(int i2, com.ss.android.socialbase.downloader.f.d dVar);

    public abstract boolean a(int i2);

    protected abstract void b(int i2);

    protected abstract void c(int i2);

    public abstract void d(int i2);

    public com.ss.android.socialbase.downloader.f.c e(int i2) {
        com.ss.android.socialbase.downloader.f.c c2 = this.f5988h.c(i2);
        if (c2 == null) {
            synchronized (this.f5981a) {
                com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
                if (dVar != null) {
                    c2 = dVar.a();
                }
            }
        }
        return c2;
    }

    public boolean f(int i2) {
        d.k.a.d.a.e.a.b(m5083("鑋湪붷ﾻ鑥湿붪ﾓ鑥湩붠ﾺ鑤湯붭ﾑ鑯").intern(), m5083("鑺湩붱ﾌ鑯渨붭ﾛ").intern());
        b(i2);
        com.ss.android.socialbase.downloader.f.c c2 = this.f5988h.c(i2);
        if (c2 == null) {
            synchronized (this.f5981a) {
                com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
                if (dVar == null) {
                    return false;
                }
                new e(dVar, this.f5989i).d();
                return true;
            }
        }
        a(c2);
        if (c2.A0() == 1) {
            synchronized (this.f5981a) {
                com.ss.android.socialbase.downloader.f.d dVar2 = this.f5981a.get(i2);
                if (dVar2 == null) {
                    return false;
                }
                new e(dVar2, this.f5989i).d();
                return true;
            }
        } else if (!d.k.a.d.a.b.f.b(c2.A0())) {
            return false;
        } else {
            c2.a(-2);
            return true;
        }
    }

    public boolean g(int i2) {
        synchronized (this.f5981a) {
            com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
            if (dVar != null) {
                new e(dVar, this.f5989i).c();
                com.ss.android.socialbase.downloader.f.c a2 = dVar.a();
                this.f5989i.post(new RunnableC0147a(dVar.a(h.MAIN), a2, dVar.a(h.NOTIFICATION)));
                if (a2 != null && d.k.a.d.a.b.f.b(a2.A0())) {
                    a2.a(-4);
                }
                o(i2);
            }
        }
        return true;
    }

    public synchronized boolean h(int i2) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
        if (dVar != null) {
            a(dVar);
        } else {
            i(i2);
        }
        return true;
    }

    public synchronized boolean i(int i2) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f5983c.get(i2);
        if (dVar != null) {
            a(dVar);
        } else {
            com.ss.android.socialbase.downloader.f.d dVar2 = this.f5984d.get(i2);
            if (dVar2 == null) {
                return false;
            }
            a(dVar2);
        }
        return true;
    }

    public synchronized d.k.a.d.a.d.d j(int i2) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
        if (dVar != null) {
            return dVar.k();
        }
        com.ss.android.socialbase.downloader.f.d dVar2 = this.f5982b.get(i2);
        if (dVar2 != null) {
            return dVar2.k();
        }
        com.ss.android.socialbase.downloader.f.d dVar3 = this.f5983c.get(i2);
        if (dVar3 != null) {
            return dVar3.k();
        }
        com.ss.android.socialbase.downloader.f.d dVar4 = this.f5984d.get(i2);
        if (dVar4 != null) {
            return dVar4.k();
        }
        com.ss.android.socialbase.downloader.f.d dVar5 = this.f5985e.get(i2);
        if (dVar5 == null) {
            return null;
        }
        return dVar5.k();
    }

    public synchronized g0 k(int i2) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
        if (dVar != null) {
            return dVar.j();
        }
        com.ss.android.socialbase.downloader.f.d dVar2 = this.f5982b.get(i2);
        if (dVar2 != null) {
            return dVar2.j();
        }
        com.ss.android.socialbase.downloader.f.d dVar3 = this.f5983c.get(i2);
        if (dVar3 != null) {
            return dVar3.j();
        }
        com.ss.android.socialbase.downloader.f.d dVar4 = this.f5984d.get(i2);
        if (dVar4 != null) {
            return dVar4.j();
        }
        com.ss.android.socialbase.downloader.f.d dVar5 = this.f5985e.get(i2);
        if (dVar5 == null) {
            return null;
        }
        return dVar5.j();
    }

    public synchronized x l(int i2) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
        if (dVar != null) {
            return dVar.l();
        }
        com.ss.android.socialbase.downloader.f.d dVar2 = this.f5982b.get(i2);
        if (dVar2 != null) {
            return dVar2.l();
        }
        com.ss.android.socialbase.downloader.f.d dVar3 = this.f5983c.get(i2);
        if (dVar3 != null) {
            return dVar3.l();
        }
        com.ss.android.socialbase.downloader.f.d dVar4 = this.f5984d.get(i2);
        if (dVar4 != null) {
            return dVar4.l();
        }
        com.ss.android.socialbase.downloader.f.d dVar5 = this.f5985e.get(i2);
        if (dVar5 == null) {
            return null;
        }
        return dVar5.l();
    }

    public synchronized boolean m(int i2) {
        com.ss.android.socialbase.downloader.f.c a2;
        com.ss.android.socialbase.downloader.f.d dVar = this.f5984d.get(i2);
        if (dVar == null || (a2 = dVar.a()) == null) {
            com.ss.android.socialbase.downloader.f.c c2 = this.f5988h.c(i2);
            if (c2 != null && c2.U()) {
                a(new com.ss.android.socialbase.downloader.f.d(c2), false);
            }
            return false;
        }
        if (a2.U()) {
            a(dVar, false);
        }
        return true;
    }

    public synchronized boolean n(int i2) {
        com.ss.android.socialbase.downloader.f.c a2;
        com.ss.android.socialbase.downloader.f.d dVar = this.f5985e.get(i2);
        if (dVar == null || (a2 = dVar.a()) == null) {
            return false;
        }
        if (a2.V()) {
            a(dVar);
        }
        return true;
    }

    public void o(int i2) {
        com.ss.android.socialbase.downloader.f.c c2 = this.f5988h.c(i2);
        if (c2 != null) {
            a(c2);
        }
        c(i2);
        this.f5989i.post(new b(i2));
        if (d.k.a.d.a.i.d.e()) {
            c cVar = new c(i2);
            ExecutorService l = com.ss.android.socialbase.downloader.downloader.b.l();
            if (l != null) {
                l.execute(cVar);
                return;
            }
            return;
        }
        r(i2);
    }

    public synchronized void p(int i2) {
        com.ss.android.socialbase.downloader.f.c a2;
        com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
        if (!(dVar == null || (a2 = dVar.a()) == null)) {
            a2.e(true);
            a(dVar);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0019, code lost:
        if (r1.f5983c.get(r2) != null) goto L_0x001b;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public synchronized boolean q(int r2) {
        /*
            r1 = this;
            monitor-enter(r1)
            if (r2 == 0) goto L_0x0020
            android.util.SparseArray<com.ss.android.socialbase.downloader.f.d> r0 = r1.f5981a     // Catch: all -> 0x001d
            if (r0 == 0) goto L_0x000f
            android.util.SparseArray<com.ss.android.socialbase.downloader.f.d> r0 = r1.f5981a     // Catch: all -> 0x001d
            java.lang.Object r0 = r0.get(r2)     // Catch: all -> 0x001d
            if (r0 != 0) goto L_0x001b
        L_0x000f:
            android.util.SparseArray<com.ss.android.socialbase.downloader.f.d> r0 = r1.f5983c     // Catch: all -> 0x001d
            if (r0 == 0) goto L_0x0020
            android.util.SparseArray<com.ss.android.socialbase.downloader.f.d> r0 = r1.f5983c     // Catch: all -> 0x001d
            java.lang.Object r2 = r0.get(r2)     // Catch: all -> 0x001d
            if (r2 == 0) goto L_0x0020
        L_0x001b:
            r2 = 1
            goto L_0x0021
        L_0x001d:
            r2 = move-exception
            monitor-exit(r1)
            throw r2
        L_0x0020:
            r2 = 0
        L_0x0021:
            monitor-exit(r1)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.impls.a.q(int):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x014e A[Catch: all -> 0x01da, TryCatch #3 {, blocks: (B:58:0x010f, B:60:0x0119, B:62:0x0120, B:64:0x012c, B:66:0x0136, B:68:0x013c, B:70:0x0142, B:76:0x014e, B:80:0x0179, B:81:0x017d, B:83:0x0183, B:84:0x0187, B:86:0x019c, B:87:0x01a0, B:88:0x01b5, B:89:0x01c7, B:90:0x01d8), top: B:113:0x010f }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b5 A[Catch: all -> 0x01da, TryCatch #3 {, blocks: (B:58:0x010f, B:60:0x0119, B:62:0x0120, B:64:0x012c, B:66:0x0136, B:68:0x013c, B:70:0x0142, B:76:0x014e, B:80:0x0179, B:81:0x017d, B:83:0x0183, B:84:0x0187, B:86:0x019c, B:87:0x01a0, B:88:0x01b5, B:89:0x01c7, B:90:0x01d8), top: B:113:0x010f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(com.ss.android.socialbase.downloader.f.d r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.impls.a.a(com.ss.android.socialbase.downloader.f.d, boolean):void");
    }

    public void b() {
        List<Integer> a2 = a();
        if (a2 != null) {
            for (Integer num : a2) {
                f(num.intValue());
            }
        }
    }

    public synchronized void b(int i2, int i3, d0 d0Var, h hVar, boolean z) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
        if (dVar != null) {
            dVar.b(i3, d0Var, hVar, z);
            com.ss.android.socialbase.downloader.f.c a2 = dVar.a();
            if (a2 != null && !a(i2) && (hVar == h.MAIN || hVar == h.NOTIFICATION)) {
                boolean z2 = true;
                if (hVar == h.NOTIFICATION && !a2.x()) {
                    z2 = false;
                }
                if (z2) {
                    this.f5989i.post(new d(a2, d0Var));
                }
            }
        }
    }

    public void a(com.ss.android.socialbase.downloader.f.d dVar) {
        com.ss.android.socialbase.downloader.f.c a2;
        if (dVar != null && (a2 = dVar.a()) != null) {
            if (a2.B0() != g.ENQUEUE_NONE) {
                b(dVar);
            } else {
                a(dVar, true);
            }
        }
    }

    private void a(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar != null) {
            try {
                if (cVar.A0() == 7 || cVar.Q() != j.DELAY_RETRY_NONE) {
                    cVar.a(5);
                    cVar.a(j.DELAY_RETRY_NONE);
                    AlarmManager i2 = com.ss.android.socialbase.downloader.downloader.b.i();
                    Intent intent = new Intent(m5083("鑩湧붩\uffd1鑹湻뷪ﾞ鑤湬붶ﾐ鑣湬뷪ﾛ鑥湿붪ﾓ鑥湩붠ﾚ鑸渦붥ﾜ鑾湡붫ﾑ鐤湌붋ﾨ鑄湄붋ﾾ鑎湗붓ﾾ鑁湍붑ﾯ").intern());
                    intent.putExtra(m5083("鑯湰붰ﾍ鑫湗붠ﾐ鑽湦붨ﾐ鑫湬붛ﾖ鑮").intern(), cVar.q0());
                    intent.setClass(com.ss.android.socialbase.downloader.downloader.b.y(), DownloadHandleService.class);
                    i2.cancel(PendingIntent.getService(com.ss.android.socialbase.downloader.downloader.b.y(), cVar.q0(), intent, 1073741824));
                    d.k.a.d.a.e.a.b(m5083("鑋湪붷ﾻ鑥湿붪ﾓ鑥湩붠ﾺ鑤湯붭ﾑ鑯").intern(), m5083("鑩湩붪ﾜ鑯湤붅ﾓ鑫湺붩").intern());
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    public void a(int i2, g0 g0Var) {
        synchronized (this.f5981a) {
            com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
            if (dVar != null) {
                dVar.b(g0Var);
            }
        }
    }

    public synchronized void a(List<String> list) {
        com.ss.android.socialbase.downloader.f.c a2;
        for (int i2 = 0; i2 < this.f5983c.size(); i2++) {
            try {
                com.ss.android.socialbase.downloader.f.d dVar = this.f5983c.get(this.f5983c.keyAt(i2));
                if (!(dVar == null || (a2 = dVar.a()) == null || !list.contains(a2.z()))) {
                    a2.a(true);
                    a2.b(true);
                    a(dVar);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public synchronized void a(int i2, int i3, d0 d0Var, h hVar, boolean z) {
        com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
        if (dVar != null) {
            dVar.a(i3, d0Var, hVar, z);
        }
    }

    public List<com.ss.android.socialbase.downloader.f.c> a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : a()) {
            com.ss.android.socialbase.downloader.f.c e2 = e(num.intValue());
            if (e2 != null && str.equals(e2.z())) {
                arrayList.add(e2);
            }
        }
        return arrayList;
    }

    private void a(int i2, com.ss.android.socialbase.downloader.d.a aVar, com.ss.android.socialbase.downloader.f.d dVar) {
        if (dVar != null) {
            com.ss.android.socialbase.downloader.f.c a2 = dVar.a();
            SparseArray<d0> a3 = dVar.a(h.MAIN);
            SparseArray<d0> a4 = dVar.a(h.NOTIFICATION);
            boolean m = dVar.m();
            d.k.a.d.a.i.c.a(i2, a3, true, a2, aVar);
            d.k.a.d.a.i.c.a(i2, a4, m, a2, aVar);
        }
    }

    public synchronized void a(int i2, int i3) {
        if (i3 != -7) {
            if (i3 == -6) {
                this.f5982b.put(i2, this.f5981a.get(i2));
                this.f5981a.remove(i2);
            } else if (i3 == -4) {
                this.f5981a.remove(i2);
                s(i2);
            } else if (i3 == -3) {
                this.f5982b.put(i2, this.f5981a.get(i2));
                this.f5981a.remove(i2);
                s(i2);
            } else if (i3 != -1) {
                if (i3 == 7) {
                    com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
                    if (dVar != null) {
                        if (this.f5984d.get(i2) == null) {
                            this.f5984d.put(i2, dVar);
                        }
                        this.f5981a.remove(i2);
                    }
                    s(i2);
                } else if (i3 == 8) {
                    com.ss.android.socialbase.downloader.f.d dVar2 = this.f5981a.get(i2);
                    if (dVar2 != null && this.f5985e.get(i2) == null) {
                        this.f5985e.put(i2, dVar2);
                    }
                    s(i2);
                }
            }
        }
        com.ss.android.socialbase.downloader.f.d dVar3 = this.f5981a.get(i2);
        if (dVar3 != null) {
            if (this.f5983c.get(i2) == null) {
                this.f5983c.put(i2, dVar3);
            }
            this.f5981a.remove(i2);
        }
        s(i2);
    }

    @Override // d.k.a.d.a.h.f.a
    public void a(Message message) {
        int i2 = message.arg1;
        Object obj = message.obj;
        com.ss.android.socialbase.downloader.d.a aVar = obj instanceof Exception ? (com.ss.android.socialbase.downloader.d.a) obj : null;
        synchronized (a.class) {
            com.ss.android.socialbase.downloader.f.d dVar = this.f5981a.get(i2);
            if (dVar != null) {
                a(message.what, aVar, dVar);
                a(i2, message.what);
            }
        }
    }
}
