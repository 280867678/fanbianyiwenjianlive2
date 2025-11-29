package com.liulishuo.okdownload;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.List;
import java.util.Map;

class UnifiedListenerManager$1 implements DownloadListener {
    final /* synthetic */ UnifiedListenerManager this$0;

    UnifiedListenerManager$1(UnifiedListenerManager unifiedListenerManager) {
        this.this$0 = unifiedListenerManager;
    }

    public void taskStart(@NonNull DownloadTask downloadTask) {
        DownloadListener[] access$000 = UnifiedListenerManager.access$000(downloadTask, this.this$0.realListenerMap);
        if (access$000 != null) {
            for (DownloadListener downloadListener : access$000) {
                if (downloadListener != null) {
                    downloadListener.taskStart(downloadTask);
                }
            }
        }
    }

    public void connectTrialStart(@NonNull DownloadTask downloadTask, @NonNull Map<String, List<String>> map) {
        DownloadListener[] access$000 = UnifiedListenerManager.access$000(downloadTask, this.this$0.realListenerMap);
        if (access$000 != null) {
            for (DownloadListener downloadListener : access$000) {
                if (downloadListener != null) {
                    downloadListener.connectTrialStart(downloadTask, map);
                }
            }
        }
    }

    public void connectTrialEnd(@NonNull DownloadTask downloadTask, int i, @NonNull Map<String, List<String>> map) {
        DownloadListener[] access$000 = UnifiedListenerManager.access$000(downloadTask, this.this$0.realListenerMap);
        if (access$000 != null) {
            for (DownloadListener downloadListener : access$000) {
                if (downloadListener != null) {
                    downloadListener.connectTrialEnd(downloadTask, i, map);
                }
            }
        }
    }

    public void downloadFromBeginning(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, @NonNull ResumeFailedCause resumeFailedCause) {
        DownloadListener[] access$000 = UnifiedListenerManager.access$000(downloadTask, this.this$0.realListenerMap);
        if (access$000 != null) {
            for (DownloadListener downloadListener : access$000) {
                if (downloadListener != null) {
                    downloadListener.downloadFromBeginning(downloadTask, breakpointInfo, resumeFailedCause);
                }
            }
        }
    }

    public void downloadFromBreakpoint(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
        DownloadListener[] access$000 = UnifiedListenerManager.access$000(downloadTask, this.this$0.realListenerMap);
        if (access$000 != null) {
            for (DownloadListener downloadListener : access$000) {
                if (downloadListener != null) {
                    downloadListener.downloadFromBreakpoint(downloadTask, breakpointInfo);
                }
            }
        }
    }

    public void connectStart(@NonNull DownloadTask downloadTask, int i, @NonNull Map<String, List<String>> map) {
        DownloadListener[] access$000 = UnifiedListenerManager.access$000(downloadTask, this.this$0.realListenerMap);
        if (access$000 != null) {
            for (DownloadListener downloadListener : access$000) {
                if (downloadListener != null) {
                    downloadListener.connectStart(downloadTask, i, map);
                }
            }
        }
    }

    public void connectEnd(@NonNull DownloadTask downloadTask, int i, int i2, @NonNull Map<String, List<String>> map) {
        DownloadListener[] access$000 = UnifiedListenerManager.access$000(downloadTask, this.this$0.realListenerMap);
        if (access$000 != null) {
            for (DownloadListener downloadListener : access$000) {
                if (downloadListener != null) {
                    downloadListener.connectEnd(downloadTask, i, i2, map);
                }
            }
        }
    }

    public void fetchStart(@NonNull DownloadTask downloadTask, int i, long j) {
        DownloadListener[] access$000 = UnifiedListenerManager.access$000(downloadTask, this.this$0.realListenerMap);
        if (access$000 != null) {
            for (DownloadListener downloadListener : access$000) {
                if (downloadListener != null) {
                    downloadListener.fetchStart(downloadTask, i, j);
                }
            }
        }
    }

    public void fetchProgress(@NonNull DownloadTask downloadTask, int i, long j) {
        DownloadListener[] access$000 = UnifiedListenerManager.access$000(downloadTask, this.this$0.realListenerMap);
        if (access$000 != null) {
            for (DownloadListener downloadListener : access$000) {
                if (downloadListener != null) {
                    downloadListener.fetchProgress(downloadTask, i, j);
                }
            }
        }
    }

    public void fetchEnd(@NonNull DownloadTask downloadTask, int i, long j) {
        DownloadListener[] access$000 = UnifiedListenerManager.access$000(downloadTask, this.this$0.realListenerMap);
        if (access$000 != null) {
            for (DownloadListener downloadListener : access$000) {
                if (downloadListener != null) {
                    downloadListener.fetchEnd(downloadTask, i, j);
                }
            }
        }
    }

    public void taskEnd(@NonNull DownloadTask downloadTask, @NonNull EndCause endCause, @Nullable Exception exception) {
        DownloadListener[] access$000 = UnifiedListenerManager.access$000(downloadTask, this.this$0.realListenerMap);
        if (access$000 != null) {
            for (DownloadListener downloadListener : access$000) {
                if (downloadListener != null) {
                    downloadListener.taskEnd(downloadTask, endCause, exception);
                }
            }
            if (this.this$0.autoRemoveListenerIdList.contains(Integer.valueOf(downloadTask.getId())) != null) {
                this.this$0.detachListener(downloadTask.getId());
            }
        }
    }
}
