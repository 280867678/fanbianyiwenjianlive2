package com.google.android.gms.stats;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.PowerManager;
import android.os.WorkSource;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.p188c.C2749a;
import com.google.android.gms.common.util.C2945aa;
import com.google.android.gms.common.util.C2947ac;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.ThreadSafe;

@ShowFirstParty
@ThreadSafe
@KeepForSdk
/* renamed from: com.google.android.gms.stats.b */
/* loaded from: classes.dex */
public class C3799b {

    /* renamed from: n */
    private static ScheduledExecutorService f21593n;

    /* renamed from: o */
    private static volatile AbstractC3800a f21594o = new C3801c();

    /* renamed from: a */
    private final Object f21595a;

    /* renamed from: b */
    private final PowerManager.WakeLock f21596b;

    /* renamed from: c */
    private WorkSource f21597c;

    /* renamed from: d */
    private final int f21598d;

    /* renamed from: e */
    private final String f21599e;

    /* renamed from: f */
    private final String f21600f;

    /* renamed from: g */
    private final String f21601g;

    /* renamed from: h */
    private final Context f21602h;

    /* renamed from: i */
    private boolean f21603i;

    /* renamed from: j */
    private final Map<String, Integer[]> f21604j;

    /* renamed from: k */
    private final Set<Future<?>> f21605k;

    /* renamed from: l */
    private int f21606l;

    /* renamed from: m */
    private AtomicInteger f21607m;

    /* renamed from: com.google.android.gms.stats.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC3800a {
    }

    @KeepForSdk
    public C3799b(@NonNull Context context, int i, @NonNull String str) {
        this(context, i, str, null, context == null ? null : context.getPackageName());
    }

    private C3799b(@NonNull Context context, int i, @NonNull String str, @Nullable String str2, @NonNull String str3) {
        this(context, i, str, null, str3, null);
    }

    @SuppressLint({"UnwrappedWakeLock"})
    private C3799b(@NonNull Context context, int i, @NonNull String str, @Nullable String str2, @NonNull String str3, @Nullable String str4) {
        this.f21595a = this;
        this.f21603i = true;
        this.f21604j = new HashMap();
        this.f21605k = Collections.synchronizedSet(new HashSet());
        this.f21607m = new AtomicInteger(0);
        C2793aa.m19049a(context, "WakeLock: context must not be null");
        C2793aa.m19047a(str, (Object) "WakeLock: wakeLockName must not be empty");
        this.f21598d = i;
        this.f21600f = null;
        this.f21601g = null;
        this.f21602h = context.getApplicationContext();
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            String valueOf = String.valueOf("*gcore*:");
            String valueOf2 = String.valueOf(str);
            this.f21599e = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        } else {
            this.f21599e = str;
        }
        this.f21596b = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        if (C2947ac.m18510a(context)) {
            this.f21597c = C2947ac.m18509a(context, C2945aa.m18515b(str3) ? context.getPackageName() : str3);
            WorkSource workSource = this.f21597c;
            if (workSource != null && C2947ac.m18510a(this.f21602h)) {
                WorkSource workSource2 = this.f21597c;
                if (workSource2 != null) {
                    workSource2.add(workSource);
                } else {
                    this.f21597c = workSource;
                }
                try {
                    this.f21596b.setWorkSource(this.f21597c);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e) {
                    Log.wtf("WakeLock", e.toString());
                }
            }
        }
        if (f21593n == null) {
            f21593n = C2749a.m19301a().mo19300a();
        }
    }

    /* renamed from: c */
    private final List<String> m15613c() {
        return C2947ac.m18507a(this.f21597c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
        if (r2 == false) goto L_0x0056;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
        if (r13.f21606l == 0) goto L_0x005e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
        com.google.android.gms.common.stats.C2936d.m18528a().m18523a(r13.f21602h, com.google.android.gms.common.stats.C2935c.m18531a(r13.f21596b, r6), 7, r13.f21599e, r6, null, r13.f21598d, m15613c(), r14);
        r13.f21606l++;
     */
    @com.google.android.gms.common.annotation.KeepForSdk
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m15618a(long r14) {
        /*
            r13 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r13.f21607m
            r0.incrementAndGet()
            r0 = 0
            java.lang.String r6 = r13.m15616a(r0)
            java.lang.Object r0 = r13.f21595a
            monitor-enter(r0)
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r13.f21604j     // Catch: all -> 0x0096
            boolean r1 = r1.isEmpty()     // Catch: all -> 0x0096
            r2 = 0
            if (r1 == 0) goto L_0x001a
            int r1 = r13.f21606l     // Catch: all -> 0x0096
            if (r1 <= 0) goto L_0x0029
        L_0x001a:
            android.os.PowerManager$WakeLock r1 = r13.f21596b     // Catch: all -> 0x0096
            boolean r1 = r1.isHeld()     // Catch: all -> 0x0096
            if (r1 != 0) goto L_0x0029
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r13.f21604j     // Catch: all -> 0x0096
            r1.clear()     // Catch: all -> 0x0096
            r13.f21606l = r2     // Catch: all -> 0x0096
        L_0x0029:
            boolean r1 = r13.f21603i     // Catch: all -> 0x0096
            r12 = 1
            if (r1 == 0) goto L_0x0056
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r13.f21604j     // Catch: all -> 0x0096
            java.lang.Object r1 = r1.get(r6)     // Catch: all -> 0x0096
            java.lang.Integer[] r1 = (java.lang.Integer[]) r1     // Catch: all -> 0x0096
            if (r1 != 0) goto L_0x0047
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r13.f21604j     // Catch: all -> 0x0096
            java.lang.Integer[] r3 = new java.lang.Integer[r12]     // Catch: all -> 0x0096
            java.lang.Integer r4 = java.lang.Integer.valueOf(r12)     // Catch: all -> 0x0096
            r3[r2] = r4     // Catch: all -> 0x0096
            r1.put(r6, r3)     // Catch: all -> 0x0096
            r2 = 1
            goto L_0x0054
        L_0x0047:
            r3 = r1[r2]     // Catch: all -> 0x0096
            int r3 = r3.intValue()     // Catch: all -> 0x0096
            int r3 = r3 + r12
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: all -> 0x0096
            r1[r2] = r3     // Catch: all -> 0x0096
        L_0x0054:
            if (r2 != 0) goto L_0x005e
        L_0x0056:
            boolean r1 = r13.f21603i     // Catch: all -> 0x0096
            if (r1 != 0) goto L_0x007d
            int r1 = r13.f21606l     // Catch: all -> 0x0096
            if (r1 != 0) goto L_0x007d
        L_0x005e:
            com.google.android.gms.common.stats.d r1 = com.google.android.gms.common.stats.C2936d.m18528a()     // Catch: all -> 0x0096
            android.content.Context r2 = r13.f21602h     // Catch: all -> 0x0096
            android.os.PowerManager$WakeLock r3 = r13.f21596b     // Catch: all -> 0x0096
            java.lang.String r3 = com.google.android.gms.common.stats.C2935c.m18531a(r3, r6)     // Catch: all -> 0x0096
            r4 = 7
            java.lang.String r5 = r13.f21599e     // Catch: all -> 0x0096
            r7 = 0
            int r8 = r13.f21598d     // Catch: all -> 0x0096
            java.util.List r9 = r13.m15613c()     // Catch: all -> 0x0096
            r10 = r14
            r1.m18523a(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: all -> 0x0096
            int r1 = r13.f21606l     // Catch: all -> 0x0096
            int r1 = r1 + r12
            r13.f21606l = r1     // Catch: all -> 0x0096
        L_0x007d:
            monitor-exit(r0)     // Catch: all -> 0x0096
            android.os.PowerManager$WakeLock r0 = r13.f21596b
            r0.acquire()
            r0 = 0
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 <= 0) goto L_0x0095
            java.util.concurrent.ScheduledExecutorService r0 = com.google.android.gms.stats.C3799b.f21593n
            com.google.android.gms.stats.d r1 = new com.google.android.gms.stats.d
            r1.<init>(r13)
            java.util.concurrent.TimeUnit r2 = java.util.concurrent.TimeUnit.MILLISECONDS
            r0.schedule(r1, r14, r2)
        L_0x0095:
            return
        L_0x0096:
            r14 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x0096
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.C3799b.m15618a(long):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
        if (r1 == false) goto L_0x0052;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
        if (r12.f21606l == 1) goto L_0x005a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
        com.google.android.gms.common.stats.C2936d.m18528a().m18524a(r12.f21602h, com.google.android.gms.common.stats.C2935c.m18531a(r12.f21596b, r6), 8, r12.f21599e, r6, (java.lang.String) null, r12.f21598d, m15613c());
        r12.f21606l--;
     */
    @com.google.android.gms.common.annotation.KeepForSdk
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m15620a() {
        /*
            r12 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r12.f21607m
            int r0 = r0.decrementAndGet()
            if (r0 >= 0) goto L_0x0019
            java.lang.String r0 = "WakeLock"
            java.lang.String r1 = r12.f21599e
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = " release without a matched acquire!"
            java.lang.String r1 = r1.concat(r2)
            android.util.Log.e(r0, r1)
        L_0x0019:
            r0 = 0
            java.lang.String r6 = r12.m15616a(r0)
            java.lang.Object r0 = r12.f21595a
            monitor-enter(r0)
            boolean r1 = r12.f21603i     // Catch: all -> 0x007e
            r10 = 1
            r11 = 0
            if (r1 == 0) goto L_0x0052
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r12.f21604j     // Catch: all -> 0x007e
            java.lang.Object r1 = r1.get(r6)     // Catch: all -> 0x007e
            java.lang.Integer[] r1 = (java.lang.Integer[]) r1     // Catch: all -> 0x007e
            if (r1 != 0) goto L_0x0033
            r1 = 0
            goto L_0x0050
        L_0x0033:
            r2 = r1[r11]     // Catch: all -> 0x007e
            int r2 = r2.intValue()     // Catch: all -> 0x007e
            if (r2 != r10) goto L_0x0042
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r12.f21604j     // Catch: all -> 0x007e
            r1.remove(r6)     // Catch: all -> 0x007e
            r1 = 1
            goto L_0x0050
        L_0x0042:
            r2 = r1[r11]     // Catch: all -> 0x007e
            int r2 = r2.intValue()     // Catch: all -> 0x007e
            int r2 = r2 - r10
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: all -> 0x007e
            r1[r11] = r2     // Catch: all -> 0x007e
            r1 = 0
        L_0x0050:
            if (r1 != 0) goto L_0x005a
        L_0x0052:
            boolean r1 = r12.f21603i     // Catch: all -> 0x007e
            if (r1 != 0) goto L_0x0079
            int r1 = r12.f21606l     // Catch: all -> 0x007e
            if (r1 != r10) goto L_0x0079
        L_0x005a:
            com.google.android.gms.common.stats.d r1 = com.google.android.gms.common.stats.C2936d.m18528a()     // Catch: all -> 0x007e
            android.content.Context r2 = r12.f21602h     // Catch: all -> 0x007e
            android.os.PowerManager$WakeLock r3 = r12.f21596b     // Catch: all -> 0x007e
            java.lang.String r3 = com.google.android.gms.common.stats.C2935c.m18531a(r3, r6)     // Catch: all -> 0x007e
            r4 = 8
            java.lang.String r5 = r12.f21599e     // Catch: all -> 0x007e
            r7 = 0
            int r8 = r12.f21598d     // Catch: all -> 0x007e
            java.util.List r9 = r12.m15613c()     // Catch: all -> 0x007e
            r1.m18524a(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: all -> 0x007e
            int r1 = r12.f21606l     // Catch: all -> 0x007e
            int r1 = r1 - r10
            r12.f21606l = r1     // Catch: all -> 0x007e
        L_0x0079:
            monitor-exit(r0)     // Catch: all -> 0x007e
            r12.m15619a(r11)
            return
        L_0x007e:
            r1 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x007e
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.C3799b.m15620a():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m15619a(int i) {
        if (this.f21596b.isHeld()) {
            try {
                this.f21596b.release();
            } catch (RuntimeException e) {
                if (e.getClass().equals(RuntimeException.class)) {
                    Log.e("WakeLock", String.valueOf(this.f21599e).concat(" was already released!"), e);
                } else {
                    throw e;
                }
            }
            this.f21596b.isHeld();
        }
    }

    /* renamed from: a */
    private final String m15616a(String str) {
        return (!this.f21603i || TextUtils.isEmpty(str)) ? this.f21600f : str;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m15615a(boolean z) {
        this.f21596b.setReferenceCounted(z);
        this.f21603i = z;
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m15614b() {
        return this.f21596b.isHeld();
    }
}
