package com.liulishuo.okdownload.core.dispatcher;

import android.os.Handler;
import android.os.SystemClock;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadListener;
import com.liulishuo.okdownload.DownloadMonitor;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.DownloadTask$TaskHideWrapper;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.Util;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.List;
import java.util.Map;

class CallbackDispatcher$DefaultTransmitListener implements DownloadListener {
    @NonNull
    private final Handler uiHandler;

    CallbackDispatcher$DefaultTransmitListener(@NonNull Handler handler) {
        this.uiHandler = handler;
    }

    public void taskStart(@NonNull DownloadTask downloadTask) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("taskStart: ");
        stringBuilder.append(downloadTask.getId());
        Util.d("CallbackDispatcher", stringBuilder.toString());
        inspectTaskStart(downloadTask);
        if (downloadTask.isAutoCallbackToUIThread()) {
            this.uiHandler.post(new CallbackDispatcher$DefaultTransmitListener$1(this, downloadTask));
        } else {
            downloadTask.getListener().taskStart(downloadTask);
        }
    }

    public void connectTrialStart(@NonNull DownloadTask downloadTask, @NonNull Map<String, List<String>> map) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("-----> start trial task(");
        stringBuilder.append(downloadTask.getId());
        stringBuilder.append(") ");
        stringBuilder.append(map);
        Util.d("CallbackDispatcher", stringBuilder.toString());
        if (downloadTask.isAutoCallbackToUIThread()) {
            this.uiHandler.post(new CallbackDispatcher$DefaultTransmitListener$2(this, downloadTask, map));
        } else {
            downloadTask.getListener().connectTrialStart(downloadTask, map);
        }
    }

    public void connectTrialEnd(@NonNull DownloadTask downloadTask, int i, @NonNull Map<String, List<String>> map) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<----- finish trial task(");
        stringBuilder.append(downloadTask.getId());
        stringBuilder.append(") code[");
        stringBuilder.append(i);
        stringBuilder.append("]");
        stringBuilder.append(map);
        Util.d("CallbackDispatcher", stringBuilder.toString());
        if (downloadTask.isAutoCallbackToUIThread()) {
            this.uiHandler.post(new CallbackDispatcher$DefaultTransmitListener$3(this, downloadTask, i, map));
        } else {
            downloadTask.getListener().connectTrialEnd(downloadTask, i, map);
        }
    }

    public void downloadFromBeginning(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull ResumeFailedCause resumeFailedCause) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("downloadFromBeginning: ");
        stringBuilder.append(downloadTask.getId());
        Util.d("CallbackDispatcher", stringBuilder.toString());
        inspectDownloadFromBeginning(downloadTask, breakpointInfo, resumeFailedCause);
        if (downloadTask.isAutoCallbackToUIThread()) {
            this.uiHandler.post(new CallbackDispatcher$DefaultTransmitListener$4(this, downloadTask, breakpointInfo, resumeFailedCause));
        } else {
            downloadTask.getListener().downloadFromBeginning(downloadTask, breakpointInfo, resumeFailedCause);
        }
    }

    public void downloadFromBreakpoint(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("downloadFromBreakpoint: ");
        stringBuilder.append(downloadTask.getId());
        Util.d("CallbackDispatcher", stringBuilder.toString());
        inspectDownloadFromBreakpoint(downloadTask, breakpointInfo);
        if (downloadTask.isAutoCallbackToUIThread()) {
            this.uiHandler.post(new CallbackDispatcher$DefaultTransmitListener$5(this, downloadTask, breakpointInfo));
        } else {
            downloadTask.getListener().downloadFromBreakpoint(downloadTask, breakpointInfo);
        }
    }

    public void connectStart(@NonNull DownloadTask downloadTask, int i, @NonNull Map<String, List<String>> map) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("-----> start connection task(");
        stringBuilder.append(downloadTask.getId());
        stringBuilder.append(") block(");
        stringBuilder.append(i);
        stringBuilder.append(") ");
        stringBuilder.append(map);
        Util.d("CallbackDispatcher", stringBuilder.toString());
        if (downloadTask.isAutoCallbackToUIThread()) {
            this.uiHandler.post(new CallbackDispatcher$DefaultTransmitListener$6(this, downloadTask, i, map));
        } else {
            downloadTask.getListener().connectStart(downloadTask, i, map);
        }
    }

    public void connectEnd(@NonNull DownloadTask downloadTask, int i, int i2, @NonNull Map<String, List<String>> map) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("<----- finish connection task(");
        stringBuilder.append(downloadTask.getId());
        stringBuilder.append(") block(");
        stringBuilder.append(i);
        stringBuilder.append(") code[");
        stringBuilder.append(i2);
        stringBuilder.append("]");
        stringBuilder.append(map);
        Util.d("CallbackDispatcher", stringBuilder.toString());
        if (downloadTask.isAutoCallbackToUIThread()) {
            this.uiHandler.post(new CallbackDispatcher$DefaultTransmitListener$7(this, downloadTask, i, i2, map));
        } else {
            downloadTask.getListener().connectEnd(downloadTask, i, i2, map);
        }
    }

    public void fetchStart(@NonNull DownloadTask downloadTask, int i, long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fetchStart: ");
        stringBuilder.append(downloadTask.getId());
        Util.d("CallbackDispatcher", stringBuilder.toString());
        if (downloadTask.isAutoCallbackToUIThread()) {
            this.uiHandler.post(new CallbackDispatcher$DefaultTransmitListener$8(this, downloadTask, i, j));
        } else {
            downloadTask.getListener().fetchStart(downloadTask, i, j);
        }
    }

    public void fetchProgress(@NonNull DownloadTask downloadTask, int i, long j) {
        if (downloadTask.getMinIntervalMillisCallbackProcess() > 0) {
            DownloadTask$TaskHideWrapper.setLastCallbackProcessTs(downloadTask, SystemClock.uptimeMillis());
        }
        if (downloadTask.isAutoCallbackToUIThread()) {
            this.uiHandler.post(new CallbackDispatcher$DefaultTransmitListener$9(this, downloadTask, i, j));
        } else {
            downloadTask.getListener().fetchProgress(downloadTask, i, j);
        }
    }

    public void fetchEnd(@NonNull DownloadTask downloadTask, int i, long j) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("fetchEnd: ");
        stringBuilder.append(downloadTask.getId());
        Util.d("CallbackDispatcher", stringBuilder.toString());
        if (downloadTask.isAutoCallbackToUIThread()) {
            this.uiHandler.post(new CallbackDispatcher$DefaultTransmitListener$10(this, downloadTask, i, j));
        } else {
            downloadTask.getListener().fetchEnd(downloadTask, i, j);
        }
    }

    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception) {
        if (endCause == EndCause.ERROR) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("taskEnd: ");
            stringBuilder.append(downloadTask.getId());
            String str = ConstantUtils.PLACEHOLDER_STR_ONE;
            stringBuilder.append(str);
            stringBuilder.append(endCause);
            stringBuilder.append(str);
            stringBuilder.append(exception);
            Util.d("CallbackDispatcher", stringBuilder.toString());
        }
        inspectTaskEnd(downloadTask, endCause, exception);
        if (downloadTask.isAutoCallbackToUIThread()) {
            this.uiHandler.post(new CallbackDispatcher$DefaultTransmitListener$11(this, downloadTask, endCause, exception));
        } else {
            downloadTask.getListener().taskEnd(downloadTask, endCause, exception);
        }
    }

    void inspectDownloadFromBreakpoint(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
        DownloadMonitor monitor = OkDownload.with().getMonitor();
        if (monitor != null) {
            monitor.taskDownloadFromBreakpoint(downloadTask, breakpointInfo);
        }
    }

    void inspectDownloadFromBeginning(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull ResumeFailedCause resumeFailedCause) {
        DownloadMonitor monitor = OkDownload.with().getMonitor();
        if (monitor != null) {
            monitor.taskDownloadFromBeginning(downloadTask, breakpointInfo, resumeFailedCause);
        }
    }

    void inspectTaskStart(DownloadTask downloadTask) {
        DownloadMonitor monitor = OkDownload.with().getMonitor();
        if (monitor != null) {
            monitor.taskStart(downloadTask);
        }
    }

    void inspectTaskEnd(DownloadTask downloadTask, EndCause endCause, @Nullable Exception exception) {
        DownloadMonitor monitor = OkDownload.with().getMonitor();
        if (monitor != null) {
            monitor.taskEnd(downloadTask, endCause, exception);
        }
    }
}
