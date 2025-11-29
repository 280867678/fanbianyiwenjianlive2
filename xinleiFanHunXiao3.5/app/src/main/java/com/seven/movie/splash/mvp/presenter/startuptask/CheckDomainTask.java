package com.seven.movie.splash.mvp.presenter.startuptask;

import android.os.Handler;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.net.domain.CheckDomainUtils;
import com.seven.movie.commonservice.net.domain.PackInfoManager;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes4.dex */
public class CheckDomainTask extends HTask {
    private NetModelService mNetModelService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 2;
    }

    public CheckDomainTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.CHECK_DOMAIN_TASK, startupTaskManager);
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
        PackInfoManager.initDomain();
        loadDomain();
    }

    private void loadDomain() {
        this.mNetModelService.queryApiAddr(this.mCompose, new NetModelCallback() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.CheckDomainTask.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onSuccess(Object obj) {
                CheckDomainTask.this.finishSuccessTask();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onError(Throwable th) {
                CheckDomainTask.this.checkDomain();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                CheckDomainTask.this.finishSuccessTask();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkDomain() {
        if (CheckDomainUtils.getAskDomain()) {
            loadDomain();
            return;
        }
        if (CheckDomainUtils.needCheckDomain()) {
            CheckDomainUtils.pullDomainAfter10M(PackInfoManager.getDomainFromNative().getDOMAIN_URL());
        }
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.-$$Lambda$CheckDomainTask$F_Bs9OMxIpYcs1FywmiHUriTsLg
            @Override // java.lang.Runnable
            public final void run() {
                CheckDomainTask.this.lambda$checkDomain$0$CheckDomainTask();
            }
        }, 300L);
    }

    public /* synthetic */ void lambda$checkDomain$0$CheckDomainTask() {
        finishTask();
    }
}
