package p423f.p428t;

import com.umeng.analytics.pro.C6448am;
import java.util.Comparator;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.t.f */
/* loaded from: classes2.dex */
final class C7164f implements Comparator<Comparable<? super Object>> {

    /* renamed from: a */
    public static final C7164f f26311a = new C7164f();

    private C7164f() {
    }

    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(Comparable<Object> comparable, Comparable<Object> comparable2) {
        C7234l.m30617e(comparable, C6448am.f24019av);
        C7234l.m30617e(comparable2, "b");
        return comparable2.compareTo(comparable);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return C7163e.f26310a;
    }
}
