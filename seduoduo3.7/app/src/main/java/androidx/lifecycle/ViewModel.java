package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class ViewModel {
    @Nullable

    /* renamed from: a */
    public final Map<String, Object> f4678a = new HashMap();

    /* renamed from: b */
    public volatile boolean f4679b = false;

    @MainThread
    /* renamed from: a */
    public final void m38186a() {
        this.f4679b = true;
        Map<String, Object> map = this.f4678a;
        if (map != null) {
            synchronized (map) {
                for (Object obj : this.f4678a.values()) {
                    m38185a(obj);
                }
            }
        }
        mo38153b();
    }

    /* renamed from: b */
    public void mo38153b() {
    }

    /* renamed from: a */
    public <T> T m38183a(String str, T t) {
        Object obj;
        synchronized (this.f4678a) {
            obj = this.f4678a.get(str);
            if (obj == null) {
                this.f4678a.put(str, t);
            }
        }
        if (obj != null) {
            t = obj;
        }
        if (this.f4679b) {
            m38185a(t);
        }
        return t;
    }

    /* renamed from: a */
    public <T> T m38184a(String str) {
        T t;
        Map<String, Object> map = this.f4678a;
        if (map == null) {
            return null;
        }
        synchronized (map) {
            t = (T) this.f4678a.get(str);
        }
        return t;
    }

    /* renamed from: a */
    public static void m38185a(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
