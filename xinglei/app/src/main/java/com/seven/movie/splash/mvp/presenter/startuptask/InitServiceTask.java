package com.seven.movie.splash.mvp.presenter.startuptask;

import com.jess.arms.integration.AppManager;
import com.seven.movie.common.sys.SystemDetector;
import com.seven.movie.commonres.value.HValues;
import com.seven.movie.commonres.value.Values;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.community.service.CommunityBizService;
import com.seven.movie.commonservice.net.domain.PackInfoManager;
import com.seven.movie.commonservice.net.service.NetBizService;
import com.seven.movie.commonservice.operation.service.OperationManager;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.presenter.base.HTask;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;

/* loaded from: classes5.dex */
public class InitServiceTask extends HTask {
    private CommunityBizService communityBizService;
    private NetBizService mNetBizService;

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected boolean isNetTask() {
        return false;
    }

    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    protected int runTaskType() {
        return 2;
    }

    public InitServiceTask(StartupTaskManager startupTaskManager) {
        super(StartupTaskManager.StartupTask.INIT_SERVICE_TASK, startupTaskManager);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void init() {
        super.init();
        this.mNetBizService = (NetBizService) ARouterUtils.convertServiceForUri(RouterHub.NetComponent.NET_BIZ_SERVICE);
        this.communityBizService = (CommunityBizService) ARouterUtils.convertServiceForUri(RouterHub.CommunityComponent.COMMUNITY_BIZ_SERVICE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.splash.mvp.presenter.base.HTask
    public void runTask() {
        super.runTask();
        initService();
        finishSuccessTask();
    }

    private void initService() {
        PackInfoManager.initDomain();
        NoticePopManager.getInstance().init();
        Values.setInstance(new HValues());
        SystemDetector.getInstance().init(AppManager.getAppManager().getApp());
        OperationManager.getInstance().initOperationService();
        this.mNetBizService.startCheckToken();
        this.communityBizService.cleanSession();
    }
}
