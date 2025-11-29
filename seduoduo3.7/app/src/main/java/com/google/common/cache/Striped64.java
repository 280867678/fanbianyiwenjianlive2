package com.google.common.cache;

import com.google.common.annotations.GwtIncompatible;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

@GwtIncompatible
/* loaded from: classes.dex */
public abstract class Striped64 extends Number {

    /* renamed from: a */
    public static final ThreadLocal<int[]> f24746a = new ThreadLocal<>();

    /* renamed from: b */
    public static final Random f24747b = new Random();

    /* renamed from: c */
    public static final int f24748c = Runtime.getRuntime().availableProcessors();

    /* renamed from: d */
    public static final Unsafe f24749d;

    /* renamed from: e */
    public static final long f24750e;

    /* renamed from: f */
    public static final long f24751f;

    /* renamed from: g */
    public volatile transient Cell[] f24752g;

    /* renamed from: h */
    public volatile transient long f24753h;

    /* renamed from: i */
    public volatile transient int f24754i;

    /* loaded from: classes.dex */
    static final class Cell {

        /* renamed from: a */
        public static final Unsafe f24755a;

        /* renamed from: b */
        public static final long f24756b;

        /* renamed from: c */
        public volatile long f24757c;

        static {
            try {
                f24755a = Striped64.m18758e();
                f24756b = f24755a.objectFieldOffset(Cell.class.getDeclaredField("c"));
            } catch (Exception e) {
                throw new Error(e);
            }
        }

        public Cell(long j) {
            this.f24757c = j;
        }

        /* renamed from: a */
        public final boolean m18757a(long j, long j2) {
            return f24755a.compareAndSwapLong(this, f24756b, j, j2);
        }
    }

    static {
        try {
            f24749d = m18758e();
            f24750e = f24749d.objectFieldOffset(Striped64.class.getDeclaredField("h"));
            f24751f = f24749d.objectFieldOffset(Striped64.class.getDeclaredField("i"));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    /* renamed from: e */
    public static Unsafe m18758e() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e) {
                throw new RuntimeException("Could not initialize intrinsics", e.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.cache.Striped64.1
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
    public final boolean m18763a(long j, long j2) {
        return f24749d.compareAndSwapLong(this, f24750e, j, j2);
    }

    /* renamed from: b */
    public abstract long mo18761b(long j, long j2);

    /* renamed from: d */
    public final boolean m18759d() {
        return f24749d.compareAndSwapInt(this, f24751f, 0, 1);
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x008d, code lost:
        if (r16.f24752g != r9) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x008f, code lost:
        r8 = new com.google.common.cache.Striped64.Cell[r10 << 1];
        r11 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0094, code lost:
        if (r11 >= r10) goto L109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0096, code lost:
        r8[r11] = r9[r11];
        r11 = r11 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x009d, code lost:
        r16.f24752g = r8;
     */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0022 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ec A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m18762a(long r17, int[] r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 237
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.cache.Striped64.m18762a(long, int[], boolean):void");
    }
}
