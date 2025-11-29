package okhttp3.internal.connection;

import java.util.LinkedHashSet;
import java.util.Set;
import okhttp3.f0;

/* compiled from: RouteDatabase.java */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    private final Set<f0> f10450a = new LinkedHashSet();

    public synchronized void a(f0 f0Var) {
        this.f10450a.remove(f0Var);
    }

    public synchronized void b(f0 f0Var) {
        this.f10450a.add(f0Var);
    }

    public synchronized boolean c(f0 f0Var) {
        return this.f10450a.contains(f0Var);
    }
}
