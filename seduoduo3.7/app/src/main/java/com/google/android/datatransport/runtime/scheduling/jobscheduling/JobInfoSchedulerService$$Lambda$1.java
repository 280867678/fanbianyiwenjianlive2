package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;

/* loaded from: classes.dex */
public final /* synthetic */ class JobInfoSchedulerService$$Lambda$1 implements Runnable {

    /* renamed from: a */
    public final JobInfoSchedulerService f13574a;

    /* renamed from: b */
    public final JobParameters f13575b;

    public JobInfoSchedulerService$$Lambda$1(JobInfoSchedulerService jobInfoSchedulerService, JobParameters jobParameters) {
        this.f13574a = jobInfoSchedulerService;
        this.f13575b = jobParameters;
    }

    /* renamed from: a */
    public static Runnable m30973a(JobInfoSchedulerService jobInfoSchedulerService, JobParameters jobParameters) {
        return new JobInfoSchedulerService$$Lambda$1(jobInfoSchedulerService, jobParameters);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f13574a.jobFinished(this.f13575b, false);
    }
}
