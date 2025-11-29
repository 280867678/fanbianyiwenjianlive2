package androidx.lifecycle;

import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.s */
/* loaded from: classes.dex */
public abstract class AbstractC0626s {

    /* renamed from: a */
    private final Map<String, Object> f3353a = new HashMap();

    /* renamed from: b */
    private volatile boolean f3354b = false;

    /* renamed from: b */
    private static void m3318b(Object obj) {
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
    public final void mo3614a() {
        this.f3354b = true;
        Map<String, Object> map = this.f3353a;
        if (map != null) {
            synchronized (map) {
                for (Object obj : this.f3353a.values()) {
                    m3318b(obj);
                }
            }
        }
        mo3400d();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public <T> T mo3615c(String str) {
        T t;
        Map<String, Object> map = this.f3353a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t = (T) this.f3353a.get(str);
        }
        return t;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: d */
    public void mo3400d() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: e */
    public <T> T mo3616e(String str, T t) {
        Object obj;
        synchronized (this.f3353a) {
            obj = this.f3353a.get(str);
            if (obj == null) {
                this.f3353a.put(str, t);
            }
        }
        if (obj != null) {
            t = obj;
        }
        if (this.f3354b) {
            m3318b(t);
        }
        return t;
    }
}
