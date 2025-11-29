package com.seven.movie.splash.mvp.presenter;

import android.content.Intent;
import android.view.View.OnClickListener;
import com.alibaba.android.alpha.Task;
import com.alibaba.android.arouter.launcher.ARouter;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.UpdateComponent;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelErrorInfo;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.update.service.UpdateService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.mvp.contract.SplashContract$Model;
import com.seven.movie.splash.mvp.contract.SplashContract$View;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class SplashPresenter extends HLWBasePresenter<SplashContract$Model, SplashContract$View> {
    private Task currentTask;
    private ADBizService mADBizService = ((ADBizService) ARouter.getInstance().build(ADComponent.FETCH_AD_SERVICE).navigation());
    private PopupWindowService mPopupWindowService = ((PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE));
    private UpdateService updateService = ((UpdateService) ARouterUtils.convertServiceForUri(UpdateComponent.UPDATE_SERVICE));

    static /* synthetic */ void lambda$setUpdateDialog$0() {
    }

    @Inject
    public SplashPresenter(SplashContract$Model splashContract$Model, SplashContract$View splashContract$View) {
        super(splashContract$Model, splashContract$View);
    }

    public void init(Intent intent) {
        super.init(intent);
        StartupTaskManager.getInstance().init(2, this.mRootView, new SplashPresenter$1(this));
        StartupTaskManager.getInstance().start(new SplashPresenter$2(this));
    }

    public Task getCurrentTask() {
        return this.currentTask;
    }

    private void loadLocalAD() {
        PBootADs fetchLocalSplashAD = this.mADBizService.fetchLocalSplashAD();
        if (fetchLocalSplashAD != null) {
            ((SplashContract$View) this.mRootView).showSplashAD(fetchLocalSplashAD);
        }
    }

    public void goAdPage(PBootADs pBootADs) {
        if (pBootADs != null) {
            this.mADBizService.doAdsNavigation(((SplashContract$View) this.mRootView).getHActivity(), pBootADs);
        }
    }

    @Subscriber(tag = "into_activity")
    public void startActressIntro(PagerData pagerData) {
        Utils.navigation(((SplashContract$View) this.mRootView).getHActivity(), RouterHub.SHARE_NORMAL_ACTIVITY_WEB, pagerData.getBundle());
    }

    @Subscriber(tag = "channel_pkg_not_exist")
    public void updateApp(String str) {
        setUpdateDialog(str);
    }

    public void setUpdateDialog(String str) {
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        ChannelErrorInfo channelErrorInfo = new ChannelErrorInfo();
        channelErrorInfo.setApkUrl(str);
        channelErrorInfo.setBagVersion(channelInfo.getBagVersion());
        channelErrorInfo.setUpdateDesc(channelInfo.getDesc());
        this.updateService.upgradeView(AppManager.getAppManager().getTopActivity(), channelErrorInfo, -$$Lambda$SplashPresenter$Z4ymgbA-Uz4lSd2ggrStJe-6J08.INSTANCE);
    }

    public void showFirstNotNetWorkView(OnClickListener onClickListener) {
        this.mPopupWindowService.firstNotNetWorkView(((SplashContract$View) this.mRootView).getHActivity(), onClickListener);
    }
}
