package com.arialyy.aria.core.common;

import com.arialyy.aria.core.common.AbsNormalTarget;
import com.arialyy.aria.core.common.controller.INormalFeature;
import com.arialyy.aria.core.common.controller.NormalController;
import com.arialyy.aria.core.download.DownloadGroupEntity;
import com.arialyy.aria.core.inf.AbsTarget;
import com.arialyy.aria.core.manager.TaskWrapperManager;
import com.arialyy.aria.util.ALog;
import com.arialyy.aria.util.CommonUtil;
import com.arialyy.aria.util.DeleteDGRecord;
import com.arialyy.aria.util.RecordUtil;

/* loaded from: classes.dex */
public abstract class AbsNormalTarget<TARGET extends AbsNormalTarget> extends AbsTarget<TARGET> implements INormalFeature {
    private NormalController mNormalController;

    private synchronized NormalController getController() {
        if (this.mNormalController == null) {
            this.mNormalController = new NormalController(getTaskWrapper());
        }
        return this.mNormalController;
    }

    @Override // com.arialyy.aria.core.common.controller.INormalFeature
    public void cancel() {
        cancel(false);
    }

    @Override // com.arialyy.aria.core.common.controller.INormalFeature
    public void cancel(boolean z) {
        onPre();
        getController().cancel(z);
    }

    public String getConvertFileSize() {
        return mo27638getEntity() == null ? "0b" : CommonUtil.formatFileSize(mo27638getEntity().getFileSize());
    }

    public long getCurrentProgress() {
        if (mo27638getEntity() == null) {
            return -1L;
        }
        return mo27638getEntity().getCurrentProgress();
    }

    public String getExtendField() {
        return mo27638getEntity().getStr();
    }

    public long getFileSize() {
        if (mo27638getEntity() == null) {
            return 0L;
        }
        return mo27638getEntity().getFileSize();
    }

    public int getPercent() {
        if (mo27638getEntity() == null) {
            ALog.m15565e("AbsTarget", "下载管理器中没有该任务");
            return 0;
        } else if (mo27638getEntity().getFileSize() == 0) {
            return 0;
        } else {
            return (int) ((mo27638getEntity().getCurrentProgress() * 100) / mo27638getEntity().getFileSize());
        }
    }

    public int getTaskState() {
        return mo27638getEntity().getState();
    }

    public TARGET ignoreCheckPermissions() {
        getController().ignoreCheckPermissions();
        return this;
    }

    public boolean isRunning() {
        return false;
    }

    public void onPre() {
    }

    @Override // com.arialyy.aria.core.common.controller.INormalFeature
    public long reStart() {
        onPre();
        return getController().reStart();
    }

    @Override // com.arialyy.aria.core.common.controller.INormalFeature
    public void reTry() {
        onPre();
        getController().reTry();
    }

    public void removeRecord() {
        if (isRunning()) {
            ALog.m15566d("AbsTarget", "任务正在下载，即将删除任务");
            cancel();
            return;
        }
        if (mo27638getEntity() instanceof AbsNormalEntity) {
            RecordUtil.delNormalTaskRecord((AbsNormalEntity) mo27638getEntity(), getTaskWrapper().isRemoveFile());
        } else if (mo27638getEntity() instanceof DownloadGroupEntity) {
            DeleteDGRecord.getInstance().deleteRecord(mo27638getEntity(), getTaskWrapper().isRemoveFile(), true);
        }
        TaskWrapperManager.getInstance().removeTaskWrapper(getTaskWrapper());
    }

    @Override // com.arialyy.aria.core.common.controller.INormalFeature
    public void resume() {
        resume(false);
    }

    @Override // com.arialyy.aria.core.common.controller.INormalFeature
    public void resume(boolean z) {
        onPre();
        getController().resume(z);
    }

    @Override // com.arialyy.aria.core.common.controller.INormalFeature
    public void save() {
        onPre();
        getController().save();
    }

    @Override // com.arialyy.aria.core.common.controller.INormalFeature
    public void stop() {
        onPre();
        getController().stop();
    }

    public boolean taskExists() {
        return false;
    }
}
