package com.liulishuo.okdownload.core.listener;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadListener;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.List;
import java.util.Map;

public class DownloadListenerBunch implements DownloadListener {
    @NonNull
    final DownloadListener[] listenerList;

    DownloadListenerBunch(@NonNull DownloadListener[] downloadListenerArr) {
        this.listenerList = downloadListenerArr;
    }

    public void taskStart(@NonNull DownloadTask downloadTask) {
        for (DownloadListener taskStart : this.listenerList) {
            taskStart.taskStart(downloadTask);
        }
    }

    public void connectTrialStart(@NonNull DownloadTask downloadTask, @NonNull Map<String, List<String>> map) {
        for (DownloadListener connectTrialStart : this.listenerList) {
            connectTrialStart.connectTrialStart(downloadTask, map);
        }
    }

    public void connectTrialEnd(@NonNull DownloadTask downloadTask, int i, @NonNull Map<String, List<String>> map) {
        for (DownloadListener connectTrialEnd : this.listenerList) {
            connectTrialEnd.connectTrialEnd(downloadTask, i, map);
        }
    }

    public void downloadFromBeginning(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull ResumeFailedCause resumeFailedCause) {
        for (DownloadListener downloadFromBeginning : this.listenerList) {
            downloadFromBeginning.downloadFromBeginning(downloadTask, breakpointInfo, resumeFailedCause);
        }
    }

    public void downloadFromBreakpoint(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
        for (DownloadListener downloadFromBreakpoint : this.listenerList) {
            downloadFromBreakpoint.downloadFromBreakpoint(downloadTask, breakpointInfo);
        }
    }

    public void connectStart(@NonNull DownloadTask downloadTask, int i, @NonNull Map<String, List<String>> map) {
        for (DownloadListener connectStart : this.listenerList) {
            connectStart.connectStart(downloadTask, i, map);
        }
    }

    public void connectEnd(@NonNull DownloadTask downloadTask, int i, int i2, @NonNull Map<String, List<String>> map) {
        for (DownloadListener connectEnd : this.listenerList) {
            connectEnd.connectEnd(downloadTask, i, i2, map);
        }
    }

    public void fetchStart(@NonNull DownloadTask downloadTask, int i, long j) {
        for (DownloadListener fetchStart : this.listenerList) {
            fetchStart.fetchStart(downloadTask, i, j);
        }
    }

    public void fetchProgress(@NonNull DownloadTask downloadTask, int i, long j) {
        for (DownloadListener fetchProgress : this.listenerList) {
            fetchProgress.fetchProgress(downloadTask, i, j);
        }
    }

    public void fetchEnd(@NonNull DownloadTask downloadTask, int i, long j) {
        for (DownloadListener fetchEnd : this.listenerList) {
            fetchEnd.fetchEnd(downloadTask, i, j);
        }
    }

    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception) {
        for (DownloadListener taskEnd : this.listenerList) {
            taskEnd.taskEnd(downloadTask, endCause, exception);
        }
    }

    public boolean contain(DownloadListener downloadListener) {
        for (DownloadListener downloadListener2 : this.listenerList) {
            if (downloadListener2 == downloadListener) {
                return true;
            }
        }
        return false;
    }

    public int indexOf(DownloadListener downloadListener) {
        int i = 0;
        while (true) {
            DownloadListener[] downloadListenerArr = this.listenerList;
            if (i >= downloadListenerArr.length) {
                return -1;
            }
            if (downloadListenerArr[i] == downloadListener) {
                return i;
            }
            i++;
        }
    }
}
