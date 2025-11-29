package p421f.p425s;

import java.util.Set;
import p421f.p435x.p437c.C7261l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.g0 */
/* loaded from: classes2.dex */
public class C7164g0 extends C7162f0 {
    /* renamed from: b */
    public static <T> Set<T> m2028b() {
        return C7183x.f29158a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static final <T> Set<T> m2027c(Set<? extends T> set) {
        Set<T> m2028b;
        C7261l.m1863e(set, "$this$optimizeReadOnlySet");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : C7162f0.m2035a(set.iterator().next());
        }
        m2028b = m2028b();
        return m2028b;
    }
}
