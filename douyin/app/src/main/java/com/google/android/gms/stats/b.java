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
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.common.util.c0;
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
/* loaded from: classes.dex */
public class b {
    private static ScheduledExecutorService n;
    private static volatile a o = new c();

    /* renamed from: a  reason: collision with root package name */
    private final Object f6709a;

    /* renamed from: b  reason: collision with root package name */
    private final PowerManager.WakeLock f6710b;

    /* renamed from: c  reason: collision with root package name */
    private WorkSource f6711c;

    /* renamed from: d  reason: collision with root package name */
    private final int f6712d;
    private final String e;
    private final String f;
    private final String g;
    private final Context h;
    private boolean i;
    private final Map<String, Integer[]> j;
    private final Set<Future<?>> k;
    private int l;
    private AtomicInteger m;

    /* loaded from: classes.dex */
    public interface a {
    }

    @KeepForSdk
    public b(@NonNull Context context, int i, @NonNull String str) {
        this(context, i, str, null, context == null ? null : context.getPackageName());
    }

    private final List<String> c() {
        return c0.a(this.f6711c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
        if (r2 == false) goto L_0x0056;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
        if (r13.l == 0) goto L_0x005e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
        com.google.android.gms.common.stats.d.a().a(r13.h, com.google.android.gms.common.stats.c.a(r13.f6710b, r6), 7, r13.e, r6, null, r13.f6712d, c(), r14);
        r13.l++;
     */
    @com.google.android.gms.common.annotation.KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(long r14) {
        /*
            r13 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r13.m
            r0.incrementAndGet()
            r0 = 0
            java.lang.String r6 = r13.a(r0)
            java.lang.Object r0 = r13.f6709a
            monitor-enter(r0)
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r13.j     // Catch: all -> 0x0096
            boolean r1 = r1.isEmpty()     // Catch: all -> 0x0096
            r2 = 0
            if (r1 == 0) goto L_0x001a
            int r1 = r13.l     // Catch: all -> 0x0096
            if (r1 <= 0) goto L_0x0029
        L_0x001a:
            android.os.PowerManager$WakeLock r1 = r13.f6710b     // Catch: all -> 0x0096
            boolean r1 = r1.isHeld()     // Catch: all -> 0x0096
            if (r1 != 0) goto L_0x0029
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r13.j     // Catch: all -> 0x0096
            r1.clear()     // Catch: all -> 0x0096
            r13.l = r2     // Catch: all -> 0x0096
        L_0x0029:
            boolean r1 = r13.i     // Catch: all -> 0x0096
            r12 = 1
            if (r1 == 0) goto L_0x0056
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r13.j     // Catch: all -> 0x0096
            java.lang.Object r1 = r1.get(r6)     // Catch: all -> 0x0096
            java.lang.Integer[] r1 = (java.lang.Integer[]) r1     // Catch: all -> 0x0096
            if (r1 != 0) goto L_0x0047
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r13.j     // Catch: all -> 0x0096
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
            boolean r1 = r13.i     // Catch: all -> 0x0096
            if (r1 != 0) goto L_0x007d
            int r1 = r13.l     // Catch: all -> 0x0096
            if (r1 != 0) goto L_0x007d
        L_0x005e:
            com.google.android.gms.common.stats.d r1 = com.google.android.gms.common.stats.d.a()     // Catch: all -> 0x0096
            android.content.Context r2 = r13.h     // Catch: all -> 0x0096
            android.os.PowerManager$WakeLock r3 = r13.f6710b     // Catch: all -> 0x0096
            java.lang.String r3 = com.google.android.gms.common.stats.c.a(r3, r6)     // Catch: all -> 0x0096
            r4 = 7
            java.lang.String r5 = r13.e     // Catch: all -> 0x0096
            r7 = 0
            int r8 = r13.f6712d     // Catch: all -> 0x0096
            java.util.List r9 = r13.c()     // Catch: all -> 0x0096
            r10 = r14
            r1.a(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: all -> 0x0096
            int r1 = r13.l     // Catch: all -> 0x0096
            int r1 = r1 + r12
            r13.l = r1     // Catch: all -> 0x0096
        L_0x007d:
            monitor-exit(r0)     // Catch: all -> 0x0096
            android.os.PowerManager$WakeLock r0 = r13.f6710b
            r0.acquire()
            r0 = 0
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 <= 0) goto L_0x0095
            java.util.concurrent.ScheduledExecutorService r0 = com.google.android.gms.stats.b.n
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.b.a(long):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
        if (r1 != false) goto L_0x005a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
        if (r12.l == 1) goto L_0x005a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
        com.google.android.gms.common.stats.d.a().a(r12.h, com.google.android.gms.common.stats.c.a(r12.f6710b, r6), 8, r12.e, r6, (java.lang.String) null, r12.f6712d, c());
        r12.l--;
     */
    @com.google.android.gms.common.annotation.KeepForSdk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            r12 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r12.m
            int r0 = r0.decrementAndGet()
            if (r0 >= 0) goto L_0x0019
            java.lang.String r0 = r12.e
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = " release without a matched acquire!"
            java.lang.String r0 = r0.concat(r1)
            java.lang.String r1 = "WakeLock"
            android.util.Log.e(r1, r0)
        L_0x0019:
            r0 = 0
            java.lang.String r6 = r12.a(r0)
            java.lang.Object r0 = r12.f6709a
            monitor-enter(r0)
            boolean r1 = r12.i     // Catch: all -> 0x007e
            r10 = 1
            r11 = 0
            if (r1 == 0) goto L_0x0052
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r12.j     // Catch: all -> 0x007e
            java.lang.Object r1 = r1.get(r6)     // Catch: all -> 0x007e
            java.lang.Integer[] r1 = (java.lang.Integer[]) r1     // Catch: all -> 0x007e
            if (r1 != 0) goto L_0x0033
        L_0x0031:
            r1 = 0
            goto L_0x0050
        L_0x0033:
            r2 = r1[r11]     // Catch: all -> 0x007e
            int r2 = r2.intValue()     // Catch: all -> 0x007e
            if (r2 != r10) goto L_0x0042
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r12.j     // Catch: all -> 0x007e
            r1.remove(r6)     // Catch: all -> 0x007e
            r1 = 1
            goto L_0x0050
        L_0x0042:
            r2 = r1[r11]     // Catch: all -> 0x007e
            int r2 = r2.intValue()     // Catch: all -> 0x007e
            int r2 = r2 - r10
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: all -> 0x007e
            r1[r11] = r2     // Catch: all -> 0x007e
            goto L_0x0031
        L_0x0050:
            if (r1 != 0) goto L_0x005a
        L_0x0052:
            boolean r1 = r12.i     // Catch: all -> 0x007e
            if (r1 != 0) goto L_0x0079
            int r1 = r12.l     // Catch: all -> 0x007e
            if (r1 != r10) goto L_0x0079
        L_0x005a:
            com.google.android.gms.common.stats.d r1 = com.google.android.gms.common.stats.d.a()     // Catch: all -> 0x007e
            android.content.Context r2 = r12.h     // Catch: all -> 0x007e
            android.os.PowerManager$WakeLock r3 = r12.f6710b     // Catch: all -> 0x007e
            java.lang.String r3 = com.google.android.gms.common.stats.c.a(r3, r6)     // Catch: all -> 0x007e
            r4 = 8
            java.lang.String r5 = r12.e     // Catch: all -> 0x007e
            r7 = 0
            int r8 = r12.f6712d     // Catch: all -> 0x007e
            java.util.List r9 = r12.c()     // Catch: all -> 0x007e
            r1.a(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: all -> 0x007e
            int r1 = r12.l     // Catch: all -> 0x007e
            int r1 = r1 - r10
            r12.l = r1     // Catch: all -> 0x007e
        L_0x0079:
            monitor-exit(r0)     // Catch: all -> 0x007e
            r12.a(r11)
            return
        L_0x007e:
            r1 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x007e
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.b.b():void");
    }

    private b(@NonNull Context context, int i, @NonNull String str, @Nullable String str2, @NonNull String str3) {
        this(context, i, str, null, str3, null);
    }

    @SuppressLint({"UnwrappedWakeLock"})
    private b(@NonNull Context context, int i, @NonNull String str, @Nullable String str2, @NonNull String str3, @Nullable String str4) {
        this.f6709a = this;
        this.i = true;
        this.j = new HashMap();
        this.k = Collections.synchronizedSet(new HashSet());
        this.m = new AtomicInteger(0);
        a0.a(context, "WakeLock: context must not be null");
        a0.a(str, (Object) "WakeLock: wakeLockName must not be empty");
        this.f6712d = i;
        this.f = null;
        this.g = null;
        this.h = context.getApplicationContext();
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            String valueOf = String.valueOf(str);
            this.e = valueOf.length() != 0 ? "*gcore*:".concat(valueOf) : new String("*gcore*:");
        } else {
            this.e = str;
        }
        this.f6710b = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        if (c0.a(context)) {
            this.f6711c = c0.a(context, com.google.android.gms.common.util.a0.b(str3) ? context.getPackageName() : str3);
            WorkSource workSource = this.f6711c;
            if (workSource != null && c0.a(this.h)) {
                WorkSource workSource2 = this.f6711c;
                if (workSource2 != null) {
                    workSource2.add(workSource);
                } else {
                    this.f6711c = workSource;
                }
                try {
                    this.f6710b.setWorkSource(this.f6711c);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e) {
                    Log.wtf("WakeLock", e.toString());
                }
            }
        }
        if (n == null) {
            n = com.google.android.gms.common.n.a.a().a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void a(int i) {
        if (this.f6710b.isHeld()) {
            try {
                this.f6710b.release();
            } catch (RuntimeException e) {
                if (e.getClass().equals(RuntimeException.class)) {
                    Log.e("WakeLock", String.valueOf(this.e).concat(" was already released!"), e);
                } else {
                    throw e;
                }
            }
            this.f6710b.isHeld();
        }
    }

    private final String a(String str) {
        return (!this.i || TextUtils.isEmpty(str)) ? this.f : str;
    }

    @KeepForSdk
    public void a(boolean z) {
        this.f6710b.setReferenceCounted(z);
        this.i = z;
    }

    @KeepForSdk
    public boolean a() {
        return this.f6710b.isHeld();
    }
}
