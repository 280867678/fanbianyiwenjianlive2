package androidx.work.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.annotation.WorkerThread;
import androidx.work.Configuration;
import androidx.work.Data;
import androidx.work.InputMerger;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkInfo;
import androidx.work.WorkerParameters;
import androidx.work.impl.foreground.ForegroundProcessor;
import androidx.work.impl.p066b.DependencyDao;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.p066b.WorkSpecDao;
import androidx.work.impl.p066b.WorkTagDao;
import androidx.work.impl.utils.WorkForegroundUpdater;
import androidx.work.impl.utils.WorkProgressUpdater;
import androidx.work.impl.utils.p068a.SettableFuture;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.k */
/* loaded from: classes.dex */
public class WorkerWrapper implements Runnable {

    /* renamed from: a */
    static final String f9876a = Logger.m34417a("WorkerWrapper");

    /* renamed from: b */
    Context f9877b;

    /* renamed from: c */
    WorkSpec f9878c;

    /* renamed from: d */
    ListenableWorker f9879d;
    @NonNull

    /* renamed from: e */
    ListenableWorker.AbstractC1286a f9880e = ListenableWorker.AbstractC1286a.m34986c();
    @NonNull

    /* renamed from: f */
    SettableFuture<Boolean> f9881f = SettableFuture.m34490e();
    @Nullable

    /* renamed from: g */
    ListenableFuture<ListenableWorker.AbstractC1286a> f9882g = null;

    /* renamed from: h */
    private String f9883h;

    /* renamed from: i */
    private List<Scheduler> f9884i;

    /* renamed from: j */
    private WorkerParameters.C1295a f9885j;

    /* renamed from: k */
    private Configuration f9886k;

    /* renamed from: l */
    private AbstractC1391a f9887l;

    /* renamed from: m */
    private ForegroundProcessor f9888m;

    /* renamed from: n */
    private WorkDatabase f9889n;

    /* renamed from: o */
    private WorkSpecDao f9890o;

    /* renamed from: p */
    private DependencyDao f9891p;

    /* renamed from: q */
    private WorkTagDao f9892q;

    /* renamed from: r */
    private List<String> f9893r;

    /* renamed from: s */
    private String f9894s;

    /* renamed from: t */
    private volatile boolean f9895t;

    WorkerWrapper(@NonNull C1374a aVar) {
        this.f9877b = aVar.f9901a;
        this.f9887l = aVar.f9904d;
        this.f9888m = aVar.f9903c;
        this.f9883h = aVar.f9907g;
        this.f9884i = aVar.f9908h;
        this.f9885j = aVar.f9909i;
        this.f9879d = aVar.f9902b;
        this.f9886k = aVar.f9905e;
        this.f9889n = aVar.f9906f;
        this.f9890o = this.f9889n.mo34846d();
        this.f9891p = this.f9889n.mo34844e();
        this.f9892q = this.f9889n.mo34842f();
    }

    @NonNull
    /* renamed from: a */
    public ListenableFuture<Boolean> m34551a() {
        return this.f9881f;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public void run() {
        this.f9893r = this.f9892q.mo34700b(this.f9883h);
        this.f9894s = m34548a(this.f9893r);
        m34543e();
    }

    /* renamed from: e */
    private void m34543e() {
        Data dVar;
        if (!m34541g()) {
            this.f9889n.beginTransaction();
            try {
                this.f9878c = this.f9890o.mo34727b(this.f9883h);
                if (this.f9878c == null) {
                    Logger.m34419a().mo34412e(f9876a, String.format("Didn't find WorkSpec for id %s", this.f9883h), new Throwable[0]);
                    m34547a(false);
                } else if (this.f9878c.f9588c != WorkInfo.State.ENQUEUED) {
                    m34542f();
                    this.f9889n.setTransactionSuccessful();
                    Logger.m34419a().mo34415b(f9876a, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f9878c.f9589d), new Throwable[0]);
                } else {
                    if (this.f9878c.m34751a() || this.f9878c.m34748b()) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (!(this.f9878c.f9600o == 0) && currentTimeMillis < this.f9878c.m34746c()) {
                            Logger.m34419a().mo34415b(f9876a, String.format("Delaying execution for %s because it is being executed before schedule.", this.f9878c.f9589d), new Throwable[0]);
                            m34547a(true);
                            return;
                        }
                    }
                    this.f9889n.setTransactionSuccessful();
                    this.f9889n.endTransaction();
                    if (this.f9878c.m34751a()) {
                        dVar = this.f9878c.f9591f;
                    } else {
                        InputMerger b = this.f9886k.m34962d().m34859b(this.f9878c.f9590e);
                        if (b == null) {
                            Logger.m34419a().mo34412e(f9876a, String.format("Could not create Input Merger %s", this.f9878c.f9590e), new Throwable[0]);
                            m34544d();
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.f9878c.f9591f);
                        arrayList.addAll(this.f9890o.mo34709l(this.f9883h));
                        dVar = b.mo34861a(arrayList);
                    }
                    WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f9883h), dVar, this.f9893r, this.f9885j, this.f9878c.f9597l, this.f9886k.m34965a(), this.f9887l, this.f9886k.m34963c(), new WorkProgressUpdater(this.f9889n, this.f9887l), new WorkForegroundUpdater(this.f9889n, this.f9888m, this.f9887l));
                    if (this.f9879d == null) {
                        this.f9879d = this.f9886k.m34963c().m34332b(this.f9877b, this.f9878c.f9589d, workerParameters);
                    }
                    ListenableWorker listenableWorker = this.f9879d;
                    if (listenableWorker == null) {
                        Logger.m34419a().mo34412e(f9876a, String.format("Could not create Worker %s", this.f9878c.f9589d), new Throwable[0]);
                        m34544d();
                    } else if (listenableWorker.m34994m()) {
                        Logger.m34419a().mo34412e(f9876a, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f9878c.f9589d), new Throwable[0]);
                        m34544d();
                    } else {
                        this.f9879d.m34993n();
                        if (!m34540h()) {
                            m34542f();
                        } else if (!m34541g()) {
                            final SettableFuture e = SettableFuture.m34490e();
                            this.f9887l.mo34481a().execute(new Runnable() { // from class: androidx.work.impl.k.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        Logger.m34419a().mo34415b(WorkerWrapper.f9876a, String.format("Starting work for %s", WorkerWrapper.this.f9878c.f9589d), new Throwable[0]);
                                        WorkerWrapper.this.f9882g = WorkerWrapper.this.f9879d.mo34430i();
                                        e.mo34493a((ListenableFuture) WorkerWrapper.this.f9882g);
                                    } catch (Throwable th) {
                                        e.mo34491a(th);
                                    }
                                }
                            });
                            final String str = this.f9894s;
                            e.mo26392a(new Runnable() { // from class: androidx.work.impl.k.2
                                @Override // java.lang.Runnable
                                @SuppressLint({"SyntheticAccessor"})
                                public void run() {
                                    Throwable e2;
                                    try {
                                        try {
                                            ListenableWorker.AbstractC1286a aVar = (ListenableWorker.AbstractC1286a) e.get();
                                            if (aVar == null) {
                                                Logger.m34419a().mo34412e(WorkerWrapper.f9876a, String.format("%s returned a null result. Treating it as a failure.", WorkerWrapper.this.f9878c.f9589d), new Throwable[0]);
                                            } else {
                                                Logger.m34419a().mo34415b(WorkerWrapper.f9876a, String.format("%s returned a %s result.", WorkerWrapper.this.f9878c.f9589d, aVar), new Throwable[0]);
                                                WorkerWrapper.this.f9880e = aVar;
                                            }
                                        } catch (InterruptedException e3) {
                                            e2 = e3;
                                            Logger.m34419a().mo34412e(WorkerWrapper.f9876a, String.format("%s failed because it threw an exception/error", str), e2);
                                        } catch (CancellationException e4) {
                                            Logger.m34419a().mo34414c(WorkerWrapper.f9876a, String.format("%s was cancelled", str), e4);
                                        } catch (ExecutionException e5) {
                                            e2 = e5;
                                            Logger.m34419a().mo34412e(WorkerWrapper.f9876a, String.format("%s failed because it threw an exception/error", str), e2);
                                        }
                                    } finally {
                                        WorkerWrapper.this.m34546b();
                                    }
                                }
                            }, this.f9887l.mo34479b());
                        }
                    }
                }
            } finally {
                this.f9889n.endTransaction();
            }
        }
    }

    /* renamed from: b */
    void m34546b() {
        if (!m34541g()) {
            this.f9889n.beginTransaction();
            try {
                WorkInfo.State f = this.f9890o.mo34716f(this.f9883h);
                this.f9889n.mo34836i().mo34755a(this.f9883h);
                if (f == null) {
                    m34547a(false);
                } else if (f == WorkInfo.State.RUNNING) {
                    m34550a(this.f9880e);
                } else if (!f.isFinished()) {
                    m34539i();
                }
                this.f9889n.setTransactionSuccessful();
            } finally {
                this.f9889n.endTransaction();
            }
        }
        List<Scheduler> list = this.f9884i;
        if (list != null) {
            for (Scheduler eVar : list) {
                eVar.mo34618a(this.f9883h);
            }
            Schedulers.m34614a(this.f9886k, this.f9889n, this.f9884i);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: c */
    public void m34545c() {
        boolean z;
        this.f9895t = true;
        m34541g();
        ListenableFuture<ListenableWorker.AbstractC1286a> aVar = this.f9882g;
        if (aVar != null) {
            z = aVar.isDone();
            this.f9882g.cancel(true);
        } else {
            z = false;
        }
        ListenableWorker listenableWorker = this.f9879d;
        if (listenableWorker == null || z) {
            Logger.m34419a().mo34415b(f9876a, String.format("WorkSpec %s is already done. Not interrupting.", this.f9878c), new Throwable[0]);
        } else {
            listenableWorker.m34995k();
        }
    }

    /* renamed from: f */
    private void m34542f() {
        WorkInfo.State f = this.f9890o.mo34716f(this.f9883h);
        if (f == WorkInfo.State.RUNNING) {
            Logger.m34419a().mo34415b(f9876a, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f9883h), new Throwable[0]);
            m34547a(true);
            return;
        }
        Logger.m34419a().mo34415b(f9876a, String.format("Status for %s is %s; not doing any work", this.f9883h, f), new Throwable[0]);
        m34547a(false);
    }

    /* renamed from: g */
    private boolean m34541g() {
        if (!this.f9895t) {
            return false;
        }
        Logger.m34419a().mo34415b(f9876a, String.format("Work interrupted for %s", this.f9894s), new Throwable[0]);
        WorkInfo.State f = this.f9890o.mo34716f(this.f9883h);
        if (f == null) {
            m34547a(false);
        } else {
            m34547a(!f.isFinished());
        }
        return true;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001e A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:3:0x0005, B:5:0x0012, B:11:0x001e, B:13:0x0027, B:14:0x0030, B:16:0x0034, B:18:0x0038, B:20:0x0040, B:21:0x0047), top: B:27:0x0005 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027 A[Catch: all -> 0x005b, TryCatch #0 {all -> 0x005b, blocks: (B:3:0x0005, B:5:0x0012, B:11:0x001e, B:13:0x0027, B:14:0x0030, B:16:0x0034, B:18:0x0038, B:20:0x0040, B:21:0x0047), top: B:27:0x0005 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m34547a(boolean r5) {
        /*
            r4 = this;
            androidx.work.impl.WorkDatabase r0 = r4.f9889n
            r0.beginTransaction()
            androidx.work.impl.WorkDatabase r0 = r4.f9889n     // Catch: all -> 0x005b
            androidx.work.impl.b.s r0 = r0.mo34846d()     // Catch: all -> 0x005b
            java.util.List r0 = r0.mo34730b()     // Catch: all -> 0x005b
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
            android.content.Context r0 = r4.f9877b     // Catch: all -> 0x005b
            java.lang.Class<androidx.work.impl.background.systemalarm.RescheduleReceiver> r2 = androidx.work.impl.background.systemalarm.RescheduleReceiver.class
            androidx.work.impl.utils.PackageManagerHelper.m34470a(r0, r2, r1)     // Catch: all -> 0x005b
        L_0x0025:
            if (r5 == 0) goto L_0x0030
            androidx.work.impl.b.s r0 = r4.f9890o     // Catch: all -> 0x005b
            java.lang.String r1 = r4.f9883h     // Catch: all -> 0x005b
            r2 = -1
            r0.mo34726b(r1, r2)     // Catch: all -> 0x005b
        L_0x0030:
            androidx.work.impl.b.r r0 = r4.f9878c     // Catch: all -> 0x005b
            if (r0 == 0) goto L_0x0047
            androidx.work.ListenableWorker r0 = r4.f9879d     // Catch: all -> 0x005b
            if (r0 == 0) goto L_0x0047
            androidx.work.ListenableWorker r0 = r4.f9879d     // Catch: all -> 0x005b
            boolean r0 = r0.mo34428o()     // Catch: all -> 0x005b
            if (r0 == 0) goto L_0x0047
            androidx.work.impl.foreground.a r0 = r4.f9888m     // Catch: all -> 0x005b
            java.lang.String r1 = r4.f9883h     // Catch: all -> 0x005b
            r0.mo34609e(r1)     // Catch: all -> 0x005b
        L_0x0047:
            androidx.work.impl.WorkDatabase r0 = r4.f9889n     // Catch: all -> 0x005b
            r0.setTransactionSuccessful()     // Catch: all -> 0x005b
            androidx.work.impl.WorkDatabase r0 = r4.f9889n
            r0.endTransaction()
            androidx.work.impl.utils.a.c<java.lang.Boolean> r0 = r4.f9881f
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            r0.mo34492a(r5)
            return
        L_0x005b:
            r5 = move-exception
            androidx.work.impl.WorkDatabase r0 = r4.f9889n
            r0.endTransaction()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkerWrapper.m34547a(boolean):void");
    }

    /* renamed from: a */
    private void m34550a(ListenableWorker.AbstractC1286a aVar) {
        if (aVar instanceof ListenableWorker.AbstractC1286a.C1289c) {
            Logger.m34419a().mo34414c(f9876a, String.format("Worker result SUCCESS for %s", this.f9894s), new Throwable[0]);
            if (this.f9878c.m34751a()) {
                m34538j();
            } else {
                m34537k();
            }
        } else if (aVar instanceof ListenableWorker.AbstractC1286a.C1288b) {
            Logger.m34419a().mo34414c(f9876a, String.format("Worker result RETRY for %s", this.f9894s), new Throwable[0]);
            m34539i();
        } else {
            Logger.m34419a().mo34414c(f9876a, String.format("Worker result FAILURE for %s", this.f9894s), new Throwable[0]);
            if (this.f9878c.m34751a()) {
                m34538j();
            } else {
                m34544d();
            }
        }
    }

    /* renamed from: h */
    private boolean m34540h() {
        this.f9889n.beginTransaction();
        try {
            boolean z = true;
            if (this.f9890o.mo34716f(this.f9883h) == WorkInfo.State.ENQUEUED) {
                this.f9890o.mo34738a(WorkInfo.State.RUNNING, this.f9883h);
                this.f9890o.mo34720d(this.f9883h);
            } else {
                z = false;
            }
            this.f9889n.setTransactionSuccessful();
            return z;
        } finally {
            this.f9889n.endTransaction();
        }
    }

    @VisibleForTesting
    /* renamed from: d */
    void m34544d() {
        this.f9889n.beginTransaction();
        try {
            m34549a(this.f9883h);
            this.f9890o.mo34732a(this.f9883h, ((ListenableWorker.AbstractC1286a.C1287a) this.f9880e).m34985d());
            this.f9889n.setTransactionSuccessful();
        } finally {
            this.f9889n.endTransaction();
            m34547a(false);
        }
    }

    /* renamed from: a */
    private void m34549a(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f9890o.mo34716f(str2) != WorkInfo.State.CANCELLED) {
                this.f9890o.mo34738a(WorkInfo.State.FAILED, str2);
            }
            linkedList.addAll(this.f9891p.mo34782c(str2));
        }
    }

    /* renamed from: i */
    private void m34539i() {
        this.f9889n.beginTransaction();
        try {
            this.f9890o.mo34738a(WorkInfo.State.ENQUEUED, this.f9883h);
            this.f9890o.mo34733a(this.f9883h, System.currentTimeMillis());
            this.f9890o.mo34726b(this.f9883h, -1L);
            this.f9889n.setTransactionSuccessful();
        } finally {
            this.f9889n.endTransaction();
            m34547a(true);
        }
    }

    /* renamed from: j */
    private void m34538j() {
        this.f9889n.beginTransaction();
        try {
            this.f9890o.mo34733a(this.f9883h, System.currentTimeMillis());
            this.f9890o.mo34738a(WorkInfo.State.ENQUEUED, this.f9883h);
            this.f9890o.mo34718e(this.f9883h);
            this.f9890o.mo34726b(this.f9883h, -1L);
            this.f9889n.setTransactionSuccessful();
        } finally {
            this.f9889n.endTransaction();
            m34547a(false);
        }
    }

    /* renamed from: k */
    private void m34537k() {
        this.f9889n.beginTransaction();
        try {
            this.f9890o.mo34738a(WorkInfo.State.SUCCEEDED, this.f9883h);
            this.f9890o.mo34732a(this.f9883h, ((ListenableWorker.AbstractC1286a.C1289c) this.f9880e).m34984d());
            long currentTimeMillis = System.currentTimeMillis();
            for (String str : this.f9891p.mo34782c(this.f9883h)) {
                if (this.f9890o.mo34716f(str) == WorkInfo.State.BLOCKED && this.f9891p.mo34784a(str)) {
                    Logger.m34419a().mo34414c(f9876a, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.f9890o.mo34738a(WorkInfo.State.ENQUEUED, str);
                    this.f9890o.mo34733a(str, currentTimeMillis);
                }
            }
            this.f9889n.setTransactionSuccessful();
        } finally {
            this.f9889n.endTransaction();
            m34547a(false);
        }
    }

    /* renamed from: a */
    private String m34548a(List<String> list) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.f9883h);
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

    /* compiled from: WorkerWrapper.java */
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: androidx.work.impl.k$a */
    /* loaded from: classes.dex */
    public static class C1374a {
        @NonNull

        /* renamed from: a */
        Context f9901a;
        @Nullable

        /* renamed from: b */
        ListenableWorker f9902b;
        @NonNull

        /* renamed from: c */
        ForegroundProcessor f9903c;
        @NonNull

        /* renamed from: d */
        AbstractC1391a f9904d;
        @NonNull

        /* renamed from: e */
        Configuration f9905e;
        @NonNull

        /* renamed from: f */
        WorkDatabase f9906f;
        @NonNull

        /* renamed from: g */
        String f9907g;

        /* renamed from: h */
        List<Scheduler> f9908h;
        @NonNull

        /* renamed from: i */
        WorkerParameters.C1295a f9909i = new WorkerParameters.C1295a();

        public C1374a(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1391a aVar2, @NonNull ForegroundProcessor aVar3, @NonNull WorkDatabase workDatabase, @NonNull String str) {
            this.f9901a = context.getApplicationContext();
            this.f9904d = aVar2;
            this.f9903c = aVar3;
            this.f9905e = aVar;
            this.f9906f = workDatabase;
            this.f9907g = str;
        }

        @NonNull
        /* renamed from: a */
        public C1374a m34533a(@NonNull List<Scheduler> list) {
            this.f9908h = list;
            return this;
        }

        @NonNull
        /* renamed from: a */
        public C1374a m34534a(@Nullable WorkerParameters.C1295a aVar) {
            if (aVar != null) {
                this.f9909i = aVar;
            }
            return this;
        }

        @NonNull
        @VisibleForTesting
        /* renamed from: a */
        public C1374a m34535a(@NonNull ListenableWorker listenableWorker) {
            this.f9902b = listenableWorker;
            return this;
        }

        /* renamed from: a */
        public WorkerWrapper m34536a() {
            return new WorkerWrapper(this);
        }
    }
}
