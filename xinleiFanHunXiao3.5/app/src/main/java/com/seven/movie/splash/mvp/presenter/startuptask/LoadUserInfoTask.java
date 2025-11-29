package com.seven.movie.splash.mvp.presenter.startuptask;

import com.seven.movie.common.live.StartupLive;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.bean.rep.AgentConfigp;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes4.dex */
public class LoadUserInfoTask extends HTask {
    private PayModelService mPayModelService;
    private UserModelService mUserModelService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected int runTaskType() {
        return 1;
    }

    public LoadUserInfoTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.LOAD_USERINFO_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
        this.mUserModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        this.mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        loadUserData();
    }

    private void loadUserData() {
        this.mUserModelService.getUserInfo(this.mCompose, new NetModelCallback<UserInfop>() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.LoadUserInfoTask.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(UserInfop userInfop) {
                SystemConfigMrg.INSTANCE.userDataInitFinish();
                LoadUserInfoTask.this.loadAgentConfig();
                StartupLive.INSTANCE.startLive();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                FileUtil.textToRequestFile("loadUserData  onFail =" + str + " \n\n");
                LoadUserInfoTask.this.finishFailTask();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadAgentConfig() {
        this.mPayModelService.getAppAgent(this.mCompose, new NetModelCallback<AgentConfigp>() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.LoadUserInfoTask.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(AgentConfigp agentConfigp) {
                LoadUserInfoTask.this.finishSuccessTask();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                FileUtil.textToRequestFile("loadAgentConfig  onFail =" + str + " \n\n");
                LoadUserInfoTask.this.finishFailTask();
            }
        });
    }
}
