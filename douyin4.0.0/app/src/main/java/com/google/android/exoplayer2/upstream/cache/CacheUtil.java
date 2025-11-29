package com.google.android.exoplayer2.upstream.cache;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.PriorityTaskManager;
import java.io.EOFException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: com.google.android.exoplayer2.upstream.cache.e */
/* loaded from: classes.dex */
public final class CacheUtil {

    /* renamed from: a */
    public static final int f20159a = 131072;

    /* compiled from: CacheUtil.java */
    /* renamed from: com.google.android.exoplayer2.upstream.cache.e$a */
    /* loaded from: classes.dex */
    public static class C2844a {

        /* renamed from: a */
        public volatile long f20160a;

        /* renamed from: b */
        public volatile long f20161b;

        /* renamed from: c */
        public volatile long f20162c = -1;

        /* renamed from: a */
        public long m23178a() {
            return this.f20160a + this.f20161b;
        }
    }

    /* renamed from: a */
    public static String m23185a(Uri uri) {
        return uri.toString();
    }

    /* renamed from: a */
    public static String m23184a(DataSpec dataSpec) {
        return dataSpec.f20033h != null ? dataSpec.f20033h : m23185a(dataSpec.f20028c);
    }

    /* renamed from: a */
    public static void m23181a(DataSpec dataSpec, Cache cache, C2844a aVar) {
        String a = m23184a(dataSpec);
        long j = dataSpec.f20030e;
        long b = dataSpec.f20032g != -1 ? dataSpec.f20032g : cache.mo23091b(a);
        aVar.f20162c = b;
        aVar.f20160a = 0L;
        aVar.f20161b = 0L;
        long j2 = j;
        long j3 = b;
        while (j3 != 0) {
            int i = (j3 > (-1L) ? 1 : (j3 == (-1L) ? 0 : -1));
            long c = cache.mo23082c(a, j2, i != 0 ? j3 : Long.MAX_VALUE);
            if (c > 0) {
                aVar.f20160a += c;
            } else {
                c = -c;
                if (c == Long.MAX_VALUE) {
                    return;
                }
            }
            j2 += c;
            if (i == 0) {
                c = 0;
            }
            j3 -= c;
        }
    }

    /* renamed from: a */
    public static void m23180a(DataSpec dataSpec, Cache cache, DataSource hVar, @Nullable C2844a aVar, @Nullable AtomicBoolean atomicBoolean) throws IOException, InterruptedException {
        m23182a(dataSpec, cache, new CacheDataSource(cache, hVar), new byte[131072], null, 0, aVar, atomicBoolean, false);
    }

    /* renamed from: a */
    public static void m23182a(DataSpec dataSpec, Cache cache, CacheDataSource cacheDataSource, byte[] bArr, PriorityTaskManager priorityTaskManager, int i, @Nullable C2844a aVar, @Nullable AtomicBoolean atomicBoolean, boolean z) throws IOException, InterruptedException {
        C2844a aVar2;
        long j;
        Assertions.m22991a(cacheDataSource);
        Assertions.m22991a(bArr);
        if (aVar != null) {
            m23181a(dataSpec, cache, aVar);
            aVar2 = aVar;
        } else {
            aVar2 = new C2844a();
        }
        String a = m23184a(dataSpec);
        long j2 = dataSpec.f20030e;
        long b = dataSpec.f20032g != -1 ? dataSpec.f20032g : cache.mo23091b(a);
        long j3 = j2;
        while (b != 0) {
            if (atomicBoolean == null || !atomicBoolean.get()) {
                int i2 = (b > (-1L) ? 1 : (b == (-1L) ? 0 : -1));
                long c = cache.mo23082c(a, j3, i2 != 0 ? b : Long.MAX_VALUE);
                if (c > 0) {
                    j = c;
                } else {
                    long j4 = -c;
                    j = j4;
                    if (m23183a(dataSpec, j3, j4, cacheDataSource, bArr, priorityTaskManager, i, aVar2) < j) {
                        if (z && i2 != 0) {
                            throw new EOFException();
                        }
                        return;
                    }
                }
                j3 += j;
                if (i2 == 0) {
                    j = 0;
                }
                b -= j;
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
    private static long m23183a(com.google.android.exoplayer2.upstream.DataSpec r16, long r17, long r19, com.google.android.exoplayer2.upstream.DataSource r21, byte[] r22, com.google.android.exoplayer2.util.PriorityTaskManager r23, int r24, com.google.android.exoplayer2.upstream.cache.CacheUtil.C2844a r25) throws java.io.IOException, java.lang.InterruptedException {
        /*
            r1 = r21
            r0 = r22
            r2 = r25
            r3 = r16
        L_0x0008:
            if (r23 == 0) goto L_0x000d
            r23.m22999b(r24)
        L_0x000d:
            boolean r4 = java.lang.Thread.interrupted()     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            if (r4 != 0) goto L_0x0087
            com.google.android.exoplayer2.upstream.DataSpec r4 = new com.google.android.exoplayer2.upstream.DataSpec     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            android.net.Uri r6 = r3.f20028c     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            byte[] r7 = r3.f20029d     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            long r8 = r3.f20031f     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            long r8 = r8 + r17
            long r10 = r3.f20030e     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            long r10 = r8 - r10
            r12 = -1
            java.lang.String r14 = r3.f20033h     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            int r5 = r3.f20034i     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            r15 = r5 | 2
            r5 = r4
            r8 = r17
            r5.<init>(r6, r7, r8, r10, r12, r14, r15)     // Catch: all -> 0x008d, PriorityTooLowException -> 0x0092
            long r5 = r1.mo11334a(r4)     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r7 = r2.f20162c     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            r9 = -1
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x0044
            int r3 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r3 == 0) goto L_0x0044
            long r7 = r4.f20030e     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r7 = r7 + r5
            r2.f20162c = r7     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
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
            int r3 = r1.mo11331a(r0, r3, r8)     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            r7 = -1
            if (r3 != r7) goto L_0x0073
            long r7 = r2.f20162c     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L_0x0081
            long r7 = r4.f20030e     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r7 = r7 + r5
            r2.f20162c = r7     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            goto L_0x0081
        L_0x0073:
            long r7 = (long) r3     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r5 = r5 + r7
            long r11 = r2.f20161b     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            long r11 = r11 + r7
            r2.f20161b = r11     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            goto L_0x0046
        L_0x007b:
            java.lang.InterruptedException r3 = new java.lang.InterruptedException     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            r3.<init>()     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
            throw r3     // Catch: PriorityTooLowException -> 0x0085, all -> 0x008d
        L_0x0081:
            com.google.android.exoplayer2.util.C2855ab.m22959a(r21)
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
            com.google.android.exoplayer2.util.C2855ab.m22959a(r21)
            throw r0
        L_0x0092:
            com.google.android.exoplayer2.util.C2855ab.m22959a(r21)
            goto L_0x0008
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.upstream.cache.CacheUtil.m23183a(com.google.android.exoplayer2.upstream.DataSpec, long, long, com.google.android.exoplayer2.upstream.h, byte[], com.google.android.exoplayer2.util.PriorityTaskManager, int, com.google.android.exoplayer2.upstream.cache.e$a):long");
    }

    /* renamed from: a */
    public static void m23179a(Cache cache, String str) {
        for (CacheSpan dVar : cache.mo23101a(str)) {
            try {
                cache.mo23095b(dVar);
            } catch (Cache.CacheException unused) {
            }
        }
    }

    private CacheUtil() {
    }
}
