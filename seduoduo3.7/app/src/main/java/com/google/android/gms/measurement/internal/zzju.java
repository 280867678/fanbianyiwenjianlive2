package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.measurement.internal.zzjy;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzju<T extends Context & zzjy> {

    /* renamed from: a */
    public final T f21860a;

    public zzju(T t) {
        Preconditions.m24858a(t);
        this.f21860a = t;
    }

    @MainThread
    /* renamed from: a */
    public final void m22193a() {
        zzgb.m22400a(this.f21860a, null, null).mo22086h().m22590A().m22567a("Local AppMeasurementService is starting up");
    }

    @MainThread
    /* renamed from: b */
    public final void m22186b() {
        zzgb.m22400a(this.f21860a, null, null).mo22086h().m22590A().m22567a("Local AppMeasurementService is shutting down");
    }

    @MainThread
    /* renamed from: c */
    public final void m22183c(Intent intent) {
        if (intent == null) {
            m22184c().m22576s().m22567a("onRebind called with null intent");
            return;
        }
        m22184c().m22590A().m22566a("onRebind called. action", intent.getAction());
    }

    /* renamed from: c */
    public final zzex m22184c() {
        return zzgb.m22400a(this.f21860a, null, null).mo22086h();
    }

    @MainThread
    /* renamed from: a */
    public final int m22189a(final Intent intent, int i, final int i2) {
        final zzex h = zzgb.m22400a(this.f21860a, null, null).mo22086h();
        if (intent == null) {
            h.m22573v().m22567a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        h.m22590A().m22565a("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            m22187a(new Runnable(this, i2, h, intent) { // from class: com.google.android.gms.measurement.internal.zzjx

                /* renamed from: a */
                public final zzju f21867a;

                /* renamed from: b */
                public final int f21868b;

                /* renamed from: c */
                public final zzex f21869c;

                /* renamed from: d */
                public final Intent f21870d;

                {
                    this.f21867a = this;
                    this.f21868b = i2;
                    this.f21869c = h;
                    this.f21870d = intent;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f21867a.m22192a(this.f21868b, this.f21869c, this.f21870d);
                }
            });
        }
        return 2;
    }

    @MainThread
    /* renamed from: b */
    public final boolean m22185b(Intent intent) {
        if (intent == null) {
            m22184c().m22576s().m22567a("onUnbind called with null intent");
            return true;
        }
        m22184c().m22590A().m22566a("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    /* renamed from: a */
    public final void m22187a(Runnable runnable) {
        zzkp a = zzkp.m22129a(this.f21860a);
        a.mo22087g().m22446a(new zzjz(this, a, runnable));
    }

    @MainThread
    /* renamed from: a */
    public final IBinder m22190a(Intent intent) {
        if (intent == null) {
            m22184c().m22576s().m22567a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new zzgc(zzkp.m22129a(this.f21860a));
        }
        m22184c().m22573v().m22566a("onBind received unknown action", action);
        return null;
    }

    @TargetApi(24)
    @MainThread
    /* renamed from: a */
    public final boolean m22191a(final JobParameters jobParameters) {
        final zzex h = zzgb.m22400a(this.f21860a, null, null).mo22086h();
        String string = jobParameters.getExtras().getString("action");
        h.m22590A().m22566a("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        m22187a(new Runnable(this, h, jobParameters) { // from class: com.google.android.gms.measurement.internal.zzjw

            /* renamed from: a */
            public final zzju f21864a;

            /* renamed from: b */
            public final zzex f21865b;

            /* renamed from: c */
            public final JobParameters f21866c;

            {
                this.f21864a = this;
                this.f21865b = h;
                this.f21866c = jobParameters;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f21864a.m22188a(this.f21865b, this.f21866c);
            }
        });
        return true;
    }

    /* renamed from: a */
    public final /* synthetic */ void m22188a(zzex zzexVar, JobParameters jobParameters) {
        zzexVar.m22590A().m22567a("AppMeasurementJobService processed last upload request.");
        this.f21860a.mo22178a(jobParameters, false);
    }

    /* renamed from: a */
    public final /* synthetic */ void m22192a(int i, zzex zzexVar, Intent intent) {
        if (this.f21860a.mo22179a(i)) {
            zzexVar.m22590A().m22566a("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            m22184c().m22590A().m22567a("Completed wakeful intent.");
            this.f21860a.mo22177a(intent);
        }
    }
}
