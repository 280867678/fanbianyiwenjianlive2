package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import androidx.annotation.MainThread;
import com.google.android.gms.measurement.internal.AbstractC3722iu;
import com.google.android.gms.measurement.internal.C3718iq;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
@TargetApi(24)
/* loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements AbstractC3722iu {

    /* renamed from: a */
    private C3718iq<AppMeasurementJobService> f20619a;

    /* renamed from: a */
    private final C3718iq<AppMeasurementJobService> m16578a() {
        if (this.f20619a == null) {
            this.f20619a = new C3718iq<>(this);
        }
        return this.f20619a;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3722iu
    /* renamed from: a */
    public final void mo16045a(Intent intent) {
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    @MainThread
    public final void onCreate() {
        super.onCreate();
        m16578a().m16068a();
    }

    @Override // android.app.Service
    @MainThread
    public final void onDestroy() {
        m16578a().m16061b();
        super.onDestroy();
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        return m16578a().m16066a(jobParameters);
    }

    @Override // android.app.Service
    @MainThread
    public final boolean onUnbind(Intent intent) {
        return m16578a().m16060b(intent);
    }

    @Override // android.app.Service
    @MainThread
    public final void onRebind(Intent intent) {
        m16578a().m16058c(intent);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3722iu
    /* renamed from: a */
    public final boolean mo16047a(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3722iu
    @TargetApi(24)
    /* renamed from: a */
    public final void mo16046a(JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }
}
