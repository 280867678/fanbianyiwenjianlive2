package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.Nullable;
import java.io.Closeable;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ViewModel.java */
/* loaded from: classes.dex */
public abstract class s {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final Map<String, Object> f1410a = new HashMap();

    /* renamed from: b  reason: collision with root package name */
    private volatile boolean f1411b = false;

    /* JADX INFO: Access modifiers changed from: package-private */
    @MainThread
    public final void a() {
        this.f1411b = true;
        Map<String, Object> map = this.f1410a;
        if (map != null) {
            synchronized (map) {
                for (Object obj : this.f1410a.values()) {
                    a(obj);
                }
            }
        }
        b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void b() {
    }

    <T> T a(String str, T t) {
        Object obj;
        synchronized (this.f1410a) {
            obj = this.f1410a.get(str);
            if (obj == null) {
                this.f1410a.put(str, t);
            }
        }
        if (obj != null) {
            t = obj;
        }
        if (this.f1411b) {
            a(t);
        }
        return t;
    }

    <T> T a(String str) {
        T t;
        synchronized (this.f1410a) {
            t = (T) this.f1410a.get(str);
        }
        return t;
    }

    private static void a(Object obj) {
        if (obj instanceof Closeable) {
            try {
                ((Closeable) obj).close();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
