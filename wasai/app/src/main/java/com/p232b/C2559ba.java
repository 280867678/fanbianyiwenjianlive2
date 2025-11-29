package com.p232b;

import android.content.Context;
import android.text.TextUtils;
import com.p416ut.device.AidConstants;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Random;

/* compiled from: StatisticsManager.java */
/* renamed from: com.b.ba */
/* loaded from: classes.dex */
public class C2559ba {

    /* renamed from: a */
    private static WeakReference<C2549au> f12546a;

    /* renamed from: a */
    public static void m12423a(final Context context) {
        C2664k.m11670d().submit(new Runnable() { // from class: com.b.ba.3
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C2549au a = C2563bb.m12416a(C2559ba.f12546a);
                    C2563bb.m12419a(context, a, C2661i.f13279h, AidConstants.EVENT_REQUEST_STARTED, 307200, "2");
                    if (a.f12524g == null) {
                        a.f12524g = new C2564bd(new C2568bh(context, new C2565be(new C2569bi(new C2571bk()))));
                    }
                    a.f12525h = 3600000;
                    if (TextUtils.isEmpty(a.f12526i)) {
                        a.f12526i = "cKey";
                    }
                    if (a.f12523f == null) {
                        a.f12523f = new C2575bo(context, a.f12525h, a.f12526i, new C2572bl(30, a.f12518a, new C2577bq(context)));
                    }
                    C2550av.m12439a(a);
                } catch (Throwable th) {
                    C2664k.m11672b(th, "stm", "usd");
                }
            }
        });
    }

    /* renamed from: a */
    static /* synthetic */ void m12422a(Context context, byte[] bArr) throws IOException {
        C2549au a = C2563bb.m12416a(f12546a);
        C2563bb.m12419a(context, a, C2661i.f13279h, AidConstants.EVENT_REQUEST_STARTED, 307200, "2");
        if (a.f12522e == null) {
            a.f12522e = new C2623d();
        }
        Random random = new Random();
        try {
            C2550av.m12437a(Integer.toString(random.nextInt(100)) + Long.toString(System.nanoTime()), bArr, a);
        } catch (Throwable th) {
            C2664k.m11672b(th, "stm", "wts");
        }
    }

    /* renamed from: a */
    public static synchronized void m12421a(final C2557az azVar, final Context context) {
        synchronized (C2559ba.class) {
            C2664k.m11670d().submit(new Runnable() { // from class: com.b.ba.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        synchronized (C2559ba.class) {
                            C2559ba.m12422a(context, azVar.m12427a());
                        }
                    } catch (Throwable th) {
                        C2664k.m11672b(th, "stm", "as");
                    }
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0009, code lost:
        if (r3.size() == 0) goto L_0x001e;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static synchronized void m12420a(final java.util.List<com.p232b.C2557az> r3, final android.content.Context r4) {
        /*
            java.lang.Class<com.b.ba> r0 = com.p232b.C2559ba.class
            monitor-enter(r0)
            if (r3 == 0) goto L_0x001e
            int r1 = r3.size()     // Catch: Throwable -> 0x000e
            if (r1 != 0) goto L_0x000e
            goto L_0x001e
        L_0x000c:
            r3 = move-exception
            goto L_0x001c
        L_0x000e:
            java.util.concurrent.ExecutorService r1 = com.p232b.C2664k.m11670d()     // Catch: all -> 0x000c
            com.b.ba$2 r2 = new com.b.ba$2     // Catch: all -> 0x000c
            r2.<init>()     // Catch: all -> 0x000c
            r1.submit(r2)     // Catch: all -> 0x000c
            monitor-exit(r0)
            return
        L_0x001c:
            monitor-exit(r0)
            throw r3
        L_0x001e:
            monitor-exit(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p232b.C2559ba.m12420a(java.util.List, android.content.Context):void");
    }
}
