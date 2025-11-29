package e.j0.j;

import d.j.b.d;
import f.e;
import f.g;
import java.util.List;

/* loaded from: classes.dex */
public final class r implements s {
    @Override // e.j0.j.s
    public boolean a(int i, List<c> list) {
        d.d(list, "requestHeaders");
        return true;
    }

    @Override // e.j0.j.s
    public boolean b(int i, List<c> list, boolean z) {
        d.d(list, "responseHeaders");
        return true;
    }

    @Override // e.j0.j.s
    public void c(int i, b bVar) {
        d.d(bVar, "errorCode");
    }

    @Override // e.j0.j.s
    public boolean d(int i, g gVar, int i2, boolean z) {
        d.d(gVar, "source");
        ((e) gVar).j(i2);
        return true;
    }
}
