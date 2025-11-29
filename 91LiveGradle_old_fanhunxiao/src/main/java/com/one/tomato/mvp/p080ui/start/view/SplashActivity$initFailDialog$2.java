package com.one.tomato.mvp.p080ui.start.view;

import android.app.Activity;
import android.view.View;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.mvp.base.AppManager;
import com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils;
import com.one.tomato.utils.DBUtil;
import com.one.tomato.utils.UserInfoManager;
import kotlin.jvm.internal.Intrinsics;

/* access modifiers changed from: package-private */
/* renamed from: com.one.tomato.mvp.ui.start.view.SplashActivity$initFailDialog$2 */
/* compiled from: SplashActivity.kt */
public final class SplashActivity$initFailDialog$2 implements View.OnClickListener {
    final /* synthetic */ SplashActivity this$0;

    SplashActivity$initFailDialog$2(SplashActivity splashActivity) {
        this.this$0 = splashActivity;
    }

    public final void onClick(View view) {
        SplashActivity.access$getInitFailDialog$p(this.this$0).dismiss();
        this.this$0.showLoading();
        if (!(this.this$0.domainSuccess)) {
            this.this$0.requestDomainList();
        } else if (!(this.this$0.getUserInfoSuccess)) {
            this.this$0.getUserInfo();
        } else {
            boolean z = false;
            if (!(this.this$0.memberInfoSuccess)) {
                LoginInfo loginInfo = DBUtil.getLoginInfo();
                Intrinsics.checkExpressionValueIsNotNull(loginInfo, "DBUtil.getLoginInfo()");
                if (loginInfo.getUserType() == 1) {
                    z = true;
                }
                UserInfoManager.requestUserInfo(z);
            } else if (!(this.this$0.liveSDKSuccess)) {
                TomatoLiveSDKUtils singleton = TomatoLiveSDKUtils.getSingleton();
                Activity currentActivity = AppManager.getAppManager().currentActivity();
                LoginInfo loginInfo2 = DBUtil.getLoginInfo();
                Intrinsics.checkExpressionValueIsNotNull(loginInfo2, "DBUtil.getLoginInfo()");
                if (loginInfo2.getUserType() == 1) {
                    z = true;
                }
                singleton.loginLiveSDK(currentActivity, z);
            }
        }
    }
}
