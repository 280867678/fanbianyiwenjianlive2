package com.seven.movie.splash.mvp.presenter;

import android.content.Intent;
import android.view.View;
import com.alibaba.android.alpha.OnProjectExecuteListener;
import com.alibaba.android.alpha.Task;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavCallback;
import com.alibaba.android.arouter.launcher.ARouter;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelErrorInfo;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.update.service.UpdateService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.splash.C5563R;
import com.seven.movie.splash.mvp.contract.SplashContract;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskListener;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;
import timber.log.Timber;

@ActivityScope
/* loaded from: classes.dex */
public class SplashPresenter extends HLWBasePresenter<SplashContract.Model, SplashContract.View> {
    private Task currentTask;
    private ADBizService mADBizService = (ADBizService) ARouter.getInstance().build(RouterHub.ADComponent.FETCH_AD_SERVICE).navigation();
    private UpdateService updateService = (UpdateService) ARouterUtils.convertServiceForUri(RouterHub.UpdateComponent.UPDATE_SERVICE);
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ void lambda$setUpdateDialog$0() {
    }

    @Inject
    public SplashPresenter(SplashContract.Model model, SplashContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        startAllTask();
    }

    public void startAllTask() {
        StartupTaskManager.getInstance().init(2, this.mRootView, new StartupTaskListener() { // from class: com.seven.movie.splash.mvp.presenter.SplashPresenter.1
            @Override // com.seven.movie.splash.mvp.presenter.base.StartupTaskListener
            public void showSplashAD(PBootADs pBootADs) {
                ((SplashContract.View) ((BasePresenter) SplashPresenter.this).mRootView).showSplashAD(pBootADs);
            }

            @Override // com.seven.movie.splash.mvp.presenter.base.StartupTaskListener
            public void showNetworkErrorView() {
                ((SplashContract.View) ((BasePresenter) SplashPresenter.this).mRootView).showNetworkErrorDialog();
            }
        });
        StartupTaskManager.getInstance().start(new OnProjectExecuteListener() { // from class: com.seven.movie.splash.mvp.presenter.SplashPresenter.2
            @Override // com.alibaba.android.alpha.OnProjectExecuteListener
            public void onProjectStart() {
            }

            @Override // com.alibaba.android.alpha.OnProjectExecuteListener
            public void onTaskStart(Task task) {
                SplashPresenter.this.currentTask = task;
                Timber.Tree tag = Timber.tag("SSS");
                tag.mo18i("onTaskStart:" + task.mName, new Object[0]);
            }

            @Override // com.alibaba.android.alpha.OnProjectExecuteListener
            public void onTaskFinish(String str) {
                Timber.Tree tag = Timber.tag("SSS");
                char c = 0;
                tag.mo18i("onTaskFinish:" + str, new Object[0]);
                if (str.hashCode() != 392405429 || !str.equals(StartupTaskManager.StartupTask.CHECK_AD_DATA_TASK)) {
                    c = 65535;
                }
                if (c == 0) {
                    SplashPresenter.this.loadLocalAD();
                }
            }

            @Override // com.alibaba.android.alpha.OnProjectExecuteListener
            public void onProjectFinish() {
                Timber.tag("SSS").mo18i("onProjectFinish", new Object[0]);
                if (((BasePresenter) SplashPresenter.this).mRootView == null) {
                    ARouter.getInstance().build(RouterHub.APP_MAIN_ACTIVITY).addFlags(32768).addFlags(268435456).withTransition(C5563R.C5564anim.public_translate_right_to_center, C5563R.C5564anim.public_translate_center_to_left).navigation(AppManager.getAppManager().getApp(), new NavCallback() { // from class: com.seven.movie.splash.mvp.presenter.SplashPresenter.2.1
                        @Override // com.alibaba.android.arouter.facade.callback.NavCallback, com.alibaba.android.arouter.facade.callback.NavigationCallback
                        public void onArrival(Postcard postcard) {
                            AppManager.getAppManager().getTopActivity().finish();
                        }
                    });
                } else {
                    ((SplashContract.View) ((BasePresenter) SplashPresenter.this).mRootView).startCountdown();
                }
            }
        });
    }

    public Task getCurrentTask() {
        return this.currentTask;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadLocalAD() {
        PBootADs fetchLocalSplashAD = this.mADBizService.fetchLocalSplashAD();
        if (fetchLocalSplashAD != null) {
            ((SplashContract.View) this.mRootView).showSplashAD(fetchLocalSplashAD);
        }
    }

    public void goAdPage(PBootADs pBootADs) {
        if (pBootADs != null) {
            this.mADBizService.doAdsNavigation(((SplashContract.View) this.mRootView).getHActivity(), pBootADs);
        }
    }

    @Subscriber(tag = EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY)
    public void startActressIntro(PagerData pagerData) {
        Utils.navigation(((SplashContract.View) this.mRootView).getHActivity(), RouterHub.SHARE_NORMAL_ACTIVITY_WEB, pagerData.getBundle());
    }

    @Subscriber(tag = EventBusHub.MAIN.CHANNEL_PKG_NOT_EXIST)
    public void updateApp(String str) {
        setUpdateDialog(str);
    }

    public void setUpdateDialog(String str) {
        ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
        ChannelErrorInfo channelErrorInfo = new ChannelErrorInfo();
        channelErrorInfo.setApkUrl(str);
        channelErrorInfo.setBagVersion(channelInfo.getBagVersion());
        channelErrorInfo.setUpdateDesc(channelInfo.getDesc());
        this.updateService.upgradeView(AppManager.getAppManager().getTopActivity(), channelErrorInfo, $$Lambda$SplashPresenter$Z4ymgbAUz4lSd2ggrStJe6J08.INSTANCE);
    }

    public void showFirstNotNetWorkView(View.OnClickListener onClickListener) {
        this.mPopupWindowService.firstNotNetWorkView(((SplashContract.View) this.mRootView).getHActivity(), onClickListener);
    }
}
