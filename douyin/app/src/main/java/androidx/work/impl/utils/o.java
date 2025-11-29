package androidx.work.impl.utils;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.RestrictTo;
import androidx.work.WorkInfo;
import androidx.work.f;
import androidx.work.g;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.b;
import androidx.work.impl.n.s;
import androidx.work.impl.utils.r.c;
import java.util.UUID;

/* compiled from: WorkForegroundUpdater.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class o implements g {

    /* renamed from: a  reason: collision with root package name */
    private final androidx.work.impl.utils.t.a f2372a;

    /* renamed from: b  reason: collision with root package name */
    final androidx.work.impl.foreground.a f2373b;

    /* renamed from: c  reason: collision with root package name */
    final s f2374c;

    /* compiled from: WorkForegroundUpdater.java */
    /* loaded from: classes.dex */
    class a implements Runnable {
        final /* synthetic */ c o0;
        final /* synthetic */ UUID p0;
        final /* synthetic */ f q0;
        final /* synthetic */ Context r0;

        a(c cVar, UUID uuid, f fVar, Context context) {
            this.o0 = cVar;
            this.p0 = uuid;
            this.q0 = fVar;
            this.r0 = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.o0.isCancelled()) {
                    String uuid = this.p0.toString();
                    WorkInfo.State f = o.this.f2374c.f(uuid);
                    if (f == null || f.isFinished()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    o.this.f2373b.a(uuid, this.q0);
                    this.r0.startService(b.a(this.r0, uuid, this.q0));
                }
                this.o0.a((c) null);
            } catch (Throwable th) {
                this.o0.a(th);
            }
        }
    }

    public o(@NonNull WorkDatabase workDatabase, @NonNull androidx.work.impl.foreground.a aVar, @NonNull androidx.work.impl.utils.t.a aVar2) {
        this.f2373b = aVar;
        this.f2372a = aVar2;
        this.f2374c = workDatabase.g();
    }

    @Override // androidx.work.g
    @NonNull
    public c.c.b.a.a.a<Void> a(@NonNull Context context, @NonNull UUID uuid, @NonNull f fVar) {
        c e = c.e();
        this.f2372a.b(new a(e, uuid, fVar, context));
        return e;
    }
}
