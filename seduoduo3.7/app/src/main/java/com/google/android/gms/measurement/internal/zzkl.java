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
import com.google.android.gms.internal.measurement.zzh;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzkl extends zzkm {

    /* renamed from: d */
    public final AlarmManager f21899d = (AlarmManager) mo22088f().getSystemService("alarm");

    /* renamed from: e */
    public final zzaj f21900e;

    /* renamed from: f */
    public Integer f21901f;

    public zzkl(zzkp zzkpVar) {
        super(zzkpVar);
        this.f21900e = new zzkk(this, zzkpVar.m22069y(), zzkpVar);
    }

    /* renamed from: a */
    public final void m22149a(long j) {
        m22143s();
        Context f = mo22088f();
        if (!zzft.m22451a(f)) {
            mo22086h().m22569z().m22567a("Receiver not registered/enabled");
        }
        if (!zzkx.m22026a(f, false)) {
            mo22086h().m22569z().m22567a("Service not registered/enabled");
        }
        m22148v();
        mo22086h().m22590A().m22566a("Scheduling upload, millis", Long.valueOf(j));
        long a = mo22132a().mo24757a() + j;
        if (j < Math.max(0L, zzat.f21215y.m22624a(null).longValue()) && !this.f21900e.m22752b()) {
            this.f21900e.m22754a(j);
        }
        if (Build.VERSION.SDK_INT >= 24) {
            Context f2 = mo22088f();
            ComponentName componentName = new ComponentName(f2, "com.google.android.gms.measurement.AppMeasurementJobService");
            int x = m22146x();
            PersistableBundle persistableBundle = new PersistableBundle();
            persistableBundle.putString("action", "com.google.android.gms.measurement.UPLOAD");
            zzh.m23757a(f2, new JobInfo.Builder(x, componentName).setMinimumLatency(j).setOverrideDeadline(j << 1).setExtras(persistableBundle).build(), "com.google.android.gms", "UploadAlarm");
            return;
        }
        this.f21899d.setInexactRepeating(2, a, Math.max(zzat.f21205t.m22624a(null).longValue(), j), m22145y());
    }

    @Override // com.google.android.gms.measurement.internal.zzkm
    /* renamed from: u */
    public final boolean mo21953u() {
        this.f21899d.cancel(m22145y());
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        m22147w();
        return false;
    }

    /* renamed from: v */
    public final void m22148v() {
        m22143s();
        mo22086h().m22590A().m22567a("Unscheduling upload");
        this.f21899d.cancel(m22145y());
        this.f21900e.m22751c();
        if (Build.VERSION.SDK_INT >= 24) {
            m22147w();
        }
    }

    @TargetApi(24)
    /* renamed from: w */
    public final void m22147w() {
        ((JobScheduler) mo22088f().getSystemService("jobscheduler")).cancel(m22146x());
    }

    /* renamed from: x */
    public final int m22146x() {
        if (this.f21901f == null) {
            String valueOf = String.valueOf(mo22088f().getPackageName());
            this.f21901f = Integer.valueOf((valueOf.length() != 0 ? "measurement".concat(valueOf) : new String("measurement")).hashCode());
        }
        return this.f21901f.intValue();
    }

    /* renamed from: y */
    public final PendingIntent m22145y() {
        Context f = mo22088f();
        return PendingIntent.getBroadcast(f, 0, new Intent().setClassName(f, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), 0);
    }
}
