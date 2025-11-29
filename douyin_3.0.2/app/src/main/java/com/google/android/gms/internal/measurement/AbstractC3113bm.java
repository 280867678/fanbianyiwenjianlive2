package com.google.android.gms.internal.measurement;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.bm */
/* loaded from: classes.dex */
public abstract class AbstractC3113bm<T> {

    /* renamed from: d */
    private static AbstractC3126bz<C3109bi> f19992d;

    /* renamed from: e */
    private final C3119bs f19994e;

    /* renamed from: f */
    private final String f19995f;

    /* renamed from: g */
    private final T f19996g;

    /* renamed from: i */
    private volatile int f19997i;

    /* renamed from: j */
    private volatile T f19998j;

    /* renamed from: a */
    private static final Object f19989a = new Object();
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: b */
    private static Context f19990b = null;

    /* renamed from: c */
    private static boolean f19991c = false;

    /* renamed from: h */
    private static final AtomicInteger f19993h = new AtomicInteger();

    /* renamed from: a */
    public static void m18152a(Context context) {
        synchronized (f19989a) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (f19990b != context) {
                C3097ax.m18174c();
                C3122bv.m18131a();
                C3108bh.m18164a();
                f19993h.incrementAndGet();
                f19990b = context;
                f19992d = C3131cd.m18126a(C3116bp.f20000a);
            }
        }
    }

    /* renamed from: a */
    abstract T mo18132a(Object obj);

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m18153a() {
        f19993h.incrementAndGet();
    }

    private AbstractC3113bm(C3119bs bsVar, String str, T t) {
        this.f19997i = -1;
        if (bsVar.f20002b != null) {
            this.f19994e = bsVar;
            this.f19995f = str;
            this.f19996g = t;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    /* renamed from: a */
    private final String m18147a(String str) {
        if (str != null && str.isEmpty()) {
            return this.f19995f;
        }
        String valueOf = String.valueOf(str);
        String valueOf2 = String.valueOf(this.f19995f);
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    /* renamed from: b */
    public final String m18146b() {
        return m18147a(this.f19994e.f20004d);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba A[Catch: all -> 0x00e9, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x002c, B:12:0x0032, B:14:0x0042, B:19:0x0053, B:21:0x0059, B:23:0x0065, B:25:0x0076, B:27:0x007e, B:29:0x0088, B:30:0x008d, B:32:0x0096, B:34:0x00a8, B:35:0x00ad, B:36:0x00b3, B:40:0x00ba, B:42:0x00ce, B:46:0x00d8, B:47:0x00da, B:48:0x00df, B:49:0x00e6, B:50:0x00e7), top: B:57:0x000b }] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T m18141c() {
        /*
            Method dump skipped, instructions count: 239
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.AbstractC3113bm.m18141c():java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AbstractC3113bm<Long> m18144b(C3119bs bsVar, String str, long j) {
        return new C3115bo(bsVar, str, Long.valueOf(j));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AbstractC3113bm<Boolean> m18142b(C3119bs bsVar, String str, boolean z) {
        return new C3118br(bsVar, str, Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AbstractC3113bm<Double> m18145b(C3119bs bsVar, String str, double d) {
        return new C3117bq(bsVar, str, Double.valueOf(d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static AbstractC3113bm<String> m18143b(C3119bs bsVar, String str, String str2) {
        return new C3120bt(bsVar, str, str2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static final /* synthetic */ C3109bi m18140d() {
        new C3112bl();
        return C3112bl.m18156a(f19990b);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ AbstractC3113bm(C3119bs bsVar, String str, Object obj, C3115bo boVar) {
        this(bsVar, str, obj);
    }
}
