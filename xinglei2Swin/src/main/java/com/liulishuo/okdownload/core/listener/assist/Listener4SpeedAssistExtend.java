package com.liulishuo.okdownload.core.listener.assist;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.SpeedCalculator;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;
import com.liulishuo.okdownload.core.cause.EndCause;
import com.liulishuo.okdownload.core.listener.assist.Listener4Assist.Listener4Model;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;

@SuppressFBWarnings({"BC"})
public class Listener4SpeedAssistExtend implements Listener4Assist$AssistExtend, ListenerModelHandler$ModelCreator<Listener4SpeedModel> {
    private Listener4SpeedAssistExtend$Listener4SpeedCallback callback;

    public static class Listener4SpeedModel extends Listener4Model {
        SparseArray<SpeedCalculator> blockSpeeds;
        SpeedCalculator taskSpeed;

        public SpeedCalculator getTaskSpeed() {
            return this.taskSpeed;
        }

        public SpeedCalculator getBlockSpeed(int i) {
            return (SpeedCalculator) this.blockSpeeds.get(i);
        }

        public Listener4SpeedModel(int i) {
            super(i);
        }

        public void onInfoValid(@NonNull BreakpointInfo breakpointInfo) {
            super.onInfoValid(breakpointInfo);
            this.taskSpeed = new SpeedCalculator();
            this.blockSpeeds = new SparseArray();
            breakpointInfo = breakpointInfo.getBlockCount();
            for (int i = 0; i < breakpointInfo; i++) {
                this.blockSpeeds.put(i, new SpeedCalculator());
            }
        }
    }

    public void setCallback(Listener4SpeedAssistExtend$Listener4SpeedCallback listener4SpeedAssistExtend$Listener4SpeedCallback) {
        this.callback = listener4SpeedAssistExtend$Listener4SpeedCallback;
    }

    public boolean dispatchInfoReady(DownloadTask downloadTask, @NonNull BreakpointInfo breakpointInfo, boolean z, @NonNull Listener4Model listener4Model) {
        Listener4SpeedAssistExtend$Listener4SpeedCallback listener4SpeedAssistExtend$Listener4SpeedCallback = this.callback;
        if (listener4SpeedAssistExtend$Listener4SpeedCallback != null) {
            listener4SpeedAssistExtend$Listener4SpeedCallback.infoReady(downloadTask, breakpointInfo, z, (Listener4SpeedModel) listener4Model);
        }
        return true;
    }

    public boolean dispatchFetchProgress(@NonNull DownloadTask downloadTask, int i, long j, @NonNull Listener4Model listener4Model) {
        Listener4SpeedModel listener4SpeedModel = (Listener4SpeedModel) listener4Model;
        ((SpeedCalculator) listener4SpeedModel.blockSpeeds.get(i)).downloading(j);
        listener4SpeedModel.taskSpeed.downloading(j);
        Listener4SpeedAssistExtend$Listener4SpeedCallback listener4SpeedAssistExtend$Listener4SpeedCallback = this.callback;
        if (listener4SpeedAssistExtend$Listener4SpeedCallback != null) {
            listener4SpeedAssistExtend$Listener4SpeedCallback.progressBlock(downloadTask, i, ((Long) listener4Model.blockCurrentOffsetMap.get(i)).longValue(), listener4SpeedModel.getBlockSpeed(i));
            this.callback.progress(downloadTask, listener4Model.currentOffset, listener4SpeedModel.taskSpeed);
        }
        return true;
    }

    public boolean dispatchBlockEnd(DownloadTask downloadTask, int i, Listener4Model listener4Model) {
        Listener4SpeedModel listener4SpeedModel = (Listener4SpeedModel) listener4Model;
        ((SpeedCalculator) listener4SpeedModel.blockSpeeds.get(i)).endTask();
        Listener4SpeedAssistExtend$Listener4SpeedCallback listener4SpeedAssistExtend$Listener4SpeedCallback = this.callback;
        if (listener4SpeedAssistExtend$Listener4SpeedCallback != null) {
            listener4SpeedAssistExtend$Listener4SpeedCallback.blockEnd(downloadTask, i, listener4Model.info.getBlock(i), listener4SpeedModel.getBlockSpeed(i));
        }
        return true;
    }

    public boolean dispatchTaskEnd(DownloadTask downloadTask, EndCause endCause, @Nullable Exception exception, @NonNull Listener4Model listener4Model) {
        listener4Model = ((Listener4SpeedModel) listener4Model).taskSpeed;
        if (listener4Model != null) {
            listener4Model.endTask();
        } else {
            listener4Model = new SpeedCalculator();
        }
        Listener4SpeedAssistExtend$Listener4SpeedCallback listener4SpeedAssistExtend$Listener4SpeedCallback = this.callback;
        if (listener4SpeedAssistExtend$Listener4SpeedCallback != null) {
            listener4SpeedAssistExtend$Listener4SpeedCallback.taskEnd(downloadTask, endCause, exception, listener4Model);
        }
        return true;
    }

    public Listener4SpeedModel create(int i) {
        return new Listener4SpeedModel(i);
    }
}
