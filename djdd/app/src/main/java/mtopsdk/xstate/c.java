package mtopsdk.xstate;

import f.b.c.a;
import f.c.j.d;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: XState.java */
/* loaded from: classes.dex */
public final class c extends a<mtopsdk.xstate.d.a> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public c(Class cls, Class cls2) {
        super(cls, cls2);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // f.b.c.a
    public final void a() {
        b.f12987d.compareAndSet(true, false);
        d.a(new e(this));
    }
}
