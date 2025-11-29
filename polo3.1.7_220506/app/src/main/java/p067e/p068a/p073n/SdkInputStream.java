package p067e.p068a.p073n;

import com.amazonaws.AbortedException;
import com.amazonaws.logging.LogFactory;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: e.a.n.d */
/* loaded from: classes.dex */
public abstract class SdkInputStream extends InputStream implements MetricAware {
    @Override // p067e.p068a.p073n.MetricAware
    @Deprecated
    /* renamed from: a */
    public final boolean mo10770a() {
        InputStream d = mo10589d();
        if (d instanceof MetricAware) {
            return ((MetricAware) d).mo10770a();
        }
        return false;
    }

    /* renamed from: b */
    public void m10811b() throws IOException {
    }

    /* renamed from: c */
    public final void m10810c() {
        if (Thread.interrupted()) {
            try {
                m10811b();
            } catch (IOException e) {
                LogFactory.m21444a(getClass()).mo10791a("FYI", e);
            }
            throw new AbortedException();
        }
    }

    /* renamed from: d */
    public abstract InputStream mo10589d();
}
