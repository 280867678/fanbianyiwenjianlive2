package com.seven.movie.splash.mvp.presenter.startuptask;

import com.jess.arms.integration.AppManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.api.ResultCode;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.net.service.NetBizService;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.update.service.UpdateService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes5.dex */
public class CheckStartupTask extends HTask {
    private NetBizService mNetBizService;
    private NetModelService mNetModelService;
    private PopupWindowService mPopupWindowService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 1;
    }

    public CheckStartupTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.CHECK_STARTUP_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
        this.mNetModelService = (NetModelService) ARouterUtils.convertServiceForUri(RouterHub.NetComponent.NET_MODEL_SERVICE);
        this.mNetBizService = (NetBizService) ARouterUtils.convertServiceForUri(RouterHub.NetComponent.NET_BIZ_SERVICE);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        startup();
    }

    private void startup() {
        this.mNetModelService.startup(this.mCompose, new NetModelCallback<Boolean>() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.CheckStartupTask.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            public void onSuccess(Boolean bool) {
                CheckStartupTask.this.checkToken();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                if (ResultCode.IP_LOCATION_IS_NOT_USE.trim().equals(str)) {
                    CheckStartupTask.this.mPopupWindowService.noAccessView(AppManager.getAppManager().getTopActivity());
                } else if (ResultCode.CHANNEL_TOKEN_NO_EXIST.trim().equals(str)) {
                    CheckStartupTask.this.finishFailTask();
                } else if (ChannelInfoMgr.getChannelInfo().isOpenUpdateWebsite()) {
                    ((UpdateService) ARouterUtils.convertServiceForUri(RouterHub.UpdateComponent.UPDATE_SERVICE)).openUpgradeOfficeWebsite(((HTask) CheckStartupTask.this).mView.getHActivity());
                } else {
                    CheckStartupTask.this.finishFailTask();
                }
            }
        });
    }

    private boolean validateUser(boolean z) {
        if (!z) {
            return false;
        }
        this.mPopupWindowService.verificationView(this.mView.getHActivity(), new NormalListener() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.CheckStartupTask.2
            @Override // com.seven.movie.commonservice.dialog.service.NormalListener
            public void onClick() {
                CheckStartupTask.this.checkToken();
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkToken() {
        if (SessionManager.getDefault().isTouristUser()) {
            finishSuccessTask();
        } else {
            this.mNetBizService.checkToken(new NetModelCallback<Boolean>() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.CheckStartupTask.3
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                public void onSuccess(Boolean bool) {
                    CheckStartupTask.this.finishSuccessTask();
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                    CheckStartupTask.this.finishFailTask();
                }
            });
        }
    }
}
