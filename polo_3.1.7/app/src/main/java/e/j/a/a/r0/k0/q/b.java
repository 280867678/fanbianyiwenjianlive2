package e.j.a.a.r0.k0.q;

import e.j.a.a.p0.c;
import e.j.a.a.p0.d;
import e.j.a.a.v0.x;
import java.util.Collections;
import java.util.List;

/* compiled from: DefaultHlsPlaylistParserFactory.java */
/* loaded from: classes.dex */
public final class b implements h {

    /* renamed from: a  reason: collision with root package name */
    public final List<d> f10193a;

    public b() {
        this(Collections.emptyList());
    }

    @Override // e.j.a.a.r0.k0.q.h
    public x.a<f> a() {
        return new c(new g(), this.f10193a);
    }

    public b(List<d> list) {
        this.f10193a = list;
    }

    @Override // e.j.a.a.r0.k0.q.h
    public x.a<f> a(d dVar) {
        return new c(new g(dVar), this.f10193a);
    }
}
