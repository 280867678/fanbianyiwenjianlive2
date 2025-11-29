package b.b.a.c.a;

import b.b.a.a.c;
import b.b.a.c.a.f;
import b.b.a.c.b;
import b.b.a.n;
import b.b.a.w;

/* loaded from: classes2.dex */
public class e implements w.a {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ b f67a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ f f68b;

    public e(f fVar, b bVar) {
        this.f68b = fVar;
        this.f67a = bVar;
    }

    @Override // b.b.a.w.a
    public void a(String str) {
        if (!"\r".equals(str)) {
            this.f67a.a(str);
            return;
        }
        this.f68b.n();
        f fVar = this.f68b;
        fVar.k = null;
        fVar.a((c) null);
        g gVar = new g(this.f67a);
        f.a aVar = this.f68b.p;
        if (aVar != null) {
            aVar.a(gVar);
        }
        if (this.f68b.g() == null) {
            f fVar2 = this.f68b;
            fVar2.n = gVar;
            fVar2.m = new n();
            this.f68b.a(new d(this));
        }
    }
}
