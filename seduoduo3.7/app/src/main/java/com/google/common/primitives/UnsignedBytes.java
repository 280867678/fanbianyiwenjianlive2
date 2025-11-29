package com.google.common.primitives;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.VisibleForTesting;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Comparator;
import sun.misc.Unsafe;

@GwtIncompatible
/* loaded from: classes2.dex */
public final class UnsignedBytes {

    @VisibleForTesting
    /* loaded from: classes2.dex */
    static class LexicographicalComparatorHolder {

        /* renamed from: a */
        public static final String f26292a = LexicographicalComparatorHolder.class.getName() + "$UnsafeComparator";

        /* renamed from: b */
        public static final Comparator<byte[]> f26293b = m17083a();

        /* JADX INFO: Access modifiers changed from: package-private */
        /* loaded from: classes2.dex */
        public enum PureJavaComparator implements Comparator<byte[]> {
            INSTANCE;

            /* renamed from: a */
            public int compare(byte[] bArr, byte[] bArr2) {
                int min = Math.min(bArr.length, bArr2.length);
                for (int i = 0; i < min; i++) {
                    int a = UnsignedBytes.m17084a(bArr[i], bArr2[i]);
                    if (a != 0) {
                        return a;
                    }
                }
                return bArr.length - bArr2.length;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
            }
        }

        @VisibleForTesting
        /* loaded from: classes2.dex */
        enum UnsafeComparator implements Comparator<byte[]> {
            INSTANCE;
            

            /* renamed from: b */
            public static final boolean f26297b = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);

            /* renamed from: c */
            public static final Unsafe f26298c = m17080c();

            /* renamed from: d */
            public static final int f26299d = f26298c.arrayBaseOffset(byte[].class);

            static {
                if (!"64".equals(System.getProperty("sun.arch.data.model")) || f26299d % 8 != 0 || f26298c.arrayIndexScale(byte[].class) != 1) {
                    throw new Error();
                }
            }

            /* renamed from: c */
            public static Unsafe m17080c() {
                try {
                    try {
                        return Unsafe.getUnsafe();
                    } catch (PrivilegedActionException e) {
                        throw new RuntimeException("Could not initialize intrinsics", e.getCause());
                    }
                } catch (SecurityException unused) {
                    return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.primitives.UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator.1
                        @Override // java.security.PrivilegedExceptionAction
                        public Unsafe run() throws Exception {
                            Field[] declaredFields;
                            for (Field field : Unsafe.class.getDeclaredFields()) {
                                field.setAccessible(true);
                                Object obj = field.get(null);
                                if (Unsafe.class.isInstance(obj)) {
                                    return (Unsafe) Unsafe.class.cast(obj);
                                }
                            }
                            throw new NoSuchFieldError("the Unsafe");
                        }
                    });
                }
            }

            /* renamed from: a */
            public int compare(byte[] bArr, byte[] bArr2) {
                int min = Math.min(bArr.length, bArr2.length);
                int i = min & (-8);
                int i2 = 0;
                while (i2 < i) {
                    long j = i2;
                    long j2 = f26298c.getLong(bArr, f26299d + j);
                    long j3 = f26298c.getLong(bArr2, f26299d + j);
                    if (j2 == j3) {
                        i2 += 8;
                    } else if (f26297b) {
                        return UnsignedLongs.m17068a(j2, j3);
                    } else {
                        int numberOfTrailingZeros = Long.numberOfTrailingZeros(j2 ^ j3) & (-8);
                        return ((int) ((j2 >>> numberOfTrailingZeros) & 255)) - ((int) ((j3 >>> numberOfTrailingZeros) & 255));
                    }
                }
                while (i2 < min) {
                    int a = UnsignedBytes.m17084a(bArr[i2], bArr2[i2]);
                    if (a != 0) {
                        return a;
                    }
                    i2++;
                }
                return bArr.length - bArr2.length;
            }

            @Override // java.lang.Enum
            public String toString() {
                return "UnsignedBytes.lexicographicalComparator() (sun.misc.Unsafe version)";
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: a */
        public static Comparator<byte[]> m17083a() {
            try {
                return (Comparator) Class.forName(f26292a).getEnumConstants()[0];
            } catch (Throwable unused) {
                return UnsignedBytes.m17086a();
            }
        }
    }

    /* renamed from: a */
    public static int m17085a(byte b) {
        return b & 255;
    }

    /* renamed from: a */
    public static int m17084a(byte b, byte b2) {
        return m17085a(b) - m17085a(b2);
    }

    @VisibleForTesting
    /* renamed from: a */
    public static Comparator<byte[]> m17086a() {
        return LexicographicalComparatorHolder.PureJavaComparator.INSTANCE;
    }
}
