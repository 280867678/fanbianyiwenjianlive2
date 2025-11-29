package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import tencent.p307j4.AutoValue_TransportContext;
import tencent.p307j4.TransportContext;
import tencent.p307j4.TransportRuntime;
import tencent.p524q4.RunnableC4459d;
import tencent.p524q4.Uploader;
import tencent.p648u4.PriorityMapping;

/* loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    @Override // android.app.job.JobService
    public boolean onStartJob(final JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        TransportRuntime.m7832b(getApplicationContext());
        TransportContext.AbstractC2588a a = TransportContext.m7840a();
        a.mo7835b(string);
        a.mo7834c(PriorityMapping.m3128b(i));
        if (string2 != null) {
            ((AutoValue_TransportContext.C2583b) a).f11458b = Base64.decode(string2, 0);
        }
        Uploader tVar = TransportRuntime.m7833a().f11491d;
        tVar.f17712e.execute(new RunnableC4459d(tVar, a.mo7836a(), i2, new Runnable() { // from class: tencent.q4.c
            @Override // java.lang.Runnable
            public final void run() {
                JobInfoSchedulerService.this.jobFinished(jobParameters, false);
            }
        }));
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
