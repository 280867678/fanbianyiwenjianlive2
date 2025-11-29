package com.huawei.hms.framework.network.grs.p323b;

import android.content.Context;
import com.huawei.hms.framework.common.ExecutorsUtils;
import com.huawei.hms.framework.common.Logger;
import com.huawei.hms.framework.network.grs.AbstractC3283b;
import com.huawei.hms.framework.network.grs.GrsBaseInfo;
import com.huawei.hms.framework.network.grs.p322a.C3280a;
import com.huawei.hms.framework.network.grs.p323b.p325b.C3289b;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;

/* renamed from: com.huawei.hms.framework.network.grs.b.h */
/* loaded from: classes.dex */
public class C3298h {

    /* renamed from: a */
    private ExecutorService f15726a = ExecutorsUtils.newCachedThreadPool("GRS_RequestController-Task");

    /* renamed from: b */
    private Map<String, C3289b> f15727b = new ConcurrentHashMap(16);

    /* renamed from: c */
    private final Object f15728c = new Object();

    /* renamed from: d */
    private C3280a f15729d;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m8849a(C3293d dVar, AbstractC3283b bVar) {
        if (bVar == null) {
            return;
        }
        if (dVar == null) {
            Logger.m8954v("RequestController", "GrsResponse is null");
            bVar.mo8920a();
            return;
        }
        Logger.m8954v("RequestController", "GrsResponse is not null");
        bVar.mo8919a(dVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0040, code lost:
        if (r2.m8803a() != false) goto L_0x0043;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0044, code lost:
        return null;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.huawei.hms.framework.network.grs.p323b.C3293d m8851a(final com.huawei.hms.framework.network.grs.GrsBaseInfo r7, final android.content.Context r8, final java.lang.String r9) {
        /*
            r6 = this;
            java.lang.String r0 = "RequestController"
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "request to server with service name is: "
            r1.append(r2)
            r1.append(r9)
            java.lang.String r1 = r1.toString()
            com.huawei.hms.framework.common.Logger.m8961d(r0, r1)
            r0 = 0
            r1 = 1
            java.lang.String r0 = r7.getGrsParasKey(r0, r1, r8)
            java.lang.Object r1 = r6.f15728c
            monitor-enter(r1)
            com.huawei.hms.framework.network.grs.c.d$a r2 = com.huawei.hms.framework.network.grs.p326c.C3311d.m8805a(r0)     // Catch: all -> 0x007e
            java.util.Map<java.lang.String, com.huawei.hms.framework.network.grs.b.b.b> r3 = r6.f15727b     // Catch: all -> 0x007e
            java.lang.Object r3 = r3.get(r0)     // Catch: all -> 0x007e
            com.huawei.hms.framework.network.grs.b.b.b r3 = (com.huawei.hms.framework.network.grs.p323b.p325b.C3289b) r3     // Catch: all -> 0x007e
            r4 = 0
            if (r3 == 0) goto L_0x003a
            boolean r5 = r3.m8908b()     // Catch: all -> 0x007e
            if (r5 != 0) goto L_0x0035
            goto L_0x003a
        L_0x0035:
            java.util.concurrent.Future r7 = r3.m8909a()     // Catch: all -> 0x007e
            goto L_0x0061
        L_0x003a:
            if (r2 == 0) goto L_0x0045
            boolean r2 = r2.m8803a()     // Catch: all -> 0x007e
            if (r2 != 0) goto L_0x0043
            goto L_0x0045
        L_0x0043:
            monitor-exit(r1)     // Catch: all -> 0x007e
            return r4
        L_0x0045:
            java.lang.String r2 = "RequestController"
            java.lang.String r3 = "hitGrsRequestBean == null or request block is released."
            com.huawei.hms.framework.common.Logger.m8961d(r2, r3)     // Catch: all -> 0x007e
            java.util.concurrent.ExecutorService r2 = r6.f15726a     // Catch: all -> 0x007e
            com.huawei.hms.framework.network.grs.b.h$1 r3 = new com.huawei.hms.framework.network.grs.b.h$1     // Catch: all -> 0x007e
            r3.<init>()     // Catch: all -> 0x007e
            java.util.concurrent.Future r7 = r2.submit(r3)     // Catch: all -> 0x007e
            java.util.Map<java.lang.String, com.huawei.hms.framework.network.grs.b.b.b> r8 = r6.f15727b     // Catch: all -> 0x007e
            com.huawei.hms.framework.network.grs.b.b.b r9 = new com.huawei.hms.framework.network.grs.b.b.b     // Catch: all -> 0x007e
            r9.<init>(r7)     // Catch: all -> 0x007e
            r8.put(r0, r9)     // Catch: all -> 0x007e
        L_0x0061:
            monitor-exit(r1)     // Catch: all -> 0x007e
            java.lang.Object r7 = r7.get()     // Catch: InterruptedException -> 0x0069, ExecutionException -> 0x006f, CancellationException -> 0x0075
            com.huawei.hms.framework.network.grs.b.d r7 = (com.huawei.hms.framework.network.grs.p323b.C3293d) r7     // Catch: InterruptedException -> 0x0069, ExecutionException -> 0x006f, CancellationException -> 0x0075
            return r7
        L_0x0069:
            r7 = move-exception
            java.lang.String r8 = "RequestController"
            java.lang.String r9 = "when check result, find InterruptedException, check others"
            goto L_0x007a
        L_0x006f:
            r7 = move-exception
            java.lang.String r8 = "RequestController"
            java.lang.String r9 = "when check result, find ExecutionException, check others"
            goto L_0x007a
        L_0x0075:
            r7 = move-exception
            java.lang.String r8 = "RequestController"
            java.lang.String r9 = "when check result, find CancellationException, check others"
        L_0x007a:
            com.huawei.hms.framework.common.Logger.m8951w(r8, r9, r7)
            return r4
        L_0x007e:
            r7 = move-exception
            monitor-exit(r1)     // Catch: all -> 0x007e
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.hms.framework.network.grs.p323b.C3298h.m8851a(com.huawei.hms.framework.network.grs.GrsBaseInfo, android.content.Context, java.lang.String):com.huawei.hms.framework.network.grs.b.d");
    }

    /* renamed from: a */
    public void m8852a(final GrsBaseInfo grsBaseInfo, final Context context, final AbstractC3283b bVar, final String str) {
        this.f15726a.submit(new Runnable() { // from class: com.huawei.hms.framework.network.grs.b.h.2
            @Override // java.lang.Runnable
            public void run() {
                C3298h hVar = C3298h.this;
                hVar.m8849a(hVar.m8851a(grsBaseInfo, context, str), bVar);
            }
        });
    }

    /* renamed from: a */
    public void m8850a(C3280a aVar) {
        this.f15729d = aVar;
    }

    /* renamed from: a */
    public void m8846a(String str) {
        synchronized (this.f15728c) {
            this.f15727b.remove(str);
        }
    }
}
