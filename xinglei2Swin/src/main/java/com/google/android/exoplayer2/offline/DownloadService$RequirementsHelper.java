package com.google.android.exoplayer2.offline;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.scheduler.Requirements;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher;
import com.google.android.exoplayer2.scheduler.RequirementsWatcher.Listener;
import com.google.android.exoplayer2.scheduler.Scheduler;
import com.google.android.exoplayer2.util.Util;

final class DownloadService$RequirementsHelper implements Listener {
    private final Context context;
    private final Requirements requirements;
    private final RequirementsWatcher requirementsWatcher;
    @Nullable
    private final Scheduler scheduler;
    private final Class<? extends DownloadService> serviceClass;

    private DownloadService$RequirementsHelper(Context context, Requirements requirements, @Nullable Scheduler scheduler, Class<? extends DownloadService> cls) {
        this.context = context;
        this.requirements = requirements;
        this.scheduler = scheduler;
        this.serviceClass = cls;
        this.requirementsWatcher = new RequirementsWatcher(context, this, requirements);
    }

    public void start() {
        this.requirementsWatcher.start();
    }

    public void stop() {
        this.requirementsWatcher.stop();
        Scheduler scheduler = this.scheduler;
        if (scheduler != null) {
            scheduler.cancel();
        }
    }

    public void requirementsMet(RequirementsWatcher requirementsWatcher) {
        startServiceWithAction("com.google.android.exoplayer.downloadService.action.START_DOWNLOADS");
        requirementsWatcher = this.scheduler;
        if (requirementsWatcher != null) {
            requirementsWatcher.cancel();
        }
    }

    public void requirementsNotMet(RequirementsWatcher requirementsWatcher) {
        startServiceWithAction("com.google.android.exoplayer.downloadService.action.STOP_DOWNLOADS");
        if (this.scheduler != null) {
            if (this.scheduler.schedule(this.requirements, this.context.getPackageName(), "com.google.android.exoplayer.downloadService.action.RESTART") == null) {
                Log.e("DownloadService", "Scheduling downloads failed.");
            }
        }
    }

    private void startServiceWithAction(String str) {
        Util.startForegroundService(this.context, new Intent(this.context, this.serviceClass).setAction(str).putExtra(DownloadService.KEY_FOREGROUND, true));
    }
}
