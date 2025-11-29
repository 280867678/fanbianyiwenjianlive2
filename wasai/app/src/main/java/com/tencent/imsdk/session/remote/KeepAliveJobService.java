package com.tencent.imsdk.session.remote;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Build;
import com.tencent.imsdk.session.SessionWrapper;

@TargetApi(21)
@Deprecated
/* loaded from: classes.dex */
public class KeepAliveJobService extends JobService {
    private static final String TAG = "KeepAliveJobService";

    @Override // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters) {
        RLog.m5687i(TAG, "onStartJob");
        attemptToStartSessionService();
        addJob(jobParameters);
        return true;
    }

    @Override // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters) {
        RLog.m5687i(TAG, "onStopJob");
        return false;
    }

    private void attemptToStartSessionService() {
        if (!SessionWrapper.isServiceRunning(SessionService.class, getApplicationContext())) {
            Intent intent = new Intent(getApplicationContext(), SessionService.class);
            if (Build.VERSION.SDK_INT < 26) {
                RLog.m5687i(TAG, "startService SessionService");
                startService(intent);
            }
        }
    }

    public void addJob(JobParameters jobParameters) {
        if (Build.VERSION.SDK_INT >= 24) {
            JobInfo.Builder builder = new JobInfo.Builder(0, new ComponentName(getApplicationContext(), KeepAliveJobService.class));
            builder.setRequiredNetworkType(1);
            builder.setMinimumLatency(5000L);
            builder.setOverrideDeadline(10000L);
            JobInfo build = builder.build();
            JobScheduler jobScheduler = (JobScheduler) getSystemService("jobscheduler");
            if (jobScheduler != null) {
                jobScheduler.schedule(build);
            }
        }
        jobFinished(jobParameters, false);
    }
}
