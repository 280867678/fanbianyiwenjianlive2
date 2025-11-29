package com.google.android.gms.internal.measurement;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.bm */
/* loaded from: classes.dex */
public abstract class AbstractC3476bm<T> {

    /* renamed from: d */
    private static AbstractC3489bz<C3472bi> f22018d;

    /* renamed from: e */
    private final C3482bs f22020e;

    /* renamed from: f */
    private final String f22021f;

    /* renamed from: g */
    private final T f22022g;

    /* renamed from: i */
    private volatile int f22023i;

    /* renamed from: j */
    private volatile T f22024j;

    /* renamed from: a */
    private static final Object f22015a = new Object();
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    private static Context f22016b = null;

    /* renamed from: c */
    private static boolean f22017c = false;

    /* renamed from: h */
    private static final AtomicInteger f22019h = new AtomicInteger();

    /* renamed from: a */
    public static void m20737a(Context context) {
        synchronized (f22015a) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (f22016b != context) {
                C3460ax.m20759c();
                C3485bv.m20716a();
                C3471bh.m20749a();
                f22019h.incrementAndGet();
                f22016b = context;
                f22018d = C3494cd.m20711a(C3479bp.f22026a);
            }
        }
    }

    /* renamed from: a */
    abstract T mo20717a(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m20738a() {
        f22019h.incrementAndGet();
    }

    private AbstractC3476bm(C3482bs bsVar, String str, T t) {
        this.f22023i = -1;
        if (bsVar.f22028b != null) {
            this.f22020e = bsVar;
            this.f22021f = str;
            this.f22022g = t;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    /* renamed from: a */
    private final String m20732a(String str) {
        if (str != null && str.isEmpty()) {
            return this.f22021f;
        }
        String valueOf = String.valueOf(str);
        String valueOf2 = String.valueOf(this.f22021f);
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    /* renamed from: b */
    public final String m20731b() {
        return m20732a(this.f22020e.f22030d);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba A[Catch: all -> 0x00e9, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x002c, B:12:0x0032, B:14:0x0042, B:19:0x0053, B:21:0x0059, B:23:0x0065, B:25:0x0076, B:27:0x007e, B:29:0x0088, B:30:0x008d, B:32:0x0096, B:34:0x00a8, B:35:0x00ad, B:36:0x00b3, B:40:0x00ba, B:42:0x00ce, B:46:0x00d8, B:47:0x00da, B:48:0x00df, B:49:0x00e6, B:50:0x00e7), top: B:57:0x000b }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T m20726c() {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC3476bm.m20726c():java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AbstractC3476bm<Long> m20729b(C3482bs bsVar, String str, long j) {
        return new C3478bo(bsVar, str, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AbstractC3476bm<Boolean> m20727b(C3482bs bsVar, String str, boolean z) {
        return new C3481br(bsVar, str, Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AbstractC3476bm<Double> m20730b(C3482bs bsVar, String str, double d) {
        return new C3480bq(bsVar, str, Double.valueOf(d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AbstractC3476bm<String> m20728b(C3482bs bsVar, String str, String str2) {
        return new C3483bt(bsVar, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static final /* synthetic */ C3472bi m20725d() {
        new C3475bl();
        return C3475bl.m20741a(f22016b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ AbstractC3476bm(C3482bs bsVar, String str, Object obj, C3478bo boVar) {
        this(bsVar, str, obj);
    }
}
