package com.arialyy.aria.core.loader;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.arialyy.aria.core.TaskRecord;
import com.arialyy.aria.core.inf.IThreadStateManager;
import com.arialyy.aria.core.listener.IEventListener;
import com.arialyy.aria.exception.AriaException;
import com.arialyy.aria.util.ALog;
import com.arialyy.aria.util.CommonUtil;
import com.arialyy.aria.util.FileUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes.dex */
public class NormalThreadStateManager implements IThreadStateManager {
    private IEventListener mListener;
    private Looper mLooper;
    private long mProgress;
    private TaskRecord mTaskRecord;
    private int mThreadNum;
    private final String TAG = CommonUtil.getClassName(this);
    private AtomicInteger mCancelNum = new AtomicInteger(0);
    private AtomicInteger mStopNum = new AtomicInteger(0);
    private AtomicInteger mFailNum = new AtomicInteger(0);
    private AtomicInteger mCompleteNum = new AtomicInteger(0);
    private Handler.Callback callback = new Handler.Callback() { // from class: com.arialyy.aria.core.loader.NormalThreadStateManager.1
        {
            NormalThreadStateManager.this = this;
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x00af, code lost:
            if (com.arialyy.aria.core.loader.NormalThreadStateManager.this.isCancel() != false) goto L19;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00ee, code lost:
            if (com.arialyy.aria.core.loader.NormalThreadStateManager.this.isStop() != false) goto L19;
         */
        @Override // android.os.Handler.Callback
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public boolean handleMessage(Message message) {
            NormalThreadStateManager.this.checkLooper();
            switch (message.what) {
                case 1:
                    NormalThreadStateManager.this.mStopNum.getAndIncrement();
                    break;
                case 2:
                    NormalThreadStateManager.this.mFailNum.getAndIncrement();
                    if (NormalThreadStateManager.this.isFail()) {
                        Bundle data = message.getData();
                        NormalThreadStateManager.this.mListener.onFail(data.getBoolean(IThreadStateManager.DATA_RETRY, false), (AriaException) data.getSerializable(IThreadStateManager.DATA_ERROR_INFO));
                        NormalThreadStateManager.this.quitLooper();
                        break;
                    }
                    break;
                case 3:
                    NormalThreadStateManager.this.mCancelNum.getAndIncrement();
                    break;
                case 4:
                    NormalThreadStateManager.this.mCompleteNum.getAndIncrement();
                    if (NormalThreadStateManager.this.isComplete()) {
                        ALog.m15566d(NormalThreadStateManager.this.TAG, "isComplete, completeNum = " + NormalThreadStateManager.this.mCompleteNum);
                        if (!NormalThreadStateManager.this.mTaskRecord.isBlock || NormalThreadStateManager.this.mergeFile()) {
                            NormalThreadStateManager.this.mListener.onComplete();
                        } else {
                            NormalThreadStateManager.this.mListener.onFail(false, null);
                        }
                        NormalThreadStateManager.this.quitLooper();
                        break;
                    }
                    break;
                case 5:
                    Bundle data2 = message.getData();
                    if (data2 != null) {
                        NormalThreadStateManager.this.mProgress += data2.getLong(IThreadStateManager.DATA_ADD_LEN, 0L);
                        break;
                    }
                    break;
                case 6:
                    Object obj = message.obj;
                    if (obj != null) {
                        if (obj instanceof Long) {
                            NormalThreadStateManager.this.mProgress = ((Long) obj).longValue();
                            break;
                        }
                    } else {
                        NormalThreadStateManager normalThreadStateManager = NormalThreadStateManager.this;
                        normalThreadStateManager.mProgress = normalThreadStateManager.updateBlockProgress();
                        break;
                    }
                    break;
            }
            return false;
        }
    };

    public NormalThreadStateManager(IEventListener iEventListener) {
        this.mListener = iEventListener;
    }

    public void checkLooper() {
        Objects.requireNonNull(this.mTaskRecord, "任务记录为空");
        Objects.requireNonNull(this.mLooper, "Looper为空");
    }

    public boolean mergeFile() {
        if (this.mTaskRecord.threadNum == 1) {
            return new File(String.format(IRecordHandler.SUB_PATH, this.mTaskRecord.filePath, 0)).renameTo(new File(this.mTaskRecord.filePath));
        }
        ArrayList<String> arrayList = new ArrayList();
        int i = this.mTaskRecord.threadNum;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(String.format(IRecordHandler.SUB_PATH, this.mTaskRecord.filePath, Integer.valueOf(i2)));
        }
        if (!FileUtil.mergeFile(this.mTaskRecord.filePath, arrayList)) {
            ALog.m15565e(this.TAG, "合并失败");
            return false;
        }
        for (String str : arrayList) {
            FileUtil.deleteFile(str);
        }
        File file = new File(this.mTaskRecord.filePath);
        if (!file.exists() || file.length() <= this.mTaskRecord.fileLength) {
            return true;
        }
        ALog.m15565e(this.TAG, String.format("任务【%s】分块文件合并失败，下载长度超出文件真实长度，downloadLen: %s，fileSize: %s", file.getName(), Long.valueOf(file.length()), Long.valueOf(this.mTaskRecord.fileLength)));
        return false;
    }

    private boolean mergerSFtp() {
        if (this.mTaskRecord.threadNum == 1) {
            return new File(String.format(IRecordHandler.SUB_PATH, this.mTaskRecord.filePath, 0)).renameTo(new File(this.mTaskRecord.filePath));
        }
        ArrayList<String> arrayList = new ArrayList();
        int i = this.mTaskRecord.threadNum;
        for (int i2 = 0; i2 < i; i2++) {
            arrayList.add(String.format(IRecordHandler.SUB_PATH, this.mTaskRecord.filePath, Integer.valueOf(i2)));
        }
        TaskRecord taskRecord = this.mTaskRecord;
        FileUtil.mergeSFtpFile(taskRecord.filePath, arrayList, taskRecord.fileLength);
        for (String str : arrayList) {
            FileUtil.deleteFile(str);
        }
        return true;
    }

    public void quitLooper() {
        this.mLooper.quit();
    }

    public long updateBlockProgress() {
        int size = this.mTaskRecord.threadRecords.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            File file = new File(String.format(IRecordHandler.SUB_PATH, this.mTaskRecord.filePath, Integer.valueOf(i)));
            if (file.exists()) {
                j += file.length();
            }
        }
        return j;
    }

    @Override // com.arialyy.aria.core.loader.ILoaderComponent
    public void accept(ILoaderVisitor iLoaderVisitor) {
        iLoaderVisitor.addComponent(this);
    }

    @Override // com.arialyy.aria.core.inf.IThreadStateManager
    public long getCurrentProgress() {
        return this.mProgress;
    }

    @Override // com.arialyy.aria.core.inf.IThreadStateManager
    public Handler.Callback getHandlerCallback() {
        return this.callback;
    }

    public boolean isCancel() {
        return this.mCancelNum.get() == this.mThreadNum;
    }

    @Override // com.arialyy.aria.core.inf.IThreadStateManager
    public boolean isComplete() {
        return this.mCompleteNum.get() == this.mThreadNum;
    }

    @Override // com.arialyy.aria.core.inf.IThreadStateManager
    public boolean isFail() {
        return this.mCompleteNum.get() != this.mThreadNum && (this.mFailNum.get() == this.mThreadNum || this.mFailNum.get() + this.mCompleteNum.get() == this.mThreadNum);
    }

    public boolean isStop() {
        return this.mStopNum.get() == this.mThreadNum || this.mStopNum.get() + this.mCompleteNum.get() == this.mThreadNum;
    }

    @Override // com.arialyy.aria.core.inf.IThreadStateManager
    public void setLooper(TaskRecord taskRecord, Looper looper) {
        this.mTaskRecord = taskRecord;
        this.mThreadNum = taskRecord.threadNum;
        this.mLooper = looper;
    }

    @Override // com.arialyy.aria.core.inf.IThreadStateManager
    public void updateCurrentProgress(long j) {
        this.mProgress = j;
    }
}
