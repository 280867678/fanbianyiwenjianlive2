package com.ss.android.socialbase.downloader.downloader;

import android.app.AlarmManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.impls.DownloadHandleService;
import com.ss.android.socialbase.downloader.impls.c;
import com.ss.android.socialbase.downloader.impls.e;
import com.ss.android.socialbase.downloader.impls.g;
import com.ss.android.socialbase.downloader.impls.i;
import com.ss.android.socialbase.downloader.impls.j;
import com.ss.android.socialbase.downloader.impls.l;
import com.ss.android.socialbase.downloader.impls.n;
import com.stub.StubApp;
import d.k.a.d.a.d.h;
import d.k.a.d.a.d.r;
import d.k.a.d.a.g.d;
import d.k.a.d.a.g.f;
import g.a0;
import g.p;
import g.z;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: DownloadComponentManager.java */
/* loaded from: classes.dex */
public class b {
    private static boolean D;

    /* renamed from: a  reason: collision with root package name */
    private static volatile Context f5863a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile k f5864b;

    /* renamed from: c  reason: collision with root package name */
    private static volatile l f5865c;

    /* renamed from: d  reason: collision with root package name */
    private static volatile i f5866d;

    /* renamed from: e  reason: collision with root package name */
    private static volatile com.ss.android.socialbase.downloader.impls.a f5867e;

    /* renamed from: f  reason: collision with root package name */
    private static volatile p f5868f;

    /* renamed from: g  reason: collision with root package name */
    private static volatile p f5869g;

    /* renamed from: h  reason: collision with root package name */
    private static volatile f f5870h;

    /* renamed from: i  reason: collision with root package name */
    private static volatile d f5871i;

    /* renamed from: j  reason: collision with root package name */
    private static volatile f f5872j;

    /* renamed from: k  reason: collision with root package name */
    private static volatile d f5873k;
    private static volatile m l;
    private static volatile ExecutorService m;
    private static volatile ExecutorService n;
    private static volatile ExecutorService o;
    private static volatile h p;
    private static volatile DownloadReceiver q;
    private static volatile r r;
    private static volatile q s;
    private static volatile AlarmManager w;
    private static int y;
    private static volatile List<h> t = new ArrayList();
    private static volatile boolean u = false;
    private static volatile z v = null;
    private static boolean x = false;
    private static final int z = Runtime.getRuntime().availableProcessors() + 1;
    private static final int A = (Runtime.getRuntime().availableProcessors() * 2) + 1;
    private static final int B = Runtime.getRuntime().availableProcessors() + 1;
    private static int C = d.g.a.a.a.DEFAULT_SOCKET_BUFFER_SIZE;
    private static volatile List<r> E = new ArrayList();
    private static volatile boolean F = false;

    /* compiled from: DownloadComponentManager.java */
    /* loaded from: classes.dex */
    static class a implements Runnable {
        a() {
        }

        /* renamed from: ًًٌٌٌٍََََُُُِّّْْٟٜٕٜٕٕٟٜٜٟٟٓٓٗٙٞ٘ٞٚٞٞٗ  reason: not valid java name and contains not printable characters */
        private static int m5004(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-688189464);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ٌٌٌٍٍٍٍََُُّْْٟٖٖٖٜٜٖٟٚٓٔٗٔٛٗٓٙٗ٘ٛٔٓٞٗٝٚ  reason: not valid java name and contains not printable characters */
        private static String m5005(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 37107));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13884));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 47221));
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
            Context y = b.y();
            if (y != null) {
                d.k.a.d.a.i.d.b(y);
            }
        }
    }

    private b() {
    }

    private static void A() {
        if (q == null) {
            q = new DownloadReceiver();
        }
        if (!x) {
            try {
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(m5003("咽\ue6bf稒ﾍ戀\ue6b8稒\uffd1撚\ue6b4稂\uffd1列\ue6be稘ﾑ六\ue692稹ﾱ鈴\ue694稵ﾫ禮\ue687稿ﾫ簾\ue68e稵ﾷ料\ue69f稱ﾺ").intern());
                f5863a.registerReceiver(q, intentFilter);
                x = true;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static synchronized void a(g gVar) {
        synchronized (b.class) {
            if (F) {
                Log.e(m5003("僚\ue6be稁ﾑ煉\ue6be稗ﾛ寮\ue6be稛ﾏ戀\ue6bf稓ﾑ曆\ue69c稗ﾑ咽\ue6b6稓ﾍ").intern(), m5003("列\ue6be稛ﾏ戀\ue6bf稓ﾑ曆\ue6f1稞ﾞ歷\ue6f1稟ﾑ練\ue6a5").intern());
                return;
            }
            boolean z2 = u;
            if (gVar != null) {
                a(gVar.a());
                a(gVar.b());
                a(gVar.c());
                a(gVar.k());
                a(gVar.j());
                a(gVar.d());
                a(gVar.e());
                a(gVar.f());
                a(gVar.g());
                b(gVar.h());
                c(gVar.i());
                if (gVar.o() != null) {
                    s = gVar.o();
                }
                if (gVar.m() > 1024) {
                    C = gVar.m();
                }
                a(gVar.l());
                if (gVar.n()) {
                    u = true;
                }
            }
            if (f5864b == null) {
                f5864b = new com.ss.android.socialbase.downloader.impls.d();
            }
            if (f5868f == null) {
                f5868f = new com.ss.android.socialbase.downloader.impls.h();
            }
            if (f5869g == null) {
                f5869g = new n();
            }
            if (f5865c == null) {
                f5865c = new i();
            }
            if (f5867e == null) {
                f5867e = new e();
            }
            if (f5866d == null) {
                f5866d = new c();
            }
            if (p == null) {
                p = new com.ss.android.socialbase.downloader.impls.b();
            }
            if (r == null) {
                r = new j();
            }
            if (y <= 0 || y > z) {
                y = z;
            }
            A();
            if (u && !z2 && !d.k.a.d.a.i.d.d()) {
                l.a(true).c();
            } else if (d.k.a.d.a.i.d.e()) {
                ExecutorService l2 = l();
                if (l2 != null) {
                    l2.execute(new a());
                }
            } else {
                Context y2 = y();
                if (y2 != null) {
                    d.k.a.d.a.i.d.b(y2);
                }
            }
            F = true;
        }
    }

    public static synchronized void b() {
        synchronized (b.class) {
            if (!u) {
                u = true;
                Intent intent = new Intent(y(), DownloadHandleService.class);
                intent.setAction(m5003("列\ue6be稛\uffd1歷\ue6a2穘ﾞ撚\ue6b5稄ﾐ練\ue6b5穘ﾛ戀\ue6a6稘ﾓ戀\ue6b0稒ﾚ轢\ue6ff稗ﾜ曆\ue6b8稙ﾑ六\ue69c稣ﾳ嶺\ue698稩ﾯ玲\ue69e稵ﾺ怜\ue682稩ﾱ聆\ue685稿ﾹ簾").intern());
                y().startService(intent);
                if (!d.k.a.d.a.i.d.d()) {
                    l.a(true).c();
                }
            }
        }
    }

    public static synchronized boolean c() {
        boolean z2;
        synchronized (b.class) {
            z2 = u;
        }
        return z2;
    }

    public static f d() {
        if (f5870h == null) {
            synchronized (b.class) {
                if (f5870h == null) {
                    f5870h = new g();
                }
            }
        }
        return f5870h;
    }

    public static List<h> e() {
        List<h> list;
        synchronized (t) {
            list = t;
        }
        return list;
    }

    public static d f() {
        if (f5871i == null) {
            synchronized (b.class) {
                if (f5871i == null) {
                    f5871i = new com.ss.android.socialbase.downloader.impls.f();
                }
            }
        }
        return f5871i;
    }

    public static f g() {
        if (f5872j == null) {
            synchronized (b.class) {
                if (f5872j == null) {
                    f5872j = new g();
                }
            }
        }
        return f5872j;
    }

    public static d h() {
        if (f5873k == null) {
            synchronized (b.class) {
                if (f5873k == null) {
                    f5873k = new com.ss.android.socialbase.downloader.impls.f();
                }
            }
        }
        return f5873k;
    }

    public static AlarmManager i() {
        if (w == null) {
            synchronized (b.class) {
                if (w == null && f5863a != null) {
                    w = (AlarmManager) f5863a.getSystemService(m5003("咽\ue6bd稗ﾍ漣").intern());
                }
            }
        }
        return w;
    }

    public static synchronized q j() {
        q qVar;
        synchronized (b.class) {
            qVar = s;
        }
        return qVar;
    }

    public static ExecutorService k() {
        if (m == null) {
            synchronized (b.class) {
                if (m == null) {
                    int a2 = a();
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(a2, a2, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new d.k.a.d.a.h.a(m5003("僚\ue6be稁ﾑ煉\ue6be稗ﾛ嶺\ue6b9稄ﾚ咽\ue6b5稦ﾐ戀\ue6bd穛ﾜ憐\ue6a4穛ﾙ練\ue6a9稓ﾛ").intern(), true));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    m = threadPoolExecutor;
                }
            }
        }
        return m;
    }

    public static ExecutorService l() {
        if (n == null) {
            synchronized (b.class) {
                if (n == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(A, A, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new d.k.a.d.a.h.a(m5003("僚\ue6be稁ﾑ煉\ue6be稗ﾛ嶺\ue6b9稄ﾚ咽\ue6b5稦ﾐ戀\ue6bd穛ﾖ戀\ue6fc稐ﾖ驪\ue6b4稒").intern(), true));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    n = threadPoolExecutor;
                }
            }
        }
        return n;
    }

    public static ExecutorService m() {
        if (o == null) {
            synchronized (b.class) {
                if (o == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(B, B, 15L, TimeUnit.SECONDS, new LinkedBlockingQueue(), new d.k.a.d.a.h.a(m5003("僚\ue6be稁ﾑ煉\ue6be稗ﾛ嶺\ue6b9稄ﾚ咽\ue6b5稦ﾐ戀\ue6bd穛ﾛ劣\ue6fc稐ﾖ驪\ue6b4稒").intern(), true));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    o = threadPoolExecutor;
                }
            }
        }
        return o;
    }

    public static z n() {
        if (v == null) {
            synchronized (b.class) {
                if (v == null) {
                    z.b bVar = new z.b();
                    bVar.b(30000L, TimeUnit.MILLISECONDS).d(30000L, TimeUnit.MILLISECONDS).e(30000L, TimeUnit.MILLISECONDS).c(true).a(new p(l())).a(true).b(Collections.singletonList(a0.HTTP_1_1));
                    v = bVar.a();
                }
            }
        }
        return v;
    }

    public static synchronized m o() {
        m mVar;
        synchronized (b.class) {
            mVar = l;
        }
        return mVar;
    }

    public static k p() {
        if (f5864b == null) {
            synchronized (b.class) {
                if (f5864b == null) {
                    f5864b = new com.ss.android.socialbase.downloader.impls.d();
                }
            }
        }
        return f5864b;
    }

    public static p q() {
        if (f5868f == null) {
            synchronized (b.class) {
                if (f5868f == null) {
                    f5868f = new com.ss.android.socialbase.downloader.impls.h();
                }
            }
        }
        return f5868f;
    }

    public static p r() {
        if (f5869g == null) {
            synchronized (b.class) {
                if (f5869g == null) {
                    f5869g = new n();
                }
            }
        }
        return f5869g;
    }

    public static l s() {
        if (f5865c == null) {
            synchronized (b.class) {
                if (f5865c == null) {
                    f5865c = new i();
                }
            }
        }
        return f5865c;
    }

    public static com.ss.android.socialbase.downloader.impls.a t() {
        if (f5867e == null) {
            synchronized (b.class) {
                if (f5867e == null) {
                    f5867e = new e();
                }
            }
        }
        return f5867e;
    }

    public static synchronized int u() {
        int i2;
        synchronized (b.class) {
            i2 = C;
        }
        return i2;
    }

    public static i v() {
        if (f5866d == null) {
            synchronized (b.class) {
                if (f5866d == null) {
                    f5866d = new c();
                }
            }
        }
        return f5866d;
    }

    public static h w() {
        if (p == null) {
            synchronized (b.class) {
                if (p == null) {
                    p = new com.ss.android.socialbase.downloader.impls.b();
                }
            }
        }
        return p;
    }

    public static r x() {
        if (r == null) {
            synchronized (b.class) {
                if (r == null) {
                    r = new j();
                }
            }
        }
        return r;
    }

    public static synchronized Context y() {
        Context context;
        synchronized (b.class) {
            context = f5863a;
        }
        return context;
    }

    public static synchronized boolean z() {
        boolean z2;
        synchronized (b.class) {
            z2 = D;
        }
        return z2;
    }

    /* renamed from: ًٌٌٌِِّّّّْٖٕٟٜٟٕٕٖٕ٘ٝ٘ٞ٘ٚٝٚٓٛٗٔٞٓٓٓٞٛٞٓ  reason: not valid java name and contains not printable characters */
    private static int m5002(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 302886119;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌٌٍِِِّْٜٖٜٖٜٜٟٕٜٟٙ٘ٙٔٚٔٞٙٝٓٚٗٚٙٙٗٝ٘ٓ  reason: not valid java name and contains not printable characters */
    private static String m5003(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 63999));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 59089));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 31350));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private static void c(ExecutorService executorService) {
        if (executorService != null) {
            o = executorService;
        }
    }

    private static void b(ExecutorService executorService) {
        if (executorService != null) {
            n = executorService;
        }
    }

    public static void a(h hVar) {
        if (hVar != null) {
            synchronized (t) {
                t.add(hVar);
            }
        }
    }

    public static void a(d.k.a.d.a.b.d dVar) {
        synchronized (E) {
            if (E != null) {
                for (r rVar : E) {
                    if (rVar != null) {
                        if (dVar == d.k.a.d.a.b.d.SYNC_START) {
                            rVar.a();
                        } else if (dVar == d.k.a.d.a.b.d.SYNC_SUCCESS) {
                            rVar.b();
                        }
                    }
                }
                E.clear();
            }
        }
    }

    public static d.k.a.d.a.g.e a(boolean z2, int i2, String str, List<com.ss.android.socialbase.downloader.f.e> list) throws com.ss.android.socialbase.downloader.d.a, IOException {
        IOException e2;
        f g2;
        f d2 = d();
        if (d2 != null || z2) {
            d.k.a.d.a.g.e eVar = null;
            try {
                e2 = null;
                eVar = d2.a(i2, str, list);
            } catch (IOException e3) {
                e2 = e3;
            }
            if (z2 && eVar == null && !(d2 instanceof g) && (g2 = g()) != null) {
                eVar = g2.a(i2, str, list);
            }
            if (eVar != null || e2 == null) {
                return eVar;
            }
            throw e2;
        }
        throw new com.ss.android.socialbase.downloader.d.a(1022, new IOException(m5003("鍊\ue6be稁ﾑ煉\ue6be稗ﾛ履\ue6b2稗ﾑ律\ue6a5穖ﾜ戀\ue6bf稂ﾖ撚\ue6a4稓ￓ履\ue6b3稓ﾜ咽\ue6a4稅ﾚ履\ue6b9稂ﾋ憐\ue682稓ﾍ黎\ue6b8稕ﾚ履\ue6bf稙ﾋ履\ue6b4税ﾖ歷\ue6a5").intern()));
    }

    public static d.k.a.d.a.g.c a(String str, List<com.ss.android.socialbase.downloader.f.e> list) throws com.ss.android.socialbase.downloader.d.a, IOException {
        d h2;
        d f2 = f();
        d.k.a.d.a.g.c cVar = null;
        if (f2 != null) {
            try {
                cVar = f2.a(str, list);
                e = null;
            } catch (IOException e2) {
                e = e2;
            }
        } else {
            e = null;
        }
        if (cVar == null && (h2 = h()) != null) {
            cVar = h2.a(str, list);
        }
        if (cVar != null || e == null) {
            return cVar;
        }
        throw e;
    }

    public static synchronized void a(m mVar) {
        synchronized (b.class) {
            if (mVar != null) {
                l = mVar;
                if (f5864b instanceof com.ss.android.socialbase.downloader.impls.d) {
                    ((com.ss.android.socialbase.downloader.impls.d) f5864b).f();
                }
            }
        }
    }

    private static void a(ExecutorService executorService) {
        if (executorService != null) {
            m = executorService;
        }
    }

    private static void a(f fVar) {
        if (fVar != null) {
            f5870h = fVar;
        }
        D = f5870h != null;
    }

    private static void a(d dVar) {
        if (dVar != null) {
            f5871i = dVar;
        }
    }

    private static void a(k kVar) {
        if (kVar != null) {
            f5864b = kVar;
        }
    }

    private static void a(l lVar) {
        if (lVar != null) {
            f5865c = lVar;
        }
    }

    private static int a() {
        int i2 = y;
        if (i2 <= 0 || i2 > z) {
            y = z;
        }
        return y;
    }

    private static void a(int i2) {
        if (i2 > 0) {
            y = i2;
        }
    }

    private static void a(i iVar) {
        if (iVar != null) {
            f5866d = iVar;
        }
    }

    private static void a(h hVar) {
        if (hVar != null) {
            p = hVar;
        }
    }

    public static synchronized void a(Context context) {
        synchronized (b.class) {
            if (context != null) {
                if (f5863a == null) {
                    f5863a = StubApp.getOrigApplicationContext(context.getApplicationContext());
                }
            }
        }
    }

    public static int a(com.ss.android.socialbase.downloader.f.c cVar) {
        if (cVar == null) {
            return 0;
        }
        return a(cVar.t0(), cVar.u0());
    }

    public static int a(String str, String str2) {
        l s2 = s();
        if (s2 == null) {
            return 0;
        }
        return s2.a(str, str2);
    }
}
