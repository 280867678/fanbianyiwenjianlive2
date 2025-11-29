package io.reactivex.internal.util;

/* loaded from: classes2.dex */
public final class Pow2 {
    public Pow2() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static int m4640a(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }
}
