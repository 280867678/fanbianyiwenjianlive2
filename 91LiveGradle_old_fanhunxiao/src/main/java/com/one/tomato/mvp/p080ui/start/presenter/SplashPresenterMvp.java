package com.one.tomato.mvp.p080ui.start.presenter;

import android.annotation.SuppressLint;
import android.app.Activity;
import com.luck.picture.lib.permissions.RxPermissions;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.base.view.IBaseView;
import com.one.tomato.mvp.p080ui.start.impl.ISplashContact;
import com.one.tomato.mvp.p080ui.start.impl.ISplashContact$ISplashView;
import kotlin.TypeCastException;

/* renamed from: com.one.tomato.mvp.ui.start.presenter.SplashPresenterMvp */
/* compiled from: SplashPresenterMvp.kt */
public final class SplashPresenterMvp extends MvpBasePresenter<ISplashContact$ISplashView> implements ISplashContact {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    public static final /* synthetic */ ISplashContact$ISplashView access$getMView$p(SplashPresenterMvp splashPresenterMvp) {
        return (ISplashContact$ISplashView) splashPresenterMvp.getMView();
    }

    @SuppressLint({"CheckResult"})
    public void requestPermission() {
        IBaseView mView = getMView();
        if (mView != null) {
            new RxPermissions((Activity) mView).request("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_PHONE_STATE").subscribe(new SplashPresenterMvp$requestPermission$1(this));
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
    }
}
