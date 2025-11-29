package c;

import bolts.UnobservedTaskException;
import c.g;

/* compiled from: UnobservedErrorNotifier.java */
/* loaded from: classes.dex */
public class i {

    /* renamed from: a  reason: collision with root package name */
    public g<?> f66a;

    public i(g<?> gVar) {
        this.f66a = gVar;
    }

    public void a() {
        this.f66a = null;
    }

    public void finalize() throws Throwable {
        g.f h2;
        try {
            g<?> gVar = this.f66a;
            if (!(gVar == null || (h2 = g.h()) == null)) {
                h2.a(gVar, new UnobservedTaskException(gVar.a()));
            }
        } finally {
            super.finalize();
        }
    }
}
