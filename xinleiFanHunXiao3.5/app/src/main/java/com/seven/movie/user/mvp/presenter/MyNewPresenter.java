package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import android.text.TextUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.FragmentScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.bean.UpUserStat;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.p069ad.bean.PBootADs;
import com.seven.movie.commonservice.p069ad.service.ADBizService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.user.listener.OnInitNewPromotionListener;
import com.seven.movie.commonservice.user.listener.OnRefreshUserInfoListener;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.user.service.UserNewService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.ThirdLoginp;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.user.mvp.contract.MyNewContract;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
/* loaded from: classes.dex */
public class MyNewPresenter extends HLWBasePresenter<MyNewContract.Model, MyNewContract.View> implements OnInitNewPromotionListener, OnRefreshUserInfoListener {
    private SessionUser mSessionUser;
    private List<PBootADs> pBootADs;
    public boolean isUserLoginRegister = false;
    public boolean isRefreshAd = false;
    UserNewService mUserService = (UserNewService) ARouterUtils.convertServiceForUri(RouterHub.UserComponent.USER_NEW_SERVICE);
    ADBizService mADService = (ADBizService) ARouterUtils.convertServiceForUri(RouterHub.ADComponent.FETCH_AD_SERVICE);
    private LVideoModelService lVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
    private WalletModelService walletModelService = (WalletModelService) ARouterUtils.convertServiceForUri(RouterHub.AgentComponent.AGRENT_MODEL_SERVICE);
    protected PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    protected DedicatedServiceBizService mDedicatedServiceBizService = (DedicatedServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL);

    @Override // com.seven.movie.commonservice.user.listener.OnInitNewPromotionListener
    public void hideAdImageView() {
    }

    public void initPersonalData() {
    }

    @Override // com.seven.movie.commonservice.user.listener.OnInitNewPromotionListener
    public void showAdImageView(String str) {
    }

    public void showYellowState(boolean z) {
    }

    @Inject
    public MyNewPresenter(MyNewContract.Model model, MyNewContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        IRepositoryManager iRepositoryManager;
        IRepositoryManager iRepositoryManager2;
        super.init(bundle);
        UserNewService userNewService = this.mUserService;
        if (!(userNewService == null || (iRepositoryManager2 = this.mRepositoryManager) == null)) {
            userNewService.initModelService(iRepositoryManager2);
        }
        LVideoModelService lVideoModelService = this.lVideoModelService;
        if (!(lVideoModelService == null || (iRepositoryManager = this.mRepositoryManager) == null)) {
            lVideoModelService.initModelService(iRepositoryManager);
        }
        initAD();
        initPersonalData();
        initSettingRed();
        initData();
        updateUserStart();
    }

    public void initAD() {
        this.pBootADs = this.mADService.fetchADByKey(ADBizService.AD_TYPE_KEY_MY_PAGE);
        ((MyNewContract.View) this.mRootView).showAdView(this.pBootADs != null);
        List<PBootADs> list = this.pBootADs;
        if (list != null) {
            ((MyNewContract.View) this.mRootView).setAdData(list);
        }
    }

    public void initSettingRed() {
        boolean z = true;
        ((MyNewContract.View) this.mRootView).showLauncherPasswordRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(203).getCount() > 0);
        ((MyNewContract.View) this.mRootView).showChatRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(7).getCount());
        MyNewContract.View view = (MyNewContract.View) this.mRootView;
        if (((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(3).getCount() <= 0) {
            z = false;
        }
        view.showMessageRed(z);
    }

    public void initData() {
        this.mUserService.initAllInfo(composeNoLoading(), this, this);
    }

    @Override // com.seven.movie.commonservice.user.listener.OnInitNewPromotionListener
    public void setDialogMoney(String str) {
        ((MyNewContract.View) this.mRootView).setDialogMoney(str);
    }

    @Override // com.seven.movie.commonservice.user.listener.OnInitNewPromotionListener
    public void promotionConfig() {
        ((MyNewContract.View) this.mRootView).showPromotionIncome();
    }

    @Override // com.seven.movie.commonservice.user.listener.OnRefreshUserInfoListener
    public void refreshLocalUserInfo() {
        this.mSessionUser = getSessionUser();
        setStatus(this.mSessionUser);
    }

    public void setStatus(SessionUser sessionUser) {
        if (SessionManager.getDefault().isPromotion()) {
            if (SessionManager.getDefault().getSessionUser().isPromotionSwitch()) {
                showPromotion(sessionUser);
            } else {
                showShutPromotion(sessionUser);
            }
        } else if (SessionManager.getDefault().isTouristAndSVipUser()) {
            showTouristSVIPLogin(sessionUser);
        } else if (SessionManager.getDefault().isTouristAndVipUser()) {
            showTouristVIPLogin(sessionUser);
        } else if (SessionManager.getDefault().isNormalTouristUser()) {
            showTouristLogin(sessionUser);
        } else if (SessionManager.getDefault().isNomalUser()) {
            showNomalLogin(sessionUser);
        } else if (SessionManager.getDefault().isSVipUser()) {
            showSVipLogin(sessionUser);
        } else if (SessionManager.getDefault().isVipUser()) {
            showVipLogin(sessionUser);
        } else if (SessionManager.getDefault().isTouristAndSSVipUser()) {
            showTouristSSVIPLogin(sessionUser);
        } else if (SessionManager.getDefault().isSSVipUser()) {
            showSSVipLogin(sessionUser);
        } else {
            showTouristLogin(sessionUser);
        }
        ((MyNewContract.View) this.mRootView).checkVideo(sessionUser);
        showYellowState(sessionUser.isYellowState());
        if (this.isRefreshAd) {
            this.isRefreshAd = false;
            EventBus.getDefault().post(true, EventBusHub.REFRESH_AD);
            initAD();
        }
    }

    public void onService() {
        this.mDedicatedServiceBizService.openDedicatedService(AppManager.getAppManager().getTopActivity(), 2);
    }

    public void showPromotion(SessionUser sessionUser) {
        ((MyNewContract.View) this.mRootView).showPromotionHead(sessionUser);
    }

    public void showShutPromotion(SessionUser sessionUser) {
        ((MyNewContract.View) this.mRootView).showShutPromotionHead(sessionUser);
    }

    public void showTouristLogin(SessionUser sessionUser) {
        ((MyNewContract.View) this.mRootView).showTouristLoginHead(sessionUser);
    }

    public void showTouristVIPLogin(SessionUser sessionUser) {
        ((MyNewContract.View) this.mRootView).showTouristVIPLoginHead(sessionUser);
    }

    public void showTouristSVIPLogin(SessionUser sessionUser) {
        ((MyNewContract.View) this.mRootView).showTouristSVIPLoginHead(sessionUser);
    }

    public void showNomalLogin(SessionUser sessionUser) {
        ((MyNewContract.View) this.mRootView).showNomalLoginHead(sessionUser);
    }

    public void showSVipLogin(SessionUser sessionUser) {
        ((MyNewContract.View) this.mRootView).showSVipLoginHead(sessionUser);
    }

    public void showVipLogin(SessionUser sessionUser) {
        ((MyNewContract.View) this.mRootView).showVipLoginHead(sessionUser);
    }

    public void showTouristSSVIPLogin(SessionUser sessionUser) {
        ((MyNewContract.View) this.mRootView).showTouristSSVIPLoginHead(sessionUser);
    }

    public void showSSVipLogin(SessionUser sessionUser) {
        ((MyNewContract.View) this.mRootView).showSSVipLoginHead(sessionUser);
    }

    public SessionUser getSessionUser() {
        return SessionManager.getDefault().getSessionUser();
    }

    public void showIdentifyCardDialog() {
        if (!TextUtils.isEmpty(this.mSessionUser.getIdentifyCard())) {
            this.mPopupWindowService.identifyCardView(((MyNewContract.View) this.mRootView).getHActivity(), this.mSessionUser.getHandleIdentifyCard());
        } else {
            ((MyNewContract.View) this.mRootView).showMessage("数据请求中，请稍后再试");
        }
    }

    public void initFirstOpenAppTouristUser() {
        if (this.mSessionUser.isFirstOpenAppTouristUser() && !TextUtils.isEmpty(this.mSessionUser.getIdentifyCard())) {
            this.mPopupWindowService.identifyCardView(((MyNewContract.View) this.mRootView).getHActivity(), this.mSessionUser.getHandleIdentifyCard());
            SessionManager sessionManager = SessionManager.getDefault();
            sessionManager.putCommonCache("FirstOpenAppTouristUser_" + this.mSessionUser.getUserId(), System.currentTimeMillis());
        }
    }

    public Class loadActivity(String str) {
        try {
            return Class.forName(str);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public void login() {
        this.walletModelService.thirdLogin(compose(((MyNewContract.View) this.mRootView).getHActivity(), this.mRootView), new NetModelCallback<ThirdLoginp>() { // from class: com.seven.movie.user.mvp.presenter.MyNewPresenter.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(ThirdLoginp thirdLoginp) {
                StartActivityUtils.thirdApplets(thirdLoginp);
            }
        }, ChannelInfoMgr.getChannelInfo().getLouFengBean().getId());
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public void refreshUserInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            this.isUserLoginRegister = true;
            this.isRefreshAd = true;
            this.mUserService.loginAndRegisterRefreshUserInfo(composeNoLoading());
            updateUserStart();
        } else if (i == 5) {
            this.isRefreshAd = true;
            this.mUserService.refreshUserInfo(composeNoLoading());
        } else if (i == 8) {
            this.mUserService.refreshLocalUserInfo();
        } else {
            this.mUserService.refreshOnlyUserInfo(composeNoLoading());
        }
    }

    @Subscriber(tag = EventBusHub.RED.MESSAGE)
    public void setMessageRedPoint(boolean z) {
        ((MyNewContract.View) this.mRootView).showMessageRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(3).getCount() > 0);
    }

    @Subscriber(tag = "chat")
    public void setChatRedPoint(boolean z) {
        ((MyNewContract.View) this.mRootView).showChatRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(7).getCount());
    }

    @Subscriber(tag = EventBusHub.RED.FEED_BACK)
    public void setFeedBackRedPoint(boolean z) {
        ((MyNewContract.View) this.mRootView).showFeedBackRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(8).getCount());
    }

    @Subscriber(tag = EventBusHub.SYS_MSG.ACCOUNT_CHANGE_TOKEN_ISNOT_USE)
    public void onRefreshData(int i) {
        this.isRefreshAd = true;
        updateUserStart();
        this.mUserService.refreshUserInfo(composeNoLoading());
    }

    @Subscriber(tag = "launcher_password")
    public void refreshLauncherPasswordRed(boolean z) {
        ((MyNewContract.View) this.mRootView).showLauncherPasswordRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(202).getCount() > 0);
    }

    public void setUserLoginRegister(boolean z) {
        this.isUserLoginRegister = z;
    }

    public boolean getUserLoginRegister() {
        return this.isUserLoginRegister;
    }

    public void updateUserStart() {
        this.lVideoModelService.upUserStat(composeNoLoading(), new NetModelCallback<UpUserStat>() { // from class: com.seven.movie.user.mvp.presenter.MyNewPresenter.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(UpUserStat upUserStat) {
                ((MyNewContract.View) ((BasePresenter) MyNewPresenter.this).mRootView).setUpUserInfo(upUserStat);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((MyNewContract.View) ((BasePresenter) MyNewPresenter.this).mRootView).setUpUserInfo(null);
            }
        });
    }

    @Subscriber(tag = EventBusHub.SVIDEO.ATTENTION_CHANGE)
    public void attentionChange(ShortAuthorRep shortAuthorRep) {
        updateUserStart();
    }

    public void refreshRed() {
        setMessageRedPoint(true);
        refreshLauncherPasswordRed(true);
        this.mUserService.refreshRedPoint(composeNoLoading());
    }
}
