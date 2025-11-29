package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import java.util.Objects;
import tencent.p558r7.AbstractC4846g9;
import tencent.p558r7.C4858h9;
import tencent.p558r7.C4859ha;
import tencent.p558r7.C4866i5;
import tencent.p558r7.C5068z3;
import tencent.p558r7.RunnableC4834f9;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
@TargetApi(24)
/* loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements AbstractC4846g9 {

    /* renamed from: a */
    public C4858h9 f1932a;

    @Override // tencent.p558r7.AbstractC4846g9
    /* renamed from: a */
    public final void mo4236a(Intent intent) {
    }

    @Override // tencent.p558r7.AbstractC4846g9
    /* renamed from: b */
    public final boolean mo4235b(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // tencent.p558r7.AbstractC4846g9
    @TargetApi(24)
    /* renamed from: c */
    public final void mo4234c(JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }

    /* renamed from: d */
    public final C4858h9 m11902d() {
        if (this.f1932a == null) {
            this.f1932a = new C4858h9(this);
        }
        return this.f1932a;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        C4866i5.m4157u(m11902d().f18897a, null, null).mo4174d().f19586n.m3909a("Local AppMeasurementService is starting up");
    }

    @Override // android.app.Service
    public void onDestroy() {
        C4866i5.m4157u(m11902d().f18897a, null, null).mo4174d().f19586n.m3909a("Local AppMeasurementService is shutting down");
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        m11902d().m4232a(intent);
    }

    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        final C4858h9 d = m11902d();
        final C5068z3 d2 = C4866i5.m4157u(d.f18897a, null, null).mo4174d();
        String string = jobParameters.getExtras().getString("action");
        d2.f19586n.m3908b("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        Runnable e9Var = new Runnable() { // from class: tencent.r7.e9
            @Override // java.lang.Runnable
            public final void run() {
                C4858h9 h9Var = C4858h9.this;
                C5068z3 z3Var = d2;
                JobParameters jobParameters2 = jobParameters;
                Objects.requireNonNull(h9Var);
                z3Var.f19586n.m3909a("AppMeasurementJobService processed last upload request.");
                ((AbstractC4846g9) h9Var.f18897a).mo4234c(jobParameters2, false);
            }
        };
        C4859ha O = C4859ha.m4215O(d.f18897a);
        O.mo4177a().m4262r(new RunnableC4834f9(O, e9Var));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        m11902d().m4231b(intent);
        return true;
    }
}
