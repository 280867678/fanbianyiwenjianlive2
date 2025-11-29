package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import androidx.annotation.MainThread;
import com.google.android.gms.measurement.internal.AbstractC4085iu;
import com.google.android.gms.measurement.internal.C4081iq;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
@TargetApi(24)
/* loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements AbstractC4085iu {

    /* renamed from: a */
    private C4081iq<AppMeasurementJobService> f22645a;

    /* renamed from: a */
    private final C4081iq<AppMeasurementJobService> m19163a() {
        if (this.f22645a == null) {
            this.f22645a = new C4081iq<>(this);
        }
        return this.f22645a;
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4085iu
    /* renamed from: a */
    public final void mo18630a(Intent intent) {
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    @MainThread
    public final void onCreate() {
        super.onCreate();
        m19163a().m18653a();
    }

    @Override // android.app.Service
    @MainThread
    public final void onDestroy() {
        m19163a().m18646b();
        super.onDestroy();
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        return m19163a().m18651a(jobParameters);
    }

    @Override // android.app.Service
    @MainThread
    public final boolean onUnbind(Intent intent) {
        return m19163a().m18645b(intent);
    }

    @Override // android.app.Service
    @MainThread
    public final void onRebind(Intent intent) {
        m19163a().m18643c(intent);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4085iu
    /* renamed from: a */
    public final boolean mo18632a(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4085iu
    @TargetApi(24)
    /* renamed from: a */
    public final void mo18631a(JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }
}
