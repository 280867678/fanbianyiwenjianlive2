package b.b.a.c.a;

import b.b.a.a.c;
import b.b.a.c.a.f;
import b.b.a.c.b;
import b.b.a.n;
import b.b.a.w;

/* loaded from: classes2.dex */
public class e implements w.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f79a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f80b;

    public e(f fVar, b bVar) {
        this.f80b = fVar;
        this.f79a = bVar;
    }

    @Override // b.b.a.w.a
    public void a(String str) {
        if (!"\r".equals(str)) {
            this.f79a.a(str);
            return;
        }
        this.f80b.n();
        f fVar = this.f80b;
        fVar.k = null;
        fVar.a((c) null);
        g gVar = new g(this.f79a);
        f.a aVar = this.f80b.p;
        if (aVar != null) {
            aVar.a(gVar);
        }
        if (this.f80b.g() == null) {
            f fVar2 = this.f80b;
            fVar2.n = gVar;
            fVar2.m = new n();
            this.f80b.a(new d(this));
        }
    }
}
