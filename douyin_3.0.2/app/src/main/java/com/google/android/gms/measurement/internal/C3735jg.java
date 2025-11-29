package com.google.android.gms.measurement.internal;

import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.common.util.AbstractC2956f;
import com.google.android.gms.internal.measurement.C3240fx;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jg */
/* loaded from: classes.dex */
public final class C3735jg extends AbstractC3736jh {

    /* renamed from: b */
    private final AlarmManager f21285b = (AlarmManager) mo15686H_().getSystemService(NotificationCompat.f2836ai);

    /* renamed from: c */
    private final AbstractC3647g f21286c;

    /* renamed from: d */
    private Integer f21287d;

    /* JADX INFO: Access modifiers changed from: protected */
    public C3735jg(C3740jl jlVar) {
        super(jlVar);
        this.f21286c = new C3734jf(this, jlVar.m15967s(), jlVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC3736jh
    /* renamed from: a */
    protected final boolean mo15861a() {
        this.f21285b.cancel(m16024z());
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        m16026u();
        return false;
    }

    @TargetApi(24)
    /* renamed from: u */
    private final void m16026u() {
        int y = m16025y();
        mo15690D_().m16431x().m16428a("Cancelling job. JobID", Integer.valueOf(y));
        ((JobScheduler) mo15686H_().getSystemService("jobscheduler")).cancel(y);
    }

    /* renamed from: a */
    public final void m16028a(long j) {
        m16022w();
        mo15693A_();
        Context H_ = mo15686H_();
        if (!C3611er.m16384a(H_)) {
            mo15690D_().m16432w().m16429a("Receiver not registered/enabled");
        }
        if (!C3748js.m15918a(H_, false)) {
            mo15690D_().m16432w().m16429a("Service not registered/enabled");
        }
        m16027b();
        long b = mo15663l().mo18445b() + j;
        if (j < Math.max(0L, C3769o.f21393A.m16482a(null).longValue()) && !this.f21286c.m16211b()) {
            mo15690D_().m16431x().m16429a("Scheduling upload with DelayedRunnable");
            this.f21286c.m16213a(j);
        }
        mo15693A_();
        if (Build.VERSION.SDK_INT >= 24) {
            mo15690D_().m16431x().m16429a("Scheduling upload with JobScheduler");
            Context H_2 = mo15686H_();
            ComponentName componentName = new ComponentName(H_2, "com.google.android.gms.measurement.AppMeasurementJobService");
            int y = m16025y();
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
            JobInfo build = new JobInfo.Builder(y, componentName).setMinimumLatency(j).setOverrideDeadline(j << 1).setExtras(persistableBundle).build();
            mo15690D_().m16431x().m16428a("Scheduling job. JobID", Integer.valueOf(y));
            C3240fx.m17836a(H_2, build, "com.google.android.gms", "UploadAlarm");
            return;
        }
        mo15690D_().m16431x().m16429a("Scheduling upload with AlarmManager");
        this.f21285b.setInexactRepeating(2, b, Math.max(C3769o.f21490v.m16482a(null).longValue(), j), m16024z());
    }

    /* renamed from: y */
    private final int m16025y() {
        if (this.f21287d == null) {
            String valueOf = String.valueOf(mo15686H_().getPackageName());
            this.f21287d = Integer.valueOf((valueOf.length() != 0 ? "measurement".concat(valueOf) : new String("measurement")).hashCode());
        }
        return this.f21287d.intValue();
    }

    /* renamed from: b */
    public final void m16027b() {
        m16022w();
        this.f21285b.cancel(m16024z());
        this.f21286c.m16210c();
        if (Build.VERSION.SDK_INT >= 24) {
            m16026u();
        }
    }

    /* renamed from: z */
    private final PendingIntent m16024z() {
        Context H_ = mo15686H_();
        return PendingIntent.getBroadcast(H_, 0, new Intent().setClassName(H_, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), 0);
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C3745jp mo15926z_() {
        return super.mo15926z_();
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C3753jx mo15929d() {
        return super.mo15929d();
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: y_ */
    public final /* bridge */ /* synthetic */ C3566d mo15927y_() {
        return super.mo15927y_();
    }

    @Override // com.google.android.gms.measurement.internal.C3738jj
    /* renamed from: x_ */
    public final /* bridge */ /* synthetic */ C3615ev mo15928x_() {
        return super.mo15928x_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo15668g() {
        super.mo15668g();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo15667h() {
        super.mo15667h();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo15666i() {
        super.mo15666i();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo15665j() {
        super.mo15665j();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C3701i mo15664k() {
        return super.mo15664k();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC2956f mo15663l() {
        return super.mo15663l();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: H_ */
    public final /* bridge */ /* synthetic */ Context mo15686H_() {
        return super.mo15686H_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ C3587du mo15687G_() {
        return super.mo15687G_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3748js mo15688F_() {
        return super.mo15688F_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C3618ey mo15689E_() {
        return super.mo15689E_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3589dw mo15690D_() {
        return super.mo15690D_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3604ek mo15691C_() {
        return super.mo15691C_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3763kg mo15692B_() {
        return super.mo15692B_();
    }

    @Override // com.google.android.gms.measurement.internal.C3644fx, com.google.android.gms.measurement.internal.AbstractC3646fz
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C3762kf mo15693A_() {
        return super.mo15693A_();
    }
}
