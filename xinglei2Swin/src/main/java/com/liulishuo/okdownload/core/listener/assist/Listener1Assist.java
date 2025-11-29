package com.liulishuo.okdownload.core.listener.assist;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import java.util.concurrent.atomic.AtomicLong;

public class Listener1Assist implements ListenerAssist, ListenerModelHandler$ModelCreator<Listener1Model> {
    private Listener1Assist$Listener1Callback callback;
    private final ListenerModelHandler<Listener1Model> modelHandler;

    public static class Listener1Model implements ListenerModelHandler$ListenerModel {
        int blockCount;
        final AtomicLong currentOffset = new AtomicLong();
        final int id;
        volatile Boolean isFirstConnect;
        Boolean isFromResumed;
        Boolean isStarted;
        long totalLength;

        Listener1Model(int i) {
            this.id = i;
        }

        public long getTotalLength() {
            return this.totalLength;
        }

        public int getId() {
            return this.id;
        }

        public void onInfoValid(@NonNull BreakpointInfo breakpointInfo) {
            this.blockCount = breakpointInfo.getBlockCount();
            this.totalLength = breakpointInfo.getTotalLength();
            this.currentOffset.set(breakpointInfo.getTotalOffset());
            boolean z = false;
            if (this.isStarted == null) {
                this.isStarted = Boolean.valueOf(false);
            }
            if (this.isFromResumed == null) {
                if (this.currentOffset.get() > 0) {
                    z = true;
                }
                this.isFromResumed = Boolean.valueOf(z);
            }
            if (this.isFirstConnect == null) {
                this.isFirstConnect = Boolean.valueOf(true);
            }
        }
    }

    public Listener1Assist() {
        this.modelHandler = new ListenerModelHandler(this);
    }

    Listener1Assist(ListenerModelHandler<Listener1Model> listenerModelHandler) {
        this.modelHandler = listenerModelHandler;
    }

    public void setCallback(@NonNull Listener1Assist$Listener1Callback listener1Assist$Listener1Callback) {
        this.callback = listener1Assist$Listener1Callback;
    }

    public void taskStart(DownloadTask downloadTask) {
        Listener1Model listener1Model = (Listener1Model) this.modelHandler.addAndGetModel(downloadTask, null);
        Listener1Assist$Listener1Callback listener1Assist$Listener1Callback = this.callback;
        if (listener1Assist$Listener1Callback != null) {
            listener1Assist$Listener1Callback.taskStart(downloadTask, listener1Model);
        }
    }

    public void taskEnd(DownloadTask downloadTask, EndCause endCause, @Nullable Exception exception) {
        Listener1Model listener1Model = (Listener1Model) this.modelHandler.removeOrCreate(downloadTask, downloadTask.getInfo());
        Listener1Assist$Listener1Callback listener1Assist$Listener1Callback = this.callback;
        if (listener1Assist$Listener1Callback != null) {
            listener1Assist$Listener1Callback.taskEnd(downloadTask, endCause, exception, listener1Model);
        }
    }

    public void downloadFromBeginning(DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, ResumeFailedCause resumeFailedCause) {
        Listener1Model listener1Model = (Listener1Model) this.modelHandler.getOrRecoverModel(downloadTask, breakpointInfo);
        if (listener1Model != null) {
            listener1Model.onInfoValid(breakpointInfo);
            if (listener1Model.isStarted.booleanValue() != null) {
                breakpointInfo = this.callback;
                if (breakpointInfo != null) {
                    breakpointInfo.retry(downloadTask, resumeFailedCause);
                }
            }
            listener1Model.isStarted = Boolean.valueOf(true);
            listener1Model.isFromResumed = Boolean.valueOf(null);
            listener1Model.isFirstConnect = Boolean.valueOf(true);
        }
    }

    public void downloadFromBreakpoint(DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
        Listener1Model listener1Model = (Listener1Model) this.modelHandler.getOrRecoverModel(downloadTask, breakpointInfo);
        if (listener1Model != null) {
            listener1Model.onInfoValid(breakpointInfo);
            listener1Model.isStarted = Boolean.valueOf(true);
            listener1Model.isFromResumed = Boolean.valueOf(true);
            listener1Model.isFirstConnect = Boolean.valueOf(true);
        }
    }

    public void connectEnd(DownloadTask downloadTask) {
        Listener1Model listener1Model = (Listener1Model) this.modelHandler.getOrRecoverModel(downloadTask, downloadTask.getInfo());
        if (listener1Model != null) {
            if (listener1Model.isFromResumed.booleanValue() && listener1Model.isFirstConnect.booleanValue()) {
                listener1Model.isFirstConnect = Boolean.valueOf(false);
            }
            Listener1Assist$Listener1Callback listener1Assist$Listener1Callback = this.callback;
            if (listener1Assist$Listener1Callback != null) {
                listener1Assist$Listener1Callback.connected(downloadTask, listener1Model.blockCount, listener1Model.currentOffset.get(), listener1Model.totalLength);
            }
        }
    }

    public void fetchProgress(DownloadTask downloadTask, long j) {
        Listener1Model listener1Model = (Listener1Model) this.modelHandler.getOrRecoverModel(downloadTask, downloadTask.getInfo());
        if (listener1Model != null) {
            listener1Model.currentOffset.addAndGet(j);
            Listener1Assist$Listener1Callback listener1Assist$Listener1Callback = this.callback;
            if (listener1Assist$Listener1Callback != null) {
                listener1Assist$Listener1Callback.progress(downloadTask, listener1Model.currentOffset.get(), listener1Model.totalLength);
            }
        }
    }

    public boolean isAlwaysRecoverAssistModel() {
        return this.modelHandler.isAlwaysRecoverAssistModel();
    }

    public void setAlwaysRecoverAssistModel(boolean z) {
        this.modelHandler.setAlwaysRecoverAssistModel(z);
    }

    public void setAlwaysRecoverAssistModelIfNotSet(boolean z) {
        this.modelHandler.setAlwaysRecoverAssistModelIfNotSet(z);
    }

    public Listener1Model create(int i) {
        return new Listener1Model(i);
    }
}
