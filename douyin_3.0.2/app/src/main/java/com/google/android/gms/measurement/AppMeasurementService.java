package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.measurement.internal.AbstractC3722iu;
import com.google.android.gms.measurement.internal.C3718iq;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class AppMeasurementService extends Service implements AbstractC3722iu {

    /* renamed from: a */
    private C3718iq<AppMeasurementService> f20621a;

    /* renamed from: a */
    private final C3718iq<AppMeasurementService> m16577a() {
        if (this.f20621a == null) {
            this.f20621a = new C3718iq<>(this);
        }
        return this.f20621a;
    }

    @Override // android.app.Service
    @MainThread
    public final void onCreate() {
        super.onCreate();
        m16577a().m16068a();
    }

    @Override // android.app.Service
    @MainThread
    public final void onDestroy() {
        m16577a().m16061b();
        super.onDestroy();
    }

    @Override // android.app.Service
    @MainThread
    public final int onStartCommand(Intent intent, int i, int i2) {
        return m16577a().m16064a(intent, i, i2);
    }

    @Override // android.app.Service
    @MainThread
    public final IBinder onBind(Intent intent) {
        return m16577a().m16065a(intent);
    }

    @Override // android.app.Service
    @MainThread
    public final boolean onUnbind(Intent intent) {
        return m16577a().m16060b(intent);
    }

    @Override // android.app.Service
    @MainThread
    public final void onRebind(Intent intent) {
        m16577a().m16058c(intent);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3722iu
    /* renamed from: a */
    public final boolean mo16047a(int i) {
        return stopSelfResult(i);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3722iu
    /* renamed from: a */
    public final void mo16046a(JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3722iu
    /* renamed from: a */
    public final void mo16045a(Intent intent) {
        AppMeasurementReceiver.m33521a(intent);
    }
}
