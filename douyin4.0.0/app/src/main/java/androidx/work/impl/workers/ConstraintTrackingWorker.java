package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.VisibleForTesting;
import androidx.work.ListenableWorker;
import androidx.work.Logger;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkManagerImpl;
import androidx.work.impl.p063a.WorkConstraintsCallback;
import androidx.work.impl.p063a.WorkConstraintsTracker;
import androidx.work.impl.p066b.WorkSpec;
import androidx.work.impl.utils.p068a.SettableFuture;
import androidx.work.impl.utils.p069b.AbstractC1391a;
import com.google.p177a.p178a.p179a.ListenableFuture;
import java.util.Collections;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements WorkConstraintsCallback {

    /* renamed from: a */
    public static final String f10035a = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME";

    /* renamed from: e */
    private static final String f10036e = Logger.m34417a("ConstraintTrkngWrkr");

    /* renamed from: b */
    final Object f10037b = new Object();

    /* renamed from: c */
    volatile boolean f10038c = false;

    /* renamed from: d */
    SettableFuture<ListenableWorker.AbstractC1286a> f10039d = SettableFuture.m34490e();

    /* renamed from: f */
    private WorkerParameters f10040f;
    @Nullable

    /* renamed from: g */
    private ListenableWorker f10041g;

    @Override // androidx.work.impl.p063a.WorkConstraintsCallback
    /* renamed from: a */
    public void mo34432a(@NonNull List<String> list) {
    }

    public ConstraintTrackingWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f10040f = workerParameters;
    }

    @Override // androidx.work.ListenableWorker
    @NonNull
    /* renamed from: i */
    public ListenableFuture<ListenableWorker.AbstractC1286a> mo34430i() {
        m34992p().execute(new Runnable() { // from class: androidx.work.impl.workers.ConstraintTrackingWorker.1
            @Override // java.lang.Runnable
            public void run() {
                ConstraintTrackingWorker.this.m34426s();
            }
        });
        return this.f10039d;
    }

    /* renamed from: s */
    void m34426s() {
        String g = m35002c().m34887g(f10035a);
        if (TextUtils.isEmpty(g)) {
            Logger.m34419a().mo34412e(f10036e, "No worker to delegate to.", new Throwable[0]);
            m34425t();
            return;
        }
        this.f10041g = m34991r().m34332b(m35006a(), g, this.f10040f);
        if (this.f10041g == null) {
            Logger.m34419a().mo34415b(f10036e, "No worker to delegate to.", new Throwable[0]);
            m34425t();
            return;
        }
        WorkSpec b = m34423v().mo34846d().mo34727b(m35003b().toString());
        if (b == null) {
            m34425t();
            return;
        }
        WorkConstraintsTracker dVar = new WorkConstraintsTracker(m35006a(), mo34427q(), this);
        dVar.m34789a((Iterable<WorkSpec>) Collections.singletonList(b));
        if (dVar.m34788a(m35003b().toString())) {
            Logger.m34419a().mo34415b(f10036e, String.format("Constraints met for delegate %s", g), new Throwable[0]);
            try {
                final ListenableFuture<ListenableWorker.AbstractC1286a> i = this.f10041g.mo34430i();
                i.mo26392a(new Runnable() { // from class: androidx.work.impl.workers.ConstraintTrackingWorker.2
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (ConstraintTrackingWorker.this.f10037b) {
                            if (ConstraintTrackingWorker.this.f10038c) {
                                ConstraintTrackingWorker.this.m34424u();
                            } else {
                                ConstraintTrackingWorker.this.f10039d.mo34493a(i);
                            }
                        }
                    }
                }, m34992p());
            } catch (Throwable th) {
                Logger.m34419a().mo34415b(f10036e, String.format("Delegated worker %s threw exception in startWork.", g), th);
                synchronized (this.f10037b) {
                    if (this.f10038c) {
                        Logger.m34419a().mo34415b(f10036e, "Constraints were unmet, Retrying.", new Throwable[0]);
                        m34424u();
                    } else {
                        m34425t();
                    }
                }
            }
        } else {
            Logger.m34419a().mo34415b(f10036e, String.format("Constraints not met for delegate %s. Requesting retry.", g), new Throwable[0]);
            m34424u();
        }
    }

    /* renamed from: t */
    void m34425t() {
        this.f10039d.mo34492a((SettableFuture<ListenableWorker.AbstractC1286a>) ListenableWorker.AbstractC1286a.m34986c());
    }

    /* renamed from: u */
    void m34424u() {
        this.f10039d.mo34492a((SettableFuture<ListenableWorker.AbstractC1286a>) ListenableWorker.AbstractC1286a.m34988b());
    }

    @Override // androidx.work.ListenableWorker
    /* renamed from: l */
    public void mo34429l() {
        super.mo34429l();
        ListenableWorker listenableWorker = this.f10041g;
        if (listenableWorker != null) {
            listenableWorker.m34995k();
        }
    }

    @Override // androidx.work.ListenableWorker
    /* renamed from: o */
    public boolean mo34428o() {
        ListenableWorker listenableWorker = this.f10041g;
        return listenableWorker != null && listenableWorker.mo34428o();
    }

    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    /* renamed from: v */
    public WorkDatabase m34423v() {
        return WorkManagerImpl.m34569b(m35006a()).m34562h();
    }

    @Override // androidx.work.ListenableWorker
    @NonNull
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    /* renamed from: q */
    public AbstractC1391a mo34427q() {
        return WorkManagerImpl.m34569b(m35006a()).m34556l();
    }

    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    /* renamed from: w */
    public ListenableWorker m34422w() {
        return this.f10041g;
    }

    @Override // androidx.work.impl.p063a.WorkConstraintsCallback
    /* renamed from: b */
    public void mo34431b(@NonNull List<String> list) {
        Logger.m34419a().mo34415b(f10036e, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f10037b) {
            this.f10038c = true;
        }
    }
}
