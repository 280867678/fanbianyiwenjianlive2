package p423f.p427s;

import java.util.Set;
import p423f.p437x.p439c.C7234l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.g0 */
/* loaded from: classes2.dex */
public class C7137g0 extends C7135f0 {
    /* renamed from: b */
    public static <T> Set<T> m30438b() {
        return C7156x.f26309a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public static final <T> Set<T> m30439c(Set<? extends T> set) {
        Set<T> m30438b;
        C7234l.m30617e(set, "$this$optimizeReadOnlySet");
        int size = set.size();
        if (size != 0) {
            return size != 1 ? set : C7135f0.m30431a(set.iterator().next());
        }
        m30438b = m30438b();
        return m30438b;
    }
}
