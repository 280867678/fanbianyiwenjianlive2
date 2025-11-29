package com.seven.movie.user.mvp.presenter;

import android.os.Bundle;
import android.view.View;
import androidx.core.widget.NestedScrollView;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.BrandDataManager;
import com.seven.movie.common.data.ChannelInfoMgr;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.utils.data.MoneyDataHelper;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.PayComponent;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.pay.service.PayModelService;
import com.seven.movie.commonservice.user.listener.OnFindMyWalletListener;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.commonservice.wallet.bean.FindMyWalletp;
import com.seven.movie.user.R;
import com.seven.movie.user.mvp.contract.MyNewContract$Model;
import com.seven.movie.user.mvp.contract.MyNewContract$View;
import com.seven.movie.user.mvp.model.entity.data.GameDataHelper;
import com.seven.movie.user.mvp.model.entity.data.PersonalDataHelper;
import javax.inject.Inject;
import org.simple.eventbus.Subscriber;

public class MyRebuildNewPresenter extends MyNewPresenter implements OnFindMyWalletListener {
    public static final int MAX_HEIGHT = 44;
    GameDataHelper mGameDataHelper;
    PayModelService mPayModelService = ((PayModelService) ARouterUtils.convertServiceForUri(PayComponent.PAY_MODEL_SERVICE));
    PersonalDataHelper mPersonalDataHelper;
    UserModelService userModelService = ((UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE));

    public void initPersonalData() {
    }

    @Inject
    public MyRebuildNewPresenter(MyNewContract$Model myNewContract$Model, MyNewContract$View myNewContract$View) {
        super(myNewContract$Model, myNewContract$View);
    }

    public void init(Bundle bundle) {
        initPersonGameData();
        initGameData();
        if (SystemConfigMrg.INSTANCE.isUserDataInit()) {
            super.init(bundle);
            this.mUserService.setFindMyWalletListener(this);
            setMoney(MoneyDataHelper.getFindMyWalletInfo().getBalance());
            if (SessionManager.getDefault().getCommonBoolCache(ApiConstant.SETTING_GUIDE) != null) {
                initFirstOpenAppTouristUser();
            } else {
                setSettingGuide(((MyNewContract$View) this.mRootView).getSettingView(), ((MyNewContract$View) this.mRootView).getNestedScrollView());
            }
            initFeedBackRedPoint();
            return;
        }
        ((MyNewContract$View) this.mRootView).showErrorView();
    }

    public void setSettingGuide(View view, NestedScrollView nestedScrollView) {
        this.mPopupWindowService.showNewbieGuide(((MyNewContract$View) this.mRootView).getHActivity(), ApiConstant.SETTING_GUIDE, ((MyNewContract$View) this.mRootView).getMessageView(), R.layout.view_message_guide, R.mipmap.my_guide_pic, new -$$Lambda$MyRebuildNewPresenter$SoIhmrFy5rw1xknKX3W1QV-MwcI(this, view, nestedScrollView));
    }

    public /* synthetic */ void lambda$setSettingGuide$1$MyRebuildNewPresenter(View view, NestedScrollView nestedScrollView, View view2) {
        this.mPopupWindowService.showNewbieGuideCircle(((MyNewContract$View) this.mRootView).getHActivity(), ApiConstant.SETTING_GUIDE, view, nestedScrollView, R.layout.view_guide_promotion, R.mipmap.my_guide_pic, new -$$Lambda$MyRebuildNewPresenter$8m0wLtdOrPyijP6Nn9afXxNiXBA(this));
    }

    public /* synthetic */ void lambda$null$0$MyRebuildNewPresenter(View view) {
        initFirstOpenAppTouristUser();
    }

    public void initFeedBackRedPoint() {
        ((MyNewContract$View) this.mRootView).showFeedBackRed(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(8).getCount());
    }

    public void reflushUserInfoFromKd() {
        this.mUserService.reflushUserInfoFromKd(composeNoLoading());
    }

    public void initPersonGameData() {
        this.mPersonalDataHelper = new PersonalDataHelper();
        this.mGameDataHelper = new GameDataHelper();
    }

    public void getUserInfo(Bundle bundle) {
        this.userModelService.getUserInfo(composeNoLoading(), new MyRebuildNewPresenter$1(this, bundle));
    }

    public void initGameData() {
        this.mGameDataHelper.showPersonalItem(101, ChannelInfoMgr.isUniversalPromotionSwitch());
        this.mGameDataHelper.showPersonalItem(103, ChannelInfoMgr.getIsOpenLive());
        this.mGameDataHelper.showPersonalItem(104, ChannelInfoMgr.getChannelInfo().isLoufeng());
        this.mGameDataHelper.showPersonalItem(100, ChannelInfoMgr.getChannelInfo().isOpenGamecenter());
        this.mGameDataHelper.showPersonalItem(105, false);
    }

    public void refreshLocalUserInfo() {
        super.refreshLocalUserInfo();
        initRefreshPotatoGroup();
    }

    public void initRefreshPotatoGroup() {
        SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
        PersonalDataHelper personalDataHelper = this.mPersonalDataHelper;
        boolean z = SessionManager.getDefault().getSessionUser().isShowCreatePotatoGroup() && sessionBrand.isVideoUpFlag();
        personalDataHelper.showPersonalItem(7, z);
        this.mPersonalDataHelper.showPersonalItem(1, BrandDataManager.getInstance().playRecord());
        this.mPersonalDataHelper.showPersonalItem(6, sessionBrand.isVideoUpFlag());
        ((MyNewContract$View) this.mRootView).setData(this.mPersonalDataHelper.getData());
        this.mGameDataHelper.showPersonalItem(102, SessionManager.getDefault().getSessionUser().isPromotionSwitch());
        this.mGameDataHelper.showPersonalItem(106, SessionManager.getDefault().getSessionUser().isCanIdentifyCardItem());
        ((MyNewContract$View) this.mRootView).setGameData(this.mGameDataHelper.getData());
    }

    public void refreshGameListLiveData() {
        if (ChannelInfoMgr.getIsOpenLive() && !this.mGameDataHelper.getPersonItem(103)) {
            this.mGameDataHelper.showPersonalItem(103, ChannelInfoMgr.getIsOpenLive());
            ((MyNewContract$View) this.mRootView).setGameData(this.mGameDataHelper.getData());
        }
    }

    public void showPromotion(SessionUser sessionUser) {
        super.showPromotion(sessionUser);
    }

    public void showShutPromotion(SessionUser sessionUser) {
        super.showShutPromotion(sessionUser);
    }

    public void showTouristLogin(SessionUser sessionUser) {
        super.showTouristLogin(sessionUser);
    }

    public void showNomalLogin(SessionUser sessionUser) {
        super.showNomalLogin(sessionUser);
    }

    public void showVipLogin(SessionUser sessionUser) {
        super.showVipLogin(sessionUser);
    }

    public void showTouristVIPLogin(SessionUser sessionUser) {
        super.showTouristVIPLogin(sessionUser);
    }

    public void scroll(View view) {
        DeviceUtils.dpToPixel(((MyNewContract$View) this.mRootView).getHActivity(), 44.0f);
        if (view.getScrollY() > null) {
            ((MyNewContract$View) this.mRootView).showTitle(true);
        } else {
            ((MyNewContract$View) this.mRootView).showTitle(false);
        }
    }

    public void setMoney(double d) {
        ((MyNewContract$View) this.mRootView).setMoney(d);
    }

    @Subscriber(tag = "status_bar_color")
    public void refreshStatusBar(boolean z) {
        ((MyNewContract$View) this.mRootView).setStatusBar();
    }

    @Subscriber(tag = "my_balance")
    public void refreshBalance(boolean z) {
        this.mUserService.findWalletBalance(composeNoLoading());
    }

    public void onFindMyWallet(FindMyWalletp findMyWalletp) {
        double balance = findMyWalletp.getBalance();
        double unusedIncome = (double) findMyWalletp.getUnusedIncome();
        Double.isNaN(unusedIncome);
        setMoney(balance + unusedIncome);
    }

    public void setStatus(SessionUser sessionUser) {
        super.setStatus(sessionUser);
        ((MyNewContract$View) this.mRootView).setAvatarUrl(sessionUser);
    }

    @Subscriber(tag = "avatar_url")
    public void refreshAvatar(SessionUser sessionUser) {
        ((MyNewContract$View) this.mRootView).setAvatarUrl(sessionUser);
    }

    public void showYellowState(boolean z) {
        ((MyNewContract$View) this.mRootView).showGameView(z);
        ((MyNewContract$View) this.mRootView).showPersonalView(z);
        ((MyNewContract$View) this.mRootView).showYellowStateSettingView(z);
        ((MyNewContract$View) this.mRootView).showYellowStateBg(z ? R.mipmap.my_bg_down : R.mipmap.my_bg_down_small);
    }

    public void startActivityLouFeng() {
        this.mPayModelService.getH5TokenToLF(composeNoLoading(), new MyRebuildNewPresenter$2(this));
    }

    @Subscriber(tag = "refresh_wallet_balance")
    public void refreshBalance(FindMyWalletp findMyWalletp) {
        double balance = findMyWalletp.getBalance();
        double unusedIncome = (double) findMyWalletp.getUnusedIncome();
        Double.isNaN(unusedIncome);
        setMoney(balance + unusedIncome);
    }
}
