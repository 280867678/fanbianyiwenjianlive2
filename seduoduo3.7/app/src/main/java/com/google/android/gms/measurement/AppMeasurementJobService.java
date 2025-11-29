package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import androidx.annotation.MainThread;
import com.google.android.gms.measurement.internal.zzju;
import com.google.android.gms.measurement.internal.zzjy;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
@TargetApi(24)
/* loaded from: classes.dex */
public final class AppMeasurementJobService extends JobService implements zzjy {

    /* renamed from: a */
    public zzju<AppMeasurementJobService> f21048a;

    /* renamed from: a */
    public final zzju<AppMeasurementJobService> m22860a() {
        if (this.f21048a == null) {
            this.f21048a = new zzju<>(this);
        }
        return this.f21048a;
    }

    @Override // com.google.android.gms.measurement.internal.zzjy
    /* renamed from: a */
    public final void mo22177a(Intent intent) {
    }

    @Override // android.app.Service
    @MainThread
    public final void onCreate() {
        super.onCreate();
        m22860a().m22193a();
    }

    @Override // android.app.Service
    @MainThread
    public final void onDestroy() {
        m22860a().m22186b();
        super.onDestroy();
    }

    @Override // android.app.Service
    @MainThread
    public final void onRebind(Intent intent) {
        m22860a().m22183c(intent);
    }

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        return m22860a().m22191a(jobParameters);
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return false;
    }

    @Override // android.app.Service
    @MainThread
    public final boolean onUnbind(Intent intent) {
        return m22860a().m22185b(intent);
    }

    @Override // com.google.android.gms.measurement.internal.zzjy
    /* renamed from: a */
    public final boolean mo22179a(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.measurement.internal.zzjy
    @TargetApi(24)
    /* renamed from: a */
    public final void mo22178a(JobParameters jobParameters, boolean z) {
        jobFinished(jobParameters, false);
    }
}
