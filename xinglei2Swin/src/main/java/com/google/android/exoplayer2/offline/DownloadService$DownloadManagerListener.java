package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.offline.DownloadManager.Listener;
import com.google.android.exoplayer2.offline.DownloadManager.TaskState;

final class DownloadService$DownloadManagerListener implements Listener {
    final /* synthetic */ DownloadService this$0;

    private DownloadService$DownloadManagerListener(DownloadService downloadService) {
        this.this$0 = downloadService;
    }

    public void onInitialized(DownloadManager downloadManager) {
        DownloadService.access$200(this.this$0);
    }

    public void onTaskStateChanged(DownloadManager downloadManager, TaskState taskState) {
        this.this$0.onTaskStateChanged(taskState);
        if (taskState.state == 1) {
            DownloadService.access$300(this.this$0).startPeriodicUpdates();
        } else {
            DownloadService.access$300(this.this$0).update();
        }
    }

    public final void onIdle(DownloadManager downloadManager) {
        DownloadService.access$400(this.this$0);
    }
}
