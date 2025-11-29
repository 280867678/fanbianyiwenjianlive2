package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.OnSelect;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.mvp.contract.AccountManagerListContract;
import com.seven.movie.user.mvp.p113ui.activity.AccountManagerListActivity;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class AccountManagerListPresenter extends HLWBasePresenter<AccountManagerListContract.Model, AccountManagerListContract.View> {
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
    private PopupWindowService mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    private String mobileNum;

    @Inject
    public AccountManagerListPresenter(AccountManagerListContract.Model model, AccountManagerListContract.View view) {
        super(model, view);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, AccountManagerListActivity.class));
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, AccountManagerListActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        this.bundle = intent.getExtras();
        this.countryCode = this.bundle.getString(ApiConstant.CONTRY_CODE);
        this.mobileNum = this.bundle.getString(ApiConstant.MOBILE_NUM);
        ((AccountManagerListContract.View) this.mRootView).setCountryCodeText(this.mobileNum, this.countryCode);
        initGender();
    }

    public void initGender() {
        ((AccountManagerListContract.View) this.mRootView).showGenderRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(205).getCount() > 0);
        SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
        if (sessionUser.getGender().equals("1")) {
            ((AccountManagerListContract.View) this.mRootView).setGender("男");
        } else if (sessionUser.getGender().equals("2")) {
            ((AccountManagerListContract.View) this.mRootView).setGender("女");
        } else {
            ((AccountManagerListContract.View) this.mRootView).setNoGender();
        }
    }

    public Bundle getBundle() {
        return this.bundle;
    }

    public void updateUserGender(final String str) {
        ((AccountManagerListContract.Model) this.mModel).updateUserGender(str).compose(composeHasLoading(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.AccountManagerListPresenter.1
            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onSuccessHandler(Object obj) {
                SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
                sessionUser.setGender(str);
                SessionManager.getDefault().setSessionUser(sessionUser);
                ((AccountManagerListContract.View) ((BasePresenter) AccountManagerListPresenter.this).mRootView).setGender(str.equals("1") ? "男" : "女");
                ((AccountManagerListContract.View) ((BasePresenter) AccountManagerListPresenter.this).mRootView).showMessage("性别设置成功");
            }
        });
    }

    @Subscriber(tag = "close_activity")
    public void closeActivity(boolean z) {
        ((AccountManagerListContract.View) this.mRootView).killMyself();
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public void refreshUserInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            initGender();
            ((AccountManagerListContract.View) this.mRootView).initData();
            ((AccountManagerListContract.View) this.mRootView).setCountryCodeText(SessionManager.getDefault().getSessionUser().getCellphone(), SessionManager.getDefault().getSessionUser().getCountryCode());
        }
    }

    public void showDialog() {
        SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
        sessionSysConfig.setPersonalGenderTime(System.currentTimeMillis());
        SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
        ((BadgeManager) Singleton.getSingleton(BadgeManager.class)).removeGroup(205);
        EventBus.getDefault().post(true, "launcher_password");
        ((AccountManagerListContract.View) this.mRootView).showGenderRedPoint(false);
        this.mPopupWindowService.chooseSex(((AccountManagerListContract.View) this.mRootView).getHActivity(), new OnSelect() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$AccountManagerListPresenter$gCix1sfxAGM0aMqXRTFvwC46M7w
            @Override // com.seven.movie.commonservice.dialog.service.OnSelect
            public final void select(int i) {
                AccountManagerListPresenter.this.lambda$showDialog$0$AccountManagerListPresenter(i);
            }
        });
    }

    public /* synthetic */ void lambda$showDialog$0$AccountManagerListPresenter(int i) {
        if (i == 0) {
            updateUserGender("1");
        } else if (i == 1) {
            updateUserGender("2");
        }
    }
}
