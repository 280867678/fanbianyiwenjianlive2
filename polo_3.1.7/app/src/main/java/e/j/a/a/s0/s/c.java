package e.j.a.a.s0.s;

import e.j.a.a.s0.b;
import e.j.a.a.s0.e;
import java.util.Collections;
import java.util.List;

/* compiled from: Mp4WebvttSubtitle.java */
/* loaded from: classes.dex */
public final class c implements e {

    /* renamed from: b  reason: collision with root package name */
    public final List<b> f10541b;

    public c(List<b> list) {
        this.f10541b = Collections.unmodifiableList(list);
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
    public List<b> b(long j) {
        return j >= 0 ? this.f10541b : Collections.emptyList();
    }
}
