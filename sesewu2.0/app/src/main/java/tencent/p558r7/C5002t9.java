package tencent.p558r7;

import android.annotation.TargetApi;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobScheduler;
import android.content.Context;
import android.content.Intent;
import tencent.p465o7.C3937s0;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.t9 */
/* loaded from: classes.dex */
public final class C5002t9 extends AbstractC5026v9 {

    /* renamed from: d */
    public final AlarmManager f19446d = (AlarmManager) this.f18755a.f18949a.getSystemService("alarm");

    /* renamed from: e */
    public AbstractC4932o f19447e;

    /* renamed from: f */
    public Integer f19448f;

    public C5002t9(C4859ha haVar) {
        super(haVar);
    }

    @Override // tencent.p558r7.AbstractC5026v9
    /* renamed from: k */
    public final boolean mo3914k() {
        AlarmManager alarmManager = this.f19446d;
        if (alarmManager != null) {
            alarmManager.cancel(m3929n());
        }
        m3927p();
        return false;
    }

    /* renamed from: l */
    public final void m3931l() {
        m3916i();
        this.f18755a.mo4174d().f19586n.m3909a("Unscheduling upload");
        AlarmManager alarmManager = this.f19446d;
        if (alarmManager != null) {
            alarmManager.cancel(m3929n());
        }
        m3928o().m4043a();
        m3927p();
    }

    /* renamed from: m */
    public final int m3930m() {
        if (this.f19448f == null) {
            this.f19448f = Integer.valueOf("measurement".concat(String.valueOf(this.f18755a.f18949a.getPackageName())).hashCode());
        }
        return this.f19448f.intValue();
    }

    /* renamed from: n */
    public final PendingIntent m3929n() {
        Context context = this.f18755a.f18949a;
        return PendingIntent.getBroadcast(context, 0, new Intent().setClassName(context, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), C3937s0.f16059a);
    }

    /* renamed from: o */
    public final AbstractC4932o m3928o() {
        if (this.f19447e == null) {
            this.f19447e = new C4990s9(this, this.f19470b.f18915l);
        }
        return this.f19447e;
    }

    @TargetApi(24)
    /* renamed from: p */
    public final void m3927p() {
        JobScheduler jobScheduler = (JobScheduler) this.f18755a.f18949a.getSystemService("jobscheduler");
        if (jobScheduler != null) {
            jobScheduler.cancel(m3930m());
        }
    }
}
