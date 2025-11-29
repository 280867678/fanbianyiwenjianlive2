package e;

import d.j.b.d;
import java.io.IOException;

/* loaded from: classes.dex */
public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    public static final t f3396a = new a();

    /* loaded from: classes.dex */
    public static final class a extends t {
    }

    /* loaded from: classes.dex */
    public interface b {
        t a(f fVar);
    }

    public void a(f fVar, k kVar) {
        d.d(fVar, "call");
        d.d(kVar, "connection");
    }

    public void b(f fVar, IOException iOException) {
        d.d(fVar, "call");
        d.d(iOException, "ioe");
    }

    public void c(f fVar, IOException iOException) {
        d.d(fVar, "call");
        d.d(iOException, "ioe");
    }
}
