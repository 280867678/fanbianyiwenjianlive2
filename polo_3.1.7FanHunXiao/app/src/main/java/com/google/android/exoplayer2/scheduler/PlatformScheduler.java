package com.google.android.exoplayer2.scheduler;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Context;
import android.content.Intent;
import android.os.PersistableBundle;
import p067e.p170j.p171a.p172a.p195q0.Requirements;
import p067e.p170j.p171a.p172a.p195q0.Scheduler;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

@TargetApi(21)
/* loaded from: classes.dex */
public final class PlatformScheduler implements Scheduler {

    /* loaded from: classes.dex */
    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PlatformScheduler.m19096b("PlatformSchedulerService started");
            PersistableBundle extras = jobParameters.getExtras();
            if (new Requirements(extras.getInt("requirements")).m7679d(this)) {
                PlatformScheduler.m19096b("Requirements are met");
                String string = extras.getString("service_action");
                String string2 = extras.getString("service_package");
                Intent intent = new Intent(string).setPackage(string2);
                PlatformScheduler.m19096b("Starting service action: " + string + " package: " + string2);
                C4643i0.m6277a((Context) this, intent);
                return false;
            }
            PlatformScheduler.m19096b("Requirements are not met");
            jobFinished(jobParameters, true);
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }
    }

    /* renamed from: b */
    public static void m19096b(String str) {
    }
}
