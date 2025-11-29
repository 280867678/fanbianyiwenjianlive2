package p421f.p426t;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.t.b */
/* loaded from: classes2.dex */
public class C7187b {
    /* renamed from: a */
    public static <T extends Comparable<?>> int m1924a(T t, T t2) {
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
    public static <T extends Comparable<? super T>> Comparator<T> m1923b() {
        C7190e c7190e = C7190e.f29159a;
        Objects.requireNonNull(c7190e, "null cannot be cast to non-null type kotlin.Comparator<T> /* = java.util.Comparator<T> */");
        return c7190e;
    }
}
