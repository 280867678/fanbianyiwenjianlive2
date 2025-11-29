package com.eg.android.AlipayGphone.a17a0c4424e01.cacheDownload;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import android.util.Log;
import com.liulishuo.okdownload.DownloadListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.List;
import java.util.Map;

public class CacheDownloadListener implements DownloadListener {
    private static String tag = "CacheDownloadListener";
    private CacheDownloadSimpleListener cacheDownloadSimpleListener;
    private CacheDownloadChildTask childTask;
    private int tryCount = 10;
    private volatile int tryTimes = 0;

    @Override // com.liulishuo.okdownload.DownloadListener
    public void connectEnd(@NonNull DownloadTask downloadTask, int i, int i2, @NonNull Map<String, List<String>> map) {
    }

    @Override // com.liulishuo.okdownload.DownloadListener
    public void connectStart(@NonNull DownloadTask downloadTask, int i, @NonNull Map<String, List<String>> map) {
    }

    @Override // com.liulishuo.okdownload.DownloadListener
    public void connectTrialEnd(@NonNull DownloadTask downloadTask, int i, @NonNull Map<String, List<String>> map) {
    }

    @Override // com.liulishuo.okdownload.DownloadListener
    public void connectTrialStart(@NonNull DownloadTask downloadTask, @NonNull Map<String, List<String>> map) {
    }

    @Override // com.liulishuo.okdownload.DownloadListener
    public void downloadFromBeginning(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull ResumeFailedCause resumeFailedCause) {
    }

    @Override // com.liulishuo.okdownload.DownloadListener
    public void downloadFromBreakpoint(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
    }

    @Override // com.liulishuo.okdownload.DownloadListener
    public void fetchEnd(@NonNull DownloadTask downloadTask, int i, long j) {
    }

    @Override // com.liulishuo.okdownload.DownloadListener
    public void fetchProgress(@NonNull DownloadTask downloadTask, int i, long j) {
    }

    @Override // com.liulishuo.okdownload.DownloadListener
    public void fetchStart(@NonNull DownloadTask downloadTask, int i, long j) {
    }

    @Override // com.liulishuo.okdownload.DownloadListener
    public void taskStart(@NonNull DownloadTask downloadTask) {
    }

    public CacheDownloadListener(int i, CacheDownloadChildTask cacheDownloadChildTask, CacheDownloadSimpleListener cacheDownloadSimpleListener2) {
        this.tryCount = i;
        this.childTask = cacheDownloadChildTask;
        this.cacheDownloadSimpleListener = cacheDownloadSimpleListener2;
    }

    @Override // com.liulishuo.okdownload.DownloadListener
    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exc) {
        if (endCause == EndCause.COMPLETED) {
            this.cacheDownloadSimpleListener.onChildTaskSuccess();
            return;
        }
        if (exc != null) {
            Log.d(tag, exc.getMessage());
        }
        this.tryTimes++;
        if (this.tryTimes >= this.tryCount) {
            Log.d(tag, "下载失败，达到重试最大值" + this.tryCount + ",触发任务失败");
            this.cacheDownloadSimpleListener.onChildTaskFailure();
            return;
        }
        Log.d(tag, "下载失败，第" + this.tryTimes + "重试,可重试次数" + this.tryCount);
        this.cacheDownloadSimpleListener.onEveryTimeFailure(this.tryTimes);
    }
}
