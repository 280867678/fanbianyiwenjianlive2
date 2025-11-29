package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* renamed from: androidx.lifecycle.t */
/* loaded from: classes.dex */
public abstract class ViewModel {
    @Nullable

    /* renamed from: a */
    private final Map<String, Object> f7020a = new HashMap();

    /* renamed from: b */
    private volatile boolean f7021b = false;

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void mo37079a() {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    /* renamed from: e */
    public final void m37112e() {
        this.f7021b = true;
        Map<String, Object> map = this.f7020a;
        if (map != null) {
            synchronized (map) {
                for (Object obj : this.f7020a.values()) {
                    m37115a(obj);
                }
            }
        }
        mo37079a();
    }

    /* renamed from: a */
    <T> T m37113a(String str, T t) {
        Object obj;
        synchronized (this.f7020a) {
            obj = this.f7020a.get(str);
            if (obj == null) {
                this.f7020a.put(str, t);
            }
        }
        if (obj != null) {
            t = obj;
        }
        if (this.f7021b) {
            m37115a(t);
        }
        return t;
    }

    /* renamed from: a */
    <T> T m37114a(String str) {
        T t;
        synchronized (this.f7020a) {
            t = (T) this.f7020a.get(str);
        }
        return t;
    }

    /* renamed from: a */
    private static void m37115a(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
