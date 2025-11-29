package com.seven.movie.mvp.presenter;

import android.content.Intent;
import android.os.Handler;
import com.common.use.util.StringUtils;
import com.danikula.videocache.log.LogUtil;
import com.danikula.videocache.proxy.ProxyCacheDefaultManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.movie.hlww.R;
import com.okdl.movie.download.M3U8ParallelDloader;
import com.seven.movie.cachemovie.cache.CacheMovieManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.live.StartupLive;
import com.seven.movie.common.sys.SystemDetector;
import com.seven.movie.commondata.entity.PagerData;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.utils.DelayDataHelper;
import com.seven.movie.commonres.utils.RedUtils;
import com.seven.movie.commonres.utils.SetCacheDataManager;
import com.seven.movie.commonres.utils.VideoPathUtils;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.content.bean.DeleteLikeq;
import com.seven.movie.commonservice.content.bean.Likeq;
import com.seven.movie.commonservice.content.event.CollectEvent;
import com.seven.movie.commonservice.content.service.ContentModelService;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.game.listener.ImMessageListener;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.message.service.MessageBizService;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.bean.UserWelfareByAd;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.commonservice.p069ad.service.NoticeBizService;
import com.seven.movie.commonservice.p069ad.service.NoticeMessageCache;
import com.seven.movie.commonservice.p069ad.service.NoticePopManager;
import com.seven.movie.commonservice.p071im.bean.DeleteMessageInfo;
import com.seven.movie.commonservice.p071im.bean.FeedBackReceiveMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SendMessageInfo;
import com.seven.movie.commonservice.p071im.bean.SocketMessageInfo;
import com.seven.movie.commonservice.p071im.service.RedBizService;
import com.seven.movie.commonservice.p071im.service.SocketService;
import com.seven.movie.commonservice.player.PlayerManager;
import com.seven.movie.commonservice.player.bean.AddressInfoq;
import com.seven.movie.commonservice.search.service.SearchService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelErrorInfo;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingService;
import com.seven.movie.commonservice.update.service.UpdateService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.utils.FilterDataManager;
import com.seven.movie.mvp.contract.MainContract;
import com.seven.movie.mvp.p094ui.activity.ComponentActivity;
import com.seven.movie.player.mvp.p099ui.playercontroller.page.PlayerPageManager;
import com.seven.movie.player.mvp.p099ui.widget.player.UpPlayerVideoView;
import com.seven.movie.player.mvp.uitls.PlayerShareUtils;
import com.seven.movie.splash.mvp.presenter.base.StartupTaskManager;
import com.shuyu.gsyvideoplayer.GSYVideoManager;
import java.util.ArrayList;
import javax.inject.Inject;
import org.jetbrains.annotations.NotNull;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class MainPresenter extends HLWBasePresenter<MainContract.Model, MainContract.View> {
    private ImMessageListener mImMessageListener;
    private boolean initComponent = false;
    private boolean isFirstUpdateShowDialog = true;
    private boolean isNewUser = false;
    private int launcherMainType = 0;
    private ADBizService mADBizService = (ADBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_AD_SERVICE);
    private SystemSettingService mSystemSettingService = (SystemSettingService) ARouterUtils.convertServiceForUri(RouterHub.SystemSettingComponent.SYSTEM_SETTING_SERVICE);
    private ContentModelService mContentModelService = (ContentModelService) ARouterUtils.convertServiceForUri(RouterHub.ContentComponent.CONTENT_SERVICE);
    private NetModelService mNetModelService = (NetModelService) ARouterUtils.convertServiceForUri(RouterHub.NetComponent.NET_MODEL_SERVICE);
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    private NoticeBizService noticeBizService = (NoticeBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_NOTICE_SERVICE);
    private UpdateService updateService = (UpdateService) ARouterUtils.convertServiceForUri(RouterHub.UpdateComponent.UPDATE_SERVICE);
    private UploadService mUploadService = (UploadService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SERVICE);
    private SearchService mSearchService = (SearchService) ARouterUtils.convertServiceForUri(RouterHub.SEARCH_SERVICE);
    private MessageBizService mMessageBizService = (MessageBizService) ARouterUtils.convertServiceForUri(RouterHub.RedPointComponent.RED_POINT_BIZ_SERVICE);
    private LVideoModelService mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
    private SocketService socketService = (SocketService) ARouterUtils.convertServiceForUri(RouterHub.ChatComponent.CHAT_SOCKET_SERVICE);
    private RedBizService redBizService = (RedBizService) ARouterUtils.convertServiceForUri(RouterHub.ChatComponent.RED_BIZ_SERVICE);

    @Inject
    public MainPresenter(MainContract.Model model, MainContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        LogUtil.enable();
        if (intent != null) {
            this.isNewUser = intent.getBooleanExtra(RouterHub.APP_MAIN_ACTIVITY_ARGS_IS_NEW_USER, false);
            this.launcherMainType = intent.getIntExtra(RouterHub.MainComponent.ARGS_LAUNCHER_TYPE, 0);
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
            ((MainContract.View) this.mRootView).showPopNotice();
            return;
        }
        this.initComponent = true;
        ((MainContract.View) this.mRootView).initViewBeforeOnResume();
        GSYVideoManager.instance().setTimeOut(10000, true);
        initLauncherTask();
    }

    private void initLauncherTask() {
        SetCacheDataManager.INSTANCE.clearSetPassword();
        StartupTaskManager.getInstance().checkLauncherTask(this.launcherMainType);
        ((MainContract.View) this.mRootView).showLoadingView();
        StartupTaskManager.getInstance().init(3, null, null);
        StartupTaskManager.getInstance().start(new StartupTaskManager.OnTaskRunListener() { // from class: com.seven.movie.mvp.presenter.MainPresenter.1
            @Override // com.seven.movie.splash.mvp.presenter.base.StartupTaskManager.OnTaskRunListener
            public void onTaskFinish(String str) {
            }

            @Override // com.seven.movie.splash.mvp.presenter.base.StartupTaskManager.OnTaskRunListener
            public void onProjectSuccessFinish() {
                ((MainContract.View) ((BasePresenter) MainPresenter.this).mRootView).hiddenLoading();
                MainPresenter.this.initAppBaseData(1);
                MainPresenter.this.initHomeView();
                MainPresenter.this.socketService.getImToken();
                MainPresenter.this.socketService.removeAllListener();
                MainPresenter.this.socketService.addListener(MainPresenter.this.mImMessageListener);
                MainPresenter.this.mMessageBizService.initMessageService();
                if (StringUtils.isNotEmpty(ChannelInfoMgr.getChannelInfo().getCdnKey())) {
                    ProxyCacheDefaultManager.getInstance().initParam(ChannelInfoMgr.getChannelInfo().getCdnKey(), SessionManager.getDefault().getSessionUser().getUserId(), (int) SessionManager.getDefault().getDiffServerTime());
                    M3U8ParallelDloader.with().initParam(ChannelInfoMgr.getChannelInfo().getCdnKey(), SessionManager.getDefault().getSessionUser().getUserId(), (int) SessionManager.getDefault().getDiffServerTime());
                }
                ProxyCacheDefaultManager.getInstance().initDomain(SessionManager.getDefault().getResourceDomain().fetchVideoDomain(), SessionManager.getDefault().getResourceDomain().fetchTsDomain());
                M3U8ParallelDloader.with().initDomain(SessionManager.getDefault().getResourceDomain().fetchVideoDomain(), SessionManager.getDefault().getResourceDomain().fetchTsDomain());
            }

            @Override // com.seven.movie.splash.mvp.presenter.base.StartupTaskManager.OnTaskRunListener
            public void onProjectOnceFailFinish() {
                ((MainContract.View) ((BasePresenter) MainPresenter.this).mRootView).hiddenLoading();
                ((MainContract.View) ((BasePresenter) MainPresenter.this).mRootView).showPageForMenuId(R.id.page_main_first);
            }
        });
    }

    public void initHomeView() {
        if (this.mRootView != 0) {
            if (RedUtils.isShowSettingRed()) {
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategory(204);
            }
            ((MainContract.View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(2).getCount() > 0);
            ((MainContract.View) this.mRootView).showGameCenterVipSign(SessionManager.getDefault().getSessionBrand().getGiveDepositVipSwitch().booleanValue());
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

    @Subscriber(tag = EventBusHub.MAIN.PAGE_TO_MENU_ID)
    public void pageToMenuId(int i) {
        ((MainContract.View) this.mRootView).showPageForMenuId(i);
    }

    @Subscriber(tag = EventBusHub.MAIN.PAGE_TO_INDEX_ID)
    public void pageToIndexId(@ApiConstant.PageNavigation int i) {
        ((MainContract.View) this.mRootView).showPageForIndexId(i);
    }

    @Subscriber(tag = EventBusHub.MAIN.RESUME_MAIN_PAGE)
    public void resumeMainPage(int i) {
        NoticePopManager.getInstance().nextNewGroupPop(((MainContract.View) this.mRootView).getHActivity());
    }

    @Subscriber(tag = EventBusHub.MAIN.RELOAD_PAGE_DATA)
    public void reloadMainPage(int i) {
        this.launcherMainType = i;
        this.isNewUser = true;
        StartupLive.INSTANCE.restartStatus();
        ((MainContract.View) this.mRootView).showNewPage();
        initLauncherTask();
    }

    @Subscriber(tag = EventBusHub.PLAY_SCREEN.ENTRY_PLAY)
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

    @Subscriber(tag = EventBusHub.PLAY_SCREEN.ENTRY_PLAY)
    public void entryPlay(int i) {
        AddressInfoq addressInfoq = new AddressInfoq();
        addressInfoq.setVodId(i);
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

    @Subscriber(tag = EventBusHub.PLAY_SCREEN.MINI_SIZE)
    public void toMiniSize(String str) {
        PlayerPageManager.getInstance().doMiniSize();
    }

    @Subscriber(tag = EventBusHub.PLAY_SCREEN.CLOSE_VIDEO)
    public void closeVideo(String str) {
        if (StringUtils.equalsIgnoreCase(EventBusHub.PLAY_SCREEN.CLOSE_VIDEO_FORCE_PAGE, str)) {
            PlayerPageManager.getInstance().closePage();
            setPlayerStatus(0);
            return;
        }
        PlayerPageManager.getInstance().closeVideo();
        setPlayerStatus(0);
        if (StringUtils.equalsIgnoreCase(str, EventBusHub.PLAY_SCREEN.CLOSE_VIDEO_BTN)) {
            this.noticeBizService.watchCountFinish(((MainContract.View) this.mRootView).getHActivity());
            NoticePopManager.getInstance().setHasNewGroupPop(true);
            NoticePopManager.getInstance().nextNewGroupPop(((MainContract.View) this.mRootView).getHActivity());
        }
    }

    @Subscriber(tag = EventBusHub.PLAY_SCREEN.FULL_TO_NORMAL)
    public void fullToNormal(String str) {
        setPlayerStatus(1);
        if (PlayerPageManager.getInstance().isVertical()) {
            ((MainContract.View) this.mRootView).setOrientationMode(false);
        }
        PlayerPageManager.getInstance().fullToNormal();
    }

    @Subscriber(tag = EventBusHub.PLAY_SCREEN.NORMAL_TO_FULL)
    public void normalToFUll(String str) {
        ((MainContract.View) this.mRootView).setOrientationMode(true);
    }

    @Subscriber(tag = EventBusHub.PLAYER_CONTAINER.BACK_ACTIVITY)
    public void backActivity(String str) {
        PlayerPageManager.getInstance().onBackPressed();
    }

    @Subscriber(tag = "back")
    public void backActivity(boolean z) {
        PlayerPageManager.getInstance().back();
    }

    @Subscriber(tag = "launcher_password")
    public void showLauncherPasswordRed(boolean z) {
        ((MainContract.View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(2).getCount() > 0);
    }

    @Subscriber(tag = EventBusHub.PLAYER_CONTAINER.INTO_ACTIVITY)
    public void startActressIntro(PagerData pagerData) {
        PlayerPageManager.getInstance().showAsActivity(pagerData);
    }

    @Subscriber(tag = EventBusHub.PLAYER_CONTAINER.ENTRY_ACTIVITY)
    public void entryCommonActivity(PagerData pagerData) {
        Intent intent = new Intent(((MainContract.View) this.mRootView).getHActivity(), ComponentActivity.class);
        intent.putExtra(ComponentActivity.ACTIVITY_DATA, pagerData);
        ((MainContract.View) this.mRootView).getHActivity().startActivity(intent);
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public void refreshUserInfo(int i) {
        if (i == 4) {
            M3U8ParallelDloader.with().parallelQueueHelper().pauseAllTask();
            showHomeAd();
        } else if (i == 3 || i == 2) {
            showHomeAd();
        }
    }

    @Subscriber(tag = EventBusHub.REFRESH_AD)
    public void refreshAd(boolean z) {
        showHomeAd();
    }

    @Subscriber(tag = EventBusHub.REFRESH_FEEDBACK_RED)
    public void refreshFeedBackRed(boolean z) {
        this.redBizService.refreshFeedbackRedPoint();
    }

    @Subscriber(tag = EventBusHub.COLLECT.COLLECT_ACTION_ADD)
    public void actionCollectAdd(final CollectEvent collectEvent) {
        if (collectEvent != null) {
            this.mContentModelService.addCollect(composeNoLoading(), new NetModelCallback<Boolean>() { // from class: com.seven.movie.mvp.presenter.MainPresenter.2
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(Boolean bool) {
                    MainPresenter.this.notifyCollectPage(collectEvent.getLikeq().getLikesType());
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                    EventBus eventBus = EventBus.getDefault();
                    CollectEvent collectEvent2 = collectEvent;
                    eventBus.post(collectEvent2, collectEvent2.getEventTag());
                }
            }, collectEvent.getLikeq());
        }
    }

    @Subscriber(tag = EventBusHub.COLLECT.COLLECT_ACTION_REMOVE)
    public void actionCollectRemove(final CollectEvent collectEvent) {
        if (collectEvent != null) {
            Likeq likeq = collectEvent.getLikeq();
            DeleteLikeq deleteLikeq = new DeleteLikeq();
            ArrayList arrayList = new ArrayList();
            arrayList.add(likeq.getId());
            deleteLikeq.setId(arrayList);
            deleteLikeq.setLikesType(likeq.getLikesType());
            this.mContentModelService.deleteCollect(composeNoLoading(), new NetModelCallback<Boolean>() { // from class: com.seven.movie.mvp.presenter.MainPresenter.3
                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onError(Throwable th) {
                    NetModelCallback.CC.$default$onError(this, th);
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public /* synthetic */ void onFail(String str, String str2) {
                    NetModelCallback.CC.$default$onFail(this, str, str2);
                }

                public void onSuccess(Boolean bool) {
                    MainPresenter.this.notifyCollectPage(collectEvent.getLikeq().getLikesType());
                }

                @Override // com.seven.movie.commonservice.common.NetModelCallback
                public void onFail(String str) {
                    EventBus eventBus = EventBus.getDefault();
                    CollectEvent collectEvent2 = collectEvent;
                    eventBus.post(collectEvent2, collectEvent2.getEventTag());
                }
            }, deleteLikeq);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyCollectPage(int i) {
        if (i == 3) {
            EventBus.getDefault().post(Integer.valueOf(i), EventBusHub.COLLECT.COLLECT_ACTION_ACTRESS_PAGE);
        } else {
            EventBus.getDefault().post(Integer.valueOf(i), EventBusHub.COLLECT.COLLECT_ACTION_SVIDE_TYPE_PAGE);
        }
    }

    @Subscriber(tag = EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS_RECORD)
    public void doAdRecord(UserWelfareByAd userWelfareByAd) {
        this.mADBizService.doAdRecord(userWelfareByAd);
    }

    @Subscriber(tag = EventBusHub.AbstractC4271AD.CLICK_BOOT_ADS)
    public void doAdsNavigation(PBootADs pBootADs) {
        PlayerManager.getInstance().onPause();
        this.mADBizService.doAdsNavigation(((MainContract.View) this.mRootView).getHActivity(), pBootADs);
    }

    @Subscriber(tag = EventBusHub.RED.BUY_VIP)
    public void setVIPRedPoint(boolean z) {
        ((MainContract.View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(2).getCount() > 0);
    }

    @Subscriber(tag = EventBusHub.RED.MESSAGE)
    public void setMessageRedPoint(boolean z) {
        ((MainContract.View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(2).getCount() > 0);
    }

    @Subscriber(tag = "chat")
    public void setChatRedPoint(boolean z) {
        ((MainContract.View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(2).getCount() > 0);
    }

    @Subscriber(tag = EventBusHub.RED.FEED_BACK)
    public void setFeedBackRedPoint(boolean z) {
        ((MainContract.View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(2).getCount() > 0);
    }

    @Subscriber(tag = EventBusHub.CLEAR_PROMOTION_DATA)
    public void clearPromotionData(boolean z) {
        SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
        sessionSysConfig.setPromotionPlatformUrl("");
        SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
    }

    public void initAppBaseData(int i) {
        if (!this.isNewUser) {
            this.noticeBizService.initPopData(((MainContract.View) this.mRootView).getHActivity());
        }
        ((MainContract.View) this.mRootView).showBottomNavigation(this.isNewUser);
        initAppBaseDataError(1);
    }

    @Subscriber(tag = EventBusHub.MAIN.INIT_APP_BASE_DATA_ERROR)
    public void initAppBaseDataError(int i) {
        if (ChannelInfoMgr.getChannelInfo().isOpenUpdateWebsite()) {
            ((UpdateService) ARouterUtils.convertServiceForUri(RouterHub.UpdateComponent.UPDATE_SERVICE)).openUpgradeOfficeWebsite(((MainContract.View) this.mRootView).getHActivity());
        }
    }

    @Subscriber(tag = EventBusHub.VERIFICATION_SUCCESS)
    public void verificationSuccess(boolean z) {
        initHomeView();
    }

    @Subscriber(tag = EventBusHub.MAIN.CHANNEL_PKG_NOT_EXIST)
    public void updateApp(String str) {
        setUpdateDialog(str);
    }

    @Subscriber(tag = EventBusHub.REFRESH_BALANCE)
    public void refreshBalance(boolean z) {
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.mvp.presenter.MainPresenter.4
            @Override // java.lang.Runnable
            public void run() {
                MainPresenter.this.redBizService.refreshMoney(null);
            }
        }, 1000L);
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
            NoticePopManager.getInstance().nextPop(((MainContract.View) this.mRootView).getHActivity());
        }
    }

    @Subscriber(tag = EventBusHub.UP_PLAYER.FULL_SCREEN)
    public void upFullScreen(UpPlayerVideoView upPlayerVideoView) {
        ((MainContract.View) this.mRootView).addVideo2FullScreen(upPlayerVideoView);
    }

    @Subscriber(tag = EventBusHub.UP_PLAYER.FINISH_SCREEN)
    public void finishScreen(UpPlayerVideoView upPlayerVideoView) {
        ((MainContract.View) this.mRootView).backViewToListView(upPlayerVideoView);
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.ACCOUNT_CHANGE_TOKEN_ISNOT_USE)
    public void changeUser(int i) {
        this.mLVideoModelService.clearSVideoData();
    }

    public void showHomeAd() {
        homeAd();
        floatAd();
    }

    public void floatAd() {
        ((MainContract.View) this.mRootView).showFloatADView(this.mADBizService.fetchRandomADByKey(ADBizService.AD_TYPE_KEY_HOME_ROUND_FLOAT));
    }

    public void homeAd() {
        ((MainContract.View) this.mRootView).showHomeAdView(this.mADBizService.fetchRandomADByKey(ADBizService.AD_TYPE_KEY_HOME_FLOAT));
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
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
        this.mImMessageListener = new ImMessageListener() { // from class: com.seven.movie.mvp.presenter.MainPresenter.5
            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void feedbackDeleteMessage(@NotNull DeleteMessageInfo deleteMessageInfo) {
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void feedbackSendMessage(@NotNull SendMessageInfo sendMessageInfo) {
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void loginSuccess() {
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void sendMessageError(@NotNull SocketMessageInfo socketMessageInfo) {
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void sendMessageSuccess(@NotNull SendMessageInfo sendMessageInfo) {
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void feedbackReceiveMessage(@NotNull FeedBackReceiveMessageInfo feedBackReceiveMessageInfo) {
                int count = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(8).getCount();
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(8);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategoryByCount(8, count + 1);
                EventBus.getDefault().post(true, EventBusHub.RED.FEED_BACK);
                EventBus.getDefault().post(feedBackReceiveMessageInfo.getWorkCode(), EventBusHub.RED.FEED_BACK);
            }

            @Override // com.seven.movie.commonservice.game.listener.ImMessageListener
            public void receiveMessage(@NotNull SocketMessageInfo socketMessageInfo) {
                int count = ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(7).getCount();
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(7);
                ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).addCategoryByCount(7, count + 1);
                EventBus.getDefault().post(true, "chat");
            }
        };
    }
}
