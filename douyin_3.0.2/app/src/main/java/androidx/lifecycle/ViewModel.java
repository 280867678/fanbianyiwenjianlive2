package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.w */
/* loaded from: classes.dex */
public abstract class ViewModel {
    @Nullable

    /* renamed from: a */
    private final Map<String, Object> f5577a = new HashMap();

    /* renamed from: b */
    private volatile boolean f5578b = false;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo33381a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    /* renamed from: e */
    public final void m33420e() {
        this.f5578b = true;
        Map<String, Object> map = this.f5577a;
        if (map != null) {
            synchronized (map) {
                for (Object obj : this.f5577a.values()) {
                    m33423a(obj);
                }
            }
        }
        mo33381a();
    }

    /* renamed from: a */
    <T> T m33421a(String str, T t) {
        Object obj;
        synchronized (this.f5577a) {
            obj = this.f5577a.get(str);
            if (obj == null) {
                this.f5577a.put(str, t);
            }
        }
        if (obj != null) {
            t = obj;
        }
        if (this.f5578b) {
            m33423a(t);
        }
        return t;
    }

    /* renamed from: a */
    <T> T m33422a(String str) {
        T t;
        synchronized (this.f5577a) {
            t = (T) this.f5577a.get(str);
        }
        return t;
    }

    /* renamed from: a */
    private static void m33423a(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
