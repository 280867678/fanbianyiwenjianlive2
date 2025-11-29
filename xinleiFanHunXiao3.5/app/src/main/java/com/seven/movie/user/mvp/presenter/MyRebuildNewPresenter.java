package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.BrandDataManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.pay.bean.rep.LFBeanp;
import com.seven.movie.commonservice.pay.listener.PayPwListener;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.pay.service.PayPwService;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.user.listener.OnFindMyWalletListener;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.MyNewContract;
import com.seven.movie.user.mvp.model.entity.data.GameDataHelper;
import com.seven.movie.user.mvp.model.entity.data.PersonalDataHelper;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

/* loaded from: classes.dex */
public class MyRebuildNewPresenter extends MyNewPresenter implements OnFindMyWalletListener {
    public static final int MAX_HEIGHT = 44;
    GameDataHelper mGameDataHelper;
    PersonalDataHelper mPersonalDataHelper;
    PayPwService payPwService;
    PayModelService mPayModelService = (PayModelService) ARouterUtils.convertServiceForUri(RouterHub.PayComponent.PAY_MODEL_SERVICE);
    UserModelService userModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);

    @Override // com.seven.movie.user.mvp.presenter.MyNewPresenter
    public void initPersonalData() {
    }

    @Inject
    public MyRebuildNewPresenter(MyNewContract.Model model, MyNewContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.user.mvp.presenter.MyNewPresenter, com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Bundle bundle) {
        initPersonGameData();
        initGameData();
        if (!SystemConfigMrg.INSTANCE.isUserDataInit()) {
            ((MyNewContract.View) this.mRootView).showErrorView();
            return;
        }
        super.init(bundle);
        this.mUserService.setFindMyWalletListener(this);
        setMoney(MoneyDataHelper.getFindMyWalletInfo().getBalance());
        if (SessionManager.getDefault().getCommonBoolCache(ApiConstant.SETTING_GUIDE)) {
            initFirstOpenAppTouristUser();
        } else {
            setSettingGuide(((MyNewContract.View) this.mRootView).getSettingView(), ((MyNewContract.View) this.mRootView).getNestedScrollView());
        }
        initFeedBackRedPoint();
    }

    public void setSettingGuide(final View view, final NestedScrollView nestedScrollView) {
        this.mPopupWindowService.showNewbieGuide(((MyNewContract.View) this.mRootView).getHActivity(), ApiConstant.SETTING_GUIDE, ((MyNewContract.View) this.mRootView).getMessageView(), C5753R.C5760layout.view_message_guide, C5753R.mipmap.my_guide_pic, new View.OnClickListener() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$MyRebuildNewPresenter$SoIhmrFy5rw1xknKX3W1QV-MwcI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                MyRebuildNewPresenter.this.lambda$setSettingGuide$1$MyRebuildNewPresenter(view, nestedScrollView, view2);
            }
        });
    }

    public /* synthetic */ void lambda$setSettingGuide$1$MyRebuildNewPresenter(View view, NestedScrollView nestedScrollView, View view2) {
        this.mPopupWindowService.showNewbieGuideCircle(((MyNewContract.View) this.mRootView).getHActivity(), ApiConstant.SETTING_GUIDE, view, nestedScrollView, C5753R.C5760layout.view_guide_promotion, C5753R.mipmap.my_guide_pic, new View.OnClickListener() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$MyRebuildNewPresenter$8m0wLtdOrPyijP6Nn9afXxNiXBA
            @Override // android.view.View.OnClickListener
            public final void onClick(View view3) {
                MyRebuildNewPresenter.this.lambda$null$0$MyRebuildNewPresenter(view3);
            }
        });
    }

    public /* synthetic */ void lambda$null$0$MyRebuildNewPresenter(View view) {
        initFirstOpenAppTouristUser();
    }

    public void initFeedBackRedPoint() {
        ((MyNewContract.View) this.mRootView).showFeedBackRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(8).getCount());
    }

    public void reflushUserInfoFromKd() {
        this.mUserService.reflushUserInfoFromKd(composeNoLoading());
    }

    public void initPersonGameData() {
        this.mPersonalDataHelper = new PersonalDataHelper();
        this.mGameDataHelper = new GameDataHelper();
    }

    public void getUserInfo(final Bundle bundle) {
        this.userModelService.getUserInfo(composeNoLoading(), new NetModelCallback<UserInfop>() { // from class: com.seven.movie.user.mvp.presenter.MyRebuildNewPresenter.1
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
                ((MyNewContract.View) ((BasePresenter) MyRebuildNewPresenter.this).mRootView).hiddenLoading();
                ((MyNewContract.View) ((BasePresenter) MyRebuildNewPresenter.this).mRootView).showData();
                MyRebuildNewPresenter.this.init(bundle);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((MyNewContract.View) ((BasePresenter) MyRebuildNewPresenter.this).mRootView).showErrorView();
            }
        });
    }

    public void initGameData() {
        this.mGameDataHelper.showPersonalItem(101, ChannelInfoMgr.isUniversalPromotionSwitch());
        this.mGameDataHelper.showPersonalItem(103, ChannelInfoMgr.getIsOpenLive());
        this.mGameDataHelper.showPersonalItem(104, ChannelInfoMgr.getChannelInfo().isLoufeng());
        this.mGameDataHelper.showPersonalItem(100, ChannelInfoMgr.getChannelInfo().isOpenGamecenter());
        this.mGameDataHelper.showPersonalItem(105, false);
    }

    @Override // com.seven.movie.user.mvp.presenter.MyNewPresenter, com.seven.movie.commonservice.user.listener.OnRefreshUserInfoListener
    public void refreshLocalUserInfo() {
        super.refreshLocalUserInfo();
        initRefreshPotatoGroup();
    }

    public void initRefreshPotatoGroup() {
        SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
        this.mPersonalDataHelper.showPersonalItem(7, SessionManager.getDefault().getSessionUser().isShowCreatePotatoGroup() && sessionBrand.isVideoUpFlag());
        this.mPersonalDataHelper.showPersonalItem(1, BrandDataManager.getInstance().playRecord());
        this.mPersonalDataHelper.showPersonalItem(6, sessionBrand.isVideoUpFlag());
        ((MyNewContract.View) this.mRootView).setData(this.mPersonalDataHelper.getData());
        this.mGameDataHelper.showPersonalItem(102, SessionManager.getDefault().getSessionUser().isPromotionSwitch());
        this.mGameDataHelper.showPersonalItem(106, SessionManager.getDefault().getSessionUser().isCanIdentifyCardItem());
        ((MyNewContract.View) this.mRootView).setGameData(this.mGameDataHelper.getData());
    }

    public void refreshGameListLiveData() {
        if (ChannelInfoMgr.getIsOpenLive() && !this.mGameDataHelper.getPersonItem(103)) {
            this.mGameDataHelper.showPersonalItem(103, ChannelInfoMgr.getIsOpenLive());
            ((MyNewContract.View) this.mRootView).setGameData(this.mGameDataHelper.getData());
        }
    }

    @Override // com.seven.movie.user.mvp.presenter.MyNewPresenter
    public void showPromotion(SessionUser sessionUser) {
        super.showPromotion(sessionUser);
    }

    @Override // com.seven.movie.user.mvp.presenter.MyNewPresenter
    public void showShutPromotion(SessionUser sessionUser) {
        super.showShutPromotion(sessionUser);
    }

    @Override // com.seven.movie.user.mvp.presenter.MyNewPresenter
    public void showTouristLogin(SessionUser sessionUser) {
        super.showTouristLogin(sessionUser);
    }

    @Override // com.seven.movie.user.mvp.presenter.MyNewPresenter
    public void showNomalLogin(SessionUser sessionUser) {
        super.showNomalLogin(sessionUser);
    }

    @Override // com.seven.movie.user.mvp.presenter.MyNewPresenter
    public void showVipLogin(SessionUser sessionUser) {
        super.showVipLogin(sessionUser);
    }

    @Override // com.seven.movie.user.mvp.presenter.MyNewPresenter
    public void showTouristVIPLogin(SessionUser sessionUser) {
        super.showTouristVIPLogin(sessionUser);
    }

    public void scroll(View view) {
        DeviceUtils.dpToPixel(((MyNewContract.View) this.mRootView).getHActivity(), 44.0f);
        if (view.getScrollY() > 0) {
            ((MyNewContract.View) this.mRootView).showTitle(true);
        } else {
            ((MyNewContract.View) this.mRootView).showTitle(false);
        }
    }

    public void setMoney(double d) {
        ((MyNewContract.View) this.mRootView).setMoney(d);
    }

    @Subscriber(tag = EventBusHub.STATUS_BAR_COLOR)
    public void refreshStatusBar(boolean z) {
        ((MyNewContract.View) this.mRootView).setStatusBar();
    }

    @Subscriber(tag = EventBusHub.MY_BALANCE)
    public void refreshBalance(boolean z) {
        this.mUserService.findWalletBalance(composeNoLoading());
    }

    @Override // com.seven.movie.commonservice.user.listener.OnFindMyWalletListener
    public void onFindMyWallet(FindMyWalletp findMyWalletp) {
        double balance = findMyWalletp.getBalance();
        double unusedIncome = findMyWalletp.getUnusedIncome();
        Double.isNaN(unusedIncome);
        setMoney(balance + unusedIncome);
    }

    @Override // com.seven.movie.user.mvp.presenter.MyNewPresenter
    public void setStatus(SessionUser sessionUser) {
        super.setStatus(sessionUser);
        ((MyNewContract.View) this.mRootView).setAvatarUrl(sessionUser);
    }

    @Subscriber(tag = EventBusHub.AVATAR_URL)
    public void refreshAvatar(SessionUser sessionUser) {
        ((MyNewContract.View) this.mRootView).setAvatarUrl(sessionUser);
    }

    @Override // com.seven.movie.user.mvp.presenter.MyNewPresenter
    public void showYellowState(boolean z) {
        ((MyNewContract.View) this.mRootView).showGameView(z);
        ((MyNewContract.View) this.mRootView).showPersonalView(z);
        ((MyNewContract.View) this.mRootView).showYellowStateSettingView(z);
        ((MyNewContract.View) this.mRootView).showYellowStateBg(z ? C5753R.mipmap.my_bg_down : C5753R.mipmap.my_bg_down_small);
    }

    public void payPwLoufeng() {
        if (this.payPwService == null) {
            this.payPwService = (PayPwService) ARouterUtils.convertServiceForUri(RouterHub.MODULE_PAY.PAY_PW_SERVICE);
        }
        this.payPwService.onPwLFOnClick(new PayPwListener() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$MyRebuildNewPresenter$XlDiMDzpG5_VAT20WTeJINUVvO0
            @Override // com.seven.movie.commonservice.pay.listener.PayPwListener
            public final void pay() {
                MyRebuildNewPresenter.this.lambda$payPwLoufeng$2$MyRebuildNewPresenter();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: startActivityLouFeng */
    public void lambda$payPwLoufeng$2$MyRebuildNewPresenter() {
        this.mPayModelService.getH5TokenToLF(composeNoLoading(), new NetModelCallback<LFBeanp>() { // from class: com.seven.movie.user.mvp.presenter.MyRebuildNewPresenter.2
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

            public void onSuccess(LFBeanp lFBeanp) {
            }
        });
    }

    @Subscriber(tag = EventBusHub.REFRESH_WALLET_BALANCE)
    public void refreshBalance(FindMyWalletp findMyWalletp) {
        double balance = findMyWalletp.getBalance();
        double unusedIncome = findMyWalletp.getUnusedIncome();
        Double.isNaN(unusedIncome);
        setMoney(balance + unusedIncome);
    }
}
