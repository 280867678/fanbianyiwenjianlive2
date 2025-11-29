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
import androidx.work.impl.p061a.WorkConstraintsCallback;
import androidx.work.impl.p061a.WorkConstraintsTracker;
import androidx.work.impl.p064b.WorkSpec;
import androidx.work.impl.utils.p066a.SettableFuture;
import com.google.p157a.p158a.p159a.ListenableFuture;
import java.util.Collections;
import java.util.List;

@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
/* loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements WorkConstraintsCallback {

    /* renamed from: a */
    public static final String f8529a = "androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME";

    /* renamed from: e */
    private static final String f8530e = Logger.m30898a("ConstraintTrkngWrkr");

    /* renamed from: b */
    final Object f8531b = new Object();

    /* renamed from: c */
    volatile boolean f8532c = false;

    /* renamed from: d */
    SettableFuture<ListenableWorker.AbstractC1103a> f8533d = SettableFuture.m30579e();

    /* renamed from: f */
    private WorkerParameters f8534f;
    @Nullable

    /* renamed from: g */
    private ListenableWorker f8535g;

    @Override // androidx.work.impl.p061a.WorkConstraintsCallback
    /* renamed from: a */
    public void mo30534a(@NonNull List<String> list) {
    }

    public ConstraintTrackingWorker(@NonNull Context context, @NonNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f8534f = workerParameters;
    }

    @Override // androidx.work.ListenableWorker
    @NonNull
    /* renamed from: i */
    public ListenableFuture<ListenableWorker.AbstractC1103a> mo30532i() {
        m31009o().execute(new Runnable() { // from class: androidx.work.impl.workers.ConstraintTrackingWorker.1
            @Override // java.lang.Runnable
            public void run() {
                ConstraintTrackingWorker.this.m30530r();
            }
        });
        return this.f8533d;
    }

    /* renamed from: r */
    void m30530r() {
        String f = m31019c().m30920f(f8529a);
        if (TextUtils.isEmpty(f)) {
            Logger.m30900a().mo30893e(f8530e, "No worker to delegate to.", new Throwable[0]);
            m30529s();
            return;
        }
        this.f8535g = m31007q().m30475b(m31021a(), f, this.f8534f);
        if (this.f8535g == null) {
            Logger.m30900a().mo30896b(f8530e, "No worker to delegate to.", new Throwable[0]);
            m30529s();
            return;
        }
        WorkSpec b = m30527u().mo30872d().mo30781b(m31020b().toString());
        if (b == null) {
            m30529s();
            return;
        }
        WorkConstraintsTracker dVar = new WorkConstraintsTracker(m31021a(), this);
        dVar.m30821a(Collections.singletonList(b));
        if (dVar.m30822a(m31020b().toString())) {
            Logger.m30900a().mo30896b(f8530e, String.format("Constraints met for delegate %s", f), new Throwable[0]);
            try {
                final ListenableFuture<ListenableWorker.AbstractC1103a> i = this.f8535g.mo30532i();
                i.mo23807a(new Runnable() { // from class: androidx.work.impl.workers.ConstraintTrackingWorker.2
                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (ConstraintTrackingWorker.this.f8531b) {
                            if (ConstraintTrackingWorker.this.f8532c) {
                                ConstraintTrackingWorker.this.m30528t();
                            } else {
                                ConstraintTrackingWorker.this.f8533d.mo30582a(i);
                            }
                        }
                    }
                }, m31009o());
            } catch (Throwable th) {
                Logger.m30900a().mo30896b(f8530e, String.format("Delegated worker %s threw exception in startWork.", f), th);
                synchronized (this.f8531b) {
                    if (this.f8532c) {
                        Logger.m30900a().mo30896b(f8530e, "Constraints were unmet, Retrying.", new Throwable[0]);
                        m30528t();
                    } else {
                        m30529s();
                    }
                }
            }
        } else {
            Logger.m30900a().mo30896b(f8530e, String.format("Constraints not met for delegate %s. Requesting retry.", f), new Throwable[0]);
            m30528t();
        }
    }

    /* renamed from: s */
    void m30529s() {
        this.f8533d.mo30581a((SettableFuture<ListenableWorker.AbstractC1103a>) ListenableWorker.AbstractC1103a.m31002c());
    }

    /* renamed from: t */
    void m30528t() {
        this.f8533d.mo30581a((SettableFuture<ListenableWorker.AbstractC1103a>) ListenableWorker.AbstractC1103a.m31004b());
    }

    @Override // androidx.work.ListenableWorker
    /* renamed from: l */
    public void mo30531l() {
        super.mo30531l();
        ListenableWorker listenableWorker = this.f8535g;
        if (listenableWorker != null) {
            listenableWorker.m31012k();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    /* renamed from: u */
    public WorkDatabase m30527u() {
        return WorkManagerImpl.m30657f().m30654h();
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    @VisibleForTesting
    /* renamed from: v */
    public ListenableWorker m30526v() {
        return this.f8535g;
    }

    @Override // androidx.work.impl.p061a.WorkConstraintsCallback
    /* renamed from: b */
    public void mo30533b(@NonNull List<String> list) {
        Logger.m30900a().mo30896b(f8530e, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f8531b) {
            this.f8532c = true;
        }
    }
}
