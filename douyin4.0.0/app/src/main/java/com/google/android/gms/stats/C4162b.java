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
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.p208c.C3112a;
import com.google.android.gms.common.util.C3308aa;
import com.google.android.gms.common.util.C3310ac;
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
public class C4162b {

    /* renamed from: n */
    private static ScheduledExecutorService f23619n;

    /* renamed from: o */
    private static volatile AbstractC4163a f23620o = new C4164c();

    /* renamed from: a */
    private final Object f23621a;

    /* renamed from: b */
    private final PowerManager.WakeLock f23622b;

    /* renamed from: c */
    private WorkSource f23623c;

    /* renamed from: d */
    private final int f23624d;

    /* renamed from: e */
    private final String f23625e;

    /* renamed from: f */
    private final String f23626f;

    /* renamed from: g */
    private final String f23627g;

    /* renamed from: h */
    private final Context f23628h;

    /* renamed from: i */
    private boolean f23629i;

    /* renamed from: j */
    private final Map<String, Integer[]> f23630j;

    /* renamed from: k */
    private final Set<Future<?>> f23631k;

    /* renamed from: l */
    private int f23632l;

    /* renamed from: m */
    private AtomicInteger f23633m;

    /* renamed from: com.google.android.gms.stats.b$a */
    /* loaded from: classes.dex */
    public interface AbstractC4163a {
    }

    @KeepForSdk
    public C4162b(@NonNull Context context, int i, @NonNull String str) {
        this(context, i, str, null, context == null ? null : context.getPackageName());
    }

    private C4162b(@NonNull Context context, int i, @NonNull String str, @Nullable String str2, @NonNull String str3) {
        this(context, i, str, null, str3, null);
    }

    @SuppressLint({"UnwrappedWakeLock"})
    private C4162b(@NonNull Context context, int i, @NonNull String str, @Nullable String str2, @NonNull String str3, @Nullable String str4) {
        this.f23621a = this;
        this.f23629i = true;
        this.f23630j = new HashMap();
        this.f23631k = Collections.synchronizedSet(new HashSet());
        this.f23633m = new AtomicInteger(0);
        C3156aa.m21634a(context, "WakeLock: context must not be null");
        C3156aa.m21632a(str, (Object) "WakeLock: wakeLockName must not be empty");
        this.f23624d = i;
        this.f23626f = null;
        this.f23627g = null;
        this.f23628h = context.getApplicationContext();
        if (!"com.google.android.gms".equals(context.getPackageName())) {
            String valueOf = String.valueOf("*gcore*:");
            String valueOf2 = String.valueOf(str);
            this.f23625e = valueOf2.length() != 0 ? valueOf.concat(valueOf2) : new String(valueOf);
        } else {
            this.f23625e = str;
        }
        this.f23622b = ((PowerManager) context.getSystemService("power")).newWakeLock(i, str);
        if (C3310ac.m21095a(context)) {
            this.f23623c = C3310ac.m21094a(context, C3308aa.m21100b(str3) ? context.getPackageName() : str3);
            WorkSource workSource = this.f23623c;
            if (workSource != null && C3310ac.m21095a(this.f23628h)) {
                WorkSource workSource2 = this.f23623c;
                if (workSource2 != null) {
                    workSource2.add(workSource);
                } else {
                    this.f23623c = workSource;
                }
                try {
                    this.f23622b.setWorkSource(this.f23623c);
                } catch (ArrayIndexOutOfBoundsException | IllegalArgumentException e) {
                    Log.wtf("WakeLock", e.toString());
                }
            }
        }
        if (f23619n == null) {
            f23619n = C3112a.m21886a().mo21885a();
        }
    }

    /* renamed from: c */
    private final List<String> m18198c() {
        return C3310ac.m21092a(this.f23623c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0054, code lost:
        if (r2 == false) goto L_0x0056;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005c, code lost:
        if (r13.f23632l == 0) goto L_0x005e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x005e, code lost:
        com.google.android.gms.common.stats.C3299d.m21113a().m21108a(r13.f23628h, com.google.android.gms.common.stats.C3298c.m21116a(r13.f23622b, r6), 7, r13.f23625e, r6, null, r13.f23624d, m18198c(), r14);
        r13.f23632l++;
     */
    @com.google.android.gms.common.annotation.KeepForSdk
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m18203a(long r14) {
        /*
            r13 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r13.f23633m
            r0.incrementAndGet()
            r0 = 0
            java.lang.String r6 = r13.m18201a(r0)
            java.lang.Object r0 = r13.f23621a
            monitor-enter(r0)
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r13.f23630j     // Catch: all -> 0x0096
            boolean r1 = r1.isEmpty()     // Catch: all -> 0x0096
            r2 = 0
            if (r1 == 0) goto L_0x001a
            int r1 = r13.f23632l     // Catch: all -> 0x0096
            if (r1 <= 0) goto L_0x0029
        L_0x001a:
            android.os.PowerManager$WakeLock r1 = r13.f23622b     // Catch: all -> 0x0096
            boolean r1 = r1.isHeld()     // Catch: all -> 0x0096
            if (r1 != 0) goto L_0x0029
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r13.f23630j     // Catch: all -> 0x0096
            r1.clear()     // Catch: all -> 0x0096
            r13.f23632l = r2     // Catch: all -> 0x0096
        L_0x0029:
            boolean r1 = r13.f23629i     // Catch: all -> 0x0096
            r12 = 1
            if (r1 == 0) goto L_0x0056
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r13.f23630j     // Catch: all -> 0x0096
            java.lang.Object r1 = r1.get(r6)     // Catch: all -> 0x0096
            java.lang.Integer[] r1 = (java.lang.Integer[]) r1     // Catch: all -> 0x0096
            if (r1 != 0) goto L_0x0047
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r13.f23630j     // Catch: all -> 0x0096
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
            boolean r1 = r13.f23629i     // Catch: all -> 0x0096
            if (r1 != 0) goto L_0x007d
            int r1 = r13.f23632l     // Catch: all -> 0x0096
            if (r1 != 0) goto L_0x007d
        L_0x005e:
            com.google.android.gms.common.stats.d r1 = com.google.android.gms.common.stats.C3299d.m21113a()     // Catch: all -> 0x0096
            android.content.Context r2 = r13.f23628h     // Catch: all -> 0x0096
            android.os.PowerManager$WakeLock r3 = r13.f23622b     // Catch: all -> 0x0096
            java.lang.String r3 = com.google.android.gms.common.stats.C3298c.m21116a(r3, r6)     // Catch: all -> 0x0096
            r4 = 7
            java.lang.String r5 = r13.f23625e     // Catch: all -> 0x0096
            r7 = 0
            int r8 = r13.f23624d     // Catch: all -> 0x0096
            java.util.List r9 = r13.m18198c()     // Catch: all -> 0x0096
            r10 = r14
            r1.m21108a(r2, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: all -> 0x0096
            int r1 = r13.f23632l     // Catch: all -> 0x0096
            int r1 = r1 + r12
            r13.f23632l = r1     // Catch: all -> 0x0096
        L_0x007d:
            monitor-exit(r0)     // Catch: all -> 0x0096
            android.os.PowerManager$WakeLock r0 = r13.f23622b
            r0.acquire()
            r0 = 0
            int r2 = (r14 > r0 ? 1 : (r14 == r0 ? 0 : -1))
            if (r2 <= 0) goto L_0x0095
            java.util.concurrent.ScheduledExecutorService r0 = com.google.android.gms.stats.C4162b.f23619n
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
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.C4162b.m18203a(long):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0050, code lost:
        if (r1 == false) goto L_0x0052;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0058, code lost:
        if (r12.f23632l == 1) goto L_0x005a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x005a, code lost:
        com.google.android.gms.common.stats.C3299d.m21113a().m21109a(r12.f23628h, com.google.android.gms.common.stats.C3298c.m21116a(r12.f23622b, r6), 8, r12.f23625e, r6, (java.lang.String) null, r12.f23624d, m18198c());
        r12.f23632l--;
     */
    @com.google.android.gms.common.annotation.KeepForSdk
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m18205a() {
        /*
            r12 = this;
            java.util.concurrent.atomic.AtomicInteger r0 = r12.f23633m
            int r0 = r0.decrementAndGet()
            if (r0 >= 0) goto L_0x0019
            java.lang.String r0 = "WakeLock"
            java.lang.String r1 = r12.f23625e
            java.lang.String r1 = java.lang.String.valueOf(r1)
            java.lang.String r2 = " release without a matched acquire!"
            java.lang.String r1 = r1.concat(r2)
            android.util.Log.e(r0, r1)
        L_0x0019:
            r0 = 0
            java.lang.String r6 = r12.m18201a(r0)
            java.lang.Object r0 = r12.f23621a
            monitor-enter(r0)
            boolean r1 = r12.f23629i     // Catch: all -> 0x007e
            r10 = 1
            r11 = 0
            if (r1 == 0) goto L_0x0052
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r12.f23630j     // Catch: all -> 0x007e
            java.lang.Object r1 = r1.get(r6)     // Catch: all -> 0x007e
            java.lang.Integer[] r1 = (java.lang.Integer[]) r1     // Catch: all -> 0x007e
            if (r1 != 0) goto L_0x0033
            r1 = 0
            goto L_0x0050
        L_0x0033:
            r2 = r1[r11]     // Catch: all -> 0x007e
            int r2 = r2.intValue()     // Catch: all -> 0x007e
            if (r2 != r10) goto L_0x0042
            java.util.Map<java.lang.String, java.lang.Integer[]> r1 = r12.f23630j     // Catch: all -> 0x007e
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
            boolean r1 = r12.f23629i     // Catch: all -> 0x007e
            if (r1 != 0) goto L_0x0079
            int r1 = r12.f23632l     // Catch: all -> 0x007e
            if (r1 != r10) goto L_0x0079
        L_0x005a:
            com.google.android.gms.common.stats.d r1 = com.google.android.gms.common.stats.C3299d.m21113a()     // Catch: all -> 0x007e
            android.content.Context r2 = r12.f23628h     // Catch: all -> 0x007e
            android.os.PowerManager$WakeLock r3 = r12.f23622b     // Catch: all -> 0x007e
            java.lang.String r3 = com.google.android.gms.common.stats.C3298c.m21116a(r3, r6)     // Catch: all -> 0x007e
            r4 = 8
            java.lang.String r5 = r12.f23625e     // Catch: all -> 0x007e
            r7 = 0
            int r8 = r12.f23624d     // Catch: all -> 0x007e
            java.util.List r9 = r12.m18198c()     // Catch: all -> 0x007e
            r1.m21109a(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: all -> 0x007e
            int r1 = r12.f23632l     // Catch: all -> 0x007e
            int r1 = r1 - r10
            r12.f23632l = r1     // Catch: all -> 0x007e
        L_0x0079:
            monitor-exit(r0)     // Catch: all -> 0x007e
            r12.m18204a(r11)
            return
        L_0x007e:
            r1 = move-exception
            monitor-exit(r0)     // Catch: all -> 0x007e
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.stats.C4162b.m18205a():void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public final void m18204a(int i) {
        if (this.f23622b.isHeld()) {
            try {
                this.f23622b.release();
            } catch (RuntimeException e) {
                if (e.getClass().equals(RuntimeException.class)) {
                    Log.e("WakeLock", String.valueOf(this.f23625e).concat(" was already released!"), e);
                } else {
                    throw e;
                }
            }
            this.f23622b.isHeld();
        }
    }

    /* renamed from: a */
    private final String m18201a(String str) {
        return (!this.f23629i || TextUtils.isEmpty(str)) ? this.f23626f : str;
    }

    @KeepForSdk
    /* renamed from: a */
    public void m18200a(boolean z) {
        this.f23622b.setReferenceCounted(z);
        this.f23629i = z;
    }

    @KeepForSdk
    /* renamed from: b */
    public boolean m18199b() {
        return this.f23622b.isHeld();
    }
}
