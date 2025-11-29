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
import com.google.android.gms.common.util.AbstractC3319f;
import com.google.android.gms.internal.measurement.C3603fx;

/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.jg */
/* loaded from: classes.dex */
public final class C4098jg extends AbstractC4099jh {

    /* renamed from: b */
    private final AlarmManager f23311b = (AlarmManager) mo18272G_().getSystemService(NotificationCompat.f4167ak);

    /* renamed from: c */
    private final AbstractC4010g f23312c;

    /* renamed from: d */
    private Integer f23313d;

    /* JADX INFO: Access modifiers changed from: protected */
    public C4098jg(C4103jl jlVar) {
        super(jlVar);
        this.f23312c = new C4097jf(this, jlVar.m18552s(), jlVar);
    }

    @Override // com.google.android.gms.measurement.internal.AbstractC4099jh
    /* renamed from: a */
    protected final boolean mo18446a() {
        this.f23311b.cancel(m18609z());
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        m18611u();
        return false;
    }

    @TargetApi(24)
    /* renamed from: u */
    private final void m18611u() {
        int y = m18610y();
        mo18276C_().m19016x().m19013a("Cancelling job. JobID", Integer.valueOf(y));
        ((JobScheduler) mo18272G_().getSystemService("jobscheduler")).cancel(y);
    }

    /* renamed from: a */
    public final void m18613a(long j) {
        m18607w();
        mo18247z_();
        Context G_ = mo18272G_();
        if (!C3974er.m18969a(G_)) {
            mo18276C_().m19017w().m19014a("Receiver not registered/enabled");
        }
        if (!C4111js.m18503a(G_, false)) {
            mo18276C_().m19017w().m19014a("Service not registered/enabled");
        }
        m18612b();
        long b = mo18249l().mo21030b() + j;
        if (j < Math.max(0L, C4132o.f23419A.m19067a(null).longValue()) && !this.f23312c.m18796b()) {
            mo18276C_().m19016x().m19014a("Scheduling upload with DelayedRunnable");
            this.f23312c.m18798a(j);
        }
        mo18247z_();
        if (Build.VERSION.SDK_INT >= 24) {
            mo18276C_().m19016x().m19014a("Scheduling upload with JobScheduler");
            Context G_2 = mo18272G_();
            ComponentName componentName = new ComponentName(G_2, "com.google.android.gms.measurement.AppMeasurementJobService");
            int y = m18610y();
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
            JobInfo build = new JobInfo.Builder(y, componentName).setMinimumLatency(j).setOverrideDeadline(j << 1).setExtras(persistableBundle).build();
            mo18276C_().m19016x().m19013a("Scheduling job. JobID", Integer.valueOf(y));
            C3603fx.m20421a(G_2, build, "com.google.android.gms", "UploadAlarm");
            return;
        }
        mo18276C_().m19016x().m19014a("Scheduling upload with AlarmManager");
        this.f23311b.setInexactRepeating(2, b, Math.max(C4132o.f23516v.m19067a(null).longValue(), j), m18609z());
    }

    /* renamed from: y */
    private final int m18610y() {
        if (this.f23313d == null) {
            String valueOf = String.valueOf(mo18272G_().getPackageName());
            this.f23313d = Integer.valueOf((valueOf.length() != 0 ? "measurement".concat(valueOf) : new String("measurement")).hashCode());
        }
        return this.f23313d.intValue();
    }

    /* renamed from: b */
    public final void m18612b() {
        m18607w();
        this.f23311b.cancel(m18609z());
        this.f23312c.m18795c();
        if (Build.VERSION.SDK_INT >= 24) {
            m18611u();
        }
    }

    /* renamed from: z */
    private final PendingIntent m18609z() {
        Context G_ = mo18272G_();
        return PendingIntent.getBroadcast(G_, 0, new Intent().setClassName(G_, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), 0);
    }

    @Override // com.google.android.gms.measurement.internal.C4101jj
    /* renamed from: y_ */
    public final /* bridge */ /* synthetic */ C4108jp mo18511y_() {
        return super.mo18511y_();
    }

    @Override // com.google.android.gms.measurement.internal.C4101jj
    /* renamed from: d */
    public final /* bridge */ /* synthetic */ C4116jx mo18514d() {
        return super.mo18514d();
    }

    @Override // com.google.android.gms.measurement.internal.C4101jj
    /* renamed from: x_ */
    public final /* bridge */ /* synthetic */ C3929d mo18512x_() {
        return super.mo18512x_();
    }

    @Override // com.google.android.gms.measurement.internal.C4101jj
    /* renamed from: w_ */
    public final /* bridge */ /* synthetic */ C3978ev mo18513w_() {
        return super.mo18513w_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: g */
    public final /* bridge */ /* synthetic */ void mo18254g() {
        super.mo18254g();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: h */
    public final /* bridge */ /* synthetic */ void mo18253h() {
        super.mo18253h();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: i */
    public final /* bridge */ /* synthetic */ void mo18252i() {
        super.mo18252i();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: j */
    public final /* bridge */ /* synthetic */ void mo18251j() {
        super.mo18251j();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: k */
    public final /* bridge */ /* synthetic */ C4064i mo18250k() {
        return super.mo18250k();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: l */
    public final /* bridge */ /* synthetic */ AbstractC3319f mo18249l() {
        return super.mo18249l();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: G_ */
    public final /* bridge */ /* synthetic */ Context mo18272G_() {
        return super.mo18272G_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: F_ */
    public final /* bridge */ /* synthetic */ C3950du mo18273F_() {
        return super.mo18273F_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: E_ */
    public final /* bridge */ /* synthetic */ C4111js mo18274E_() {
        return super.mo18274E_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: D_ */
    public final /* bridge */ /* synthetic */ C3981ey mo18275D_() {
        return super.mo18275D_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: C_ */
    public final /* bridge */ /* synthetic */ C3952dw mo18276C_() {
        return super.mo18276C_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: B_ */
    public final /* bridge */ /* synthetic */ C3967ek mo18277B_() {
        return super.mo18277B_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx
    /* renamed from: A_ */
    public final /* bridge */ /* synthetic */ C4126kg mo18278A_() {
        return super.mo18278A_();
    }

    @Override // com.google.android.gms.measurement.internal.C4007fx, com.google.android.gms.measurement.internal.AbstractC4009fz
    /* renamed from: z_ */
    public final /* bridge */ /* synthetic */ C4125kf mo18247z_() {
        return super.mo18247z_();
    }
}
