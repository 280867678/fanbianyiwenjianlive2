package p063c.p120j.p121a.p122a.p156n2.p165v;

import java.util.Collections;
import java.util.List;
import p063c.p120j.p121a.p122a.p156n2.AbstractC2343f;
import p063c.p120j.p121a.p122a.p156n2.C2338c;
import p063c.p120j.p121a.p122a.p167p2.C2469f;

/* renamed from: c.j.a.a.n2.v.e */
/* loaded from: classes.dex */
final class C2407e implements AbstractC2343f {

    /* renamed from: a */
    private final List<C2338c> f10174a;

    public C2407e(List<C2338c> list) {
        this.f10174a = Collections.unmodifiableList(list);
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: a */
    public int mo18796a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: b */
    public long mo18795b(int i) {
        C2469f.m18571a(i == 0);
        return 0L;
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: c */
    public List<C2338c> mo18794c(long j) {
        return j >= 0 ? this.f10174a : Collections.emptyList();
    }

    @Override // p063c.p120j.p121a.p122a.p156n2.AbstractC2343f
    /* renamed from: d */
    public int mo18793d() {
        return 1;
    }
}
