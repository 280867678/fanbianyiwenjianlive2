package com.google.android.exoplayer2.scheduler;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import androidx.annotation.RequiresPermission;
import com.google.android.exoplayer2.util.b0;

@TargetApi(21)
/* loaded from: classes.dex */
public final class PlatformScheduler implements b {
    private static final String e = "PlatformScheduler";
    private static final String f = "service_action";
    private static final String g = "service_package";
    private static final String h = "requirements";

    /* renamed from: b  reason: collision with root package name */
    private final int f5045b;

    /* renamed from: c  reason: collision with root package name */
    private final ComponentName f5046c;

    /* renamed from: d  reason: collision with root package name */
    private final JobScheduler f5047d;

    /* loaded from: classes.dex */
    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PlatformScheduler.b("PlatformSchedulerService started");
            PersistableBundle extras = jobParameters.getExtras();
            if (new Requirements(extras.getInt(PlatformScheduler.h)).a(this)) {
                PlatformScheduler.b("Requirements are met");
                String string = extras.getString(PlatformScheduler.f);
                String string2 = extras.getString(PlatformScheduler.g);
                Intent intent = new Intent(string).setPackage(string2);
                PlatformScheduler.b("Starting service action: " + string + " package: " + string2);
                b0.a((Context) this, intent);
                return false;
            }
            PlatformScheduler.b("Requirements are not met");
            jobFinished(jobParameters, true);
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }
    }

    @RequiresPermission("android.permission.RECEIVE_BOOT_COMPLETED")
    public PlatformScheduler(Context context, int i) {
        this.f5045b = i;
        this.f5046c = new ComponentName(context, PlatformSchedulerService.class);
        this.f5047d = (JobScheduler) context.getSystemService("jobscheduler");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(String str) {
    }

    @Override // com.google.android.exoplayer2.scheduler.b
    public boolean cancel() {
        b("Canceling job: " + this.f5045b);
        this.f5047d.cancel(this.f5045b);
        return true;
    }

    @Override // com.google.android.exoplayer2.scheduler.b
    public boolean a(Requirements requirements, String str, String str2) {
        int schedule = this.f5047d.schedule(a(this.f5045b, this.f5046c, requirements, str2, str));
        b("Scheduling job: " + this.f5045b + " result: " + schedule);
        return schedule == 1;
    }

    private static JobInfo a(int i, ComponentName componentName, Requirements requirements, String str, String str2) {
        JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
        int a2 = requirements.a();
        int i2 = 4;
        if (a2 == 0) {
            i2 = 0;
        } else if (a2 == 1) {
            i2 = 1;
        } else if (a2 == 2) {
            i2 = 2;
        } else if (a2 != 3) {
            if (a2 != 4) {
                throw new UnsupportedOperationException();
            } else if (b0.f5637a < 26) {
                throw new UnsupportedOperationException();
            }
        } else if (b0.f5637a >= 24) {
            i2 = 3;
        } else {
            throw new UnsupportedOperationException();
        }
        builder.setRequiredNetworkType(i2);
        builder.setRequiresDeviceIdle(requirements.d());
        builder.setRequiresCharging(requirements.c());
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(f, str);
        persistableBundle.putString(g, str2);
        persistableBundle.putInt(h, requirements.b());
        builder.setExtras(persistableBundle);
        return builder.build();
    }
}
