package com.seven.movie.mvp.presenter;

import android.content.Intent;
import android.os.Handler;
import com.common.use.util.StringUtils;
import com.danikula.videocache.log.LogUtil;
import com.jess.arms.di.scope.ActivityScope;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.seven.movie.cachemovie.cache.CacheMovieManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.sys.SystemDetector;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.utils.DelayDataHelper;
import com.seven.movie.commonres.utils.RedUtils;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonsdk.core.EventBusHub.COLLECT;
import com.seven.movie.commonsdk.core.EventBusHub.PLAY_SCREEN;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonsdk.core.RouterHub.ChatComponent;
import com.seven.movie.commonsdk.core.RouterHub.ContentComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.MainComponent;
import com.seven.movie.commonsdk.core.RouterHub.NetComponent;
import com.seven.movie.commonsdk.core.RouterHub.RedPointComponent;
import com.seven.movie.commonsdk.core.RouterHub.SystemSettingComponent;
import com.seven.movie.commonsdk.core.RouterHub.UpdateComponent;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.bean.UserWelfareByAd;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.ad.service.NoticeBizService;
import com.seven.movie.commonservice.ad.service.NoticeMessageCache;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.api.ApiConstant$PageNavigation;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.im.service.RedBizService;
import com.seven.movie.commonservice.im.service.SocketService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.message.service.MessageBizService;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.search.service.SearchService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelErrorInfo;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingService;
import com.seven.movie.commonservice.update.service.UpdateService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.FilterDataManager;
import com.seven.movie.mvp.contract.MainContract$Model;
import com.seven.movie.mvp.contract.MainContract$View;
import com.seven.movie.mvp.ui.activity.ComponentActivity;
import com.seven.movie.player.mvp.ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class MainPresenter extends HLWBasePresenter<MainContract$Model, MainContract$View> {
    private boolean initComponent = false;
    private boolean isFirstUpdateShowDialog = true;
    private boolean isNewUser = false;
    private int launcherMainType = 0;
    private ADBizService mADBizService = ((ADBizService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_AD_SERVICE));
    private ContentModelService mContentModelService = ((ContentModelService) ARouterUtils.convertServiceForUri(ContentComponent.CONTENT_SERVICE));
    private ImMessageListener mImMessageListener;
    private LVideoModelService mLVideoModelService = ((LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE));
    private MessageBizService mMessageBizService = ((MessageBizService) ARouterUtils.convertServiceForUri(RedPointComponent.RED_POINT_BIZ_SERVICE));
    private NetModelService mNetModelService = ((NetModelService) ARouterUtils.convertServiceForUri(NetComponent.NET_MODEL_SERVICE));
    private PopupWindowService mPopupWindowService = ((PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE));
    private SearchService mSearchService = ((SearchService) ARouterUtils.convertServiceForUri(RouterHub.SEARCH_SERVICE));
    private SystemSettingService mSystemSettingService = ((SystemSettingService) ARouterUtils.convertServiceForUri(SystemSettingComponent.SYSTEM_SETTING_SERVICE));
    private UploadService mUploadService = ((UploadService) ARouterUtils.convertServiceForUri(UploadComponent.UPLOAD_SERVICE));
    private NoticeBizService noticeBizService = ((NoticeBizService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_NOTICE_SERVICE));
    private RedBizService redBizService = ((RedBizService) ARouterUtils.convertServiceForUri(ChatComponent.RED_BIZ_SERVICE));
    private SocketService socketService = ((SocketService) ARouterUtils.convertServiceForUri(ChatComponent.CHAT_SOCKET_SERVICE));
    private UpdateService updateService = ((UpdateService) ARouterUtils.convertServiceForUri(UpdateComponent.UPDATE_SERVICE));

    @Inject
    public MainPresenter(MainContract$Model mainContract$Model, MainContract$View mainContract$View) {
        super(mainContract$Model, mainContract$View);
    }

    public void init(Intent intent) {
        super.init(intent);
        LogUtil.enable();
        if (intent != null) {
            this.isNewUser = intent.getBooleanExtra(RouterHub.APP_MAIN_ACTIVITY_ARGS_IS_NEW_USER, false);
            this.launcherMainType = intent.getIntExtra(MainComponent.ARGS_LAUNCHER_TYPE, 0);
        }
        this.mSystemSettingService.initModelService(this.mRepositoryManager);
        this.mContentModelService.initModelService(this.mRepositoryManager);
        this.mNetModelService.initModelService(this.mRepositoryManager);
        this.mADBizService.doRefreshNotice();
        VideoPathUtils.deleteAllVideoAndImage();
        DelayDataHelper.INSTANCE.clearAgentPayTime();
        FilterDataManager.INSTANCE.clearData();
        initSocketListener();
        NoticeMessageCache.INSTANCE.clearNoticeInfo();
    }

    public void initComponent() {
        if (this.initComponent) {
            ((MainContract$View) this.mRootView).showPopNotice();
            return;
        }
        this.initComponent = true;
        ((MainContract$View) this.mRootView).initViewBeforeOnResume();
        GSYVideoManager.instance().setTimeOut(10000, true);
        initLauncherTask();
    }

    private void initLauncherTask() {
        StartupTaskManager.getInstance().checkLauncherTask(this.launcherMainType);
        ((MainContract$View) this.mRootView).showLoadingView();
        StartupTaskManager.getInstance().init(3, null, null);
        StartupTaskManager.getInstance().start(new MainPresenter$1(this));
    }

    public void initHomeView() {
        Class cls = BadgeManager.class;
        if (this.mRootView != null) {
            if (RedUtils.isShowSettingRed()) {
                ((BadgeManager) Singleton.getSingleton(cls)).addCategory(204);
            }
            ((MainContract$View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(cls)).countByGroup(2).getCount() > 0);
            ((MainContract$View) this.mRootView).showGameCenterVipSign(SessionManager.getDefault().getSessionBrand().getGiveDepositVipSwitch().booleanValue());
            initRankInfo();
            if (!this.isNewUser) {
                showHomeAd();
            }
        }
    }

    public void initRankInfo() {
        this.mSearchService.getRankInfo(composeNoLoading(), null);
        this.mSearchService.getShortRankInfo(composeNoLoading(), null);
    }

    public int getPlayerStatus() {
        return PlayerPageManager.getInstance().getPlayerStatus();
    }

    public void setPlayerStatus(int i) {
        PlayerPageManager.getInstance().setPlayerStatus(i);
    }

    @Subscriber(tag = "page_to_menu_id")
    public void pageToMenuId(int i) {
        ((MainContract$View) this.mRootView).showPageForMenuId(i);
    }

    @Subscriber(tag = "page_to_index_id")
    public void pageToIndexId(@ApiConstant$PageNavigation int i) {
        ((MainContract$View) this.mRootView).showPageForIndexId(i);
    }

    @Subscriber(tag = "resume_main_page")
    public void resumeMainPage(int i) {
        NoticePopManager.getInstance().nextNewGroupPop(((MainContract$View) this.mRootView).getHActivity());
    }

    @Subscriber(tag = "reload_page_data")
    public void reloadMainPage(int i) {
        this.launcherMainType = i;
        this.isNewUser = true;
        ((MainContract$View) this.mRootView).showNewPage();
        initLauncherTask();
    }

    @Subscriber(tag = "entry_play")
    public void entryPlay(AddressInfoq addressInfoq) {
        if (!PlayerPageManager.getInstance().isStartAnim()) {
            int playerStatus = getPlayerStatus();
            if (playerStatus == 0) {
                PlayerPageManager.getInstance().initEntryPlay(addressInfoq);
                setPlayerStatus(1);
            } else if (playerStatus == 1 || playerStatus == 2) {
                PlayerPageManager.getInstance().changeUrl(addressInfoq);
            } else if (playerStatus == 3) {
                PlayerPageManager.getInstance().fromMiniToNormal(addressInfoq);
            }
        }
    }

    @Subscriber(tag = "entry_play")
    public void entryPlay(int i) {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(i);
        if (PlayerPageManager.getInstance().isStartAnim() == 0) {
            i = getPlayerStatus();
            if (i == 0) {
                PlayerPageManager.getInstance().initEntryPlay(addressInfoq);
                setPlayerStatus(1);
            } else if (i == 1 || i == 2) {
                PlayerPageManager.getInstance().changeUrl(addressInfoq);
            } else if (i == 3) {
                PlayerPageManager.getInstance().fromMiniToNormal(addressInfoq);
            }
        }
    }

    @Subscriber(tag = "mini_size")
    public void toMiniSize(String str) {
        PlayerPageManager.getInstance().doMiniSize();
    }

    @Subscriber(tag = "close_video")
    public void closeVideo(String str) {
        if (StringUtils.equalsIgnoreCase(PLAY_SCREEN.CLOSE_VIDEO_FORCE_PAGE, str)) {
            PlayerPageManager.getInstance().closePage();
            setPlayerStatus(0);
            return;
        }
        PlayerPageManager.getInstance().closeVideo();
        setPlayerStatus(0);
        if (StringUtils.equalsIgnoreCase(str, PLAY_SCREEN.CLOSE_VIDEO_BTN) != null) {
            this.noticeBizService.watchCountFinish(((MainContract$View) this.mRootView).getHActivity());
            NoticePopManager.getInstance().setHasNewGroupPop(true);
            NoticePopManager.getInstance().nextNewGroupPop(((MainContract$View) this.mRootView).getHActivity());
        }
    }

    @Subscriber(tag = "full_to_normal")
    public void fullToNormal(String str) {
        setPlayerStatus(1);
        if (PlayerPageManager.getInstance().isVertical() != null) {
            ((MainContract$View) this.mRootView).setOrientationMode(false);
        }
        PlayerPageManager.getInstance().fullToNormal();
    }

    @Subscriber(tag = "normal_to_full")
    public void normalToFUll(String str) {
        ((MainContract$View) this.mRootView).setOrientationMode(true);
    }

    @Subscriber(tag = "back_activity")
    public void backActivity(String str) {
        PlayerPageManager.getInstance().onBackPressed();
    }

    @Subscriber(tag = "back")
    public void backActivity(boolean z) {
        PlayerPageManager.getInstance().back();
    }

    @Subscriber(tag = "launcher_password")
    public void showLauncherPasswordRed(boolean z) {
        ((MainContract$View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(2).getCount() <= false);
    }

    @Subscriber(tag = "into_activity")
    public void startActressIntro(PagerData pagerData) {
        PlayerPageManager.getInstance().showAsActivity(pagerData);
    }

    @Subscriber(tag = "entry_activity")
    public void entryCommonActivity(PagerData pagerData) {
        Intent intent = new Intent(((MainContract$View) this.mRootView).getHActivity(), ComponentActivity.class);
        intent.putExtra(ComponentActivity.ACTIVITY_DATA, pagerData);
        ((MainContract$View) this.mRootView).getHActivity().startActivity(intent);
    }

    @Subscriber(tag = "refresh_userInfo")
    public void refreshUserInfo(int i) {
        if (i == 4) {
            M3U8ParallelDloader.with().parallelQueueHelper().pauseAllTask();
            showHomeAd();
        } else if (i == 3 || i == 2) {
            showHomeAd();
        }
    }

    @Subscriber(tag = "refresh_ad")
    public void refreshAd(boolean z) {
        showHomeAd();
    }

    @Subscriber(tag = "refresh_feedback_red")
    public void refreshFeedBackRed(boolean z) {
        this.redBizService.refreshFeedbackRedPoint();
    }

    @Subscriber(tag = "collect_action_add")
    public void actionCollectAdd(CollectEvent collectEvent) {
        if (collectEvent != null) {
            this.mContentModelService.addCollect(composeNoLoading(), new MainPresenter$2(this, collectEvent), collectEvent.getLikeq());
        }
    }

    @Subscriber(tag = "collect_action_remove")
    public void actionCollectRemove(CollectEvent collectEvent) {
        if (collectEvent != null) {
            Likeq likeq = collectEvent.getLikeq();
            DeleteLikeq deleteLikeq = new DeleteLikeq();
            List arrayList = new ArrayList();
            arrayList.add(likeq.getId());
            deleteLikeq.setId(arrayList);
            deleteLikeq.setLikesType(likeq.getLikesType());
            this.mContentModelService.deleteCollect(composeNoLoading(), new MainPresenter$3(this, collectEvent), deleteLikeq);
        }
    }

    private void notifyCollectPage(int i) {
        if (i == 3) {
            EventBus.getDefault().post(Integer.valueOf(i), COLLECT.COLLECT_ACTION_ACTRESS_PAGE);
        } else {
            EventBus.getDefault().post(Integer.valueOf(i), COLLECT.COLLECT_ACTION_SVIDE_TYPE_PAGE);
        }
    }

    @Subscriber(tag = "click_boot_ads_record")
    public void doAdRecord(UserWelfareByAd userWelfareByAd) {
        this.mADBizService.doAdRecord(userWelfareByAd);
    }

    @Subscriber(tag = "click_boot_ads")
    public void doAdsNavigation(PBootADs pBootADs) {
        PlayerManager.getInstance().onPause();
        this.mADBizService.doAdsNavigation(((MainContract$View) this.mRootView).getHActivity(), pBootADs);
    }

    @Subscriber(tag = "buy_vip")
    public void setVIPRedPoint(boolean z) {
        ((MainContract$View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(2).getCount() <= false);
    }

    @Subscriber(tag = "message")
    public void setMessageRedPoint(boolean z) {
        ((MainContract$View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(2).getCount() <= false);
    }

    @Subscriber(tag = "chat")
    public void setChatRedPoint(boolean z) {
        ((MainContract$View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(2).getCount() <= false);
    }

    @Subscriber(tag = "feed_back")
    public void setFeedBackRedPoint(boolean z) {
        ((MainContract$View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(2).getCount() <= false);
    }

    @Subscriber(tag = "clear_promotion_data")
    public void clearPromotionData(boolean z) {
        z = SessionManager.getDefault().getSessionSysConfig();
        z.setPromotionPlatformUrl("");
        SessionManager.getDefault().setSessionSysConfig(z);
    }

    public void initAppBaseData(int i) {
        if (this.isNewUser == 0) {
            this.noticeBizService.initPopData(((MainContract$View) this.mRootView).getHActivity());
        }
        ((MainContract$View) this.mRootView).showBottomNavigation(this.isNewUser);
        initAppBaseDataError(1);
    }

    @Subscriber(tag = "init_app_base_data_error")
    public void initAppBaseDataError(int i) {
        if (ChannelInfoMgr.getChannelInfo().isOpenUpdateWebsite() != 0) {
            ((UpdateService) ARouterUtils.convertServiceForUri(UpdateComponent.UPDATE_SERVICE)).openUpgradeOfficeWebsite(((MainContract$View) this.mRootView).getHActivity());
        }
    }

    @Subscriber(tag = "verification_success")
    public void verificationSuccess(boolean z) {
        initHomeView();
    }

    @Subscriber(tag = "channel_pkg_not_exist")
    public void updateApp(String str) {
        setUpdateDialog(str);
    }

    @Subscriber(tag = "refresh_balance")
    public void refreshBalance(boolean z) {
        new Handler().postDelayed(new MainPresenter$4(this), 1000);
    }

    public void setUpdateDialog(String str) {
        if (this.isFirstUpdateShowDialog) {
            this.isFirstUpdateShowDialog = false;
            ChannelInfop channelInfo = ChannelInfoMgr.getChannelInfo();
            ChannelErrorInfo channelErrorInfo = new ChannelErrorInfo();
            channelErrorInfo.setApkUrl(str);
            channelErrorInfo.setBagVersion(channelInfo.getBagVersion());
            channelErrorInfo.setUpdateDesc(channelInfo.getDesc());
            NoticePopManager.getInstance().pushPop(channelErrorInfo);
            NoticePopManager.getInstance().nextPop(((MainContract$View) this.mRootView).getHActivity());
        }
    }

    @Subscriber(tag = "up_player_full_screen")
    public void upFullScreen(UpPlayerVideoView upPlayerVideoView) {
        ((MainContract$View) this.mRootView).addVideo2FullScreen(upPlayerVideoView);
    }

    @Subscriber(tag = "up_player_finish_screen")
    public void finishScreen(UpPlayerVideoView upPlayerVideoView) {
        ((MainContract$View) this.mRootView).backViewToListView(upPlayerVideoView);
    }

    @Subscriber(tag = "account_change_token_isnot_use")
    public void changeUser(int i) {
        this.mLVideoModelService.clearSVideoData();
    }

    public void showHomeAd() {
        homeAd();
        floatAd();
    }

    public void floatAd() {
        ((MainContract$View) this.mRootView).showFloatADView(this.mADBizService.fetchRandomADByKey(ADBizService.AD_TYPE_KEY_HOME_ROUND_FLOAT));
    }

    public void homeAd() {
        ((MainContract$View) this.mRootView).showHomeAdView(this.mADBizService.fetchRandomADByKey(ADBizService.AD_TYPE_KEY_HOME_FLOAT));
    }

    public void onDestroy() {
        super.onDestroy();
        SystemDetector.getInstance().deInit(this.mApplication);
        CacheMovieManager.getInstance().onDestroy();
        PlayerShareUtils.INSTANCE.removeAndRelease();
        this.mMessageBizService.destoryRedPointTimer();
        this.mLVideoModelService.clearSVideoData();
        ImMessageListener imMessageListener = this.mImMessageListener;
        if (imMessageListener != null) {
            this.socketService.removeListener(imMessageListener);
        }
        this.socketService.onConnectDisconnect();
    }

    public void initSocketListener() {
        this.mImMessageListener = new MainPresenter$5(this);
    }
}
