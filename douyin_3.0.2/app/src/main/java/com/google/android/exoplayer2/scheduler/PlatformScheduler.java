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
import com.google.android.exoplayer2.util.C2493ab;

@TargetApi(21)
/* loaded from: classes.dex */
public final class PlatformScheduler implements AbstractC2268b {

    /* renamed from: b */
    private static final String f15698b = "PlatformScheduler";

    /* renamed from: c */
    private static final String f15699c = "service_action";

    /* renamed from: d */
    private static final String f15700d = "service_package";

    /* renamed from: e */
    private static final String f15701e = "requirements";

    /* renamed from: f */
    private final int f15702f;

    /* renamed from: g */
    private final ComponentName f15703g;

    /* renamed from: h */
    private final JobScheduler f15704h;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m22246b(String str) {
    }

    @RequiresPermission("android.permission.RECEIVE_BOOT_COMPLETED")
    public PlatformScheduler(Context context, int i) {
        this.f15702f = i;
        this.f15703g = new ComponentName(context, PlatformSchedulerService.class);
        this.f15704h = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.google.android.exoplayer2.scheduler.AbstractC2268b
    /* renamed from: a */
    public boolean mo22222a(Requirements requirements, String str, String str2) {
        int schedule = this.f15704h.schedule(m22248a(this.f15702f, this.f15703g, requirements, str2, str));
        m22246b("Scheduling job: " + this.f15702f + " result: " + schedule);
        return schedule == 1;
    }

    @Override // com.google.android.exoplayer2.scheduler.AbstractC2268b
    /* renamed from: a */
    public boolean mo22223a() {
        m22246b("Canceling job: " + this.f15702f);
        this.f15704h.cancel(this.f15702f);
        return true;
    }

    /* renamed from: a */
    private static JobInfo m22248a(int i, ComponentName componentName, Requirements requirements, String str, String str2) {
        int i2;
        JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
        switch (requirements.m22245a()) {
            case 0:
                i2 = 0;
                break;
            case 1:
                i2 = 1;
                break;
            case 2:
                i2 = 2;
                break;
            case 3:
                if (C2493ab.f18334a >= 24) {
                    i2 = 3;
                    break;
                } else {
                    throw new UnsupportedOperationException();
                }
            case 4:
                if (C2493ab.f18334a >= 26) {
                    i2 = 4;
                    break;
                } else {
                    throw new UnsupportedOperationException();
                }
            default:
                throw new UnsupportedOperationException();
        }
        builder.setRequiredNetworkType(i2);
        builder.setRequiresDeviceIdle(requirements.m22238c());
        builder.setRequiresCharging(requirements.m22240b());
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(f15699c, str);
        persistableBundle.putString(f15700d, str2);
        persistableBundle.putInt(f15701e, requirements.m22236d());
        builder.setExtras(persistableBundle);
        return builder.build();
    }

    /* loaded from: classes.dex */
    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PlatformScheduler.m22246b("PlatformSchedulerService started");
            PersistableBundle extras = jobParameters.getExtras();
            if (new Requirements(extras.getInt(PlatformScheduler.f15701e)).m22244a(this)) {
                PlatformScheduler.m22246b("Requirements are met");
                String string = extras.getString(PlatformScheduler.f15699c);
                String string2 = extras.getString(PlatformScheduler.f15700d);
                Intent intent = new Intent(string).setPackage(string2);
                PlatformScheduler.m22246b("Starting service action: " + string + " package: " + string2);
                C2493ab.m20382a((Context) this, intent);
                return false;
            }
            PlatformScheduler.m22246b("Requirements are not met");
            jobFinished(jobParameters, true);
            return false;
        }
    }
}
