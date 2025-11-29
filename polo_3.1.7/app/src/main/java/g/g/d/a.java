package g.g.d;

import g.i.b.d;

/* compiled from: JDK7PlatformImplementations.kt */
/* loaded from: classes2.dex */
public class a extends g.g.a {
    @Override // g.g.a
    public void a(Throwable th, Throwable th2) {
        d.b(th, "cause");
        d.b(th2, "exception");
        th.addSuppressed(th2);
    }
}
