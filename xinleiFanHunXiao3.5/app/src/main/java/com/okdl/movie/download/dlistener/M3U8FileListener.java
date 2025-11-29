package com.okdl.movie.download.dlistener;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.NetworkPolicyException;
import com.liulishuo.okdownload.core.listener.DownloadListener3;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.log.LogDownloadUtil;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonres.utils.CommonUtils;
import java.util.List;
import java.util.Map;

/* loaded from: classes8.dex */
public class M3U8FileListener extends DownloadListener3 {
    private M3U8DloaderTask dLoaderTask;
    private int responseCode;

    @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
    protected void canceled(@NonNull DownloadTask downloadTask) {
    }

    @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
    protected void completed(@NonNull DownloadTask downloadTask) {
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
    public void connected(@NonNull DownloadTask downloadTask, int i, long j, long j2) {
    }

    @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
    protected void error(@NonNull DownloadTask downloadTask, @NonNull Exception exc) {
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
    public void progress(@NonNull DownloadTask downloadTask, long j, long j2) {
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
    public void retry(@NonNull DownloadTask downloadTask, @NonNull ResumeFailedCause resumeFailedCause) {
    }

    @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
    protected void started(@NonNull DownloadTask downloadTask) {
    }

    @Override // com.liulishuo.okdownload.core.listener.DownloadListener3
    protected void warn(@NonNull DownloadTask downloadTask) {
    }

    public M3U8FileListener(M3U8DloaderTask m3U8DloaderTask) {
        this.dLoaderTask = m3U8DloaderTask;
    }

    @Override // com.liulishuo.okdownload.core.listener.DownloadListener3, com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc, @NonNull Listener1Assist.Listener1Model listener1Model) {
        super.taskEnd(downloadTask, endCause, exc, listener1Model);
        if (endCause != EndCause.COMPLETED) {
            if (exc instanceof NetworkPolicyException) {
                this.dLoaderTask.changeTaskState(15);
            } else if (!this.dLoaderTask.changeM3U8Domain()) {
                if (exc == null) {
                    this.dLoaderTask.changeTaskState(9);
                } else {
                    String message = exc.getMessage();
                    if (!StringUtils.isNotEmpty(message) || !message.contains("internal 403 with")) {
                        this.dLoaderTask.changeTaskState(9);
                    } else {
                        this.dLoaderTask.changeTaskState(16);
                    }
                }
            } else {
                return;
            }
            log(downloadTask, exc);
            return;
        }
        this.dLoaderTask.changeTaskState(2);
        this.dLoaderTask.parseM3U8ToTsTask();
    }

    @Override // com.liulishuo.okdownload.core.listener.DownloadListener1, com.liulishuo.okdownload.DownloadListener
    public void connectEnd(@NonNull DownloadTask downloadTask, int i, int i2, @NonNull Map<String, List<String>> map) {
        super.connectEnd(downloadTask, i, i2, map);
        this.responseCode = i2;
    }

    private void log(DownloadTask downloadTask, Exception exc) {
        if (exc != null) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("responseCode");
            stringBuffer.append(":");
            stringBuffer.append(this.responseCode);
            stringBuffer.append(CommonUtils.COMMA_STR);
            String url = downloadTask.getUrl();
            String absolutePath = downloadTask.getFile().getAbsolutePath();
            if (exc != null) {
                stringBuffer.append(exc.getMessage());
                stringBuffer.append(CommonUtils.COMMA_STR);
            }
            if (StringUtils.isNotEmpty(url)) {
                stringBuffer.append(url);
                stringBuffer.append(CommonUtils.COMMA_STR);
            }
            if (StringUtils.isNotEmpty(absolutePath)) {
                stringBuffer.append(absolutePath);
            }
            stringBuffer.append(IOUtils.LINE_SEPARATOR_UNIX);
            LogDownloadUtil.m1300i(stringBuffer.toString());
        }
    }
}
