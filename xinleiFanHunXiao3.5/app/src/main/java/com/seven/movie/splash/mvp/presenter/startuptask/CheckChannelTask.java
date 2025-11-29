package com.seven.movie.splash.mvp.presenter.startuptask;

import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.bean.Domain;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import java.util.Map;

/* loaded from: classes4.dex */
public class CheckChannelTask extends HTask {
    private SystemSettingModelService mSystemSettingModelService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public int runTaskType() {
        return 1;
    }

    public CheckChannelTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.CHECK_CHANNEL_TASK, startupTaskManager);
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
        fetchChannelInfo();
    }

    public void fetchChannelInfo() {
        this.mSystemSettingModelService.getChannelInfo(this.mCompose, new NetModelCallback<ChannelInfop>() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.CheckChannelTask.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(ChannelInfop channelInfop) {
                CheckChannelTask.this.querySourceDomain();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                if (SessionManager.getDefault().getResourceDomain().domainMap.isEmpty()) {
                    CheckChannelTask.this.querySourceDomain();
                } else {
                    CheckChannelTask.this.finishFailTask();
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void querySourceDomain() {
        this.mSystemSettingModelService.querySourceDomain(this.mCompose, new NetModelCallback<Map<String, Domain>>() { // from class: com.seven.movie.splash.mvp.presenter.startuptask.CheckChannelTask.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Map<String, Domain> map) {
                Map<String, Domain> map2 = SessionManager.getDefault().getResourceDomain().domainMap;
                if (map2 == null || map2.isEmpty()) {
                    CheckChannelTask.this.finishFailTask();
                } else {
                    CheckChannelTask.this.finishSuccessTask();
                }
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                CheckChannelTask.this.finishFailTask();
            }
        });
    }
}
