package com.seven.movie.splash.mvp.presenter.startuptask;

import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes4.dex */
public class CheckHotfixTask extends HTask {
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected boolean isNetTask() {
        return false;
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 2;
    }

    public CheckHotfixTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.HOTFIX_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        hotfix();
    }

    private void hotfix() {
        finishSuccessTask();
    }
}
