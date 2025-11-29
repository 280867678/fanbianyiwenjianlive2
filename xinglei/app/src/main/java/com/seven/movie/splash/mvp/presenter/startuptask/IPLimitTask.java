package com.seven.movie.splash.mvp.presenter.startuptask;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes5.dex */
public class IPLimitTask extends HTask {
    private SystemSettingModelService mSystemSettingModelService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 1;
    }

    public IPLimitTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.IP_LIMIT_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
        this.mSystemSettingModelService = (SystemSettingModelService) ARouterUtils.convertServiceForUri(RouterHub.SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        checkIPLimit();
    }

    private void checkIPLimit() {
        finishSuccessTask();
    }
}
