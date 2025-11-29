package tencent.p740x3;

import android.app.ActivityManager;
import android.content.Context;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import tencent.p740x3.C6634w1;
import tencent.p740x3.C6666y3;

/* renamed from: tencent.x3.v1 */
/* loaded from: classes.dex */
public final class C6618v1 {

    /* renamed from: h */
    public static C6618v1 f24697h;

    /* renamed from: i */
    public static final long f24698i = System.nanoTime();

    /* renamed from: a */
    public long f24699a;

    /* renamed from: b */
    public long f24700b;

    /* renamed from: c */
    public long f24701c;

    /* renamed from: e */
    public C6634w1.AbstractC6636b f24703e;

    /* renamed from: f */
    public boolean f24704f = false;

    /* renamed from: g */
    public boolean f24705g = false;

    /* renamed from: d */
    public Map<String, String> f24702d = new HashMap();

    /* renamed from: a */
    public static synchronized C6618v1 m1510a() {
        C6618v1 v1Var;
        synchronized (C6618v1.class) {
            if (f24697h == null) {
                f24697h = new C6618v1();
            }
            v1Var = f24697h;
        }
        return v1Var;
    }

    /* renamed from: b */
    public static void m1509b(C6618v1 v1Var, Context context, String str, String str2, String str3, String str4) {
        Objects.requireNonNull(v1Var);
        long nanoTime = (long) ((System.nanoTime() - v1Var.f24699a) / 1000000.0d);
        Runtime runtime = Runtime.getRuntime();
        long freeMemory = (runtime.totalMemory() - runtime.freeMemory()) - v1Var.f24700b;
        long j = 0;
        if (freeMemory < 0) {
            freeMemory = 0;
        }
        ActivityManager.MemoryInfo a = C6645x1.m1487a(context);
        long j2 = (a.totalMem - a.availMem) - v1Var.f24701c;
        if (j2 >= 0) {
            j = j2;
        }
        v1Var.f24702d.put(str2, Long.toString(nanoTime));
        v1Var.f24702d.put(str3, Long.toString(freeMemory));
        v1Var.f24702d.put(str4, Long.toString(j));
    }

    /* renamed from: c */
    public final synchronized void m1508c() {
        if (!this.f24702d.isEmpty()) {
            String str = "Log Cold Start time event: " + this.f24702d;
            C6325a.m1623l().m1625j("Flurry.ColdStartTime", C6666y3.EnumC6667a.PERFORMANCE, this.f24702d);
            this.f24702d.clear();
        }
    }
}
