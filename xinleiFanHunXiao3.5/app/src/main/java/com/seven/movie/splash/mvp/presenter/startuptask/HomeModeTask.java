package com.seven.movie.splash.mvp.presenter.startuptask;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.systemsetting.bean.NavBean;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import java.util.List;

/* loaded from: classes4.dex */
public class HomeModeTask extends HTask {
    private SystemSettingModelService mSystemSettingModelService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 1;
    }

    public HomeModeTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.HOME_MODE_TASK, startupTaskManager);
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
        loadHomeMode();
    }

    private void loadHomeMode() {
        this.mSystemSettingModelService.queryBottom(this.mCompose, new NetModelCallback<List<NavBean>>() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.HomeModeTask.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(List<NavBean> list) {
                HomeModeTask.this.finishSuccessTask();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                HomeModeTask.this.finishFailTask();
            }
        });
    }
}
