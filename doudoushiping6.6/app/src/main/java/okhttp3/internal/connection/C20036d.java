package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.C19982af;

/* renamed from: okhttp3.internal.connection.d */
/* loaded from: classes3.dex */
public final class C20036d {

    /* renamed from: a */
    private final Set<C19982af> f61738a = new LinkedHashSet();

    /* renamed from: a */
    public synchronized void m8272a(C19982af afVar) {
        this.f61738a.add(afVar);
    }

    /* renamed from: b */
    public synchronized void m8271b(C19982af afVar) {
        this.f61738a.remove(afVar);
    }

    /* renamed from: c */
    public synchronized boolean m8270c(C19982af afVar) {
        return this.f61738a.contains(afVar);
    }
}
