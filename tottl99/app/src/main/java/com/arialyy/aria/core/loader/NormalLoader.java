package com.arialyy.aria.core.loader;

import android.os.Handler;
import android.os.Looper;
import com.arialyy.aria.core.TaskRecord;
import com.arialyy.aria.core.common.AbsEntity;
import com.arialyy.aria.core.common.AbsNormalEntity;
import com.arialyy.aria.core.common.CompleteInfo;
import com.arialyy.aria.core.event.EventMsgUtil;
import com.arialyy.aria.core.inf.IThreadStateManager;
import com.arialyy.aria.core.listener.IDLoadListener;
import com.arialyy.aria.core.listener.IEventListener;
import com.arialyy.aria.core.loader.IInfoTask;
import com.arialyy.aria.core.manager.ThreadTaskManager;
import com.arialyy.aria.core.task.IThreadTask;
import com.arialyy.aria.core.wrapper.AbsTaskWrapper;
import com.arialyy.aria.exception.AriaException;
import com.arialyy.aria.util.FileUtil;
import java.io.File;

/* loaded from: classes.dex */
public class NormalLoader<T extends AbsTaskWrapper> extends AbsNormalLoader<T> {
    protected boolean isComplete = false;
    private Looper looper;
    private int startThreadNum;

    public NormalLoader(T t, IEventListener iEventListener) {
        super(t, iEventListener);
        this.mTempFile = new File(getEntity().getFilePath());
        EventMsgUtil.getDefault().register(this);
        setUpdateInterval(t.mo33065getConfig().getUpdateInterval());
    }

    @Override // com.arialyy.aria.core.loader.ILoaderVisitor
    public void addComponent(IThreadStateManager iThreadStateManager) {
        this.mStateManager = iThreadStateManager;
    }

    @Override // com.arialyy.aria.core.loader.ILoaderVisitor
    public void addComponent(IInfoTask iInfoTask) {
        this.mInfoTask = iInfoTask;
        iInfoTask.setCallback(new IInfoTask.Callback() { // from class: com.arialyy.aria.core.loader.NormalLoader.1
            {
                NormalLoader.this = this;
            }

            @Override // com.arialyy.aria.core.loader.IInfoTask.Callback
            public void onFail(AbsEntity absEntity, AriaException ariaException, boolean z) {
                NormalLoader.this.mo33074getListener().onFail(z, ariaException);
            }

            @Override // com.arialyy.aria.core.loader.IInfoTask.Callback
            public void onSucceed(String str, CompleteInfo completeInfo) {
                NormalLoader.this.startThreadTask();
            }
        });
    }

    @Override // com.arialyy.aria.core.loader.ILoaderVisitor
    public void addComponent(IRecordHandler iRecordHandler) {
        this.mRecordHandler = iRecordHandler;
        if (iRecordHandler.checkTaskCompleted()) {
            this.mRecord.deleteData();
            this.isComplete = true;
            mo33074getListener().onComplete();
        }
    }

    @Override // com.arialyy.aria.core.loader.ILoaderVisitor
    public void addComponent(IThreadTaskBuilder iThreadTaskBuilder) {
        this.mTTBuilder = iThreadTaskBuilder;
    }

    @Override // com.arialyy.aria.core.loader.ILoader
    public long getCurrentProgress() {
        return isRunning() ? this.mStateManager.getCurrentProgress() : getEntity().getCurrentProgress();
    }

    public AbsNormalEntity getEntity() {
        return (AbsNormalEntity) this.mTaskWrapper.mo33069getEntity();
    }

    @Override // com.arialyy.aria.core.loader.AbsNormalLoader
    public long getFileSize() {
        return getEntity().getFileSize();
    }

    protected Looper getLooper() {
        return this.looper;
    }

    @Override // com.arialyy.aria.core.loader.AbsNormalLoader
    public void handleTask(Looper looper) {
        if (isBreak() || this.isComplete) {
            return;
        }
        this.looper = looper;
        this.mInfoTask.run();
    }

    @Override // com.arialyy.aria.core.loader.AbsNormalLoader
    public void onDestroy() {
        super.onDestroy();
        EventMsgUtil.getDefault().unRegister(this);
    }

    protected void setMaxSpeed(int i) {
        int i2;
        for (IThreadTask iThreadTask : getTaskList()) {
            if (iThreadTask != null && (i2 = this.startThreadNum) > 0) {
                iThreadTask.setMaxSpeed(i / i2);
            }
        }
    }

    protected void startThreadTask() {
        if (isBreak()) {
            return;
        }
        if (mo33074getListener() instanceof IDLoadListener) {
            ((IDLoadListener) mo33074getListener()).onPostPre(getEntity().getFileSize());
        }
        File file = new File(getEntity().getFilePath());
        if (file.getParentFile() != null && !file.getParentFile().exists()) {
            FileUtil.createDir(file.getPath());
        }
        TaskRecord record = this.mRecordHandler.getRecord(getFileSize());
        this.mRecord = record;
        this.mStateManager.setLooper(record, this.looper);
        getTaskList().addAll(this.mTTBuilder.buildThreadTask(this.mRecord, new Handler(this.looper, this.mStateManager.getHandlerCallback())));
        this.startThreadNum = this.mTTBuilder.getCreatedThreadNum();
        this.mStateManager.updateCurrentProgress(getEntity().getCurrentProgress());
        int i = (this.mStateManager.getCurrentProgress() > 0L ? 1 : (this.mStateManager.getCurrentProgress() == 0L ? 0 : -1));
        IEventListener mo33074getListener = mo33074getListener();
        long currentProgress = this.mStateManager.getCurrentProgress();
        if (i > 0) {
            mo33074getListener.onResume(currentProgress);
        } else {
            mo33074getListener.onStart(currentProgress);
        }
        for (IThreadTask iThreadTask : getTaskList()) {
            ThreadTaskManager.getInstance().startThread(this.mTaskWrapper.getKey(), iThreadTask);
        }
        startTimer();
    }
}
