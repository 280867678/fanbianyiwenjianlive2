package p423f.p428t;

import java.util.Comparator;
import java.util.Objects;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.t.b */
/* loaded from: classes2.dex */
public class C7160b {
    /* renamed from: a */
    public static <T extends Comparable<?>> int m30543a(T t, T t2) {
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
    public static <T extends Comparable<? super T>> Comparator<T> m30544b() {
        C7163e c7163e = C7163e.f26310a;
        Objects.requireNonNull(c7163e, "null cannot be cast to non-null type kotlin.Comparator<T> /* = java.util.Comparator<T> */");
        return c7163e;
    }
}
