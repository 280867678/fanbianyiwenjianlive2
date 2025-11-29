package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.C2793aa;
import com.google.android.gms.internal.measurement.zzv;
import com.google.android.gms.measurement.internal.AbstractC3722iu;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.iq */
/* loaded from: classes.dex */
public final class C3718iq<T extends Context & AbstractC3722iu> {

    /* renamed from: a */
    private final T f21253a;

    public C3718iq(T t) {
        C2793aa.m19050a(t);
        this.f21253a = t;
    }

    @MainThread
    /* renamed from: a */
    public final void m16068a() {
        C3622fb a = C3622fb.m16338a(this.f21253a, (zzv) null);
        C3589dw D_ = a.mo15690D_();
        a.mo15693A_();
        D_.m16431x().m16429a("Local AppMeasurementService is starting up");
    }

    @MainThread
    /* renamed from: b */
    public final void m16061b() {
        C3622fb a = C3622fb.m16338a(this.f21253a, (zzv) null);
        C3589dw D_ = a.mo15690D_();
        a.mo15693A_();
        D_.m16431x().m16429a("Local AppMeasurementService is shutting down");
    }

    @MainThread
    /* renamed from: a */
    public final int m16064a(final Intent intent, int i, final int i2) {
        C3622fb a = C3622fb.m16338a(this.f21253a, (zzv) null);
        final C3589dw D_ = a.mo15690D_();
        if (intent == null) {
            D_.m16436e().m16429a("AppMeasurementService started with null intent");
            return 2;
        }
        String action = intent.getAction();
        a.mo15693A_();
        D_.m16431x().m16427a("Local AppMeasurementService called. startId, action", Integer.valueOf(i2), action);
        if ("com.google.android.gms.measurement.UPLOAD".equals(action)) {
            m16062a(new Runnable(this, i2, D_, intent) { // from class: com.google.android.gms.measurement.internal.ip

                /* renamed from: a */
                private final C3718iq f21249a;

                /* renamed from: b */
                private final int f21250b;

                /* renamed from: c */
                private final C3589dw f21251c;

                /* renamed from: d */
                private final Intent f21252d;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21249a = this;
                    this.f21250b = i2;
                    this.f21251c = D_;
                    this.f21252d = intent;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    this.f21249a.m16067a(this.f21250b, this.f21251c, this.f21252d);
                }
            });
        }
        return 2;
    }

    /* renamed from: a */
    private final void m16062a(Runnable runnable) {
        C3740jl a = C3740jl.m16014a(this.f21253a);
        a.mo15689E_().m16361a(new RunnableC3719ir(this, a, runnable));
    }

    @MainThread
    /* renamed from: a */
    public final IBinder m16065a(Intent intent) {
        if (intent == null) {
            m16059c().m16450J_().m16429a("onBind called with null intent");
            return null;
        }
        String action = intent.getAction();
        if ("com.google.android.gms.measurement.START".equals(action)) {
            return new BinderC3628fh(C3740jl.m16014a(this.f21253a));
        }
        m16059c().m16436e().m16428a("onBind received unknown action", action);
        return null;
    }

    @MainThread
    /* renamed from: b */
    public final boolean m16060b(Intent intent) {
        if (intent == null) {
            m16059c().m16450J_().m16429a("onUnbind called with null intent");
            return true;
        }
        m16059c().m16431x().m16428a("onUnbind called for intent. action", intent.getAction());
        return true;
    }

    @TargetApi(24)
    @MainThread
    /* renamed from: a */
    public final boolean m16066a(final JobParameters jobParameters) {
        C3622fb a = C3622fb.m16338a(this.f21253a, (zzv) null);
        final C3589dw D_ = a.mo15690D_();
        String string = jobParameters.getExtras().getString("action");
        a.mo15693A_();
        D_.m16431x().m16428a("Local AppMeasurementJobService called. action", string);
        if (!"com.google.android.gms.measurement.UPLOAD".equals(string)) {
            return true;
        }
        m16062a(new Runnable(this, D_, jobParameters) { // from class: com.google.android.gms.measurement.internal.is

            /* renamed from: a */
            private final C3718iq f21256a;

            /* renamed from: b */
            private final C3589dw f21257b;

            /* renamed from: c */
            private final JobParameters f21258c;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21256a = this;
                this.f21257b = D_;
                this.f21258c = jobParameters;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.f21256a.m16063a(this.f21257b, this.f21258c);
            }
        });
        return true;
    }

    @MainThread
    /* renamed from: c */
    public final void m16058c(Intent intent) {
        if (intent == null) {
            m16059c().m16450J_().m16429a("onRebind called with null intent");
            return;
        }
        m16059c().m16431x().m16428a("onRebind called. action", intent.getAction());
    }

    /* renamed from: c */
    private final C3589dw m16059c() {
        return C3622fb.m16338a(this.f21253a, (zzv) null).mo15690D_();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ void m16063a(C3589dw dwVar, JobParameters jobParameters) {
        dwVar.m16431x().m16429a("AppMeasurementJobService processed last upload request.");
        this.f21253a.mo16046a(jobParameters, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final /* synthetic */ void m16067a(int i, C3589dw dwVar, Intent intent) {
        if (this.f21253a.mo16047a(i)) {
            dwVar.m16431x().m16428a("Local AppMeasurementService processed last upload request. StartId", Integer.valueOf(i));
            m16059c().m16431x().m16429a("Completed wakeful intent.");
            this.f21253a.mo16045a(intent);
        }
    }
}
