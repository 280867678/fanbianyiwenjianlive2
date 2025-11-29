package com.seven.movie.splash.mvp.presenter.startuptask;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes4.dex */
public class CheckAdDataTask extends HTask {
    private ADModelService mADModelService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 1;
    }

    public CheckAdDataTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.CHECK_AD_DATA_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
        this.mADModelService = (ADModelService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_AD_MODEL_SERVICE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        loadAdData();
    }

    private void loadAdData() {
        this.mADModelService.loadAdData(this.mCompose, new NetModelCallback<PBootADs>() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.CheckAdDataTask.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(PBootADs pBootADs) {
                if (((HTask) CheckAdDataTask.this).startupTaskListener != null) {
                    ((HTask) CheckAdDataTask.this).startupTaskListener.showSplashAD(pBootADs);
                }
                CheckAdDataTask.this.loadNoticeData();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                CheckAdDataTask.this.finishFailTask();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadNoticeData() {
        this.mADModelService.loadSelectNotice(this.mCompose, new NetModelCallback() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.CheckAdDataTask.2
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
                CheckAdDataTask.this.finishSuccessTask();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                CheckAdDataTask.this.finishFailTask();
            }
        });
    }
}
