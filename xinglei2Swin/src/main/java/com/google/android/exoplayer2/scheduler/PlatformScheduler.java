package com.google.android.exoplayer2.scheduler;

import android.annotation.TargetApi;
import android.app.job.JobInfo;
import android.app.job.JobInfo.Builder;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import androidx.annotation.RequiresPermission;
import com.google.android.exoplayer2.util.Util;

@TargetApi(21)
public final class PlatformScheduler implements Scheduler {
    private static final String KEY_REQUIREMENTS = "requirements";
    private static final String KEY_SERVICE_ACTION = "service_action";
    private static final String KEY_SERVICE_PACKAGE = "service_package";
    private static final String TAG = "PlatformScheduler";
    private final int jobId;
    private final JobScheduler jobScheduler;
    private final ComponentName jobServiceComponentName;

    private static void logd(String str) {
    }

    @RequiresPermission("android.permission.RECEIVE_BOOT_COMPLETED")
    public PlatformScheduler(Context context, int i) {
        this.jobId = i;
        this.jobServiceComponentName = new ComponentName(context, PlatformScheduler$PlatformSchedulerService.class);
        this.jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
    }

    public boolean schedule(Requirements requirements, String str, String str2) {
        requirements = this.jobScheduler.schedule(buildJobInfo(this.jobId, this.jobServiceComponentName, requirements, str2, str));
        str = new StringBuilder();
        str.append("Scheduling job: ");
        str.append(this.jobId);
        str.append(" result: ");
        str.append(requirements);
        logd(str.toString());
        return requirements == 1 ? true : null;
    }

    public boolean cancel() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Canceling job: ");
        stringBuilder.append(this.jobId);
        logd(stringBuilder.toString());
        this.jobScheduler.cancel(this.jobId);
        return true;
    }

    private static JobInfo buildJobInfo(int i, ComponentName componentName, Requirements requirements, String str, String str2) {
        Builder builder = new Builder(i, componentName);
        i = requirements.getRequiredNetworkType();
        componentName = 4;
        if (i == 0) {
            componentName = null;
        } else if (i == 1) {
            componentName = true;
        } else if (i == 2) {
            componentName = 2;
        } else if (i != 3) {
            if (i != 4) {
                throw new UnsupportedOperationException();
            } else if (Util.SDK_INT < 26) {
                throw new UnsupportedOperationException();
            }
        } else if (Util.SDK_INT >= 24) {
            componentName = 3;
        } else {
            throw new UnsupportedOperationException();
        }
        builder.setRequiredNetworkType(componentName);
        builder.setRequiresDeviceIdle(requirements.isIdleRequired());
        builder.setRequiresCharging(requirements.isChargingRequired());
        builder.setPersisted(true);
        i = new PersistableBundle();
        i.putString(KEY_SERVICE_ACTION, str);
        i.putString(KEY_SERVICE_PACKAGE, str2);
        i.putInt(KEY_REQUIREMENTS, requirements.getRequirementsData());
        builder.setExtras(i);
        return builder.build();
    }
}
