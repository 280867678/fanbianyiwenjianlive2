package com.seven.movie.splash.mvp.presenter.startuptask;

import com.common.use.util.StringUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes4.dex */
public class PatternLockTask extends HTask {
    private NetModelService mNetModelService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected boolean isNetTask() {
        return false;
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 2;
    }

    public PatternLockTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.PATTERN_LOCK_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
        this.mNetModelService = (NetModelService) ARouterUtils.convertServiceForUri(RouterHub.NetComponent.NET_MODEL_SERVICE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        showPatternLock();
    }

    public void showPatternLock() {
        if (!(StringUtils.isNotEmpty(SessionManager.getDefault().getCommonCache("patternLock")) && StringUtils.isNotEmpty(SessionManager.getDefault().getSessionUser().getCellphone()))) {
            finishSuccessTask();
        } else {
            this.mNetModelService.showPatternLock(true, new NetModelCallback() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.PatternLockTask.1
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onSuccess(Object obj) {
                    PatternLockTask.this.finishSuccessTask();
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                    PatternLockTask.this.finishSuccessTask();
                }
            });
        }
    }
}
