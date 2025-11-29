package b.b.a.c.b;

import b.b.a.a.c;
import b.b.a.n;
import b.b.a.p;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class f implements c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ h f81a;

    public f(h hVar) {
        this.f81a = hVar;
    }

    @Override // b.b.a.a.c
    public void a(p pVar, n nVar) {
        if (this.f81a.f84b) {
            while (nVar.o() > 0) {
                ByteBuffer n = nVar.n();
                this.f81a.e.l.update(n.array(), n.arrayOffset() + n.position(), n.remaining());
                n.c(n);
            }
        }
        nVar.l();
        this.f81a.a();
    }
}
