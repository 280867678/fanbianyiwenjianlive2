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
import com.liulishuo.okdownload.core.listener.assist.Listener1Assist.Listener1Model;
import com.okdl.movie.download.M3U8DloaderTask;
import com.okdl.movie.download.log.LogDownloadUtil;
import com.seven.movie.common.utils.IOUtils;

public class TSFileListener extends DownloadListener1 {
    private M3U8DLoader eM3U8DLoader;
    private M3U8DloaderTask eM3U8DloaderTask;
    private SpeedCalculator speedCalculator;

    public void connected(@NonNull DownloadTask downloadTask, int i, long j, long j2) {
    }

    public void progress(@NonNull DownloadTask downloadTask, long j, long j2) {
    }

    public void retry(@NonNull DownloadTask downloadTask, @NonNull ResumeFailedCause resumeFailedCause) {
    }

    public void taskStart(@NonNull DownloadTask downloadTask, @NonNull Listener1Model listener1Model) {
    }

    public TSFileListener(M3U8DloaderTask m3U8DloaderTask, M3U8DLoader m3U8DLoader, SpeedCalculator speedCalculator) {
        this.eM3U8DloaderTask = m3U8DloaderTask;
        this.eM3U8DLoader = m3U8DLoader;
        this.speedCalculator = speedCalculator;
    }

    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception, @NonNull Listener1Model listener1Model) {
        listener1Model = new StringBuilder();
        listener1Model.append("ts download finish, ts name:");
        listener1Model.append(downloadTask.getFile());
        listener1Model.append(", task state:");
        listener1Model.append(endCause.name());
        Log.i("DDDD", listener1Model.toString());
        if (exception != null) {
            exception.printStackTrace();
        }
        log(downloadTask, exception);
    }

    public void fetchProgress(@NonNull DownloadTask downloadTask, int i, long j) {
        super.fetchProgress(downloadTask, i, j);
        this.speedCalculator.downloading(j);
        downloadTask = this.speedCalculator.speed();
        i = this.eM3U8DloaderTask.getmDloadTaskInfo();
        i.setNetSpeed(downloadTask);
        this.eM3U8DLoader.speed(i, i.getNetSpeed(), j);
        this.eM3U8DLoader.dloadFileSize(i, i.getDloadSize());
        i.calDloadPercent();
        this.eM3U8DLoader.progress(i, i.getDownPercent());
    }

    private void log(DownloadTask downloadTask, Exception exception) {
        if (exception != null) {
            StringBuffer stringBuffer = new StringBuffer();
            Object url = downloadTask.getUrl();
            downloadTask = downloadTask.getFile().getAbsolutePath();
            String str = ",";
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
