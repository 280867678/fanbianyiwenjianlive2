package e.j0.j;

import e.j0.f.a;
import e.j0.j.f;

/* loaded from: classes.dex */
public final class g extends a {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ f.d f3247e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ d.j.b.g f3248f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(String str, boolean z, String str2, boolean z2, f.d dVar, d.j.b.g gVar, boolean z3, t tVar, d.j.b.f fVar, d.j.b.g gVar2) {
        super(str2, z2);
        this.f3247e = dVar;
        this.f3248f = gVar;
    }

    @Override // e.j0.f.a
    public long a() {
        f fVar = this.f3247e.f3232c;
        fVar.f3216c.a(fVar, (t) this.f3248f.f2908b);
        return -1L;
    }
}
