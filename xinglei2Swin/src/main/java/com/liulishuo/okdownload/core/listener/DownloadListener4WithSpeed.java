package com.liulishuo.okdownload.core.listener;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.breakpoint.BlockInfo;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.listener.assist.Listener4Assist;
import com.liulishuo.okdownload.core.listener.assist.Listener4Assist.Listener4Model;
import com.liulishuo.okdownload.core.listener.assist.Listener4SpeedAssistExtend;
import com.liulishuo.okdownload.core.listener.assist.Listener4SpeedAssistExtend$Listener4SpeedCallback;
import com.liulishuo.okdownload.core.listener.assist.Listener4SpeedAssistExtend.Listener4SpeedModel;
import com.liulishuo.okdownload.core.listener.assist.ListenerModelHandler$ModelCreator;

public abstract class DownloadListener4WithSpeed extends DownloadListener4 implements Listener4SpeedAssistExtend$Listener4SpeedCallback {

    private static class Listener4WithSpeedModelCreator implements ListenerModelHandler$ModelCreator<Listener4SpeedModel> {
        private Listener4WithSpeedModelCreator() {
        }

        public Listener4SpeedModel create(int i) {
            return new Listener4SpeedModel(i);
        }
    }

    public final void blockEnd(DownloadTask downloadTask, int i, BlockInfo blockInfo) {
    }

    public final void infoReady(DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, boolean z, @NonNull Listener4Model listener4Model) {
    }

    public final void progress(DownloadTask downloadTask, long j) {
    }

    public final void progressBlock(DownloadTask downloadTask, int i, long j) {
    }

    public final void taskEnd(DownloadTask downloadTask, EndCause endCause, @Nullable Exception exception, @NonNull Listener4Model listener4Model) {
    }

    private DownloadListener4WithSpeed(Listener4SpeedAssistExtend listener4SpeedAssistExtend) {
        super(new Listener4Assist(new Listener4WithSpeedModelCreator()));
        listener4SpeedAssistExtend.setCallback(this);
        setAssistExtend(listener4SpeedAssistExtend);
    }

    public DownloadListener4WithSpeed() {
        this(new Listener4SpeedAssistExtend());
    }
}
