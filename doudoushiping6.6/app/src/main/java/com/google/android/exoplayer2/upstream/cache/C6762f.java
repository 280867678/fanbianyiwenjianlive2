package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.exoplayer2.upstream.cache.f */
/* loaded from: classes4.dex */
public final class C6762f {

    /* renamed from: a */
    public static final int f22273a = 131072;

    /* renamed from: com.google.android.exoplayer2.upstream.cache.f$a */
    /* loaded from: classes4.dex */
    public static class C6763a {

        /* renamed from: a */
        public volatile long f22274a;

        /* renamed from: b */
        public volatile long f22275b;

        /* renamed from: c */
        public volatile long f22276c = -1;

        /* renamed from: a */
        public long m48024a() {
            return this.f22274a + this.f22275b;
        }
    }

    /* renamed from: a */
    public static String m48031a(Uri uri) {
        return uri.toString();
    }

    /* renamed from: a */
    public static String m48029a(C6785j jVar) {
        return jVar.f22356h != null ? jVar.f22356h : m48031a(jVar.f22351c);
    }

    /* renamed from: a */
    public static void m48026a(C6785j jVar, Cache cache, C6763a aVar) {
        String a = m48029a(jVar);
        long j = jVar.f22353e;
        long b = jVar.f22355g != -1 ? jVar.f22355g : cache.mo47937b(a);
        aVar.f22276c = b;
        aVar.f22274a = 0L;
        aVar.f22275b = 0L;
        long j2 = j;
        long j3 = b;
        while (j3 != 0) {
            long c = cache.mo47928c(a, j2, j3 != -1 ? j3 : Long.MAX_VALUE);
            if (c > 0) {
                aVar.f22274a += c;
            } else {
                c = -c;
                if (c == Long.MAX_VALUE) {
                    return;
                }
            }
            j2 += c;
            if (j3 == -1) {
                c = 0;
            }
            j3 -= c;
        }
    }

    /* renamed from: a */
    public static void m48025a(C6785j jVar, Cache cache, AbstractC6782h hVar, @AbstractC0209ag C6763a aVar, @AbstractC0209ag AtomicBoolean atomicBoolean) throws IOException, InterruptedException {
        m48027a(jVar, cache, new C6755b(cache, hVar), new byte[131072], null, 0, aVar, atomicBoolean, false);
    }

    /* renamed from: a */
    public static void m48027a(C6785j jVar, Cache cache, C6755b bVar, byte[] bArr, PriorityTaskManager priorityTaskManager, int i, @AbstractC0209ag C6763a aVar, @AbstractC0209ag AtomicBoolean atomicBoolean, boolean z) throws IOException, InterruptedException {
        C6763a aVar2 = aVar;
        C6808a.m47828a(bVar);
        C6808a.m47828a(bArr);
        if (aVar2 != null) {
            m48026a(jVar, cache, aVar2);
        } else {
            aVar2 = new C6763a();
        }
        C6763a aVar3 = aVar2;
        String a = m48029a(jVar);
        long j = jVar.f22353e;
        long b = jVar.f22355g != -1 ? jVar.f22355g : cache.mo47937b(a);
        while (b != 0) {
            if (atomicBoolean == null || !atomicBoolean.get()) {
                long c = cache.mo47928c(a, j, b != -1 ? b : Long.MAX_VALUE);
                if (c <= 0) {
                    long j2 = -c;
                    if (m48028a(jVar, j, j2, bVar, bArr, priorityTaskManager, i, aVar3) >= j2) {
                        c = j2;
                    } else if (z && b != -1) {
                        throw new EOFException();
                    } else {
                        return;
                    }
                }
                j += c;
                if (b == -1) {
                    c = 0;
                }
                b -= c;
            } else {
                throw new InterruptedException();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        return r5;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long m48028a(com.google.android.exoplayer2.upstream.C6785j r16, long r17, long r19, com.google.android.exoplayer2.upstream.AbstractC6782h r21, byte[] r22, com.google.android.exoplayer2.util.PriorityTaskManager r23, int r24, com.google.android.exoplayer2.upstream.cache.C6762f.C6763a r25) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r1 = r21
            r0 = r22
            r2 = r25
            r3 = r16
        L8:
            if (r23 == 0) goto Ld
            r23.m47834b(r24)
        Ld:
            boolean r4 = java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L8d com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L92
            if (r4 != 0) goto L87
            com.google.android.exoplayer2.upstream.j r4 = new com.google.android.exoplayer2.upstream.j     // Catch: java.lang.Throwable -> L8d com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L92
            android.net.Uri r6 = r3.f22351c     // Catch: java.lang.Throwable -> L8d com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L92
            byte[] r7 = r3.f22352d     // Catch: java.lang.Throwable -> L8d com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L92
            long r8 = r3.f22354f     // Catch: java.lang.Throwable -> L8d com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L92
            long r8 = r8 + r17
            long r10 = r3.f22353e     // Catch: java.lang.Throwable -> L8d com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L92
            long r10 = r8 - r10
            r12 = -1
            java.lang.String r14 = r3.f22356h     // Catch: java.lang.Throwable -> L8d com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L92
            int r5 = r3.f22357i     // Catch: java.lang.Throwable -> L8d com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L92
            r15 = r5 | 2
            r5 = r4
            r8 = r17
            r5.<init>(r6, r7, r8, r10, r12, r14, r15)     // Catch: java.lang.Throwable -> L8d com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L92
            long r5 = r1.mo47849a(r4)     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            long r7 = r2.f22276c     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            r9 = -1
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L44
            int r3 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r3 == 0) goto L44
            long r7 = r4.f22353e     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            long r7 = r7 + r5
            r2.f22276c = r7     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
        L44:
            r5 = 0
        L46:
            int r3 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r3 == 0) goto L81
            boolean r3 = java.lang.Thread.interrupted()     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            if (r3 != 0) goto L7b
            r3 = 0
            int r7 = (r19 > r9 ? 1 : (r19 == r9 ? 0 : -1))
            if (r7 == 0) goto L5f
            int r7 = r0.length     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            long r7 = (long) r7     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            long r11 = r19 - r5
            long r7 = java.lang.Math.min(r7, r11)     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            int r8 = (int) r7     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            goto L60
        L5f:
            int r8 = r0.length     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
        L60:
            int r3 = r1.mo47848a(r0, r3, r8)     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            r7 = -1
            if (r3 != r7) goto L73
            long r7 = r2.f22276c     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L81
            long r7 = r4.f22353e     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            long r7 = r7 + r5
            r2.f22276c = r7     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            goto L81
        L73:
            long r7 = (long) r3     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            long r5 = r5 + r7
            long r11 = r2.f22275b     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            long r11 = r11 + r7
            r2.f22275b = r11     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            goto L46
        L7b:
            java.lang.InterruptedException r3 = new java.lang.InterruptedException     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            r3.<init>()     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
            throw r3     // Catch: com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L85 java.lang.Throwable -> L8d
        L81:
            com.google.android.exoplayer2.util.C6812ad.m47782a(r21)
            return r5
        L85:
            r3 = r4
            goto L92
        L87:
            java.lang.InterruptedException r4 = new java.lang.InterruptedException     // Catch: java.lang.Throwable -> L8d com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L92
            r4.<init>()     // Catch: java.lang.Throwable -> L8d com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L92
            throw r4     // Catch: java.lang.Throwable -> L8d com.google.android.exoplayer2.util.PriorityTaskManager.PriorityTooLowException -> L92
        L8d:
            r0 = move-exception
            com.google.android.exoplayer2.util.C6812ad.m47782a(r21)
            throw r0
        L92:
            com.google.android.exoplayer2.util.C6812ad.m47782a(r21)
            goto L8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.C6762f.m48028a(com.google.android.exoplayer2.upstream.j, long, long, com.google.android.exoplayer2.upstream.h, byte[], com.google.android.exoplayer2.util.PriorityTaskManager, int, com.google.android.exoplayer2.upstream.cache.f$a):long");
    }

    /* renamed from: a */
    public static void m48030a(Cache cache, String str) {
        for (C6761e eVar : cache.mo47947a(str)) {
            try {
                cache.mo47941b(eVar);
            } catch (Cache.CacheException unused) {
            }
        }
    }

    private C6762f() {
    }
}
