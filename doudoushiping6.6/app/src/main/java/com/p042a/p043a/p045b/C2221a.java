package com.p042a.p043a.p045b;

import java.lang.reflect.Array;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/* renamed from: com.a.a.b.a */
/* loaded from: classes2.dex */
public final class C2221a {

    /* renamed from: a */
    static final long f4142a = 2147483639;

    /* renamed from: b */
    private static final String f4143b = "Stream size exceeds max array size";

    /* renamed from: a */
    public static <T> Queue<T> m68259a() {
        try {
            return new ArrayDeque();
        } catch (NoClassDefFoundError unused) {
            return new LinkedList();
        }
    }

    @SafeVarargs
    /* renamed from: a */
    public static <E> E[] m68258a(int i, E... eArr) {
        try {
            return (E[]) Arrays.copyOf(eArr, i);
        } catch (NoSuchMethodError unused) {
            return (E[]) m68256a(eArr, i);
        }
    }

    /* renamed from: a */
    public static <E> E[] m68256a(E[] eArr, int i) {
        E[] eArr2 = (E[]) ((Object[]) Array.newInstance(eArr.getClass().getComponentType(), i));
        System.arraycopy(eArr, 0, eArr2, 0, Math.min(i, eArr.length));
        return eArr2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static void m68257a(long j) {
        if (j >= f4142a) {
            throw new IllegalArgumentException(f4143b);
        }
    }
}
