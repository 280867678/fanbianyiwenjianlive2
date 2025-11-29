package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.internal.measurement.zzv;
import com.google.android.gms.measurement.internal.u8;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class q8<T extends Context & u8> {

    /* renamed from: a  reason: collision with root package name */
    private final T f6615a;

    public q8(T t) {
        a0.a(t);
        this.f6615a = t;
    }

    @MainThread
    public final void a() {
        b5 a2 = b5.a(this.f6615a, (zzv) null);
        w3 b2 = a2.b();
        a2.q();
        b2.C().a("Local AppMeasurementService is starting up");
    }

    @MainThread
    public final void b() {
        b5 a2 = b5.a(this.f6615a, (zzv) null);
        w3 b2 = a2.b();
        a2.q();
        b2.C().a("Local AppMeasurementService is shutting down");
    }

    @MainThread
    public final void c(Intent intent) {
        if (intent == null) {
            c().u().a("onRebind called with null intent");
            return;
        }
        c().C().a("onRebind called. action", intent.getAction());
    }

    private final w3 c() {
        return b5.a(this.f6615a, (zzv) null).b();
    }

    @MainThread
    public final int a(final Intent intent, int i, final int i2) {
        b5 a2 = b5.a(this.f6615a, (zzv) null);
        final w3 b2 = a2.b();
        if (intent == null) {
            b2.x().a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        a2.q();
        b2.C().a("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            a(new Runnable(this, i2, b2, intent) { // from class: com.google.android.gms.measurement.internal.p8
                private final q8 o0;
                private final int p0;
                private final w3 q0;
                private final Intent r0;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.o0 = this;
                    this.p0 = i2;
                    this.q0 = b2;
                    this.r0 = intent;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.o0.a(this.p0, this.q0, this.r0);
                }
            });
        }
        return 2;
    }

    @MainThread
    public final boolean b(Intent intent) {
        if (intent == null) {
            c().u().a("onUnbind called with null intent");
            return true;
        }
        c().C().a("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    private final void a(Runnable runnable) {
        l9 a2 = l9.a(this.f6615a);
        a2.a().a(new r8(this, a2, runnable));
    }

    @MainThread
    public final IBinder a(Intent intent) {
        if (intent == null) {
            c().u().a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new h5(l9.a(this.f6615a));
        }
        c().x().a("onBind received unknown action", action);
        return null;
    }

    @TargetApi(24)
    @MainThread
    public final boolean a(final JobParameters jobParameters) {
        b5 a2 = b5.a(this.f6615a, (zzv) null);
        final w3 b2 = a2.b();
        String string = jobParameters.getExtras().getString("action");
        a2.q();
        b2.C().a("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        a(new Runnable(this, b2, jobParameters) { // from class: com.google.android.gms.measurement.internal.s8
            private final q8 o0;
            private final w3 p0;
            private final JobParameters q0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.o0 = this;
                this.p0 = b2;
                this.q0 = jobParameters;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.o0.a(this.p0, this.q0);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(w3 w3Var, JobParameters jobParameters) {
        w3Var.C().a("AppMeasurementJobService processed last upload request.");
        this.f6615a.a(jobParameters, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(int i, w3 w3Var, Intent intent) {
        if (this.f6615a.zza(i)) {
            w3Var.C().a("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            c().C().a("Completed wakeful intent.");
            this.f6615a.a(intent);
        }
    }
}
