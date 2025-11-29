package p421f.p426t;

import com.umeng.analytics.pro.C6475am;
import java.util.Comparator;
import p421f.p435x.p437c.C7261l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.t.e */
/* loaded from: classes2.dex */
public final class C7190e implements Comparator<Comparable<? super Object>> {

    /* renamed from: a */
    public static final C7190e f29159a = new C7190e();

    private C7190e() {
    }

    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(Comparable<Object> comparable, Comparable<Object> comparable2) {
        C7261l.m1863e(comparable, C6475am.f26180av);
        C7261l.m1863e(comparable2, "b");
        return comparable.compareTo(comparable2);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return C7191f.f29160a;
    }
}
