package com.liulishuo.okdownload;

import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.listener.DownloadListener1;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Model;
import java.util.List;
import java.util.Map;

class DownloadContext$DomainCheckListener extends DownloadListener1 {
    final /* synthetic */ DownloadContext this$0;

    public void connected(@NonNull DownloadTask downloadTask, int i, long j, long j2) {
    }

    public void progress(@NonNull DownloadTask downloadTask, long j, long j2) {
    }

    public void retry(@NonNull DownloadTask downloadTask, @NonNull ResumeFailedCause resumeFailedCause) {
    }

    DownloadContext$DomainCheckListener(DownloadContext downloadContext) {
        this.this$0 = downloadContext;
    }

    public void taskStart(@NonNull DownloadTask downloadTask, @NonNull Listener1Model listener1Model) {
        if (DownloadContext.access$300(this.this$0) != null) {
            DownloadContext.access$300(this.this$0).taskStart(downloadTask);
        }
    }

    public void connectTrialStart(@NonNull DownloadTask downloadTask, @NonNull Map<String, List<String>> map) {
        super.connectTrialStart(downloadTask, map);
        if (DownloadContext.access$300(this.this$0) != null) {
            DownloadContext.access$300(this.this$0).connectTrialStart(downloadTask, map);
        }
    }

    public void connectTrialEnd(@NonNull DownloadTask downloadTask, int i, @NonNull Map<String, List<String>> map) {
        super.connectTrialEnd(downloadTask, i, map);
        if (DownloadContext.access$300(this.this$0) != null) {
            DownloadContext.access$300(this.this$0).connectTrialEnd(downloadTask, i, map);
        }
    }

    public void fetchProgress(@NonNull DownloadTask downloadTask, int i, long j) {
        super.fetchProgress(downloadTask, i, j);
        if (DownloadContext.access$300(this.this$0) != null) {
            DownloadContext.access$300(this.this$0).fetchProgress(downloadTask, i, j);
        }
    }

    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception, @NonNull Listener1Model listener1Model) {
        if (!(exception == null || endCause == EndCause.COMPLETED)) {
            if (endCause != EndCause.LAST_COMPLETED) {
                listener1Model = DownloadContext.access$000(this.this$0).changeSourceUrl(downloadTask.getUrl());
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("change matchUrl:");
                stringBuilder.append(listener1Model);
                Log.i("DDDDD", stringBuilder.toString());
                if (!TextUtils.isEmpty(listener1Model)) {
                    downloadTask.setUrl(listener1Model);
                    downloadTask.reExecute();
                } else if (DownloadContext.access$300(this.this$0) != null) {
                    DownloadContext.access$300(this.this$0).taskEnd(downloadTask, endCause, exception);
                }
                return;
            }
        }
        if (DownloadContext.access$300(this.this$0) != null) {
            DownloadContext.access$300(this.this$0).taskEnd(downloadTask, endCause, exception);
        }
    }
}
