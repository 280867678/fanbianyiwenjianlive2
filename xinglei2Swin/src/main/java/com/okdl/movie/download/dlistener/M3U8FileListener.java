package com.okdl.movie.download.dlistener;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.NetworkPolicyException;
import com.liulishuo.okdownload.core.listener.DownloadListener3;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Model;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.log.LogDownloadUtil;
import com.seven.movie.common.utils.IOUtils;
import java.util.List;
import java.util.Map;

public class M3U8FileListener extends DownloadListener3 {
    private M3U8DloaderTask dLoaderTask;
    private int responseCode;

    protected void canceled(@NonNull DownloadTask downloadTask) {
    }

    protected void completed(@NonNull DownloadTask downloadTask) {
    }

    public void connected(@NonNull DownloadTask downloadTask, int i, long j, long j2) {
    }

    protected void error(@NonNull DownloadTask downloadTask, @NonNull Exception exception) {
    }

    public void progress(@NonNull DownloadTask downloadTask, long j, long j2) {
    }

    public void retry(@NonNull DownloadTask downloadTask, @NonNull ResumeFailedCause resumeFailedCause) {
    }

    protected void started(@NonNull DownloadTask downloadTask) {
    }

    protected void warn(@NonNull DownloadTask downloadTask) {
    }

    public M3U8FileListener(M3U8DloaderTask m3U8DloaderTask) {
        this.dLoaderTask = m3U8DloaderTask;
    }

    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception, @NonNull Listener1Model listener1Model) {
        super.taskEnd(downloadTask, endCause, exception, listener1Model);
        if (endCause != EndCause.COMPLETED) {
            if ((exception instanceof NetworkPolicyException) != null) {
                this.dLoaderTask.changeTaskState(15);
            } else if (this.dLoaderTask.changeM3U8Domain() == null) {
                this.dLoaderTask.changeTaskState(9);
            } else {
                return;
            }
            log(downloadTask, exception);
        } else {
            this.dLoaderTask.changeTaskState(2);
            this.dLoaderTask.parseM3U8ToTsTask();
        }
    }

    public void connectEnd(@NonNull DownloadTask downloadTask, int i, int i2, @NonNull Map<String, List<String>> map) {
        super.connectEnd(downloadTask, i, i2, map);
        this.responseCode = i2;
    }

    private void log(DownloadTask downloadTask, Exception exception) {
        if (exception != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("responseCode");
            stringBuffer.append(":");
            stringBuffer.append(this.responseCode);
            String str = ",";
            stringBuffer.append(str);
            Object url = downloadTask.getUrl();
            downloadTask = downloadTask.getFile().getAbsolutePath();
            if (exception != null) {
                stringBuffer.append(exception.getMessage());
                stringBuffer.append(str);
            }
            if (StringUtils.isNotEmpty(url) != null) {
                stringBuffer.append(url);
                stringBuffer.append(str);
            }
            if (StringUtils.isNotEmpty(downloadTask) != null) {
                stringBuffer.append(downloadTask);
            }
            stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
            LogDownloadUtil.i(stringBuffer.toString());
        }
    }
}
