package com.google.android.gms.internal;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.PersistableBundle;
import android.support.v4.app.NotificationCompat;
import com.google.android.gms.common.internal.zzbq;

public final class zzari extends zzaqa {
    private boolean zzdvs;
    private boolean zzdvt;
    private final AlarmManager zzdvu = ((AlarmManager) getContext().getSystemService(NotificationCompat.CATEGORY_ALARM));
    private Integer zzdvv;

    protected zzari(zzaqc zzaqc) {
        super(zzaqc);
    }

    private final int getJobId() {
        if (this.zzdvv == null) {
            String valueOf = String.valueOf(getContext().getPackageName());
            this.zzdvv = Integer.valueOf((valueOf.length() != 0 ? "analytics".concat(valueOf) : new String("analytics")).hashCode());
        }
        return this.zzdvv.intValue();
    }

    private final PendingIntent zzzf() {
        Intent intent = new Intent("com.google.android.gms.analytics.ANALYTICS_DISPATCH");
        intent.setComponent(new ComponentName(getContext(), "com.google.android.gms.analytics.AnalyticsReceiver"));
        return PendingIntent.getBroadcast(getContext(), 0, intent, 0);
    }

    public final void cancel() {
        this.zzdvt = false;
        this.zzdvu.cancel(zzzf());
        if (Build.VERSION.SDK_INT >= 24) {
            zza("Cancelling job. JobID", Integer.valueOf(getJobId()));
            ((JobScheduler) getContext().getSystemService("jobscheduler")).cancel(getJobId());
        }
    }

    public final void schedule() {
        zzxf();
        zzbq.zza(this.zzdvs, "Receiver not registered");
        long zzyt = zzard.zzyt();
        if (zzyt > 0) {
            cancel();
            long elapsedRealtime = zzws().elapsedRealtime() + zzyt;
            this.zzdvt = true;
            if (Build.VERSION.SDK_INT >= 24) {
                zzdu("Scheduling upload with JobScheduler");
                JobInfo.Builder builder = new JobInfo.Builder(getJobId(), new ComponentName(getContext(), "com.google.android.gms.analytics.AnalyticsJobService"));
                builder.setMinimumLatency(zzyt);
                builder.setOverrideDeadline(zzyt << 1);
                PersistableBundle persistableBundle = new PersistableBundle();
                persistableBundle.putString("action", "com.google.android.gms.analytics.ANALYTICS_DISPATCH");
                builder.setExtras(persistableBundle);
                JobInfo build = builder.build();
                zza("Scheduling job. JobID", Integer.valueOf(getJobId()));
                ((JobScheduler) getContext().getSystemService("jobscheduler")).schedule(build);
                return;
            }
            zzdu("Scheduling upload with AlarmManager");
            this.zzdvu.setInexactRepeating(2, elapsedRealtime, zzyt, zzzf());
        }
    }

    public final boolean zzdx() {
        return this.zzdvt;
    }

    /* access modifiers changed from: protected */
    @Override // com.google.android.gms.internal.zzaqa
    public final void zzvf() {
        ActivityInfo receiverInfo;
        try {
            cancel();
            if (zzard.zzyt() > 0 && (receiverInfo = getContext().getPackageManager().getReceiverInfo(new ComponentName(getContext(), "com.google.android.gms.analytics.AnalyticsReceiver"), 2)) != null && receiverInfo.enabled) {
                zzdu("Receiver registered for local dispatch.");
                this.zzdvs = true;
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
    }

    public final boolean zzze() {
        return this.zzdvs;
    }
}
