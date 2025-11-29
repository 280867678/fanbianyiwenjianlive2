package androidx.work.impl.l.a;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.impl.n.r;
import androidx.work.j;
import androidx.work.o;
import java.util.HashMap;
import java.util.Map;

/* compiled from: DelayedWorkTracker.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class a {

    /* renamed from: d  reason: collision with root package name */
    static final String f2245d = j.a("DelayedWorkTracker");

    /* renamed from: a  reason: collision with root package name */
    final b f2246a;

    /* renamed from: b  reason: collision with root package name */
    private final o f2247b;

    /* renamed from: c  reason: collision with root package name */
    private final Map<String, Runnable> f2248c = new HashMap();

    /* compiled from: DelayedWorkTracker.java */
    /* renamed from: androidx.work.impl.l.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0070a implements Runnable {
        final /* synthetic */ r o0;

        RunnableC0070a(r rVar) {
            this.o0 = rVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            j.a().a(a.f2245d, String.format("Scheduling work %s", this.o0.f2308a), new Throwable[0]);
            a.this.f2246a.a(this.o0);
        }
    }

    public a(@NonNull b bVar, @NonNull o oVar) {
        this.f2246a = bVar;
        this.f2247b = oVar;
    }

    public void a(@NonNull r rVar) {
        Runnable remove = this.f2248c.remove(rVar.f2308a);
        if (remove != null) {
            this.f2247b.a(remove);
        }
        RunnableC0070a aVar = new RunnableC0070a(rVar);
        this.f2248c.put(rVar.f2308a, aVar);
        long currentTimeMillis = System.currentTimeMillis();
        this.f2247b.a(rVar.a() - currentTimeMillis, aVar);
    }

    public void a(@NonNull String str) {
        Runnable remove = this.f2248c.remove(str);
        if (remove != null) {
            this.f2247b.a(remove);
        }
    }
}
