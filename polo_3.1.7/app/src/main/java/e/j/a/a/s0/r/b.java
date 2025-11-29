package e.j.a.a.s0.r;

import e.j.a.a.s0.e;
import java.util.Collections;
import java.util.List;

/* compiled from: Tx3gSubtitle.java */
/* loaded from: classes.dex */
public final class b implements e {

    /* renamed from: c  reason: collision with root package name */
    public static final b f10536c = new b();

    /* renamed from: b  reason: collision with root package name */
    public final List<e.j.a.a.s0.b> f10537b;

    public b(e.j.a.a.s0.b bVar) {
        this.f10537b = Collections.singletonList(bVar);
    }

    @Override // e.j.a.a.s0.e
    public int a() {
        return 1;
    }

    @Override // e.j.a.a.s0.e
    public int a(long j) {
        return j < 0 ? 0 : -1;
    }

    @Override // e.j.a.a.s0.e
    public long a(int i2) {
        e.j.a.a.w0.e.a(i2 == 0);
        return 0L;
    }

    @Override // e.j.a.a.s0.e
    public List<e.j.a.a.s0.b> b(long j) {
        return j >= 0 ? this.f10537b : Collections.emptyList();
    }

    public b() {
        this.f10537b = Collections.emptyList();
    }
}
