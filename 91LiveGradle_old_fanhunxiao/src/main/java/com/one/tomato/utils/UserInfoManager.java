package com.one.tomato.utils;

import android.text.TextUtils;
import com.one.tomato.entity.event.LoginInfoEvent;
import com.one.tomato.entity.event.LookTimeBeanEvent;
import com.one.tomato.entity.p079db.LoginInfo;
import com.one.tomato.entity.p079db.LookTimeBean;
import com.one.tomato.entity.p079db.UserInfo;
import com.one.tomato.mvp.base.AppManager;
import com.one.tomato.mvp.base.bus.RxBus;
import com.one.tomato.mvp.base.okhttp.ApiDisposableObserver;
import com.one.tomato.mvp.base.okhttp.ResponseThrowable;
import com.one.tomato.mvp.base.view.MvpBaseActivity;
import com.one.tomato.mvp.net.ApiImplService;
import com.one.tomato.thirdpart.tomatolive.TomatoLiveSDKUtils;
import com.one.tomato.utils.post.VideoPlayCountUtils;

public class UserInfoManager {
    public static void requestUserInfo(final boolean z) {
        if (DBUtil.getMemberId() != 0) {
            ApiImplService.Companion.getApiImplService().getUserInfoFormService(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<UserInfo>() {
                /* class com.one.tomato.utils.UserInfoManager.C26741 */

                public void onResult(UserInfo userInfo) {
                    if (userInfo != null) {
                        String avatar = userInfo.getAvatar();
                        if (!TextUtils.isEmpty(avatar)) {
                            PreferencesUtil.getInstance().putString("login_member_head", avatar);
                        }
                    }
                    DBUtil.saveUserInfo(userInfo);
                    LoginInfoEvent loginInfoEvent = new LoginInfoEvent();
                    loginInfoEvent.loginType = 1;
                    RxBus.getDefault().post(loginInfoEvent);
                    TomatoLiveSDKUtils.getSingleton().loginLiveSDK(AppManager.getAppManager().currentActivity(), z);
                    UserInfoManager.initLookTime();
                }

                @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
                public void onResultError(ResponseThrowable responseThrowable) {
                    LoginInfoEvent loginInfoEvent = new LoginInfoEvent();
                    loginInfoEvent.loginType = 2;
                    RxBus.getDefault().post(loginInfoEvent);
                    ((MvpBaseActivity) AppManager.getAppManager().currentActivity()).hideWaitingDialog();
                    UserInfoManager.initLookTime();
                }
            });
        }
    }

    public static void initLookTime() {
        ApiImplService.Companion.getApiImplService().getLookTime(DBUtil.getMemberId()).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<LookTimeBean>() {
            /* class com.one.tomato.utils.UserInfoManager.C26752 */

            public void onResult(LookTimeBean lookTimeBean) {
                DBUtil.saveLookTimeBean(lookTimeBean);
                VideoPlayCountUtils.getInstance().updateLookTimeBean(lookTimeBean);
                RxBus.getDefault().post(new LookTimeBeanEvent());
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                VideoPlayCountUtils.getInstance().updateLookTimeBean(null);
            }
        });
    }

    public static void loginOut() {
        ApiImplService.Companion.getApiImplService().loginOut(DeviceInfoUtil.getUniqueDeviceID(), DBUtil.getMemberId(), DBUtil.getToken()).compose(RxUtils.schedulersTransformer()).subscribe(new ApiDisposableObserver<LoginInfo>() {
            /* class com.one.tomato.utils.UserInfoManager.C26763 */

            public void onResult(LoginInfo loginInfo) {
                LoginInfoEvent loginInfoEvent = new LoginInfoEvent();
                loginInfoEvent.loginType = 3;
                RxBus.getDefault().post(loginInfoEvent);
                LoginInfo loginInfo2 = DBUtil.getLoginInfo();
                loginInfo2.setMemberId(0);
                loginInfo2.setToken("");
                loginInfo2.setLiveToken("");
                loginInfo2.setUserType(1);
                DBUtil.saveLoginInfo(loginInfo2);
                TomatoLiveSDKUtils.getSingleton().logoutLiveSDK(AppManager.getAppManager().currentActivity());
                AppInitUtil.initAppInfoFromServer(null);
            }

            @Override // com.one.tomato.mvp.base.okhttp.ApiDisposableObserver
            public void onResultError(ResponseThrowable responseThrowable) {
                LoginInfoEvent loginInfoEvent = new LoginInfoEvent();
                loginInfoEvent.loginType = 4;
                RxBus.getDefault().post(loginInfoEvent);
            }
        });
    }

    public static void setFavorCount(boolean z) {
        UserInfo userInfo = DBUtil.getUserInfo();
        int favorCount = userInfo.getFavorCount();
        userInfo.setFavorCount(z ? favorCount + 1 : favorCount - 1);
        DBUtil.saveUserInfo(userInfo);
    }
}
