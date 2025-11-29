package com.google.android.exoplayer2.scheduler;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;

/* loaded from: classes.dex */
public final class PlatformScheduler implements Scheduler {

    /* renamed from: a */
    public static final int f16484a;

    /* renamed from: b */
    public final int f16485b;

    /* renamed from: c */
    public final ComponentName f16486c;

    /* renamed from: d */
    public final JobScheduler f16487d;

    /* loaded from: classes.dex */
    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PersistableBundle extras = jobParameters.getExtras();
            int d = new Requirements(extras.getInt("requirements")).m28300d(this);
            if (d == 0) {
                String string = extras.getString("service_action");
                Assertions.m25717a(string);
                String string2 = extras.getString("service_package");
                Assertions.m25717a(string2);
                Util.m25355a((Context) this, new Intent(string).setPackage(string2));
                return false;
            }
            StringBuilder sb = new StringBuilder(33);
            sb.append("Requirements not met: ");
            sb.append(d);
            Log.m25592d("PlatformScheduler", sb.toString());
            jobFinished(jobParameters, true);
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }
    }

    static {
        f16484a = (Util.f19577a >= 26 ? 16 : 0) | 15;
    }

    @Override // com.google.android.exoplayer2.scheduler.Scheduler
    /* renamed from: a */
    public boolean mo28275a(Requirements requirements, String str, String str2) {
        return this.f16487d.schedule(m28306a(this.f16485b, this.f16486c, requirements, str2, str)) == 1;
    }

    @Override // com.google.android.exoplayer2.scheduler.Scheduler
    public boolean cancel() {
        this.f16487d.cancel(this.f16485b);
        return true;
    }

    @Override // com.google.android.exoplayer2.scheduler.Scheduler
    /* renamed from: a */
    public Requirements mo28276a(Requirements requirements) {
        return requirements.m28304a(f16484a);
    }

    /* renamed from: a */
    public static JobInfo m28306a(int i, ComponentName componentName, Requirements requirements, String str, String str2) {
        Requirements a = requirements.m28304a(f16484a);
        if (!a.equals(requirements)) {
            StringBuilder sb = new StringBuilder(46);
            sb.append("Ignoring unsupported requirements: ");
            sb.append(a.m28305a() ^ requirements.m28305a());
            Log.m25592d("PlatformScheduler", sb.toString());
        }
        JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
        if (requirements.m28293n()) {
            builder.setRequiredNetworkType(2);
        } else if (requirements.m28295l()) {
            builder.setRequiredNetworkType(1);
        }
        builder.setRequiresDeviceIdle(requirements.m28296k());
        builder.setRequiresCharging(requirements.m28302b());
        if (Util.f19577a >= 26 && requirements.m28294m()) {
            builder.setRequiresStorageNotLow(true);
        }
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("service_action", str);
        persistableBundle.putString("service_package", str2);
        persistableBundle.putInt("requirements", requirements.m28305a());
        builder.setExtras(persistableBundle);
        return builder.build();
    }
}
