package p426f.p431t;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.t.b */
/* loaded from: classes2.dex */
public class C7529b {
    /* renamed from: a */
    public static <T extends Comparable<?>> int m2041a(T t, T t2) {
        if (t == t2) {
            return 0;
        }
        if (t == null) {
            return -1;
        }
        if (t2 != null) {
            return t.compareTo(t2);
        }
        return 1;
    }

    /* renamed from: b */
    public static <T extends Comparable<? super T>> Comparator<T> m2040b() {
        C7532e c7532e = C7532e.f29917a;
        Objects.requireNonNull(c7532e, "null cannot be cast to non-null type kotlin.Comparator<T> /* = java.util.Comparator<T> */");
        return c7532e;
    }
}
