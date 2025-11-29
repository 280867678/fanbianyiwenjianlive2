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
import android.support.annotation.AbstractC0215am;
import com.google.android.exoplayer2.util.C6812ad;

@TargetApi(21)
/* loaded from: classes4.dex */
public final class PlatformScheduler implements AbstractC6349c {

    /* renamed from: b */
    private static final String f19847b = "PlatformScheduler";

    /* renamed from: c */
    private static final String f19848c = "service_action";

    /* renamed from: d */
    private static final String f19849d = "service_package";

    /* renamed from: e */
    private static final String f19850e = "requirements";

    /* renamed from: f */
    private final int f19851f;

    /* renamed from: g */
    private final ComponentName f19852g;

    /* renamed from: h */
    private final JobScheduler f19853h;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public static void m49670b(String str) {
    }

    @AbstractC0215am(m72225a = "android.permission.RECEIVE_BOOT_COMPLETED")
    public PlatformScheduler(Context context, int i) {
        this.f19851f = i;
        this.f19852g = new ComponentName(context, PlatformSchedulerService.class);
        this.f19853h = (JobScheduler) context.getSystemService("jobscheduler");
    }

    @Override // com.google.android.exoplayer2.scheduler.AbstractC6349c
    /* renamed from: a */
    public boolean mo49646a(C6342a aVar, String str, String str2) {
        int schedule = this.f19853h.schedule(m49672a(this.f19851f, this.f19852g, aVar, str2, str));
        m49670b("Scheduling job: " + this.f19851f + " result: " + schedule);
        return schedule == 1;
    }

    @Override // com.google.android.exoplayer2.scheduler.AbstractC6349c
    /* renamed from: a */
    public boolean mo49647a() {
        m49670b("Canceling job: " + this.f19851f);
        this.f19853h.cancel(this.f19851f);
        return true;
    }

    /* renamed from: a */
    private static JobInfo m49672a(int i, ComponentName componentName, C6342a aVar, String str, String str2) {
        JobInfo.Builder builder = new JobInfo.Builder(i, componentName);
        int a = aVar.m49669a();
        int i2 = 4;
        if (a == 0) {
            i2 = 0;
        } else if (a == 1) {
            i2 = 1;
        } else if (a == 2) {
            i2 = 2;
        } else if (a != 3) {
            if (a != 4) {
                throw new UnsupportedOperationException();
            } else if (C6812ad.f22479a < 26) {
                throw new UnsupportedOperationException();
            }
        } else if (C6812ad.f22479a >= 24) {
            i2 = 3;
        } else {
            throw new UnsupportedOperationException();
        }
        builder.setRequiredNetworkType(i2);
        builder.setRequiresDeviceIdle(aVar.m49662c());
        builder.setRequiresCharging(aVar.m49664b());
        builder.setPersisted(true);
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString(f19848c, str);
        persistableBundle.putString(f19849d, str2);
        persistableBundle.putInt(f19850e, aVar.m49660d());
        builder.setExtras(persistableBundle);
        return builder.build();
    }

    /* loaded from: classes4.dex */
    public static final class PlatformSchedulerService extends JobService {
        @Override // android.app.job.JobService
        public boolean onStopJob(JobParameters jobParameters) {
            return false;
        }

        @Override // android.app.job.JobService
        public boolean onStartJob(JobParameters jobParameters) {
            PlatformScheduler.m49670b("PlatformSchedulerService started");
            PersistableBundle extras = jobParameters.getExtras();
            if (new C6342a(extras.getInt(PlatformScheduler.f19850e)).m49668a(this)) {
                PlatformScheduler.m49670b("Requirements are met");
                String string = extras.getString(PlatformScheduler.f19848c);
                String string2 = extras.getString(PlatformScheduler.f19849d);
                Intent intent = new Intent(string).setPackage(string2);
                PlatformScheduler.m49670b("Starting service action: " + string + " package: " + string2);
                C6812ad.m47790a((Context) this, intent);
                return false;
            }
            PlatformScheduler.m49670b("Requirements are not met");
            jobFinished(jobParameters, true);
            return false;
        }
    }
}
