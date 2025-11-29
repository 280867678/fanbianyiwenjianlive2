package com.liulishuo.okdownload.core.listener.assist;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.liulishuo.okdownload.DownloadTask;
import com.liulishuo.okdownload.core.breakpoint.BreakpointInfo;

public class Listener4Assist<T extends Listener4Model> implements ListenerAssist {
    private Listener4Assist$AssistExtend assistExtend;
    Listener4Assist$Listener4Callback callback;
    private final ListenerModelHandler<T> modelHandler;

    public static class Listener4Model implements ListenerModelHandler$ListenerModel {
        SparseArray<Long> blockCurrentOffsetMap;
        long currentOffset;
        private final int id;
        BreakpointInfo info;

        public Listener4Model(int i) {
            this.id = i;
        }

        SparseArray<Long> getBlockCurrentOffsetMap() {
            return this.blockCurrentOffsetMap;
        }

        public long getCurrentOffset() {
            return this.currentOffset;
        }

        public long getBlockCurrentOffset(int i) {
            return ((Long) this.blockCurrentOffsetMap.get(i)).longValue();
        }

        public SparseArray<Long> cloneBlockCurrentOffsetMap() {
            return this.blockCurrentOffsetMap.clone();
        }

        public BreakpointInfo getInfo() {
            return this.info;
        }

        public int getId() {
            return this.id;
        }

        public void onInfoValid(@NonNull BreakpointInfo breakpointInfo) {
            this.info = breakpointInfo;
            this.currentOffset = breakpointInfo.getTotalOffset();
            SparseArray sparseArray = new SparseArray();
            int blockCount = breakpointInfo.getBlockCount();
            for (int i = 0; i < blockCount; i++) {
                sparseArray.put(i, Long.valueOf(breakpointInfo.getBlock(i).getCurrentOffset()));
            }
            this.blockCurrentOffsetMap = sparseArray;
        }
    }

    Listener4Assist(ListenerModelHandler<T> listenerModelHandler) {
        this.modelHandler = listenerModelHandler;
    }

    public Listener4Assist(ListenerModelHandler$ModelCreator<T> listenerModelHandler$ModelCreator) {
        this.modelHandler = new ListenerModelHandler(listenerModelHandler$ModelCreator);
    }

    public void setCallback(@NonNull Listener4Assist$Listener4Callback listener4Assist$Listener4Callback) {
        this.callback = listener4Assist$Listener4Callback;
    }

    public void setAssistExtend(@NonNull Listener4Assist$AssistExtend listener4Assist$AssistExtend) {
        this.assistExtend = listener4Assist$AssistExtend;
    }

    public Listener4Assist$AssistExtend getAssistExtend() {
        return this.assistExtend;
    }

    public void infoReady(DownloadTask downloadTask, BreakpointInfo breakpointInfo, boolean z) {
        Listener4Model listener4Model = (Listener4Model) this.modelHandler.addAndGetModel(downloadTask, breakpointInfo);
        Listener4Assist$AssistExtend listener4Assist$AssistExtend = this.assistExtend;
        if (listener4Assist$AssistExtend == null || !listener4Assist$AssistExtend.dispatchInfoReady(downloadTask, breakpointInfo, z, listener4Model)) {
            Listener4Assist$Listener4Callback listener4Assist$Listener4Callback = this.callback;
            if (listener4Assist$Listener4Callback != null) {
                listener4Assist$Listener4Callback.infoReady(downloadTask, breakpointInfo, z, listener4Model);
            }
        }
    }

    public void fetchProgress(DownloadTask downloadTask, int i, long j) {
        Listener4Model listener4Model = (Listener4Model) this.modelHandler.getOrRecoverModel(downloadTask, downloadTask.getInfo());
        if (listener4Model != null) {
            long longValue = ((Long) listener4Model.blockCurrentOffsetMap.get(i)).longValue() + j;
            listener4Model.blockCurrentOffsetMap.put(i, Long.valueOf(longValue));
            listener4Model.currentOffset += j;
            Listener4Assist$AssistExtend listener4Assist$AssistExtend = this.assistExtend;
            if (listener4Assist$AssistExtend == null || listener4Assist$AssistExtend.dispatchFetchProgress(downloadTask, i, j, listener4Model) == null) {
                j = this.callback;
                if (j != null) {
                    j.progressBlock(downloadTask, i, longValue);
                    this.callback.progress(downloadTask, listener4Model.currentOffset);
                }
            }
        }
    }

    public void fetchEnd(DownloadTask downloadTask, int i) {
        Listener4Model listener4Model = (Listener4Model) this.modelHandler.getOrRecoverModel(downloadTask, downloadTask.getInfo());
        if (listener4Model != null) {
            Listener4Assist$AssistExtend listener4Assist$AssistExtend = this.assistExtend;
            if (listener4Assist$AssistExtend == null || !listener4Assist$AssistExtend.dispatchBlockEnd(downloadTask, i, listener4Model)) {
                Listener4Assist$Listener4Callback listener4Assist$Listener4Callback = this.callback;
                if (listener4Assist$Listener4Callback != null) {
                    listener4Assist$Listener4Callback.blockEnd(downloadTask, i, listener4Model.info.getBlock(i));
                }
            }
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void taskEnd(com.liulishuo.okdownload.DownloadTask r3, com.liulishuo.okdownload.core.cause.EndCause r4, @androidx.annotation.Nullable java.lang.Exception r5) {
        /*
        r2 = this;
        monitor-enter(r2);
        r0 = r2.modelHandler;	 Catch:{ all -> 0x0026 }
        r1 = r3.getInfo();	 Catch:{ all -> 0x0026 }
        r0 = r0.removeOrCreate(r3, r1);	 Catch:{ all -> 0x0026 }
        r0 = (com.liulishuo.okdownload.core.listener.assist.Listener4Assist.Listener4Model) r0;	 Catch:{ all -> 0x0026 }
        r1 = r2.assistExtend;	 Catch:{ all -> 0x0026 }
        if (r1 == 0) goto L_0x001b;
    L_0x0011:
        r1 = r2.assistExtend;	 Catch:{ all -> 0x0026 }
        r1 = r1.dispatchTaskEnd(r3, r4, r5, r0);	 Catch:{ all -> 0x0026 }
        if (r1 == 0) goto L_0x001b;
    L_0x0019:
        monitor-exit(r2);
        return;
    L_0x001b:
        r1 = r2.callback;	 Catch:{ all -> 0x0026 }
        if (r1 == 0) goto L_0x0024;
    L_0x001f:
        r1 = r2.callback;	 Catch:{ all -> 0x0026 }
        r1.taskEnd(r3, r4, r5, r0);	 Catch:{ all -> 0x0026 }
    L_0x0024:
        monitor-exit(r2);
        return;
    L_0x0026:
        r3 = move-exception;
        monitor-exit(r2);
        throw r3;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.liulishuo.okdownload.core.listener.assist.Listener4Assist.taskEnd(com.liulishuo.okdownload.DownloadTask, com.liulishuo.okdownload.core.cause.EndCause, java.lang.Exception):void");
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
}
