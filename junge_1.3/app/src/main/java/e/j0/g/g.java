package e.j0.g;

import d.j.a.a;
import d.j.b.d;
import d.j.b.e;
import e.j0.m.c;
import e.v;
import java.security.cert.Certificate;
import java.util.List;

/* loaded from: classes.dex */
public final class g extends e implements a<List<? extends Certificate>> {

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ e.g f3107b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ v f3108c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ e.a f3109d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(e.g gVar, v vVar, e.a aVar) {
        super(0);
        this.f3107b = gVar;
        this.f3108c = vVar;
        this.f3109d = aVar;
    }

    @Override // d.j.a.a
    public List<? extends Certificate> b() {
        c cVar = this.f3107b.f3012b;
        d.b(cVar);
        return cVar.a(this.f3108c.c(), this.f3109d.f2948a.f3410e);
    }
}
