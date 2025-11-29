package com.seven.movie.user.app.service;

import android.app.Activity;
import android.os.Handler;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.alibaba.android.arouter.launcher.ARouter;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionSysConfig;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.user.bean.IdentifyLoginp;
import com.seven.movie.commonservice.user.bean.UserInfop;
import com.seven.movie.commonservice.user.listener.LoadDialogListener;
import com.seven.movie.commonservice.user.service.ScanBizService;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import java.util.ArrayList;
import java.util.List;
import org.simple.eventbus.EventBus;

@Route(name = "扫码逻辑", path = RouterHub.USER_SCAN_MODEL_SERVICEIMPL)
/* loaded from: classes6.dex */
public class ScanModelServiceImpl extends HBizService implements ScanBizService {
    private Activity activity;
    private boolean isShutActivity;
    private LVideoModelService mLVideoModelService;
    private SystemSettingModelService mSystemSettingModelService;
    private UserModelService userModelService;

    @Override // com.seven.movie.commonservice.user.service.ScanBizService
    public void identifyInfo(String str, boolean z, Activity activity, LoadDialogListener loadDialogListener) {
        this.isShutActivity = z;
        this.activity = activity;
        String[] split = str.split("##");
        if (split.length == 4) {
            SessionBrand sessionBrand = SessionManager.getDefault().getSessionBrand();
            SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
            if (split[0].equals(ApiConstant.IDENTITYCARD)) {
                String str2 = split[2];
                if (!str2.equals(sessionBrand.getId() + "") || split[3].equals(sessionUser.getInvitationCode())) {
                    String str3 = split[2];
                    if (!str3.equals(sessionBrand.getId() + "") || !split[3].equals(sessionUser.getInvitationCode())) {
                        loadDialogListener.onError("无效身份卡!");
                    } else {
                        loadDialogListener.onError("身份卡帐号与当前登录帐号一致");
                    }
                } else {
                    login(split[1], loadDialogListener);
                }
            } else {
                loadDialogListener.onError("无效身份卡!");
            }
        } else if (split.length == 3) {
            SessionBrand sessionBrand2 = SessionManager.getDefault().getSessionBrand();
            String str4 = split[2];
            if (str4.equals(sessionBrand2.getId() + "")) {
                login(split[1], loadDialogListener);
            } else {
                loadDialogListener.onError("无效身份卡");
            }
        } else {
            loadDialogListener.onError("身份卡验证失败!");
        }
    }

    public void login(String str, final LoadDialogListener loadDialogListener) {
        if (this.userModelService == null) {
            this.userModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        }
        loadDialogListener.showDialog();
        this.userModelService.identifyCardSignIn(composeNewIO(), new NetModelCallback<IdentifyLoginp>() { // from class: com.seven.movie.user.app.service.ScanModelServiceImpl.1
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str2, String str3) {
                NetModelCallback.CC.$default$onFail(this, str2, str3);
            }

            public void onSuccess(IdentifyLoginp identifyLoginp) {
                ScanModelServiceImpl.this.reEnterApp(loadDialogListener);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str2) {
                loadDialogListener.hiddenDialog();
            }
        }, str);
    }

    public void getUserInfo(ArrayList<IdentifyLoginp.UserRegisterToastDTOListBean> arrayList, final LoadDialogListener loadDialogListener) {
        this.userModelService.getUserInfo(composeNewIO(), new NetModelCallback<UserInfop>() { // from class: com.seven.movie.user.app.service.ScanModelServiceImpl.2
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(UserInfop userInfop) {
                SessionSysConfig sessionSysConfig = SessionManager.getDefault().getSessionSysConfig();
                sessionSysConfig.setPromotionPlatformUrl("");
                SessionManager.getDefault().setSessionSysConfig(sessionSysConfig);
                SessionManager.getDefault().setPromotionToken("");
                ScanModelServiceImpl.this.getChannelInfo(loadDialogListener);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                loadDialogListener.hiddenDialog();
            }
        });
    }

    public void getChannelInfo(final LoadDialogListener loadDialogListener) {
        if (this.mSystemSettingModelService == null) {
            this.mSystemSettingModelService = (SystemSettingModelService) ARouterUtils.convertServiceForUri(RouterHub.SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE);
        }
        this.mSystemSettingModelService.getChannelInfo(composeNewIO(), new NetModelCallback<ChannelInfop>() { // from class: com.seven.movie.user.app.service.ScanModelServiceImpl.3
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(ChannelInfop channelInfop) {
                loadDialogListener.hiddenDialog();
                ToastUtils.showShort("找回账号成功");
                List<Activity> activityList = AppManager.getAppManager().getActivityList();
                if (activityList.size() >= 2) {
                    for (int i = 0; i < activityList.size() - 1; i++) {
                        activityList.get(i).finish();
                    }
                }
                ARouter.getInstance().build(RouterHub.APP_MAIN_ACTIVITY).withBoolean(RouterHub.APP_MAIN_ACTIVITY_ARGS_IS_NEW_USER, true).navigation(AppManager.getAppManager().getTopActivity());
                if (ScanModelServiceImpl.this.mLVideoModelService == null) {
                    ScanModelServiceImpl.this.mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
                }
                ScanModelServiceImpl.this.mLVideoModelService.clearSVideoData();
                AppManager.getAppManager().getTopActivity().finish();
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                loadDialogListener.hiddenDialog();
            }
        });
    }

    public void reEnterApp(final LoadDialogListener loadDialogListener) {
        CacheManager.INSTANCE.cleanUserCache();
        EventBus.getDefault().post(1, EventBusHub.MAIN.RELOAD_PAGE_DATA);
        if (this.mLVideoModelService == null) {
            this.mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        }
        this.mLVideoModelService.clearSVideoData();
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.user.app.service.ScanModelServiceImpl.4
            @Override // java.lang.Runnable
            public void run() {
                loadDialogListener.hiddenDialog();
                if (ScanModelServiceImpl.this.isShutActivity) {
                    EventBus.getDefault().post(true, EventBusHub.CLOSE_LOGIN);
                }
                ScanModelServiceImpl.this.activity.finish();
            }
        }, 1000L);
    }
}
