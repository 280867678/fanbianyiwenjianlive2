package kotlin.internal;

import kotlin.PublishedApi;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UnsignedUtils;

/* renamed from: kotlin.internal.UProgressionUtilKt */
/* loaded from: classes.dex */
public final class UProgressionUtil {
    /* renamed from: a */
    public static final int m3986a(int i, int i2, int i3) {
        int i4;
        int b = UnsignedUtils.m4319b(i, i3);
        int b2 = UnsignedUtils.m4319b(i2, i3);
        if (UnsignedUtils.m4323a(b, b2) >= 0) {
            i4 = b - b2;
        } else {
            int i5 = b - b2;
            UInt.m4379c(i5);
            i4 = i5 + i3;
        }
        UInt.m4379c(i4);
        return i4;
    }

    @PublishedApi
    /* renamed from: b */
    public static final int m3984b(int i, int i2, int i3) {
        if (i3 > 0) {
            if (UnsignedUtils.m4323a(i, i2) >= 0) {
                return i2;
            }
            UInt.m4379c(i3);
            int a = i2 - m3986a(i2, i, i3);
            UInt.m4379c(a);
            return a;
        } else if (i3 >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        } else if (UnsignedUtils.m4323a(i, i2) <= 0) {
            return i2;
        } else {
            int i4 = -i3;
            UInt.m4379c(i4);
            int a2 = i2 + m3986a(i, i2, i4);
            UInt.m4379c(a2);
            return a2;
        }
    }

    /* renamed from: a */
    public static final long m3985a(long j, long j2, long j3) {
        long j4;
        long b = UnsignedUtils.m4318b(j, j3);
        long b2 = UnsignedUtils.m4318b(j2, j3);
        if (UnsignedUtils.m4320a(b, b2) >= 0) {
            j4 = b - b2;
        } else {
            long j5 = b - b2;
            ULong.m4359c(j5);
            j4 = j5 + j3;
        }
        ULong.m4359c(j4);
        return j4;
    }

    @PublishedApi
    /* renamed from: b */
    public static final long m3983b(long j, long j2, long j3) {
        int i = (j3 > 0L ? 1 : (j3 == 0L ? 0 : -1));
        if (i > 0) {
            if (UnsignedUtils.m4320a(j, j2) >= 0) {
                return j2;
            }
            ULong.m4359c(j3);
            long a = j2 - m3985a(j2, j, j3);
            ULong.m4359c(a);
            return a;
        } else if (i >= 0) {
            throw new IllegalArgumentException("Step is zero.");
        } else if (UnsignedUtils.m4320a(j, j2) <= 0) {
            return j2;
        } else {
            long j4 = -j3;
            ULong.m4359c(j4);
            long a2 = j2 + m3985a(j, j2, j4);
            ULong.m4359c(a2);
            return a2;
        }
    }
}
