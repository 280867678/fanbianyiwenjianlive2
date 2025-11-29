package com.okdl.movie.download.dlistener;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.common.use.util.StringUtils;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.SpeedCalculator;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.listener.DownloadListener1;
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.data.DloadTaskInfo;
import com.okdl.movie.download.log.LogDownloadUtil;
import com.seven.movie.common.utils.IOUtils;
import com.seven.movie.commonres.utils.CommonUtils;

/* loaded from: classes8.dex */
public class TSFileListener extends DownloadListener1 {
    private M3U8DLoader eM3U8DLoader;
    private M3U8DloaderTask eM3U8DloaderTask;
    private SpeedCalculator speedCalculator;

    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
    public void connected(@NonNull DownloadTask downloadTask, int i, long j, long j2) {
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
    public void progress(@NonNull DownloadTask downloadTask, long j, long j2) {
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
    public void retry(@NonNull DownloadTask downloadTask, @NonNull ResumeFailedCause resumeFailedCause) {
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
    public void taskStart(@NonNull DownloadTask downloadTask, @NonNull Listener1Assist.Listener1Model listener1Model) {
    }

    public TSFileListener(M3U8DloaderTask m3U8DloaderTask, M3U8DLoader m3U8DLoader, SpeedCalculator speedCalculator) {
        this.eM3U8DloaderTask = m3U8DloaderTask;
        this.eM3U8DLoader = m3U8DLoader;
        this.speedCalculator = speedCalculator;
    }

    @Override // com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Callback
    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc, @NonNull Listener1Assist.Listener1Model listener1Model) {
        Log.i("DDDD", "ts download finish, ts name:" + downloadTask.getFile() + ", task state:" + endCause.name());
        if (exc != null) {
            exc.printStackTrace();
            String message = exc.getMessage();
            if (StringUtils.isNotEmpty(message) && message.contains("internal 403 with")) {
                this.eM3U8DloaderTask.stop();
                this.eM3U8DloaderTask.changeTaskState(16);
            }
        }
        log(downloadTask, exc);
    }

    @Override // com.liulishuo.okdownload.core.listener.DownloadListener1, com.liulishuo.okdownload.DownloadListener
    public void fetchProgress(@NonNull DownloadTask downloadTask, int i, long j) {
        super.fetchProgress(downloadTask, i, j);
        this.speedCalculator.downloading(j);
        String speed = this.speedCalculator.speed();
        DloadTaskInfo dloadTaskInfo = this.eM3U8DloaderTask.getmDloadTaskInfo();
        dloadTaskInfo.setNetSpeed(speed);
        this.eM3U8DLoader.speed(dloadTaskInfo, dloadTaskInfo.getNetSpeed(), j);
        this.eM3U8DLoader.dloadFileSize(dloadTaskInfo, dloadTaskInfo.getDloadSize());
        dloadTaskInfo.calDloadPercent();
        this.eM3U8DLoader.progress(dloadTaskInfo, dloadTaskInfo.getDownPercent());
    }

    private void log(DownloadTask downloadTask, Exception exc) {
        if (exc != null) {
            StringBuffer stringBuffer = new StringBuffer();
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
