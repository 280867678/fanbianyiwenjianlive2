package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.measurement.internal.AbstractC4085iu;
import com.google.android.gms.measurement.internal.C4081iq;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class AppMeasurementService extends Service implements AbstractC4085iu {

    /* renamed from: a */
    private C4081iq<AppMeasurementService> f22647a;

    /* renamed from: a */
    private final C4081iq<AppMeasurementService> m19162a() {
        if (this.f22647a == null) {
            this.f22647a = new C4081iq<>(this);
        }
        return this.f22647a;
    }

    @Override // android.app.Service
    @MainThread
    public final void onCreate() {
        super.onCreate();
        m19162a().m18653a();
    }

    @Override // android.app.Service
    @MainThread
    public final void onDestroy() {
        m19162a().m18646b();
        super.onDestroy();
    }

    @Override // android.app.Service
    @MainThread
    public final int onStartCommand(Intent intent, int i, int i2) {
        return m19162a().m18649a(intent, i, i2);
    }

    @Override // android.app.Service
    @MainThread
    public final IBinder onBind(Intent intent) {
        return m19162a().m18650a(intent);
    }

    @Override // android.app.Service
    @MainThread
    public final boolean onUnbind(Intent intent) {
        return m19162a().m18645b(intent);
    }

    @Override // android.app.Service
    @MainThread
    public final void onRebind(Intent intent) {
        m19162a().m18643c(intent);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4085iu
    /* renamed from: a */
    public final boolean mo18632a(int i) {
        return stopSelfResult(i);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4085iu
    /* renamed from: a */
    public final void mo18631a(JobParameters jobParameters, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4085iu
    /* renamed from: a */
    public final void mo18630a(Intent intent) {
        AppMeasurementReceiver.m37202a(intent);
    }
}
