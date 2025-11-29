package androidx.work.impl.background.p067a;

import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.Logger;
import androidx.work.RunnableScheduler;
import androidx.work.impl.p066b.WorkSpec;
import java.util.HashMap;
import java.util.Map;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.background.a.a */
/* loaded from: classes.dex */
public class DelayedWorkTracker {

    /* renamed from: a */
    static final String f9659a = Logger.m34417a("DelayedWorkTracker");

    /* renamed from: b */
    final GreedyScheduler f9660b;

    /* renamed from: c */
    private final RunnableScheduler f9661c;

    /* renamed from: d */
    private final Map<String, Runnable> f9662d = new HashMap();

    public DelayedWorkTracker(@NonNull GreedyScheduler bVar, @NonNull RunnableScheduler oVar) {
        this.f9660b = bVar;
        this.f9661c = oVar;
    }

    /* renamed from: a */
    public void m34690a(@NonNull final WorkSpec rVar) {
        Runnable remove = this.f9662d.remove(rVar.f9587b);
        if (remove != null) {
            this.f9661c.mo34399a(remove);
        }
        Runnable runnable = new Runnable() { // from class: androidx.work.impl.background.a.a.1
            @Override // java.lang.Runnable
            public void run() {
                Logger.m34419a().mo34415b(DelayedWorkTracker.f9659a, String.format("Scheduling work %s", rVar.f9587b), new Throwable[0]);
                DelayedWorkTracker.this.f9660b.mo34617a(rVar);
            }
        };
        this.f9662d.put(rVar.f9587b, runnable);
        long currentTimeMillis = System.currentTimeMillis();
        this.f9661c.mo34400a(rVar.m34746c() - currentTimeMillis, runnable);
    }

    /* renamed from: a */
    public void m34689a(@NonNull String str) {
        Runnable remove = this.f9662d.remove(str);
        if (remove != null) {
            this.f9661c.mo34399a(remove);
        }
    }
}
