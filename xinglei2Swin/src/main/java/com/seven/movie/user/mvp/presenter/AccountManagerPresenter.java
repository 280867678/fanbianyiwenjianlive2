package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.user.mvp.contract.AccountManagerContract$Model;
import com.seven.movie.user.mvp.contract.AccountManagerContract$View;
import com.seven.movie.user.mvp.ui.activity.AccountManagerActivity;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class AccountManagerPresenter extends HLWBasePresenter<AccountManagerContract$Model, AccountManagerContract$View> {
    @Inject
    AppManager mAppManager;
    @Inject
    Application mApplication;
    private Bundle mBundle;
    @Inject
    RxErrorHandler mErrorHandler;
    @Inject
    ImageLoader mImageLoader;

    @Inject
    public AccountManagerPresenter(AccountManagerContract$Model accountManagerContract$Model, AccountManagerContract$View accountManagerContract$View) {
        super(accountManagerContract$Model, accountManagerContract$View);
    }

    public static void startActivity(Context context) {
        context.startActivity(new Intent(context, AccountManagerActivity.class));
    }

    public static void startActivity(Context context, Bundle bundle) {
        Intent intent = new Intent(context, AccountManagerActivity.class);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public void init(Intent intent) {
        super.init(intent);
        this.mBundle = intent.getExtras();
        this.mBundle.putInt("type", 2);
    }

    public Bundle getBundle() {
        return this.mBundle;
    }

    public void onDestroy() {
        super.onDestroy();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
    }

    @Subscriber(tag = "close_activity")
    public void closeActivity(boolean z) {
        ((AccountManagerContract$View) this.mRootView).killMyself();
    }
}
