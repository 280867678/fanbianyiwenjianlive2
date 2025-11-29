package com.seven.movie.splash.mvp.presenter.startuptask;

import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.live.service.LiveBizService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import timber.log.Timber;

/* loaded from: classes5.dex */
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
        tag.i("taskName:" + this.mName + " taskRunStatus: true", new Object[0]);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        if (!ChannelInfoMgr.getInstance().fetchChannelInfo().isOpenLive()) {
            finishSuccessTask();
        } else if (!StartupTaskManager.getInstance().getStartupTaskRunStatusMap().get(StartupTaskManager.StartupTask.LOAD_USERINFO_TASK).booleanValue()) {
            finishFailTask();
        } else if (SessionManager.getDefault().getSessionUser().getUserId() == -1) {
            StartupTaskManager.getInstance().getStartupTaskRunStatusMap().put(StartupTaskManager.StartupTask.LOAD_USERINFO_TASK, false);
            finishFailTask();
        } else {
            this.mLiveBizService.initSDK(new BizCallback() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.CheckLiveTask.1
                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(int i) {
                    BizCallback.CC.$default$onError(this, i);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onError(String str) {
                    BizCallback.CC.$default$onError(this, str);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onProgress() {
                    BizCallback.CC.$default$onProgress(this);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public /* synthetic */ void onSuccess(T t) {
                    BizCallback.CC.$default$onSuccess(this, t);
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onSuccess() {
                    CheckLiveTask.this.finishSuccessTask();
                }

                @Override // com.seven.movie.commonservice.common.BizCallback
                public void onError() {
                    CheckLiveTask.this.finishFailTask();
                }
            });
        }
    }
}
