package com.one.tomato.mvp.ui.start.presenter;

import android.annotation.SuppressLint;
import android.app.Activity;
import com.luck.picture.lib.permissions.RxPermissions;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.mvp.ui.start.impl.ISplashContact$ISplashPresenter;
import com.one.tomato.mvp.ui.start.impl.ISplashContact$ISplashView;
import com.one.tomato.mvp.ui.start.view.SplashActivity;
import io.reactivex.functions.Consumer;
import kotlin.TypeCastException;

/* compiled from: SplashPresenterMvp.kt */
/* loaded from: classes3.dex */
public final class SplashPresenterMvp extends MvpBasePresenter<ISplashContact$ISplashView> implements ISplashContact$ISplashPresenter {
    @Override // com.one.tomato.mvp.base.presenter.MvpBasePresenter
    public void onCreate() {
    }

    @SuppressLint({"CheckResult"})
    public void requestPermission() {
        ISplashContact$ISplashView mView = getMView();
        if (mView != null) {
            new RxPermissions((Activity) mView).request("android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_PHONE_STATE").subscribe(new Consumer<Boolean>() { // from class: com.one.tomato.mvp.ui.start.presenter.SplashPresenterMvp$requestPermission$1
                public final void accept(Boolean bool) {
                    ISplashContact$ISplashView mView2;
                    ISplashContact$ISplashView mView3;
                    if (!(bool instanceof Boolean)) {
                        return;
                    }
                    if (bool.booleanValue()) {
                        mView3 = SplashPresenterMvp.this.getMView();
                        if (mView3 != null) {
                            mView3.handlerPermission();
                            return;
                        }
                        return;
                    }
                    mView2 = SplashPresenterMvp.this.getMView();
                    if (mView2 != null) {
                        SplashActivity splashActivity = (SplashActivity) mView2;
                        if (splashActivity != null) {
                            splashActivity.showMissingPermissionDialog(null, true);
                            return;
                        }
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.mvp.ui.start.view.SplashActivity");
                }
            });
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Activity");
    }
}
