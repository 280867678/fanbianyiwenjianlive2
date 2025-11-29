package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.m.c;
import androidx.work.impl.m.d;
import androidx.work.impl.n.r;
import androidx.work.j;
import java.util.Collections;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements c {
    private static final String y0 = j.a("ConstraintTrkngWrkr");
    public static final String z0 = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME";
    private WorkerParameters t0;
    final Object u0 = new Object();
    volatile boolean v0 = false;
    androidx.work.impl.utils.r.c<ListenableWorker.a> w0 = androidx.work.impl.utils.r.c.e();
    @Nullable
    private ListenableWorker x0;

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker.this.w();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        final /* synthetic */ c.c.b.a.a.a o0;

        b(c.c.b.a.a.a aVar) {
            this.o0 = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.u0) {
                if (ConstraintTrackingWorker.this.v0) {
                    ConstraintTrackingWorker.this.v();
                } else {
                    ConstraintTrackingWorker.this.w0.a(this.o0);
                }
            }
        }
    }

    public ConstraintTrackingWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.t0 = workerParameters;
    }

    @Override // androidx.work.impl.m.c
    public void a(@NonNull List<String> list) {
        j.a().a(y0, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.u0) {
            this.v0 = true;
        }
    }

    @Override // androidx.work.impl.m.c
    public void b(@NonNull List<String> list) {
    }

    @Override // androidx.work.ListenableWorker
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    public androidx.work.impl.utils.t.a h() {
        return androidx.work.impl.j.a(a()).l();
    }

    @Override // androidx.work.ListenableWorker
    public boolean l() {
        ListenableWorker listenableWorker = this.x0;
        return listenableWorker != null && listenableWorker.l();
    }

    @Override // androidx.work.ListenableWorker
    public void o() {
        super.o();
        ListenableWorker listenableWorker = this.x0;
        if (listenableWorker != null) {
            listenableWorker.r();
        }
    }

    @Override // androidx.work.ListenableWorker
    @NonNull
    public c.c.b.a.a.a<ListenableWorker.a> q() {
        b().execute(new a());
        return this.w0;
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    public ListenableWorker s() {
        return this.x0;
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    public WorkDatabase t() {
        return androidx.work.impl.j.a(a()).k();
    }

    void u() {
        this.w0.a((androidx.work.impl.utils.r.c<ListenableWorker.a>) ListenableWorker.a.a());
    }

    void v() {
        this.w0.a((androidx.work.impl.utils.r.c<ListenableWorker.a>) ListenableWorker.a.b());
    }

    void w() {
        String g = d().g(z0);
        if (TextUtils.isEmpty(g)) {
            j.a().b(y0, "No worker to delegate to.", new Throwable[0]);
            u();
            return;
        }
        this.x0 = k().b(a(), g, this.t0);
        if (this.x0 == null) {
            j.a().a(y0, "No worker to delegate to.", new Throwable[0]);
            u();
            return;
        }
        r g2 = t().g().g(c().toString());
        if (g2 == null) {
            u();
            return;
        }
        d dVar = new d(a(), h(), this);
        dVar.a((Iterable<r>) Collections.singletonList(g2));
        if (dVar.a(c().toString())) {
            j.a().a(y0, String.format("Constraints met for delegate %s", g), new Throwable[0]);
            try {
                c.c.b.a.a.a<ListenableWorker.a> q = this.x0.q();
                q.a(new b(q), b());
            } catch (Throwable th) {
                j.a().a(y0, String.format("Delegated worker %s threw exception in startWork.", g), th);
                synchronized (this.u0) {
                    if (this.v0) {
                        j.a().a(y0, "Constraints were unmet, Retrying.", new Throwable[0]);
                        v();
                    } else {
                        u();
                    }
                }
            }
        } else {
            j.a().a(y0, String.format("Constraints not met for delegate %s. Requesting retry.", g), new Throwable[0]);
            v();
        }
    }
}
