package defpackage;

import kotlin.jvm.internal.h;

/* compiled from: Random.kt */
/* renamed from: cu  reason: default package */
/* loaded from: classes2.dex */
public final class cu {
    public static final int a(int i) {
        return 31 - Integer.numberOfLeadingZeros(i);
    }

    public static final int b(int i, int i2) {
        return (i >>> (32 - i2)) & ((-i2) >> 31);
    }

    public static final void a(int i, int i2) {
        if (!(i2 > i)) {
            throw new IllegalArgumentException(a(Integer.valueOf(i), Integer.valueOf(i2)).toString());
        }
    }

    public static final String a(Object obj, Object obj2) {
        h.b(obj, "from");
        h.b(obj2, "until");
        return "Random range is empty: [" + obj + ", " + obj2 + ").";
    }
}
