package p426f.p431t;

import com.umeng.analytics.pro.C6817am;
import java.util.Comparator;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.t.f */
/* loaded from: classes2.dex */
final class C7533f implements Comparator<Comparable<? super Object>> {

    /* renamed from: a */
    public static final C7533f f29918a = new C7533f();

    private C7533f() {
    }

    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(Comparable<Object> comparable, Comparable<Object> comparable2) {
        C7603l.m1980e(comparable, C6817am.f26938av);
        C7603l.m1980e(comparable2, "b");
        return comparable2.compareTo(comparable);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return C7532e.f29917a;
    }
}
