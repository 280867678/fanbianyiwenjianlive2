package com.liulishuo.okdownload.core.download;

import android.support.annotation.NonNull;
import android.support.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.OkDownload;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.ResumeFailedCause;
import com.liulishuo.okdownload.core.exception.FileBusyAfterRunException;
import com.liulishuo.okdownload.core.exception.ServerCanceledException;
import java.io.IOException;

public class BreakpointRemoteCheck {
    private boolean acceptRange;
    ResumeFailedCause failedCause;
    @NonNull
    private final BreakpointInfo info;
    private long instanceLength;
    private boolean resumable;
    @NonNull
    private final DownloadTask task;

    /* access modifiers changed from: package-private */
    public boolean isTrialSpecialPass(int i, long j, boolean z) {
        return i == 416 && j >= 0 && z;
    }

    public BreakpointRemoteCheck(@NonNull DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo) {
        this.task = downloadTask;
        this.info = breakpointInfo;
    }

    public String toString() {
        return "acceptRange[" + this.acceptRange + "] " + "resumable[" + this.resumable + "] " + "failedCause[" + this.failedCause + "] " + "instanceLength[" + this.instanceLength + "] " + super.toString();
    }

    @Nullable
    public ResumeFailedCause getCause() {
        return this.failedCause;
    }

    @NonNull
    public ResumeFailedCause getCauseOrThrow() {
        ResumeFailedCause resumeFailedCause = this.failedCause;
        if (resumeFailedCause != null) {
            return resumeFailedCause;
        }
        throw new IllegalStateException("No cause find with resumable: " + this.resumable);
    }

    public boolean isResumable() {
        return this.resumable;
    }

    public boolean isAcceptRange() {
        return this.acceptRange;
    }

    public long getInstanceLength() {
        return this.instanceLength;
    }

    public void check() throws IOException {
        DownloadStrategy downloadStrategy = OkDownload.with().downloadStrategy();
        ConnectTrial createConnectTrial = createConnectTrial();
        createConnectTrial.executeTrial();
        boolean isAcceptRange = createConnectTrial.isAcceptRange();
        boolean isChunked = createConnectTrial.isChunked();
        long instanceLength2 = createConnectTrial.getInstanceLength();
        String responseEtag = createConnectTrial.getResponseEtag();
        String responseFilename = createConnectTrial.getResponseFilename();
        int responseCode = createConnectTrial.getResponseCode();
        downloadStrategy.validFilenameFromResponse(responseFilename, this.task, this.info);
        this.info.setChunked(isChunked);
        this.info.setEtag(responseEtag);
        if (!OkDownload.with().downloadDispatcher().isFileConflictAfterRun(this.task)) {
            boolean z = true;
            ResumeFailedCause preconditionFailedCause = downloadStrategy.getPreconditionFailedCause(responseCode, this.info.getTotalOffset() != 0, this.info, responseEtag);
            this.resumable = preconditionFailedCause == null;
            this.failedCause = preconditionFailedCause;
            this.instanceLength = instanceLength2;
            this.acceptRange = isAcceptRange;
            if (!isTrialSpecialPass(responseCode, instanceLength2, this.resumable)) {
                if (this.info.getTotalOffset() == 0) {
                    z = false;
                }
                if (downloadStrategy.isServerCanceled(responseCode, z)) {
                    throw new ServerCanceledException(responseCode, this.info.getTotalOffset());
                }
                return;
            }
            return;
        }
        throw FileBusyAfterRunException.SIGNAL;
    }

    /* access modifiers changed from: package-private */
    public ConnectTrial createConnectTrial() {
        return new ConnectTrial(this.task, this.info);
    }
}
