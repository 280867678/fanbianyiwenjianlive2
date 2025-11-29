package com.arialyy.aria.m3u8.vod;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.arialyy.aria.core.TaskRecord;
import com.arialyy.aria.core.ThreadRecord;
import com.arialyy.aria.core.download.DTaskWrapper;
import com.arialyy.aria.core.download.DownloadEntity;
import com.arialyy.aria.core.inf.IThreadStateManager;
import com.arialyy.aria.core.listener.ISchedulers;
import com.arialyy.aria.core.loader.ILoaderVisitor;
import com.arialyy.aria.core.manager.ThreadTaskManager;
import com.arialyy.aria.core.processor.ITsMergeHandler;
import com.arialyy.aria.core.task.ThreadTask;
import com.arialyy.aria.exception.AriaException;
import com.arialyy.aria.exception.AriaM3U8Exception;
import com.arialyy.aria.m3u8.BaseM3U8Loader;
import com.arialyy.aria.m3u8.M3U8Listener;
import com.arialyy.aria.m3u8.M3U8TaskOption;
import com.arialyy.aria.util.ALog;
import com.arialyy.aria.util.CommonUtil;
import com.arialyy.aria.util.FileUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public final class VodStateManager implements IThreadStateManager {
    private M3U8Listener listener;
    private M3U8VodLoader loader;
    private Looper looper;
    private M3U8TaskOption m3U8Option;
    private long progress;
    private int startThreadNum;
    private TaskRecord taskRecord;
    private DTaskWrapper wrapper;
    private final String TAG = CommonUtil.getClassName(VodStateManager.class);
    private AtomicInteger cancelNum = new AtomicInteger(0);
    private AtomicInteger stopNum = new AtomicInteger(0);
    private AtomicInteger failNum = new AtomicInteger(0);
    private Handler.Callback callback = new Handler.Callback() { // from class: com.arialyy.aria.m3u8.vod.VodStateManager.1
        {
            VodStateManager.this = this;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            String str;
            String format;
            Bundle data;
            int i = message.getData().getInt(ISchedulers.DATA_M3U8_PEER_INDEX);
            int i2 = message.what;
            if (i2 == 1) {
                VodStateManager.this.stopNum.getAndIncrement();
                VodStateManager.this.removeSignThread((ThreadTask) message.obj);
                if (VodStateManager.this.loader.isJump() && ((VodStateManager.this.stopNum.get() == VodStateManager.this.loader.getCurrentFlagSize() || VodStateManager.this.loader.getCurrentFlagSize() == 0) && !VodStateManager.this.loader.isBreak())) {
                    VodStateManager.this.loader.resumeTask();
                    return true;
                }
                if (VodStateManager.this.loader.isBreak()) {
                    str = VodStateManager.this.TAG;
                    format = String.format("vod任务【%s】停止", VodStateManager.this.loader.getTempFile().getName());
                    ALog.m15566d(str, format);
                }
                return true;
            }
            if (i2 == 2) {
                VodStateManager.this.failNum.getAndIncrement();
                Iterator<ThreadRecord> it = VodStateManager.this.taskRecord.threadRecords.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ThreadRecord next = it.next();
                    if (next.threadId == i) {
                        VodStateManager.this.loader.getBeforePeer().put(i, next);
                        break;
                    }
                }
                VodStateManager.this.getListener().onPeerFail(VodStateManager.this.wrapper.getKey(), message.getData().getString(ISchedulers.DATA_M3U8_PEER_PATH), i);
                if (VodStateManager.this.isFail()) {
                    ALog.m15566d(VodStateManager.this.TAG, String.format("vod任务【%s】失败", VodStateManager.this.loader.getTempFile().getName()));
                    Bundle data2 = message.getData();
                    VodStateManager.this.listener.onFail(data2.getBoolean(IThreadStateManager.DATA_RETRY, true), (AriaException) data2.getSerializable(IThreadStateManager.DATA_ERROR_INFO));
                }
            } else if (i2 == 3) {
                VodStateManager.this.cancelNum.getAndIncrement();
                VodStateManager.this.removeSignThread((ThreadTask) message.obj);
                if (VodStateManager.this.loader.isBreak()) {
                    str = VodStateManager.this.TAG;
                    format = String.format("vod任务【%s】取消", VodStateManager.this.loader.getTempFile().getName());
                    ALog.m15566d(str, format);
                }
            } else if (i2 == 4) {
                if (VodStateManager.this.loader.isBreak()) {
                    VodStateManager.this.quitLooper();
                }
                VodStateManager.this.loader.setCompleteNum(VodStateManager.this.loader.getCompleteNum() + 1);
                if (VodStateManager.this.loader.isJump()) {
                    VodStateManager.this.loader.setCurrentFlagSize(VodStateManager.this.loader.getCurrentFlagSize() - 1);
                    if (VodStateManager.this.loader.getCurrentFlagSize() < 0) {
                        VodStateManager.this.loader.setCurrentFlagSize(0);
                    }
                }
                VodStateManager.this.removeSignThread((ThreadTask) message.obj);
                VodStateManager.this.getListener().onPeerComplete(VodStateManager.this.wrapper.getKey(), message.getData().getString(ISchedulers.DATA_M3U8_PEER_PATH), i);
                VodStateManager.this.handlerPercent();
                if (!VodStateManager.this.loader.isJump()) {
                    VodStateManager.this.loader.notifyWaitLock(true);
                }
                if (VodStateManager.this.isComplete()) {
                    VodStateManager.this.handleTaskComplete();
                }
            } else if (i2 == 5 && (data = message.getData()) != null) {
                VodStateManager.this.progress += data.getLong(IThreadStateManager.DATA_ADD_LEN, 0L);
            }
            return true;
            VodStateManager.this.quitLooper();
            return true;
        }
    };

    public VodStateManager(DTaskWrapper dTaskWrapper, M3U8Listener m3U8Listener) {
        this.wrapper = dTaskWrapper;
        this.listener = m3U8Listener;
        this.m3U8Option = (M3U8TaskOption) dTaskWrapper.getM3u8Option();
        this.progress = dTaskWrapper.mo27639getEntity().getCurrentProgress();
    }

    private DownloadEntity getEntity() {
        return this.wrapper.mo27639getEntity();
    }

    public M3U8Listener getListener() {
        return this.listener;
    }

    public void handlerPercent() {
        int completeNum = this.m3U8Option.getCompleteNum() + 1;
        this.m3U8Option.setCompleteNum(completeNum);
        getEntity().setPercent((completeNum * 100) / this.taskRecord.threadRecords.size());
        getEntity().update();
    }

    private boolean mergeFile() {
        boolean mergeFile;
        File[] listFiles;
        ITsMergeHandler mergeHandler = this.m3U8Option.getMergeHandler();
        String cacheDir = this.loader.getCacheDir();
        ArrayList arrayList = new ArrayList();
        for (ThreadRecord threadRecord : this.taskRecord.threadRecords) {
            arrayList.add(BaseM3U8Loader.getTsFilePath(cacheDir, threadRecord.threadId));
        }
        if (mergeHandler != null) {
            mergeFile = mergeHandler.merge(getEntity().getM3U8Entity(), arrayList);
            if (mergeHandler.getClass().isAnonymousClass()) {
                this.m3U8Option.setMergeHandler(null);
            }
        } else {
            mergeFile = FileUtil.mergeFile(this.taskRecord.filePath, arrayList);
        }
        if (!mergeFile) {
            ALog.m15565e(this.TAG, "合并失败");
            return false;
        }
        for (File file : new File(cacheDir).listFiles()) {
            if (file.exists()) {
                file.delete();
            }
        }
        File file2 = new File(cacheDir);
        if (!file2.exists()) {
            return true;
        }
        file2.delete();
        return true;
    }

    private void printInfo(String str) {
    }

    public void quitLooper() {
        ALog.m15566d(this.TAG, "quitLooper");
        this.looper.quit();
    }

    public void removeSignThread(ThreadTask threadTask) {
        this.loader.getTaskList().remove(threadTask);
        ThreadTaskManager.getInstance().removeSingleTaskThread(this.wrapper.getKey(), threadTask);
    }

    @Override // com.arialyy.aria.core.loader.ILoaderComponent
    public void accept(ILoaderVisitor iLoaderVisitor) {
        iLoaderVisitor.addComponent(this);
    }

    @Override // com.arialyy.aria.core.inf.IThreadStateManager
    public long getCurrentProgress() {
        return this.progress;
    }

    @Override // com.arialyy.aria.core.inf.IThreadStateManager
    public Handler.Callback getHandlerCallback() {
        return this.callback;
    }

    public void handleTaskComplete() {
        M3U8Listener m3U8Listener;
        AriaM3U8Exception ariaM3U8Exception;
        ALog.m15566d(this.TAG, String.format("startThreadNum = %s, stopNum = %s, cancelNum = %s, failNum = %s, completeNum = %s, flagQueueSize = %s", Integer.valueOf(this.startThreadNum), this.stopNum, this.cancelNum, this.failNum, Integer.valueOf(this.loader.getCompleteNum()), Integer.valueOf(this.loader.getCurrentFlagSize())));
        ALog.m15566d(this.TAG, String.format("vod任务【%s】完成", this.loader.getTempFile().getName()));
        if (this.m3U8Option.isGenerateIndexFile()) {
            if (!this.loader.generateIndexFile(false)) {
                m3U8Listener = this.listener;
                ariaM3U8Exception = new AriaM3U8Exception("创建索引文件失败");
                m3U8Listener.onFail(false, ariaM3U8Exception);
            }
            this.listener.onComplete();
        } else {
            if (this.m3U8Option.isMergeFile() && !mergeFile()) {
                m3U8Listener = this.listener;
                ariaM3U8Exception = null;
                m3U8Listener.onFail(false, ariaM3U8Exception);
            }
            this.listener.onComplete();
        }
        quitLooper();
    }

    @Override // com.arialyy.aria.core.inf.IThreadStateManager
    public boolean isComplete() {
        return this.m3U8Option.isIgnoreFailureTs() ? this.loader.getCompleteNum() + this.failNum.get() >= this.taskRecord.threadRecords.size() && !this.loader.isJump() : this.loader.getCompleteNum() == this.taskRecord.threadRecords.size() && !this.loader.isJump();
    }

    @Override // com.arialyy.aria.core.inf.IThreadStateManager
    public boolean isFail() {
        printInfo("isFail");
        return this.failNum.get() != 0 && this.failNum.get() == this.loader.getCurrentFlagSize() && !this.loader.isJump();
    }

    @Override // com.arialyy.aria.core.inf.IThreadStateManager
    public void setLooper(TaskRecord taskRecord, Looper looper) {
        this.looper = looper;
        this.taskRecord = taskRecord;
        for (ThreadRecord threadRecord : taskRecord.threadRecords) {
            if (!threadRecord.isComplete) {
                this.startThreadNum++;
            }
        }
    }

    public void setVodLoader(M3U8VodLoader m3U8VodLoader) {
        this.loader = m3U8VodLoader;
    }

    @Override // com.arialyy.aria.core.inf.IThreadStateManager
    public void updateCurrentProgress(long j) {
        this.progress = j;
    }

    public void updateStateCount() {
        this.cancelNum.set(0);
        this.stopNum.set(0);
        this.failNum.set(0);
    }
}
