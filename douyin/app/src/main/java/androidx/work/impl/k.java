package androidx.work.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.work.ListenableWorker;
import androidx.work.WorkInfo;
import androidx.work.WorkerParameters;
import androidx.work.d;
import androidx.work.h;
import androidx.work.impl.n.r;
import androidx.work.impl.n.s;
import androidx.work.impl.n.v;
import androidx.work.impl.utils.o;
import androidx.work.impl.utils.p;
import androidx.work.j;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: WorkerWrapper.java */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class k implements Runnable {
    static final String H0 = j.a("WorkerWrapper");
    private androidx.work.impl.n.b A0;
    private v B0;
    private List<String> C0;
    private String D0;
    private volatile boolean G0;
    Context o0;
    private String p0;
    private List<e> q0;
    private WorkerParameters.a r0;
    r s0;
    ListenableWorker t0;
    private androidx.work.a v0;
    private androidx.work.impl.utils.t.a w0;
    private androidx.work.impl.foreground.a x0;
    private WorkDatabase y0;
    private s z0;
    @NonNull
    ListenableWorker.a u0 = ListenableWorker.a.a();
    @NonNull
    androidx.work.impl.utils.r.c<Boolean> E0 = androidx.work.impl.utils.r.c.e();
    @Nullable
    c.c.b.a.a.a<ListenableWorker.a> F0 = null;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkerWrapper.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {
        final /* synthetic */ androidx.work.impl.utils.r.c o0;

        a(androidx.work.impl.utils.r.c cVar) {
            this.o0 = cVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                j.a().a(k.H0, String.format("Starting work for %s", k.this.s0.f2310c), new Throwable[0]);
                k.this.F0 = k.this.t0.q();
                this.o0.a((c.c.b.a.a.a) k.this.F0);
            } catch (Throwable th) {
                this.o0.a(th);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: WorkerWrapper.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {
        final /* synthetic */ androidx.work.impl.utils.r.c o0;
        final /* synthetic */ String p0;

        b(androidx.work.impl.utils.r.c cVar, String str) {
            this.o0 = cVar;
            this.p0 = str;
        }

        @Override // java.lang.Runnable
        @SuppressLint({"SyntheticAccessor"})
        public void run() {
            Throwable e;
            try {
                try {
                    ListenableWorker.a aVar = (ListenableWorker.a) this.o0.get();
                    if (aVar == null) {
                        j.a().b(k.H0, String.format("%s returned a null result. Treating it as a failure.", k.this.s0.f2310c), new Throwable[0]);
                    } else {
                        j.a().a(k.H0, String.format("%s returned a %s result.", k.this.s0.f2310c, aVar), new Throwable[0]);
                        k.this.u0 = aVar;
                    }
                } catch (InterruptedException e2) {
                    e = e2;
                    j.a().b(k.H0, String.format("%s failed because it threw an exception/error", this.p0), e);
                } catch (CancellationException e3) {
                    j.a().c(k.H0, String.format("%s was cancelled", this.p0), e3);
                } catch (ExecutionException e4) {
                    e = e4;
                    j.a().b(k.H0, String.format("%s failed because it threw an exception/error", this.p0), e);
                }
            } finally {
                k.this.c();
            }
        }
    }

    /* compiled from: WorkerWrapper.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes.dex */
    public static class c {
        @NonNull

        /* renamed from: a  reason: collision with root package name */
        Context f2241a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        ListenableWorker f2242b;
        @NonNull

        /* renamed from: c  reason: collision with root package name */
        androidx.work.impl.foreground.a f2243c;
        @NonNull

        /* renamed from: d  reason: collision with root package name */
        androidx.work.impl.utils.t.a f2244d;
        @NonNull
        androidx.work.a e;
        @NonNull
        WorkDatabase f;
        @NonNull
        String g;
        List<e> h;
        @NonNull
        WorkerParameters.a i = new WorkerParameters.a();

        public c(@NonNull Context context, @NonNull androidx.work.a aVar, @NonNull androidx.work.impl.utils.t.a aVar2, @NonNull androidx.work.impl.foreground.a aVar3, @NonNull WorkDatabase workDatabase, @NonNull String str) {
            this.f2241a = context.getApplicationContext();
            this.f2244d = aVar2;
            this.f2243c = aVar3;
            this.e = aVar;
            this.f = workDatabase;
            this.g = str;
        }

        @NonNull
        public c a(@NonNull List<e> list) {
            this.h = list;
            return this;
        }

        @NonNull
        public c a(@Nullable WorkerParameters.a aVar) {
            if (aVar != null) {
                this.i = aVar;
            }
            return this;
        }

        @NonNull
        @VisibleForTesting
        public c a(@NonNull ListenableWorker listenableWorker) {
            this.f2242b = listenableWorker;
            return this;
        }

        public k a() {
            return new k(this);
        }
    }

    k(@NonNull c cVar) {
        this.o0 = cVar.f2241a;
        this.w0 = cVar.f2244d;
        this.x0 = cVar.f2243c;
        this.p0 = cVar.g;
        this.q0 = cVar.h;
        this.r0 = cVar.i;
        this.t0 = cVar.f2242b;
        this.v0 = cVar.e;
        this.y0 = cVar.f;
        this.z0 = this.y0.g();
        this.A0 = this.y0.a();
        this.B0 = this.y0.h();
    }

    private void e() {
        this.y0.beginTransaction();
        try {
            this.z0.a(WorkInfo.State.ENQUEUED, this.p0);
            this.z0.b(this.p0, System.currentTimeMillis());
            this.z0.a(this.p0, -1L);
            this.y0.setTransactionSuccessful();
        } finally {
            this.y0.endTransaction();
            a(true);
        }
    }

    private void f() {
        this.y0.beginTransaction();
        try {
            this.z0.b(this.p0, System.currentTimeMillis());
            this.z0.a(WorkInfo.State.ENQUEUED, this.p0);
            this.z0.h(this.p0);
            this.z0.a(this.p0, -1L);
            this.y0.setTransactionSuccessful();
        } finally {
            this.y0.endTransaction();
            a(false);
        }
    }

    private void g() {
        WorkInfo.State f = this.z0.f(this.p0);
        if (f == WorkInfo.State.RUNNING) {
            j.a().a(H0, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.p0), new Throwable[0]);
            a(true);
            return;
        }
        j.a().a(H0, String.format("Status for %s is %s; not doing any work", this.p0, f), new Throwable[0]);
        a(false);
    }

    private void h() {
        d a2;
        if (!j()) {
            this.y0.beginTransaction();
            try {
                this.s0 = this.z0.g(this.p0);
                if (this.s0 == null) {
                    j.a().b(H0, String.format("Didn't find WorkSpec for id %s", this.p0), new Throwable[0]);
                    a(false);
                } else if (this.s0.f2309b != WorkInfo.State.ENQUEUED) {
                    g();
                    this.y0.setTransactionSuccessful();
                    j.a().a(H0, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.s0.f2310c), new Throwable[0]);
                } else {
                    if (this.s0.d() || this.s0.c()) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (!(this.s0.n == 0) && currentTimeMillis < this.s0.a()) {
                            j.a().a(H0, String.format("Delaying execution for %s because it is being executed before schedule.", this.s0.f2310c), new Throwable[0]);
                            a(true);
                            return;
                        }
                    }
                    this.y0.setTransactionSuccessful();
                    this.y0.endTransaction();
                    if (this.s0.d()) {
                        a2 = this.s0.e;
                    } else {
                        h b2 = this.v0.b().b(this.s0.f2311d);
                        if (b2 == null) {
                            j.a().b(H0, String.format("Could not create Input Merger %s", this.s0.f2311d), new Throwable[0]);
                            d();
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.s0.e);
                        arrayList.addAll(this.z0.k(this.p0));
                        a2 = b2.a(arrayList);
                    }
                    WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.p0), a2, this.C0, this.r0, this.s0.k, this.v0.a(), this.w0, this.v0.i(), new p(this.y0, this.w0), new o(this.y0, this.x0, this.w0));
                    if (this.t0 == null) {
                        this.t0 = this.v0.i().b(this.o0, this.s0.f2310c, workerParameters);
                    }
                    ListenableWorker listenableWorker = this.t0;
                    if (listenableWorker == null) {
                        j.a().b(H0, String.format("Could not create Worker %s", this.s0.f2310c), new Throwable[0]);
                        d();
                    } else if (listenableWorker.n()) {
                        j.a().b(H0, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.s0.f2310c), new Throwable[0]);
                        d();
                    } else {
                        this.t0.p();
                        if (!k()) {
                            g();
                        } else if (!j()) {
                            androidx.work.impl.utils.r.c e = androidx.work.impl.utils.r.c.e();
                            this.w0.a().execute(new a(e));
                            e.a(new b(e, this.D0), this.w0.b());
                        }
                    }
                }
            } finally {
                this.y0.endTransaction();
            }
        }
    }

    private void i() {
        this.y0.beginTransaction();
        try {
            this.z0.a(WorkInfo.State.SUCCEEDED, this.p0);
            this.z0.a(this.p0, ((ListenableWorker.a.c) this.u0).d());
            long currentTimeMillis = System.currentTimeMillis();
            for (String str : this.A0.a(this.p0)) {
                if (this.z0.f(str) == WorkInfo.State.BLOCKED && this.A0.b(str)) {
                    j.a().c(H0, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.z0.a(WorkInfo.State.ENQUEUED, str);
                    this.z0.b(str, currentTimeMillis);
                }
            }
            this.y0.setTransactionSuccessful();
        } finally {
            this.y0.endTransaction();
            a(false);
        }
    }

    private boolean j() {
        if (!this.G0) {
            return false;
        }
        j.a().a(H0, String.format("Work interrupted for %s", this.D0), new Throwable[0]);
        WorkInfo.State f = this.z0.f(this.p0);
        if (f == null) {
            a(false);
        } else {
            a(!f.isFinished());
        }
        return true;
    }

    private boolean k() {
        this.y0.beginTransaction();
        try {
            boolean z = true;
            if (this.z0.f(this.p0) == WorkInfo.State.ENQUEUED) {
                this.z0.a(WorkInfo.State.RUNNING, this.p0);
                this.z0.l(this.p0);
            } else {
                z = false;
            }
            this.y0.setTransactionSuccessful();
            return z;
        } finally {
            this.y0.endTransaction();
        }
    }

    @NonNull
    public c.c.b.a.a.a<Boolean> a() {
        return this.E0;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public void b() {
        boolean z;
        this.G0 = true;
        j();
        c.c.b.a.a.a<ListenableWorker.a> aVar = this.F0;
        if (aVar != null) {
            z = aVar.isDone();
            this.F0.cancel(true);
        } else {
            z = false;
        }
        ListenableWorker listenableWorker = this.t0;
        if (listenableWorker == null || z) {
            j.a().a(H0, String.format("WorkSpec %s is already done. Not interrupting.", this.s0), new Throwable[0]);
        } else {
            listenableWorker.r();
        }
    }

    void c() {
        if (!j()) {
            this.y0.beginTransaction();
            try {
                WorkInfo.State f = this.z0.f(this.p0);
                this.y0.f().delete(this.p0);
                if (f == null) {
                    a(false);
                } else if (f == WorkInfo.State.RUNNING) {
                    a(this.u0);
                } else if (!f.isFinished()) {
                    e();
                }
                this.y0.setTransactionSuccessful();
            } finally {
                this.y0.endTransaction();
            }
        }
        List<e> list = this.q0;
        if (list != null) {
            for (e eVar : list) {
                eVar.a(this.p0);
            }
            f.a(this.v0, this.y0, this.q0);
        }
    }

    @VisibleForTesting
    void d() {
        this.y0.beginTransaction();
        try {
            a(this.p0);
            this.z0.a(this.p0, ((ListenableWorker.a.C0065a) this.u0).d());
            this.y0.setTransactionSuccessful();
        } finally {
            this.y0.endTransaction();
            a(false);
        }
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public void run() {
        this.C0 = this.B0.a(this.p0);
        this.D0 = a(this.C0);
        h();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001e A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:3:0x0005, B:5:0x0012, B:11:0x001e, B:13:0x0027, B:14:0x0030, B:16:0x0034, B:18:0x0038, B:20:0x0040, B:21:0x0047), top: B:27:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027 A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:3:0x0005, B:5:0x0012, B:11:0x001e, B:13:0x0027, B:14:0x0030, B:16:0x0034, B:18:0x0038, B:20:0x0040, B:21:0x0047), top: B:27:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(boolean r5) {
        /*
            r4 = this;
            androidx.work.impl.WorkDatabase r0 = r4.y0
            r0.beginTransaction()
            androidx.work.impl.WorkDatabase r0 = r4.y0     // Catch: all -> 0x005b
            androidx.work.impl.n.s r0 = r0.g()     // Catch: all -> 0x005b
            java.util.List r0 = r0.e()     // Catch: all -> 0x005b
            r1 = 0
            if (r0 == 0) goto L_0x001b
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x005b
            if (r0 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            r0 = 0
            goto L_0x001c
        L_0x001b:
            r0 = 1
        L_0x001c:
            if (r0 == 0) goto L_0x0025
            android.content.Context r0 = r4.o0     // Catch: all -> 0x005b
            java.lang.Class<androidx.work.impl.background.systemalarm.RescheduleReceiver> r2 = androidx.work.impl.background.systemalarm.RescheduleReceiver.class
            androidx.work.impl.utils.e.a(r0, r2, r1)     // Catch: all -> 0x005b
        L_0x0025:
            if (r5 == 0) goto L_0x0030
            androidx.work.impl.n.s r0 = r4.z0     // Catch: all -> 0x005b
            java.lang.String r1 = r4.p0     // Catch: all -> 0x005b
            r2 = -1
            r0.a(r1, r2)     // Catch: all -> 0x005b
        L_0x0030:
            androidx.work.impl.n.r r0 = r4.s0     // Catch: all -> 0x005b
            if (r0 == 0) goto L_0x0047
            androidx.work.ListenableWorker r0 = r4.t0     // Catch: all -> 0x005b
            if (r0 == 0) goto L_0x0047
            androidx.work.ListenableWorker r0 = r4.t0     // Catch: all -> 0x005b
            boolean r0 = r0.l()     // Catch: all -> 0x005b
            if (r0 == 0) goto L_0x0047
            androidx.work.impl.foreground.a r0 = r4.x0     // Catch: all -> 0x005b
            java.lang.String r1 = r4.p0     // Catch: all -> 0x005b
            r0.a(r1)     // Catch: all -> 0x005b
        L_0x0047:
            androidx.work.impl.WorkDatabase r0 = r4.y0     // Catch: all -> 0x005b
            r0.setTransactionSuccessful()     // Catch: all -> 0x005b
            androidx.work.impl.WorkDatabase r0 = r4.y0
            r0.endTransaction()
            androidx.work.impl.utils.r.c<java.lang.Boolean> r0 = r4.E0
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r0.a(r5)
            return
        L_0x005b:
            r5 = move-exception
            androidx.work.impl.WorkDatabase r0 = r4.y0
            r0.endTransaction()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.k.a(boolean):void");
    }

    private void a(ListenableWorker.a aVar) {
        if (aVar instanceof ListenableWorker.a.c) {
            j.a().c(H0, String.format("Worker result SUCCESS for %s", this.D0), new Throwable[0]);
            if (this.s0.d()) {
                f();
            } else {
                i();
            }
        } else if (aVar instanceof ListenableWorker.a.b) {
            j.a().c(H0, String.format("Worker result RETRY for %s", this.D0), new Throwable[0]);
            e();
        } else {
            j.a().c(H0, String.format("Worker result FAILURE for %s", this.D0), new Throwable[0]);
            if (this.s0.d()) {
                f();
            } else {
                d();
            }
        }
    }

    private void a(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.z0.f(str2) != WorkInfo.State.CANCELLED) {
                this.z0.a(WorkInfo.State.FAILED, str2);
            }
            linkedList.addAll(this.A0.a(str2));
        }
    }

    private String a(List<String> list) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.p0);
        sb.append(", tags={ ");
        boolean z = true;
        for (String str : list) {
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(" } ]");
        return sb.toString();
    }
}
