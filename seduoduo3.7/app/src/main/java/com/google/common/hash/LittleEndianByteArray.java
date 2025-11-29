package com.google.common.hash;

import com.google.common.primitives.Longs;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

/* loaded from: classes2.dex */
public final class LittleEndianByteArray {

    /* renamed from: a */
    public static final LittleEndianBytes f25875a;

    /* loaded from: classes2.dex */
    private enum JavaLittleEndianBytes implements LittleEndianBytes {
        INSTANCE { // from class: com.google.common.hash.LittleEndianByteArray.JavaLittleEndianBytes.1
            @Override // com.google.common.hash.LittleEndianByteArray.LittleEndianBytes
            /* renamed from: a */
            public long mo17347a(byte[] bArr, int i) {
                return Longs.m17115a(bArr[i + 7], bArr[i + 6], bArr[i + 5], bArr[i + 4], bArr[i + 3], bArr[i + 2], bArr[i + 1], bArr[i]);
            }
        }
    }

    /* loaded from: classes2.dex */
    private interface LittleEndianBytes {
        /* renamed from: a */
        long mo17347a(byte[] bArr, int i);
    }

    /* loaded from: classes2.dex */
    private enum UnsafeByteArray implements LittleEndianBytes {
        UNSAFE_LITTLE_ENDIAN { // from class: com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.1
            @Override // com.google.common.hash.LittleEndianByteArray.LittleEndianBytes
            /* renamed from: a */
            public long mo17347a(byte[] bArr, int i) {
                return UnsafeByteArray.f25880c.getLong(bArr, i + UnsafeByteArray.f25881d);
            }
        },
        UNSAFE_BIG_ENDIAN { // from class: com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.2
            @Override // com.google.common.hash.LittleEndianByteArray.LittleEndianBytes
            /* renamed from: a */
            public long mo17347a(byte[] bArr, int i) {
                return Long.reverseBytes(UnsafeByteArray.f25880c.getLong(bArr, i + UnsafeByteArray.f25881d));
            }
        };
        

        /* renamed from: c */
        public static final Unsafe f25880c = m17348e();

        /* renamed from: d */
        public static final int f25881d = f25880c.arrayBaseOffset(byte[].class);

        static {
            if (f25880c.arrayIndexScale(byte[].class) != 1) {
                throw new AssertionError();
            }
        }

        /* renamed from: e */
        public static Unsafe m17348e() {
            try {
                try {
                    return Unsafe.getUnsafe();
                } catch (PrivilegedActionException e) {
                    throw new RuntimeException("Could not initialize intrinsics", e.getCause());
                }
            } catch (SecurityException unused) {
                return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.hash.LittleEndianByteArray.UnsafeByteArray.3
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
    }

    static {
        LittleEndianBytes littleEndianBytes = JavaLittleEndianBytes.INSTANCE;
        try {
            if ("amd64".equals(System.getProperty("os.arch"))) {
                littleEndianBytes = ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN) ? UnsafeByteArray.UNSAFE_LITTLE_ENDIAN : UnsafeByteArray.UNSAFE_BIG_ENDIAN;
            }
        } catch (Throwable unused) {
        }
        f25875a = littleEndianBytes;
    }

    /* renamed from: a */
    public static int m17352a(byte[] bArr, int i) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    /* renamed from: b */
    public static long m17351b(byte[] bArr, int i) {
        return f25875a.mo17347a(bArr, i);
    }
}
