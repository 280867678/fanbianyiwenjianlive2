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
import com.google.android.exoplayer2.util.C2855ab;

@TargetApi(21)
/* loaded from: classes.dex */
public final class PlatformScheduler implements AbstractC2630b {

    /* renamed from: b */
    private static final String f17724b = "PlatformScheduler";

    /* renamed from: c */
    private static final String f17725c = "service_action";

    /* renamed from: d */
    private static final String f17726d = "service_package";

    /* renamed from: e */
    private static final String f17727e = "requirements";

    /* renamed from: f */
    private final int f17728f;

    /* renamed from: g */
    private final ComponentName f17729g;

    /* renamed from: h */
    private final JobScheduler f17730h;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m24831b(String str) {
    }

    @RequiresPermission("android.permission.RECEIVE_BOOT_COMPLETED")
    public PlatformScheduler(Context context, int i) {
        this.f17728f = i;
        this.f17729g = new ComponentName(context, PlatformSchedulerService.class);
        this.f17730h = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.google.android.exoplayer2.scheduler.AbstractC2630b
    /* renamed from: a */
    public boolean mo24807a(Requirements requirements, String str, String str2) {
        int schedule = this.f17730h.schedule(m24833a(this.f17728f, this.f17729g, requirements, str2, str));
        m24831b("Scheduling job: " + this.f17728f + " result: " + schedule);
        return schedule == 1;
    }

    @Override // com.google.android.exoplayer2.scheduler.AbstractC2630b
    /* renamed from: a */
    public boolean mo24808a() {
        m24831b("Canceling job: " + this.f17728f);
        this.f17730h.cancel(this.f17728f);
        return true;
    }

    /* renamed from: a */
    private static JobInfo m24833a(int i, ComponentName componentName, Requirements requirements, String str, String str2) {
        int i2;
        JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
        switch (requirements.m24830a()) {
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
                if (C2855ab.f20360a >= 24) {
                    i2 = 3;
                    break;
                } else {
                    throw new UnsupportedOperationException();
                }
            case 4:
                if (C2855ab.f20360a >= 26) {
                    i2 = 4;
                    break;
                } else {
                    throw new UnsupportedOperationException();
                }
            default:
                throw new UnsupportedOperationException();
        }
        builder.setRequiredNetworkType(i2);
        builder.setRequiresDeviceIdle(requirements.m24823c());
        builder.setRequiresCharging(requirements.m24825b());
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(f17725c, str);
        persistableBundle.putString(f17726d, str2);
        persistableBundle.putInt(f17727e, requirements.m24821d());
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
            PlatformScheduler.m24831b("PlatformSchedulerService started");
            PersistableBundle extras = jobParameters.getExtras();
            if (new Requirements(extras.getInt(PlatformScheduler.f17727e)).m24829a(this)) {
                PlatformScheduler.m24831b("Requirements are met");
                String string = extras.getString(PlatformScheduler.f17725c);
                String string2 = extras.getString(PlatformScheduler.f17726d);
                Intent intent = new Intent(string).setPackage(string2);
                PlatformScheduler.m24831b("Starting service action: " + string + " package: " + string2);
                C2855ab.m22967a((Context) this, intent);
                return false;
            }
            PlatformScheduler.m24831b("Requirements are not met");
            jobFinished(jobParameters, true);
            return false;
        }
    }
}
