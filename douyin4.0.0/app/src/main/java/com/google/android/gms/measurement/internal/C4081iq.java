package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.C3156aa;
import com.google.android.gms.internal.measurement.zzv;
import com.google.android.gms.measurement.internal.AbstractC4085iu;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.iq */
/* loaded from: classes.dex */
public final class C4081iq<T extends Context & AbstractC4085iu> {

    /* renamed from: a */
    private final T f23279a;

    public C4081iq(T t) {
        C3156aa.m21635a(t);
        this.f23279a = t;
    }

    @MainThread
    /* renamed from: a */
    public final void m18653a() {
        C3985fb a = C3985fb.m18923a(this.f23279a, (zzv) null);
        C3952dw C_ = a.mo18276C_();
        a.mo18247z_();
        C_.m19016x().m19014a("Local AppMeasurementService is starting up");
    }

    @MainThread
    /* renamed from: b */
    public final void m18646b() {
        C3985fb a = C3985fb.m18923a(this.f23279a, (zzv) null);
        C3952dw C_ = a.mo18276C_();
        a.mo18247z_();
        C_.m19016x().m19014a("Local AppMeasurementService is shutting down");
    }

    @MainThread
    /* renamed from: a */
    public final int m18649a(final Intent intent, int i, final int i2) {
        C3985fb a = C3985fb.m18923a(this.f23279a, (zzv) null);
        final C3952dw C_ = a.mo18276C_();
        if (intent == null) {
            C_.m19021e().m19014a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        a.mo18247z_();
        C_.m19016x().m19012a("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            m18647a(new Runnable(this, i2, C_, intent) { // from class: com.google.android.gms.measurement.internal.ip

                /* renamed from: a */
                private final C4081iq f23275a;

                /* renamed from: b */
                private final int f23276b;

                /* renamed from: c */
                private final C3952dw f23277c;

                /* renamed from: d */
                private final Intent f23278d;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23275a = this;
                    this.f23276b = i2;
                    this.f23277c = C_;
                    this.f23278d = intent;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f23275a.m18652a(this.f23276b, this.f23277c, this.f23278d);
                }
            });
        }
        return 2;
    }

    /* renamed from: a */
    private final void m18647a(Runnable runnable) {
        C4103jl a = C4103jl.m18599a(this.f23279a);
        a.mo18275D_().m18946a(new RunnableC4082ir(this, a, runnable));
    }

    @MainThread
    /* renamed from: a */
    public final IBinder m18650a(Intent intent) {
        if (intent == null) {
            m18644c().m19035I_().m19014a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC3991fh(C4103jl.m18599a(this.f23279a));
        }
        m18644c().m19021e().m19013a("onBind received unknown action", action);
        return null;
    }

    @MainThread
    /* renamed from: b */
    public final boolean m18645b(Intent intent) {
        if (intent == null) {
            m18644c().m19035I_().m19014a("onUnbind called with null intent");
            return true;
        }
        m18644c().m19016x().m19013a("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    @TargetApi(24)
    @MainThread
    /* renamed from: a */
    public final boolean m18651a(final JobParameters jobParameters) {
        C3985fb a = C3985fb.m18923a(this.f23279a, (zzv) null);
        final C3952dw C_ = a.mo18276C_();
        String string = jobParameters.getExtras().getString("action");
        a.mo18247z_();
        C_.m19016x().m19013a("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        m18647a(new Runnable(this, C_, jobParameters) { // from class: com.google.android.gms.measurement.internal.is

            /* renamed from: a */
            private final C4081iq f23282a;

            /* renamed from: b */
            private final C3952dw f23283b;

            /* renamed from: c */
            private final JobParameters f23284c;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23282a = this;
                this.f23283b = C_;
                this.f23284c = jobParameters;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f23282a.m18648a(this.f23283b, this.f23284c);
            }
        });
        return true;
    }

    @MainThread
    /* renamed from: c */
    public final void m18643c(Intent intent) {
        if (intent == null) {
            m18644c().m19035I_().m19014a("onRebind called with null intent");
            return;
        }
        m18644c().m19016x().m19013a("onRebind called. action", intent.getAction());
    }

    /* renamed from: c */
    private final C3952dw m18644c() {
        return C3985fb.m18923a(this.f23279a, (zzv) null).mo18276C_();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ void m18648a(C3952dw dwVar, JobParameters jobParameters) {
        dwVar.m19016x().m19014a("AppMeasurementJobService processed last upload request.");
        this.f23279a.mo18631a(jobParameters, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ void m18652a(int i, C3952dw dwVar, Intent intent) {
        if (this.f23279a.mo18632a(i)) {
            dwVar.m19016x().m19013a("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            m18644c().m19016x().m19014a("Completed wakeful intent.");
            this.f23279a.mo18630a(intent);
        }
    }
}
