package com.google.common.hash;

import com.google.common.annotations.GwtIncompatible;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Random;
import sun.misc.Unsafe;

@GwtIncompatible
/* loaded from: classes2.dex */
public abstract class Striped64 extends Number {

    /* renamed from: a */
    public static final ThreadLocal<int[]> f25925a = new ThreadLocal<>();

    /* renamed from: b */
    public static final Random f25926b = new Random();

    /* renamed from: c */
    public static final int f25927c = Runtime.getRuntime().availableProcessors();

    /* renamed from: d */
    public static final Unsafe f25928d;

    /* renamed from: e */
    public static final long f25929e;

    /* renamed from: f */
    public static final long f25930f;

    /* renamed from: g */
    public volatile transient Cell[] f25931g;

    /* renamed from: h */
    public volatile transient long f25932h;

    /* renamed from: i */
    public volatile transient int f25933i;

    /* loaded from: classes2.dex */
    static final class Cell {

        /* renamed from: a */
        public static final Unsafe f25934a;

        /* renamed from: b */
        public static final long f25935b;

        /* renamed from: c */
        public volatile long f25936c;

        static {
            try {
                f25934a = Striped64.m17301c();
                f25935b = f25934a.objectFieldOffset(Cell.class.getDeclaredField("c"));
            } catch (Exception e) {
                throw new Error(e);
            }
        }
    }

    static {
        try {
            f25928d = m17301c();
            f25929e = f25928d.objectFieldOffset(Striped64.class.getDeclaredField("h"));
            f25930f = f25928d.objectFieldOffset(Striped64.class.getDeclaredField("i"));
        } catch (Exception e) {
            throw new Error(e);
        }
    }

    /* renamed from: c */
    public static Unsafe m17301c() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e) {
                throw new RuntimeException("Could not initialize intrinsics", e.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.common.hash.Striped64.1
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
