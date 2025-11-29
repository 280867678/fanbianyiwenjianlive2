package d.l.c;

import d.l.c.h2;
import d.l.c.m;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class j2 extends m.b {

    /* renamed from: a  reason: collision with root package name */
    m.b f10387a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ h2 f10388b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j2(h2 h2Var) {
        this.f10388b = h2Var;
    }

    @Override // d.l.c.m.b
    /* renamed from: b */
    public void mo5714b() {
        h2.b bVar = (h2.b) this.f10388b.f10274a.peek();
        if (bVar != null && bVar.a()) {
            if (this.f10388b.f10274a.remove(bVar)) {
                this.f10387a = bVar;
            }
            m.b bVar2 = this.f10387a;
            if (bVar2 != null) {
                bVar2.mo5714b();
            }
        }
    }

    @Override // d.l.c.m.b
    /* renamed from: c */
    public void mo5715c() {
        m.b bVar = this.f10387a;
        if (bVar != null) {
            bVar.mo5715c();
        }
    }
}
