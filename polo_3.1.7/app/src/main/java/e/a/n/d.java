package e.a.n;

import com.amazonaws.AbortedException;
import com.amazonaws.logging.LogFactory;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: SdkInputStream.java */
/* loaded from: classes.dex */
public abstract class d extends InputStream implements a {
    @Override // e.a.n.a
    @Deprecated
    public final boolean a() {
        InputStream d2 = d();
        if (d2 instanceof a) {
            return ((a) d2).a();
        }
        return false;
    }

    public void b() throws IOException {
    }

    public final void c() {
        if (Thread.interrupted()) {
            try {
                b();
            } catch (IOException e2) {
                LogFactory.a(getClass()).a("FYI", e2);
            }
            throw new AbortedException();
        }
    }

    public abstract InputStream d();
}
