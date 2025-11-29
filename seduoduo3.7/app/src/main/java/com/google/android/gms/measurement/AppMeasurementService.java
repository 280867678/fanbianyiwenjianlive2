package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import androidx.legacy.content.WakefulBroadcastReceiver;
import com.google.android.gms.measurement.internal.zzju;
import com.google.android.gms.measurement.internal.zzjy;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class AppMeasurementService extends Service implements zzjy {

    /* renamed from: a */
    public zzju<AppMeasurementService> f21050a;

    /* renamed from: a */
    public final zzju<AppMeasurementService> m22859a() {
        if (this.f21050a == null) {
            this.f21050a = new zzju<>(this);
        }
        return this.f21050a;
    }

    @Override // android.app.Service
    @MainThread
    public final IBinder onBind(Intent intent) {
        return m22859a().m22190a(intent);
    }

    @Override // android.app.Service
    @MainThread
    public final void onCreate() {
        super.onCreate();
        m22859a().m22193a();
    }

    @Override // android.app.Service
    @MainThread
    public final void onDestroy() {
        m22859a().m22186b();
        super.onDestroy();
    }

    @Override // android.app.Service
    @MainThread
    public final void onRebind(Intent intent) {
        m22859a().m22183c(intent);
    }

    @Override // android.app.Service
    @MainThread
    public final int onStartCommand(Intent intent, int i, int i2) {
        return m22859a().m22189a(intent, i, i2);
    }

    @Override // android.app.Service
    @MainThread
    public final boolean onUnbind(Intent intent) {
        return m22859a().m22185b(intent);
    }

    @Override // com.google.android.gms.measurement.internal.zzjy
    /* renamed from: a */
    public final boolean mo22179a(int i) {
        return stopSelfResult(i);
    }

    @Override // com.google.android.gms.measurement.internal.zzjy
    /* renamed from: a */
    public final void mo22178a(JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.measurement.internal.zzjy
    /* renamed from: a */
    public final void mo22177a(Intent intent) {
        WakefulBroadcastReceiver.m38268a(intent);
    }
}
