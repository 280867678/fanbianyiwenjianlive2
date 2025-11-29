package p423f.p428t;

import com.umeng.analytics.pro.C6448am;
import java.util.Comparator;
import p423f.p437x.p439c.C7234l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.t.e */
/* loaded from: classes2.dex */
public final class C7163e implements Comparator<Comparable<? super Object>> {

    /* renamed from: a */
    public static final C7163e f26310a = new C7163e();

    private C7163e() {
    }

    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(Comparable<Object> comparable, Comparable<Object> comparable2) {
        C7234l.m30617e(comparable, C6448am.f24019av);
        C7234l.m30617e(comparable2, "b");
        return comparable.compareTo(comparable2);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return C7164f.f26311a;
    }
}
