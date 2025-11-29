package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.AccountManagerListContract$Model;
import com.seven.movie.user.mvp.contract.AccountManagerListContract$View;
import com.seven.movie.user.mvp.ui.activity.AccountManagerListActivity;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class AccountManagerListPresenter extends HLWBasePresenter<AccountManagerListContract$Model, AccountManagerListContract$View> {
    private Bundle bundle;
    private String countryCode;
    @Inject
    AppManager mAppManager;
    @Inject
    Application mApplication;
    @Inject
    RxErrorHandler mErrorHandler;
    @Inject
    ImageLoader mImageLoader;
    private PopupWindowService mPopupWindowService = ((PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE));
    private String mobileNum;

    @Inject
    public AccountManagerListPresenter(AccountManagerListContract$Model accountManagerListContract$Model, AccountManagerListContract$View accountManagerListContract$View) {
        super(accountManagerListContract$Model, accountManagerListContract$View);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, AccountManagerListActivity.class));
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, AccountManagerListActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public void init(Intent intent) {
        super.init(intent);
        this.bundle = intent.getExtras();
        this.countryCode = this.bundle.getString(ApiConstant.CONTRY_CODE);
        this.mobileNum = this.bundle.getString(ApiConstant.MOBILE_NUM);
        ((AccountManagerListContract$View) this.mRootView).setCountryCodeText(this.mobileNum, this.countryCode);
        initGender();
    }

    public void initGender() {
        ((AccountManagerListContract$View) this.mRootView).showGenderRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(205).getCount() > 0);
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        if (sessionUser.getGender().equals("1")) {
            ((AccountManagerListContract$View) this.mRootView).setGender("男");
        } else if (sessionUser.getGender().equals("2")) {
            ((AccountManagerListContract$View) this.mRootView).setGender("女");
        } else {
            ((AccountManagerListContract$View) this.mRootView).setNoGender();
        }
    }

    public Bundle getBundle() {
        return this.bundle;
    }

    public void updateUserGender(String str) {
        ((AccountManagerListContract$Model) this.mModel).updateUserGender(str).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new AccountManagerListPresenter$1(this, this.mApplication, str));
    }

    @Subscriber(tag = "close_activity")
    public void closeActivity(boolean z) {
        ((AccountManagerListContract$View) this.mRootView).killMyself();
    }

    public void onDestroy() {
        super.onDestroy();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
    }

    @Subscriber(tag = "refresh_userInfo")
    public void refreshUserInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            initGender();
            ((AccountManagerListContract$View) this.mRootView).initData();
            ((AccountManagerListContract$View) this.mRootView).setCountryCodeText(SessionManager.getDefault().getSessionUser().getCellphone(), SessionManager.getDefault().getSessionUser().getCountryCode());
        }
    }

    public void showDialog() {
        SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
        sessionSysConfig.setPersonalGenderTime(System.currentTimeMillis());
        SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(205);
        EventBus.getDefault().post(Boolean.valueOf(true), "launcher_password");
        ((AccountManagerListContract$View) this.mRootView).showGenderRedPoint(false);
        this.mPopupWindowService.chooseSex(((AccountManagerListContract$View) this.mRootView).getHActivity(), new -$$Lambda$AccountManagerListPresenter$gCix1sfxAGM0aMqXRTFvwC46M7w(this));
    }

    public /* synthetic */ void lambda$showDialog$0$AccountManagerListPresenter(int i) {
        if (i == 0) {
            updateUserGender("1");
        } else if (i == 1) {
            updateUserGender("2");
        }
    }
}
