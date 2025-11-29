package com.liulishuo.okdownload.core.listener;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Model;

public abstract class DownloadListener3 extends DownloadListener1 {
    protected abstract void canceled(@NonNull DownloadTask downloadTask);

    protected abstract void completed(@NonNull DownloadTask downloadTask);

    protected abstract void error(@NonNull DownloadTask downloadTask, @NonNull Exception exception);

    protected abstract void started(@NonNull DownloadTask downloadTask);

    protected abstract void warn(@NonNull DownloadTask downloadTask);

    public final void taskStart(@NonNull DownloadTask downloadTask, @NonNull Listener1Model listener1Model) {
        started(downloadTask);
    }

    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception, @NonNull Listener1Model listener1Model) {
        switch (DownloadListener3$1.$SwitchMap$com$liulishuo$okdownload$core$cause$EndCause[endCause.ordinal()]) {
            case 1:
                completed(downloadTask);
                return;
            case 2:
                canceled(downloadTask);
                return;
            case 3:
            case 4:
                error(downloadTask, exception);
                return;
            case 5:
            case 6:
                warn(downloadTask);
                return;
            default:
                downloadTask = new StringBuilder();
                downloadTask.append("Don't support ");
                downloadTask.append(endCause);
                Util.w("DownloadListener3", downloadTask.toString());
                return;
        }
    }
}
