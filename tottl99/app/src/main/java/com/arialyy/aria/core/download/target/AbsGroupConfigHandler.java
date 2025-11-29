package com.arialyy.aria.core.download.target;

import android.text.TextUtils;
import com.arialyy.aria.core.common.AbsNormalTarget;
import com.arialyy.aria.core.download.DGTaskWrapper;
import com.arialyy.aria.core.download.DownloadGroupEntity;
import com.arialyy.aria.core.event.ErrorEvent;
import com.arialyy.aria.core.inf.AbsTarget;
import com.arialyy.aria.core.inf.IConfigHandler;
import com.arialyy.aria.core.manager.SubTaskManager;
import com.arialyy.aria.core.manager.TaskWrapperManager;
import com.arialyy.aria.core.queue.DGroupTaskQueue;
import com.arialyy.aria.core.task.DownloadGroupTask;
import com.arialyy.aria.orm.DbEntity;
import com.arialyy.aria.util.CommonUtil;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public abstract class AbsGroupConfigHandler<TARGET extends AbsTarget> implements IConfigHandler {
    protected String TAG = CommonUtil.getClassName((Class) getClass());
    private SubTaskManager mSubTaskManager;
    private TARGET mTarget;
    private DGTaskWrapper mWrapper;

    public AbsGroupConfigHandler(TARGET target, long j) {
        ErrorEvent errorEvent;
        this.mTarget = target;
        DGTaskWrapper dGTaskWrapper = (DGTaskWrapper) TaskWrapperManager.getInstance().getGroupWrapper(DGTaskWrapper.class, j);
        this.mWrapper = dGTaskWrapper;
        if (this.mTarget instanceof AbsNormalTarget) {
            if (j < 0) {
                errorEvent = new ErrorEvent(j, "任务id为空");
            } else if (((DownloadGroupEntity) dGTaskWrapper.mo33069getEntity()).getId() < 0) {
                dGTaskWrapper = this.mWrapper;
                errorEvent = new ErrorEvent(j, "任务信息不存在");
            }
            dGTaskWrapper.setErrorEvent(errorEvent);
        }
        this.mTarget.setTaskWrapper(this.mWrapper);
        if (mo33049getEntity() != null) {
            getTaskWrapper().setDirPathTemp(mo33049getEntity().getDirPath());
        }
    }

    @Override // com.arialyy.aria.core.inf.IConfigHandler
    /* renamed from: getEntity */
    public DownloadGroupEntity mo33049getEntity() {
        return (DownloadGroupEntity) this.mWrapper.mo33069getEntity();
    }

    public SubTaskManager getSubTaskManager() {
        if (this.mSubTaskManager == null) {
            this.mSubTaskManager = new SubTaskManager(getTaskWrapper());
        }
        return this.mSubTaskManager;
    }

    public TARGET getTarget() {
        return this.mTarget;
    }

    public DGTaskWrapper getTaskWrapper() {
        return this.mWrapper;
    }

    @Override // com.arialyy.aria.core.inf.IConfigHandler
    public boolean isRunning() {
        DownloadGroupTask mo33061getTask = DGroupTaskQueue.getInstance().mo33061getTask(mo33049getEntity().getKey());
        return mo33061getTask != null && mo33061getTask.isRunning();
    }

    public TARGET setDirPath(String str) {
        this.mWrapper.setDirPathTemp(str);
        return this.mTarget;
    }

    public void setGroupAlias(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        mo33049getEntity().setAlias(str);
    }

    @Override // com.arialyy.aria.core.inf.IConfigHandler
    public boolean taskExists() {
        return mo33049getEntity().getId() != -1 && DbEntity.checkDataExist(DownloadGroupEntity.class, "rowid=?", String.valueOf(mo33049getEntity().getId()));
    }
}
