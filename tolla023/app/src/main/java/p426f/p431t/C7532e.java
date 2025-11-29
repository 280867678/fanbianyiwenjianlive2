package p426f.p431t;

import com.umeng.analytics.pro.C6817am;
import java.util.Comparator;
import p426f.p440x.p442c.C7603l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.t.e */
/* loaded from: classes2.dex */
public final class C7532e implements Comparator<Comparable<? super Object>> {

    /* renamed from: a */
    public static final C7532e f29917a = new C7532e();

    private C7532e() {
    }

    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(Comparable<Object> comparable, Comparable<Object> comparable2) {
        C7603l.m1980e(comparable, C6817am.f26938av);
        C7603l.m1980e(comparable2, "b");
        return comparable.compareTo(comparable2);
    }

    @Override // java.util.Comparator
    public final Comparator<Comparable<? super Object>> reversed() {
        return C7533f.f29918a;
    }
}
