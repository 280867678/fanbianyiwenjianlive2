package p421f.p426t;

import com.umeng.analytics.pro.C6475am;
import java.util.Comparator;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.t.f */
/* loaded from: classes2.dex */
final class C7191f implements Comparator<Comparable<? super Object>> {

    /* renamed from: a */
    public static final C7191f f29160a = new C7191f();

    private C7191f() {
    }

    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(Comparable<Object> comparable, Comparable<Object> comparable2) {
        C7261l.m1863e(comparable, C6475am.f26180av);
        C7261l.m1863e(comparable2, "b");
        return comparable2.compareTo(comparable);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return C7190e.f29159a;
    }
}
