package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.s */
/* loaded from: classes.dex */
public abstract class AbstractC0639s {

    /* renamed from: a */
    private final Map<String, Object> f3354a = new HashMap();

    /* renamed from: b */
    private volatile boolean f3355b = false;

    /* renamed from: b */
    private static void m23922b(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final void m23923a() {
        this.f3355b = true;
        Map<String, Object> map = this.f3354a;
        if (map != null) {
            synchronized (map) {
                for (Object obj : this.f3354a.values()) {
                    m23922b(obj);
                }
            }
        }
        mo21208d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public <T> T m23921c(String str) {
        T t;
        Map<String, Object> map = this.f3354a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t = (T) this.f3354a.get(str);
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo21208d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public <T> T m23920e(String str, T t) {
        Object obj;
        synchronized (this.f3354a) {
            obj = this.f3354a.get(str);
            if (obj == null) {
                this.f3354a.put(str, t);
            }
        }
        if (obj != null) {
            t = obj;
        }
        if (this.f3355b) {
            m23922b(t);
        }
        return t;
    }
}
