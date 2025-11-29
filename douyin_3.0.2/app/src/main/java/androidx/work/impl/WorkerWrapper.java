package androidx.work.impl;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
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
import androidx.work.impl.p064b.DependencyDao;
import androidx.work.impl.p064b.WorkSpec;
import androidx.work.impl.p064b.WorkSpecDao;
import androidx.work.impl.p064b.WorkTagDao;
import androidx.work.impl.utils.p066a.SettableFuture;
import androidx.work.impl.utils.p067b.AbstractC1201a;
import com.google.p157a.p158a.p159a.ListenableFuture;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* renamed from: androidx.work.impl.j */
/* loaded from: classes.dex */
public class WorkerWrapper implements Runnable {

    /* renamed from: a */
    static final String f8399a = Logger.m30898a("WorkerWrapper");

    /* renamed from: b */
    WorkSpec f8400b;

    /* renamed from: c */
    ListenableWorker f8401c;

    /* renamed from: f */
    private Context f8404f;

    /* renamed from: g */
    private String f8405g;

    /* renamed from: h */
    private List<Scheduler> f8406h;

    /* renamed from: i */
    private WorkerParameters.C1112a f8407i;

    /* renamed from: j */
    private Configuration f8408j;

    /* renamed from: k */
    private AbstractC1201a f8409k;

    /* renamed from: l */
    private WorkDatabase f8410l;

    /* renamed from: m */
    private WorkSpecDao f8411m;

    /* renamed from: n */
    private DependencyDao f8412n;

    /* renamed from: o */
    private WorkTagDao f8413o;

    /* renamed from: p */
    private List<String> f8414p;

    /* renamed from: q */
    private String f8415q;

    /* renamed from: s */
    private volatile boolean f8417s;
    @NonNull

    /* renamed from: d */
    ListenableWorker.AbstractC1103a f8402d = ListenableWorker.AbstractC1103a.m31002c();
    @NonNull

    /* renamed from: r */
    private SettableFuture<Boolean> f8416r = SettableFuture.m30579e();
    @Nullable

    /* renamed from: e */
    ListenableFuture<ListenableWorker.AbstractC1103a> f8403e = null;

    WorkerWrapper(C1184a aVar) {
        this.f8404f = aVar.f8423a;
        this.f8409k = aVar.f8425c;
        this.f8405g = aVar.f8428f;
        this.f8406h = aVar.f8429g;
        this.f8407i = aVar.f8430h;
        this.f8401c = aVar.f8424b;
        this.f8408j = aVar.f8426d;
        this.f8410l = aVar.f8427e;
        this.f8411m = this.f8410l.mo30872d();
        this.f8412n = this.f8410l.mo30870e();
        this.f8413o = this.f8410l.mo30868f();
    }

    @NonNull
    /* renamed from: a */
    public ListenableFuture<Boolean> m30640a() {
        return this.f8416r;
    }

    @Override // java.lang.Runnable
    @WorkerThread
    public void run() {
        this.f8414p = this.f8413o.mo30755b(this.f8405g);
        this.f8415q = m30637a(this.f8414p);
        m30632d();
    }

    /* renamed from: d */
    private void m30632d() {
        Data dVar;
        if (!m30630f()) {
            this.f8410l.beginTransaction();
            try {
                this.f8400b = this.f8411m.mo30781b(this.f8405g);
                if (this.f8400b == null) {
                    Logger.m30900a().mo30893e(f8399a, String.format("Didn't find WorkSpec for id %s", this.f8405g), new Throwable[0]);
                    m30634b(false);
                } else if (this.f8400b.f8173c != WorkInfo.State.ENQUEUED) {
                    m30631e();
                    this.f8410l.setTransactionSuccessful();
                    Logger.m30900a().mo30896b(f8399a, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f8400b.f8174d), new Throwable[0]);
                } else {
                    if (this.f8400b.m30802a() || this.f8400b.m30799b()) {
                        long currentTimeMillis = System.currentTimeMillis();
                        if (!(Build.VERSION.SDK_INT < 23 && this.f8400b.f8179i != this.f8400b.f8180j && this.f8400b.f8185o == 0) && currentTimeMillis < this.f8400b.m30797c()) {
                            Logger.m30900a().mo30896b(f8399a, String.format("Delaying execution for %s because it is being executed before schedule.", this.f8400b.f8174d), new Throwable[0]);
                            m30634b(true);
                            return;
                        }
                    }
                    this.f8410l.setTransactionSuccessful();
                    this.f8410l.endTransaction();
                    if (this.f8400b.m30802a()) {
                        dVar = this.f8400b.f8176f;
                    } else {
                        InputMerger a = InputMerger.m30902a(this.f8400b.f8175e);
                        if (a == null) {
                            Logger.m30900a().mo30893e(f8399a, String.format("Could not create Input Merger %s", this.f8400b.f8175e), new Throwable[0]);
                            m30633c();
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(this.f8400b.f8176f);
                        arrayList.addAll(this.f8411m.mo30764l(this.f8405g));
                        dVar = a.mo30901a(arrayList);
                    }
                    WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f8405g), dVar, this.f8414p, this.f8407i, this.f8400b.f8182l, this.f8408j.m30985a(), this.f8409k, this.f8408j.m30984b());
                    if (this.f8401c == null) {
                        this.f8401c = this.f8408j.m30984b().m30475b(this.f8404f, this.f8400b.f8174d, workerParameters);
                    }
                    ListenableWorker listenableWorker = this.f8401c;
                    if (listenableWorker == null) {
                        Logger.m30900a().mo30893e(f8399a, String.format("Could not create Worker %s", this.f8400b.f8174d), new Throwable[0]);
                        m30633c();
                    } else if (listenableWorker.m31011m()) {
                        Logger.m30900a().mo30893e(f8399a, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f8400b.f8174d), new Throwable[0]);
                        m30633c();
                    } else {
                        this.f8401c.m31010n();
                        if (!m30629g()) {
                            m30631e();
                        } else if (!m30630f()) {
                            final SettableFuture e = SettableFuture.m30579e();
                            this.f8409k.mo30570a().execute(new Runnable() { // from class: androidx.work.impl.j.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    try {
                                        Logger.m30900a().mo30896b(WorkerWrapper.f8399a, String.format("Starting work for %s", WorkerWrapper.this.f8400b.f8174d), new Throwable[0]);
                                        WorkerWrapper.this.f8403e = WorkerWrapper.this.f8401c.mo30532i();
                                        e.mo30582a((ListenableFuture) WorkerWrapper.this.f8403e);
                                    } catch (Throwable th) {
                                        e.mo30580a(th);
                                    }
                                }
                            });
                            final String str = this.f8415q;
                            e.mo23807a(new Runnable() { // from class: androidx.work.impl.j.2
                                @Override // java.lang.Runnable
                                @SuppressLint({"SyntheticAccessor"})
                                public void run() {
                                    Throwable e2;
                                    try {
                                        try {
                                            ListenableWorker.AbstractC1103a aVar = (ListenableWorker.AbstractC1103a) e.get();
                                            if (aVar == null) {
                                                Logger.m30900a().mo30893e(WorkerWrapper.f8399a, String.format("%s returned a null result. Treating it as a failure.", WorkerWrapper.this.f8400b.f8174d), new Throwable[0]);
                                            } else {
                                                Logger.m30900a().mo30896b(WorkerWrapper.f8399a, String.format("%s returned a %s result.", WorkerWrapper.this.f8400b.f8174d, aVar), new Throwable[0]);
                                                WorkerWrapper.this.f8402d = aVar;
                                            }
                                        } catch (InterruptedException e3) {
                                            e2 = e3;
                                            Logger.m30900a().mo30893e(WorkerWrapper.f8399a, String.format("%s failed because it threw an exception/error", str), e2);
                                        } catch (CancellationException e4) {
                                            Logger.m30900a().mo30895c(WorkerWrapper.f8399a, String.format("%s was cancelled", str), e4);
                                        } catch (ExecutionException e5) {
                                            e2 = e5;
                                            Logger.m30900a().mo30893e(WorkerWrapper.f8399a, String.format("%s failed because it threw an exception/error", str), e2);
                                        }
                                    } finally {
                                        WorkerWrapper.this.m30635b();
                                    }
                                }
                            }, this.f8409k.mo30566c());
                        }
                    }
                }
            } finally {
                this.f8410l.endTransaction();
            }
        }
    }

    /* renamed from: b */
    void m30635b() {
        m30625k();
        boolean z = false;
        if (!m30630f()) {
            try {
                this.f8410l.beginTransaction();
                WorkInfo.State f = this.f8411m.mo30770f(this.f8405g);
                if (f == null) {
                    m30634b(false);
                    z = true;
                } else if (f == WorkInfo.State.RUNNING) {
                    m30639a(this.f8402d);
                    z = this.f8411m.mo30770f(this.f8405g).isFinished();
                } else if (!f.isFinished()) {
                    m30628h();
                }
                this.f8410l.setTransactionSuccessful();
            } finally {
                this.f8410l.endTransaction();
            }
        }
        List<Scheduler> list = this.f8406h;
        if (list != null) {
            if (z) {
                for (Scheduler dVar : list) {
                    dVar.mo30682a(this.f8405g);
                }
            }
            Schedulers.m30678a(this.f8408j, this.f8410l, this.f8406h);
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* renamed from: a */
    public void m30636a(boolean z) {
        this.f8417s = true;
        m30630f();
        ListenableFuture<ListenableWorker.AbstractC1103a> aVar = this.f8403e;
        if (aVar != null) {
            aVar.cancel(true);
        }
        ListenableWorker listenableWorker = this.f8401c;
        if (listenableWorker != null) {
            listenableWorker.m31012k();
        }
    }

    /* renamed from: e */
    private void m30631e() {
        WorkInfo.State f = this.f8411m.mo30770f(this.f8405g);
        if (f == WorkInfo.State.RUNNING) {
            Logger.m30900a().mo30896b(f8399a, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f8405g), new Throwable[0]);
            m30634b(true);
            return;
        }
        Logger.m30900a().mo30896b(f8399a, String.format("Status for %s is %s; not doing any work", this.f8405g, f), new Throwable[0]);
        m30634b(false);
    }

    /* renamed from: f */
    private boolean m30630f() {
        if (!this.f8417s) {
            return false;
        }
        Logger.m30900a().mo30896b(f8399a, String.format("Work interrupted for %s", this.f8415q), new Throwable[0]);
        WorkInfo.State f = this.f8411m.mo30770f(this.f8405g);
        if (f == null) {
            m30634b(false);
        } else {
            m30634b(!f.isFinished());
        }
        return true;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x001e A[Catch: all -> 0x0039, TryCatch #0 {all -> 0x0039, blocks: (B:2:0x0000, B:4:0x0012, B:10:0x001e, B:11:0x0025), top: B:17:0x0000 }] */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m30634b(boolean r4) {
        /*
            r3 = this;
            androidx.work.impl.WorkDatabase r0 = r3.f8410l     // Catch: all -> 0x0039
            r0.beginTransaction()     // Catch: all -> 0x0039
            androidx.work.impl.WorkDatabase r0 = r3.f8410l     // Catch: all -> 0x0039
            androidx.work.impl.b.k r0 = r0.mo30872d()     // Catch: all -> 0x0039
            java.util.List r0 = r0.mo30782b()     // Catch: all -> 0x0039
            r1 = 0
            if (r0 == 0) goto L_0x001b
            boolean r0 = r0.isEmpty()     // Catch: all -> 0x0039
            if (r0 == 0) goto L_0x0019
            goto L_0x001b
        L_0x0019:
            r0 = 0
            goto L_0x001c
        L_0x001b:
            r0 = 1
        L_0x001c:
            if (r0 == 0) goto L_0x0025
            android.content.Context r0 = r3.f8404f     // Catch: all -> 0x0039
            java.lang.Class<androidx.work.impl.background.systemalarm.RescheduleReceiver> r2 = androidx.work.impl.background.systemalarm.RescheduleReceiver.class
            androidx.work.impl.utils.PackageManagerHelper.m30557a(r0, r2, r1)     // Catch: all -> 0x0039
        L_0x0025:
            androidx.work.impl.WorkDatabase r0 = r3.f8410l     // Catch: all -> 0x0039
            r0.setTransactionSuccessful()     // Catch: all -> 0x0039
            androidx.work.impl.WorkDatabase r0 = r3.f8410l
            r0.endTransaction()
            androidx.work.impl.utils.a.c<java.lang.Boolean> r0 = r3.f8416r
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r4)
            r0.mo30581a(r4)
            return
        L_0x0039:
            r4 = move-exception
            androidx.work.impl.WorkDatabase r0 = r3.f8410l
            r0.endTransaction()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.impl.WorkerWrapper.m30634b(boolean):void");
    }

    /* renamed from: a */
    private void m30639a(ListenableWorker.AbstractC1103a aVar) {
        if (aVar instanceof ListenableWorker.AbstractC1103a.C1106c) {
            Logger.m30900a().mo30895c(f8399a, String.format("Worker result SUCCESS for %s", this.f8415q), new Throwable[0]);
            if (this.f8400b.m30802a()) {
                m30627i();
            } else {
                m30626j();
            }
        } else if (aVar instanceof ListenableWorker.AbstractC1103a.C1105b) {
            Logger.m30900a().mo30895c(f8399a, String.format("Worker result RETRY for %s", this.f8415q), new Throwable[0]);
            m30628h();
        } else {
            Logger.m30900a().mo30895c(f8399a, String.format("Worker result FAILURE for %s", this.f8415q), new Throwable[0]);
            if (this.f8400b.m30802a()) {
                m30627i();
            } else {
                m30633c();
            }
        }
    }

    /* renamed from: g */
    private boolean m30629g() {
        this.f8410l.beginTransaction();
        try {
            boolean z = true;
            if (this.f8411m.mo30770f(this.f8405g) == WorkInfo.State.ENQUEUED) {
                this.f8411m.mo30790a(WorkInfo.State.RUNNING, this.f8405g);
                this.f8411m.mo30774d(this.f8405g);
            } else {
                z = false;
            }
            this.f8410l.setTransactionSuccessful();
            return z;
        } finally {
            this.f8410l.endTransaction();
        }
    }

    @VisibleForTesting
    /* renamed from: c */
    void m30633c() {
        this.f8410l.beginTransaction();
        try {
            m30638a(this.f8405g);
            this.f8411m.mo30784a(this.f8405g, ((ListenableWorker.AbstractC1103a.C1104a) this.f8402d).m31001d());
            this.f8410l.setTransactionSuccessful();
        } finally {
            this.f8410l.endTransaction();
            m30634b(false);
        }
    }

    /* renamed from: a */
    private void m30638a(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f8411m.mo30770f(str2) != WorkInfo.State.CANCELLED) {
                this.f8411m.mo30790a(WorkInfo.State.FAILED, str2);
            }
            linkedList.addAll(this.f8412n.mo30812c(str2));
        }
    }

    /* renamed from: h */
    private void m30628h() {
        this.f8410l.beginTransaction();
        try {
            this.f8411m.mo30790a(WorkInfo.State.ENQUEUED, this.f8405g);
            this.f8411m.mo30785a(this.f8405g, System.currentTimeMillis());
            if (Build.VERSION.SDK_INT < 23) {
                this.f8411m.mo30780b(this.f8405g, -1L);
            }
            this.f8410l.setTransactionSuccessful();
        } finally {
            this.f8410l.endTransaction();
            m30634b(true);
        }
    }

    /* renamed from: i */
    private void m30627i() {
        this.f8410l.beginTransaction();
        try {
            this.f8411m.mo30785a(this.f8405g, System.currentTimeMillis());
            this.f8411m.mo30790a(WorkInfo.State.ENQUEUED, this.f8405g);
            this.f8411m.mo30772e(this.f8405g);
            if (Build.VERSION.SDK_INT < 23) {
                this.f8411m.mo30780b(this.f8405g, -1L);
            }
            this.f8410l.setTransactionSuccessful();
        } finally {
            this.f8410l.endTransaction();
            m30634b(false);
        }
    }

    /* renamed from: j */
    private void m30626j() {
        this.f8410l.beginTransaction();
        try {
            this.f8411m.mo30790a(WorkInfo.State.SUCCEEDED, this.f8405g);
            this.f8411m.mo30784a(this.f8405g, ((ListenableWorker.AbstractC1103a.C1106c) this.f8402d).m31000d());
            long currentTimeMillis = System.currentTimeMillis();
            for (String str : this.f8412n.mo30812c(this.f8405g)) {
                if (this.f8411m.mo30770f(str) == WorkInfo.State.BLOCKED && this.f8412n.mo30814a(str)) {
                    Logger.m30900a().mo30895c(f8399a, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.f8411m.mo30790a(WorkInfo.State.ENQUEUED, str);
                    this.f8411m.mo30785a(str, currentTimeMillis);
                }
            }
            this.f8410l.setTransactionSuccessful();
        } finally {
            this.f8410l.endTransaction();
            m30634b(false);
        }
    }

    /* renamed from: k */
    private void m30625k() {
        if (this.f8409k.mo30568b() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be executed on the Background executor thread.");
        }
    }

    /* renamed from: a */
    private String m30637a(List<String> list) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.f8405g);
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
    /* renamed from: androidx.work.impl.j$a */
    /* loaded from: classes.dex */
    public static class C1184a {
        @NonNull

        /* renamed from: a */
        Context f8423a;
        @Nullable

        /* renamed from: b */
        ListenableWorker f8424b;
        @NonNull

        /* renamed from: c */
        AbstractC1201a f8425c;
        @NonNull

        /* renamed from: d */
        Configuration f8426d;
        @NonNull

        /* renamed from: e */
        WorkDatabase f8427e;
        @NonNull

        /* renamed from: f */
        String f8428f;

        /* renamed from: g */
        List<Scheduler> f8429g;
        @NonNull

        /* renamed from: h */
        WorkerParameters.C1112a f8430h = new WorkerParameters.C1112a();

        public C1184a(@NonNull Context context, @NonNull Configuration aVar, @NonNull AbstractC1201a aVar2, @NonNull WorkDatabase workDatabase, @NonNull String str) {
            this.f8423a = context.getApplicationContext();
            this.f8425c = aVar2;
            this.f8426d = aVar;
            this.f8427e = workDatabase;
            this.f8428f = str;
        }

        /* renamed from: a */
        public C1184a m30621a(List<Scheduler> list) {
            this.f8429g = list;
            return this;
        }

        /* renamed from: a */
        public C1184a m30622a(WorkerParameters.C1112a aVar) {
            if (aVar != null) {
                this.f8430h = aVar;
            }
            return this;
        }

        @VisibleForTesting
        /* renamed from: a */
        public C1184a m30623a(ListenableWorker listenableWorker) {
            this.f8424b = listenableWorker;
            return this;
        }

        /* renamed from: a */
        public WorkerWrapper m30624a() {
            return new WorkerWrapper(this);
        }
    }
}
