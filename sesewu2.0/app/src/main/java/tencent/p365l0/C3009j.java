package tencent.p365l0;

import android.annotation.SuppressLint;
import android.graphics.Typeface;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import tencent.p427n0.Consumer;
import tencent.p643u.C5538f;
import tencent.p643u.SimpleArrayMap;

/* compiled from: FontRequestWorker.java */
/* renamed from: tencent.l0.j */
/* loaded from: classes.dex */
public class C3009j {

    /* renamed from: b */
    public static final ExecutorService f13010b;

    /* renamed from: a */
    public static final C5538f<String, Typeface> f13009a = new C5538f<>(16);

    /* renamed from: c */
    public static final Object f13011c = new Object();

    /* renamed from: d */
    public static final SimpleArrayMap<String, ArrayList<Consumer<C3010a>>> f13012d = new SimpleArrayMap<>();

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new RequestExecutor("fonts-androidx", 10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f13010b = threadPoolExecutor;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0046  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static tencent.p365l0.C3009j.C3010a m7279a(java.lang.String r7, android.content.Context r8, tencent.p365l0.FontRequest r9, int r10) {
        /*
            tencent.u.f<java.lang.String, android.graphics.Typeface> r0 = tencent.p365l0.C3009j.f13009a
            java.lang.Object r0 = r0.m3253b(r7)
            android.graphics.Typeface r0 = (android.graphics.Typeface) r0
            if (r0 == 0) goto L10
            tencent.l0.j$a r7 = new tencent.l0.j$a
            r7.<init>(r0)
            return r7
        L10:
            r0 = 0
            tencent.l0.k r9 = tencent.p365l0.FontProvider.m7281a(r8, r9, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L61
            int r1 = r9.f13015a
            r2 = -3
            r3 = 1
            if (r1 == 0) goto L20
            if (r1 == r3) goto L1e
            goto L35
        L1e:
            r1 = -2
            goto L3e
        L20:
            tencent.l0.l[] r1 = r9.f13016b
            if (r1 == 0) goto L3d
            int r4 = r1.length
            if (r4 != 0) goto L28
            goto L3d
        L28:
            int r3 = r1.length
            r4 = 0
            r5 = r4
        L2b:
            if (r5 >= r3) goto L3c
            r6 = r1[r5]
            int r6 = r6.f13021e
            if (r6 == 0) goto L39
            if (r6 >= 0) goto L37
        L35:
            r1 = r2
            goto L3e
        L37:
            r1 = r6
            goto L3e
        L39:
            int r5 = r5 + 1
            goto L2b
        L3c:
            r3 = r4
        L3d:
            r1 = r3
        L3e:
            if (r1 == 0) goto L46
            tencent.l0.j$a r7 = new tencent.l0.j$a
            r7.<init>(r1)
            return r7
        L46:
            tencent.l0.l[] r9 = r9.f13016b
            tencent.h0.i r1 = tencent.p241h0.TypefaceCompat.f10034a
            android.graphics.Typeface r8 = r1.mo8364b(r8, r0, r9, r10)
            if (r8 == 0) goto L5b
            tencent.u.f<java.lang.String, android.graphics.Typeface> r9 = tencent.p365l0.C3009j.f13009a
            r9.m3252c(r7, r8)
            tencent.l0.j$a r7 = new tencent.l0.j$a
            r7.<init>(r8)
            return r7
        L5b:
            tencent.l0.j$a r7 = new tencent.l0.j$a
            r7.<init>(r2)
            return r7
        L61:
            tencent.l0.j$a r7 = new tencent.l0.j$a
            r8 = -1
            r7.<init>(r8)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p365l0.C3009j.m7279a(java.lang.String, android.content.Context, tencent.l0.e, int):tencent.l0.j$a");
    }

    /* compiled from: FontRequestWorker.java */
    /* renamed from: tencent.l0.j$a */
    /* loaded from: classes.dex */
    public static final class C3010a {

        /* renamed from: a */
        public final Typeface f13013a;

        /* renamed from: b */
        public final int f13014b;

        public C3010a(int i) {
            this.f13013a = null;
            this.f13014b = i;
        }

        @SuppressLint({"WrongConstant"})
        public C3010a(Typeface typeface) {
            this.f13013a = typeface;
            this.f13014b = 0;
        }
    }
}
