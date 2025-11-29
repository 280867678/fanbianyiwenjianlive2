package com.seven.movie.splash.mvp.presenter.startuptask;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import timber.log.Timber;

/* loaded from: classes4.dex */
public class CheckLiveTask extends HTask {
    private LiveBizService mLiveBizService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected boolean isNetTask() {
        return false;
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 1;
    }

    public CheckLiveTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.CHECK_LIVE_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
        this.mLiveBizService = (LiveBizService) ARouterUtils.convertServiceForUri(RouterHub.LiveComponent.LIVE_BIZ_SERVICE);
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected boolean isExecTask() {
        if (StartupTaskManager.getInstance().getStartupType() == 2) {
            return false;
        }
        Timber.Tree tag = Timber.tag("SSS");
        tag.mo18i("taskName:" + this.mName + " taskRunStatus: true", new Object[0]);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        finishSuccessTask();
    }
}
