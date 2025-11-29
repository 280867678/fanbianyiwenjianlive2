package p426f.p430s;

import java.util.Set;
import p426f.p440x.p442c.C7603l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.g0 */
/* loaded from: classes2.dex */
public class C7506g0 extends C7504f0 {
    /* renamed from: b */
    public static <T> Set<T> m2151b() {
        return C7525x.f29916a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static final <T> Set<T> m2150c(Set<? extends T> set) {
        Set<T> m2151b;
        C7603l.m1980e(set, "$this$optimizeReadOnlySet");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : C7504f0.m2159a(set.iterator().next());
        }
        m2151b = m2151b();
        return m2151b;
    }
}
