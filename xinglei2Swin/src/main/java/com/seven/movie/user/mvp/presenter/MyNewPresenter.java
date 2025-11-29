package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import android.text.TextUtils;
import com.jess.arms.di.scope.FragmentScope;
import com.jess.arms.integration.AppManager;
import com.jess.arms.integration.IRepositoryManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.ADComponent;
import com.seven.movie.commonsdk.core.RouterHub.AgentComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.UserComponent;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.ad.bean.PBootADs;
import com.seven.movie.commonservice.ad.service.ADBizService;
import com.seven.movie.commonservice.cache.entity.ISessionSysConfig;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.svideo.bean.ShortAuthorRep;
import com.seven.movie.commonservice.user.listener.OnInitNewPromotionListener;
import com.seven.movie.commonservice.user.listener.OnRefreshUserInfoListener;
import com.seven.movie.commonservice.user.service.DedicatedServiceBizService;
import com.seven.movie.commonservice.user.service.UserNewService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.service.WalletModelService;
import com.seven.movie.user.mvp.contract.MyNewContract$Model;
import com.seven.movie.user.mvp.contract.MyNewContract$View;
import java.util.List;
import javax.inject.Inject;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@FragmentScope
public class MyNewPresenter extends HLWBasePresenter<MyNewContract$Model, MyNewContract$View> implements OnInitNewPromotionListener, OnRefreshUserInfoListener {
    public boolean isRefreshAd = false;
    public boolean isUserLoginRegister = false;
    private LVideoModelService lVideoModelService = ((LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE));
    ADBizService mADService = ((ADBizService) ARouterUtils.convertServiceForUri(ADComponent.FETCH_AD_SERVICE));
    protected DedicatedServiceBizService mDedicatedServiceBizService = ((DedicatedServiceBizService) ARouterUtils.convertServiceForUri(RouterHub.USER_SDEDICATED_SERVICE_MODEL_SERVICEIMPL));
    protected PopupWindowService mPopupWindowService = ((PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE));
    private SessionUser mSessionUser;
    UserNewService mUserService = ((UserNewService) ARouterUtils.convertServiceForUri(UserComponent.USER_NEW_SERVICE));
    private List<PBootADs> pBootADs;
    private WalletModelService walletModelService = ((WalletModelService) ARouterUtils.convertServiceForUri(AgentComponent.AGRENT_MODEL_SERVICE));

    public void hideAdImageView() {
    }

    public void initPersonalData() {
    }

    public void showAdImageView(String str) {
    }

    public void showYellowState(boolean z) {
    }

    @Inject
    public MyNewPresenter(MyNewContract$Model myNewContract$Model, MyNewContract$View myNewContract$View) {
        super(myNewContract$Model, myNewContract$View);
    }

    public void init(Bundle bundle) {
        IRepositoryManager iRepositoryManager;
        super.init(bundle);
        bundle = this.mUserService;
        if (bundle != null) {
            iRepositoryManager = this.mRepositoryManager;
            if (iRepositoryManager != null) {
                bundle.initModelService(iRepositoryManager);
            }
        }
        bundle = this.lVideoModelService;
        if (bundle != null) {
            iRepositoryManager = this.mRepositoryManager;
            if (iRepositoryManager != null) {
                bundle.initModelService(iRepositoryManager);
            }
        }
        initAD();
        initPersonalData();
        initSettingRed();
        initData();
        updateUserStart();
    }

    public void initAD() {
        this.pBootADs = this.mADService.fetchADByKey(ADBizService.AD_TYPE_KEY_MY_PAGE);
        ((MyNewContract$View) this.mRootView).showAdView(this.pBootADs != null);
        List list = this.pBootADs;
        if (list != null) {
            ((MyNewContract$View) this.mRootView).setAdData(list);
        }
    }

    public void initSettingRed() {
        Class cls = BadgeManager.class;
        boolean z = true;
        ((MyNewContract$View) this.mRootView).showLauncherPasswordRed(((BadgeManager) Singleton.getSingleton(cls)).countByGroup(203).getCount() > 0);
        ((MyNewContract$View) this.mRootView).showChatRed(((BadgeManager) Singleton.getSingleton(cls)).countByGroup(7).getCount());
        MyNewContract$View myNewContract$View = (MyNewContract$View) this.mRootView;
        if (((BadgeManager) Singleton.getSingleton(cls)).countByGroup(3).getCount() <= 0) {
            z = false;
        }
        myNewContract$View.showMessageRed(z);
    }

    public void initData() {
        this.mUserService.initAllInfo(composeNoLoading(), this, this);
    }

    public void setDialogMoney(String str) {
        ((MyNewContract$View) this.mRootView).setDialogMoney(str);
    }

    public void promotionConfig() {
        ((MyNewContract$View) this.mRootView).showPromotionIncome();
    }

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
        } else if (SessionManager.getDefault().isTouristUser()) {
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
        ((MyNewContract$View) this.mRootView).checkVideo(sessionUser);
        showYellowState(sessionUser.isYellowState());
        if (this.isRefreshAd != null) {
            this.isRefreshAd = null;
            EventBus.getDefault().post(Boolean.valueOf(true), EventBusHub.REFRESH_AD);
            initAD();
        }
    }

    public void onService() {
        this.mDedicatedServiceBizService.openDedicatedService(AppManager.getAppManager().getTopActivity(), 2);
    }

    public void showPromotion(SessionUser sessionUser) {
        ((MyNewContract$View) this.mRootView).showPromotionHead(sessionUser);
    }

    public void showShutPromotion(SessionUser sessionUser) {
        ((MyNewContract$View) this.mRootView).showShutPromotionHead(sessionUser);
    }

    public void showTouristLogin(SessionUser sessionUser) {
        ((MyNewContract$View) this.mRootView).showTouristLoginHead(sessionUser);
    }

    public void showTouristVIPLogin(SessionUser sessionUser) {
        ((MyNewContract$View) this.mRootView).showTouristVIPLoginHead(sessionUser);
    }

    public void showTouristSVIPLogin(SessionUser sessionUser) {
        ((MyNewContract$View) this.mRootView).showTouristSVIPLoginHead(sessionUser);
    }

    public void showNomalLogin(SessionUser sessionUser) {
        ((MyNewContract$View) this.mRootView).showNomalLoginHead(sessionUser);
    }

    public void showSVipLogin(SessionUser sessionUser) {
        ((MyNewContract$View) this.mRootView).showSVipLoginHead(sessionUser);
    }

    public void showVipLogin(SessionUser sessionUser) {
        ((MyNewContract$View) this.mRootView).showVipLoginHead(sessionUser);
    }

    public void showTouristSSVIPLogin(SessionUser sessionUser) {
        ((MyNewContract$View) this.mRootView).showTouristSSVIPLoginHead(sessionUser);
    }

    public void showSSVipLogin(SessionUser sessionUser) {
        ((MyNewContract$View) this.mRootView).showSSVipLoginHead(sessionUser);
    }

    public SessionUser getSessionUser() {
        return SessionManager.getDefault().getSessionUser();
    }

    public void showIdentifyCardDialog() {
        if (TextUtils.isEmpty(this.mSessionUser.getIdentifyCard())) {
            ((MyNewContract$View) this.mRootView).showMessage("数据请求中，请稍后再试");
        } else {
            this.mPopupWindowService.identifyCardView(((MyNewContract$View) this.mRootView).getHActivity(), this.mSessionUser.getHandleIdentifyCard());
        }
    }

    public void initFirstOpenAppTouristUser() {
        if (this.mSessionUser.isFirstOpenAppTouristUser() && !TextUtils.isEmpty(this.mSessionUser.getIdentifyCard())) {
            this.mPopupWindowService.identifyCardView(((MyNewContract$View) this.mRootView).getHActivity(), this.mSessionUser.getHandleIdentifyCard());
            ISessionSysConfig iSessionSysConfig = SessionManager.getDefault();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("FirstOpenAppTouristUser_");
            stringBuilder.append(this.mSessionUser.getUserId());
            iSessionSysConfig.putCommonCache(stringBuilder.toString(), System.currentTimeMillis());
        }
    }

    public Class loadActivity(String str) {
        try {
            return Class.forName(str);
        } catch (String str2) {
            str2.printStackTrace();
            return null;
        }
    }

    public void login() {
        this.walletModelService.thirdLogin(compose(((MyNewContract$View) this.mRootView).getHActivity(), this.mRootView), new MyNewPresenter$1(this), ChannelInfoMgr.getChannelInfo().getLouFengBean().getId());
    }

    @Subscriber(tag = "refresh_userInfo")
    public void refreshUserInfo(int i) {
        if (!(i == 3 || i == 4)) {
            if (i != 2) {
                if (i == 5) {
                    this.isRefreshAd = true;
                    this.mUserService.refreshUserInfo(composeNoLoading());
                    return;
                } else if (i == 8) {
                    this.mUserService.refreshLocalUserInfo();
                    return;
                } else {
                    this.mUserService.refreshOnlyUserInfo(composeNoLoading());
                    return;
                }
            }
        }
        this.isUserLoginRegister = true;
        this.isRefreshAd = true;
        this.mUserService.loginAndRegisterRefreshUserInfo(composeNoLoading());
        updateUserStart();
    }

    @Subscriber(tag = "message")
    public void setMessageRedPoint(boolean z) {
        ((MyNewContract$View) this.mRootView).showMessageRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(3).getCount() > 0);
    }

    @Subscriber(tag = "chat")
    public void setChatRedPoint(boolean z) {
        ((MyNewContract$View) this.mRootView).showChatRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(7).getCount());
    }

    @Subscriber(tag = "feed_back")
    public void setFeedBackRedPoint(boolean z) {
        ((MyNewContract$View) this.mRootView).showFeedBackRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(8).getCount());
    }

    @Subscriber(tag = "account_change_token_isnot_use")
    public void onRefreshData(int i) {
        this.isRefreshAd = true;
        updateUserStart();
        this.mUserService.refreshUserInfo(composeNoLoading());
    }

    @Subscriber(tag = "launcher_password")
    public void refreshLauncherPasswordRed(boolean z) {
        ((MyNewContract$View) this.mRootView).showLauncherPasswordRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(202).getCount() > 0);
    }

    public void setUserLoginRegister(boolean z) {
        this.isUserLoginRegister = z;
    }

    public boolean getUserLoginRegister() {
        return this.isUserLoginRegister;
    }

    public void updateUserStart() {
        this.lVideoModelService.upUserStat(composeNoLoading(), new MyNewPresenter$2(this));
    }

    @Subscriber(tag = "attention_change")
    public void attentionChange(ShortAuthorRep shortAuthorRep) {
        updateUserStart();
    }

    public void refreshRed() {
        setMessageRedPoint(true);
        refreshLauncherPasswordRed(true);
        this.mUserService.refreshRedPoint(composeNoLoading());
    }
}
