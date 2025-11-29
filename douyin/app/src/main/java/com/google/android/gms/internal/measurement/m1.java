package com.google.android.gms.internal.measurement;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
public abstract class m1<T> {
    @SuppressLint({"StaticFieldLeak"})
    private static Context g;
    private static boolean h;
    private static z1<i1> i;

    /* renamed from: a  reason: collision with root package name */
    private final s1 f6265a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6266b;

    /* renamed from: c  reason: collision with root package name */
    private final T f6267c;

    /* renamed from: d  reason: collision with root package name */
    private volatile int f6268d;
    private volatile T e;
    private static final Object f = new Object();
    private static final AtomicInteger j = new AtomicInteger();

    private m1(s1 s1Var, String str, T t) {
        this.f6268d = -1;
        if (s1Var.f6312b != null) {
            this.f6265a = s1Var;
            this.f6266b = str;
            this.f6267c = t;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    public static void a(Context context) {
        synchronized (f) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            if (g != context) {
                x0.d();
                v1.a();
                h1.a();
                j.incrementAndGet();
                g = context;
                i = d2.a(p1.o0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void c() {
        j.incrementAndGet();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ i1 d() {
        new l1();
        return l1.a(g);
    }

    abstract T a(Object obj);

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba A[Catch: all -> 0x00e7, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x002c, B:12:0x0032, B:14:0x0042, B:19:0x0053, B:21:0x0059, B:23:0x0065, B:25:0x0076, B:27:0x007e, B:29:0x0088, B:30:0x008d, B:32:0x0096, B:34:0x00a8, B:35:0x00ad, B:36:0x00b3, B:40:0x00ba, B:42:0x00ce, B:46:0x00d6, B:47:0x00d8, B:48:0x00dd, B:49:0x00e4, B:50:0x00e5), top: B:57:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final T b() {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.measurement.m1.b():java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ m1(s1 s1Var, String str, Object obj, o1 o1Var) {
        this(s1Var, str, obj);
    }

    private final String a(String str) {
        if (str != null && str.isEmpty()) {
            return this.f6266b;
        }
        String valueOf = String.valueOf(str);
        String valueOf2 = String.valueOf(this.f6266b);
        return valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
    }

    public final String a() {
        return a(this.f6265a.f6314d);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m1<Long> b(s1 s1Var, String str, long j2) {
        return new o1(s1Var, str, Long.valueOf(j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m1<Boolean> b(s1 s1Var, String str, boolean z) {
        return new r1(s1Var, str, Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m1<Double> b(s1 s1Var, String str, double d2) {
        return new q1(s1Var, str, Double.valueOf(d2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static m1<String> b(s1 s1Var, String str, String str2) {
        return new t1(s1Var, str, str2);
    }
}
