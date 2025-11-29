package io.reactivex.internal.util;

/* renamed from: io.reactivex.internal.util.l */
/* loaded from: classes3.dex */
public final class C18531l {
    /* renamed from: b */
    public static boolean m16538b(int i) {
        return (i & (i + (-1))) == 0;
    }

    private C18531l() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static int m16539a(int i) {
        return 1 << (32 - Integer.numberOfLeadingZeros(i - 1));
    }
}
