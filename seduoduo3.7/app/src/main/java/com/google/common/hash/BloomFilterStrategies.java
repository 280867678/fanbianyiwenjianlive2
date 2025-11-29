package com.google.common.hash;

import com.google.common.hash.BloomFilter;
import com.google.common.primitives.Longs;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes2.dex */
public enum BloomFilterStrategies implements BloomFilter.Strategy {
    MURMUR128_MITZ_32 { // from class: com.google.common.hash.BloomFilterStrategies.1
        @Override // com.google.common.hash.BloomFilter.Strategy
        /* renamed from: a */
        public <T> boolean mo17391a(T t, Funnel<? super T> funnel, int i, LockFreeBitArray lockFreeBitArray) {
            long a = lockFreeBitArray.m17388a();
            long d = Hashing.m17354a().mo17356a(t, funnel).mo17358d();
            int i2 = (int) d;
            int i3 = (int) (d >>> 32);
            for (int i4 = 1; i4 <= i; i4++) {
                int i5 = (i4 * i3) + i2;
                if (i5 < 0) {
                    i5 = ~i5;
                }
                if (!lockFreeBitArray.m17387a(i5 % a)) {
                    return false;
                }
            }
            return true;
        }
    },
    MURMUR128_MITZ_64 { // from class: com.google.common.hash.BloomFilterStrategies.2
        @Override // com.google.common.hash.BloomFilter.Strategy
        /* renamed from: a */
        public <T> boolean mo17391a(T t, Funnel<? super T> funnel, int i, LockFreeBitArray lockFreeBitArray) {
            long a = lockFreeBitArray.m17388a();
            byte[] f = Hashing.m17354a().mo17356a(t, funnel).mo17364f();
            long a2 = m17390a(f);
            long b = m17389b(f);
            long j = a2;
            for (int i2 = 0; i2 < i; i2++) {
                if (!lockFreeBitArray.m17387a((Long.MAX_VALUE & j) % a)) {
                    return false;
                }
                j += b;
            }
            return true;
        }

        /* renamed from: b */
        public final long m17389b(byte[] bArr) {
            return Longs.m17115a(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        /* renamed from: a */
        public final long m17390a(byte[] bArr) {
            return Longs.m17115a(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }
    };

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public static final class LockFreeBitArray {

        /* renamed from: a */
        public final AtomicLongArray f25839a;

        /* renamed from: a */
        public boolean m17387a(long j) {
            return ((1 << ((int) j)) & this.f25839a.get((int) (j >>> 6))) != 0;
        }

        public boolean equals(Object obj) {
            if (obj instanceof LockFreeBitArray) {
                return Arrays.equals(m17386a(this.f25839a), m17386a(((LockFreeBitArray) obj).f25839a));
            }
            return false;
        }

        public int hashCode() {
            return Arrays.hashCode(m17386a(this.f25839a));
        }

        /* renamed from: a */
        public static long[] m17386a(AtomicLongArray atomicLongArray) {
            long[] jArr = new long[atomicLongArray.length()];
            for (int i = 0; i < jArr.length; i++) {
                jArr[i] = atomicLongArray.get(i);
            }
            return jArr;
        }

        /* renamed from: a */
        public long m17388a() {
            return this.f25839a.length() * 64;
        }
    }
}
