package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: CacheUtil.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a  reason: collision with root package name */
    public static final int f5537a = 131072;

    /* compiled from: CacheUtil.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public volatile long f5538a;

        /* renamed from: b  reason: collision with root package name */
        public volatile long f5539b;

        /* renamed from: c  reason: collision with root package name */
        public volatile long f5540c = -1;

        public long a() {
            return this.f5538a + this.f5539b;
        }
    }

    private e() {
    }

    public static String a(Uri uri) {
        return uri.toString();
    }

    public static String a(DataSpec dataSpec) {
        String str = dataSpec.f;
        return str != null ? str : a(dataSpec.f5500a);
    }

    public static void a(DataSpec dataSpec, Cache cache, a aVar) {
        String a2 = a(dataSpec);
        long j = dataSpec.f5502c;
        long j2 = dataSpec.e;
        if (j2 == -1) {
            j2 = cache.b(a2);
        }
        aVar.f5540c = j2;
        aVar.f5538a = 0L;
        aVar.f5539b = 0L;
        long j3 = j;
        long j4 = j2;
        while (j4 != 0) {
            int i = (j4 > (-1L) ? 1 : (j4 == (-1L) ? 0 : -1));
            long b2 = cache.b(a2, j3, i != 0 ? j4 : Long.MAX_VALUE);
            if (b2 > 0) {
                aVar.f5538a += b2;
            } else {
                b2 = -b2;
                if (b2 == Long.MAX_VALUE) {
                    return;
                }
            }
            j3 += b2;
            if (i == 0) {
                b2 = 0;
            }
            j4 -= b2;
        }
    }

    public static void a(DataSpec dataSpec, Cache cache, h hVar, @Nullable a aVar, @Nullable AtomicBoolean atomicBoolean) throws IOException, InterruptedException {
        a(dataSpec, cache, new CacheDataSource(cache, hVar), new byte[131072], null, 0, aVar, atomicBoolean, false);
    }

    public static void a(DataSpec dataSpec, Cache cache, CacheDataSource cacheDataSource, byte[] bArr, PriorityTaskManager priorityTaskManager, int i, @Nullable a aVar, @Nullable AtomicBoolean atomicBoolean, boolean z) throws IOException, InterruptedException {
        long j;
        a aVar2 = aVar;
        com.google.android.exoplayer2.util.a.a(cacheDataSource);
        com.google.android.exoplayer2.util.a.a(bArr);
        if (aVar2 != null) {
            a(dataSpec, cache, aVar2);
        } else {
            aVar2 = new a();
        }
        String a2 = a(dataSpec);
        long j2 = dataSpec.f5502c;
        long j3 = dataSpec.e;
        if (j3 == -1) {
            j3 = cache.b(a2);
        }
        long j4 = j2;
        while (j3 != 0) {
            if (atomicBoolean == null || !atomicBoolean.get()) {
                int i2 = (j3 > (-1L) ? 1 : (j3 == (-1L) ? 0 : -1));
                long b2 = cache.b(a2, j4, i2 != 0 ? j3 : Long.MAX_VALUE);
                if (b2 > 0) {
                    j = b2;
                } else {
                    long j5 = -b2;
                    j = j5;
                    if (a(dataSpec, j4, j5, cacheDataSource, bArr, priorityTaskManager, i, aVar2) < j) {
                        if (z && i2 != 0) {
                            throw new EOFException();
                        }
                        return;
                    }
                }
                j4 += j;
                if (i2 == 0) {
                    j = 0;
                }
                j3 -= j;
            } else {
                throw new InterruptedException();
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        return r5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static long a(com.google.android.exoplayer2.upstream.DataSpec r16, long r17, long r19, com.google.android.exoplayer2.upstream.h r21, byte[] r22, com.google.android.exoplayer2.util.PriorityTaskManager r23, int r24, com.google.android.exoplayer2.upstream.cache.e.a r25) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r1 = r21
            r0 = r22
            r2 = r25
            r3 = r16
        L_0x0008:
            if (r23 == 0) goto L_0x000d
            r23.b(r24)
        L_0x000d:
            boolean r4 = java.lang.Thread.interrupted()     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            if (r4 != 0) goto L_0x0087
            com.google.android.exoplayer2.upstream.DataSpec r4 = new com.google.android.exoplayer2.upstream.DataSpec     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            android.net.Uri r6 = r3.f5500a     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            byte[] r7 = r3.f5501b     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            long r8 = r3.f5503d     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            long r8 = r8 + r17
            long r10 = r3.f5502c     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            long r10 = r8 - r10
            r12 = -1
            java.lang.String r14 = r3.f     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            int r5 = r3.g     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            r15 = r5 | 2
            r5 = r4
            r8 = r17
            r5.<init>(r6, r7, r8, r10, r12, r14, r15)     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            long r5 = r1.a(r4)     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r7 = r2.f5540c     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            r9 = -1
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x0044
            int r3 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r3 == 0) goto L_0x0044
            long r7 = r4.f5502c     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r7 = r7 + r5
            r2.f5540c = r7     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
        L_0x0044:
            r5 = 0
        L_0x0046:
            int r3 = (r5 > r19 ? 1 : (r5 == r19 ? 0 : -1))
            if (r3 == 0) goto L_0x0081
            boolean r3 = java.lang.Thread.interrupted()     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            if (r3 != 0) goto L_0x007b
            r3 = 0
            int r7 = (r19 > r9 ? 1 : (r19 == r9 ? 0 : -1))
            if (r7 == 0) goto L_0x005f
            int r7 = r0.length     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r7 = (long) r7     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r11 = r19 - r5
            long r7 = java.lang.Math.min(r7, r11)     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            int r8 = (int) r7     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            goto L_0x0060
        L_0x005f:
            int r8 = r0.length     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
        L_0x0060:
            int r3 = r1.read(r0, r3, r8)     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            r7 = -1
            if (r3 != r7) goto L_0x0073
            long r7 = r2.f5540c     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x0081
            long r7 = r4.f5502c     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r7 = r7 + r5
            r2.f5540c = r7     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            goto L_0x0081
        L_0x0073:
            long r7 = (long) r3     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r5 = r5 + r7
            long r11 = r2.f5539b     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r11 = r11 + r7
            r2.f5539b = r11     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            goto L_0x0046
        L_0x007b:
            java.lang.InterruptedException r3 = new java.lang.InterruptedException     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            r3.<init>()     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            throw r3     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
        L_0x0081:
            com.google.android.exoplayer2.util.b0.a(r21)
            return r5
        L_0x0085:
            r3 = r4
            goto L_0x0092
        L_0x0087:
            java.lang.InterruptedException r4 = new java.lang.InterruptedException     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            r4.<init>()     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            throw r4     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
        L_0x008d:
            r0 = move-exception
            com.google.android.exoplayer2.util.b0.a(r21)
            throw r0
        L_0x0092:
            com.google.android.exoplayer2.util.b0.a(r21)
            goto L_0x0008
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.e.a(com.google.android.exoplayer2.upstream.DataSpec, long, long, com.google.android.exoplayer2.upstream.h, byte[], com.google.android.exoplayer2.util.PriorityTaskManager, int, com.google.android.exoplayer2.upstream.cache.e$a):long");
    }

    public static void a(Cache cache, String str) {
        for (d dVar : cache.c(str)) {
            try {
                cache.a(dVar);
            } catch (Cache.CacheException unused) {
            }
        }
    }
}
