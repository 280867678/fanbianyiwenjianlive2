package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.content.Intent;
import android.os.Handler;
import android.view.View;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.BasePresenter;
import com.jess.arms.p047di.scope.ActivityScope;
import com.jess.arms.utils.CacheUtils;
import com.seven.movie.common.Transformer;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.common.net.ResultHandleSubscriber;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.entity.Loginp;
import com.seven.movie.commonres.utils.SetCacheDataManager;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionBrand;
import com.seven.movie.commonservice.cache.entity.SessionToken;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.NetModelCallback;
import com.seven.movie.commonservice.dialog.service.OnSelect;
import com.seven.movie.commonservice.dialog.service.OnSelectResolution;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.net.service.NetModelService;
import com.seven.movie.commonservice.net.transfer.ServiceTransfer;
import com.seven.movie.commonservice.player.bean.PlayerUserLine;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.update.service.UpdateService;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.C5753R;
import com.seven.movie.user.mvp.contract.ClearCacheContract;
import java.util.List;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
/* loaded from: classes.dex */
public class ClearCachePresenter extends HLWBasePresenter<ClearCacheContract.Model, ClearCacheContract.View> {
    @Inject
    AppManager mAppManager;
    @Inject
    Application mApplication;
    public CacheService mCacheService;
    @Inject
    RxErrorHandler mErrorHandler;
    @Inject
    ImageLoader mImageLoader;
    private JumpDialog mJumpDialog;
    LVideoModelService mLVideoModelService;
    private PopupWindowService mPopupWindowService;
    private SessionUser mSessionUser;
    SystemSettingModelService mSystemSettingModelService;
    private UpdateService mUpdateService;
    private UploadService mUploadService;
    UserModelService mUserModelService;
    private boolean sbYellowSwithDefualt;

    public int getReEnterAppType(int i) {
        if (i == 9) {
            return 4;
        }
        if (i == 8) {
            return 3;
        }
        return i;
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void init(Intent intent) {
        super.init(intent);
        this.mSystemSettingModelService = (SystemSettingModelService) ARouterUtils.convertServiceForUri(RouterHub.SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE);
        this.mCacheService = (CacheService) ARouterUtils.convertServiceForUri(RouterHub.CacheComponent.CACHE_SERVICE);
        this.mUserModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        this.mUpdateService = (UpdateService) ARouterUtils.convertServiceForUri(RouterHub.UpdateComponent.UPDATE_SERVICE);
        this.mUploadService = (UploadService) ARouterUtils.convertServiceForUri(RouterHub.UploadComponent.UPLOAD_SERVICE);
        this.mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(RouterHub.LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
        initData();
        initClearCache();
        initBuyVideoTips();
        initWifiWatch();
        initLine();
        initQuality();
    }

    @Inject
    public ClearCachePresenter(ClearCacheContract.Model model, ClearCacheContract.View view) {
        super(model, view);
    }

    @Override // com.seven.movie.common.base.HLWBasePresenter, com.jess.arms.mvp.BasePresenter, com.jess.arms.mvp.IPresenter
    public void onDestroy() {
        super.onDestroy();
        CacheManager.INSTANCE.cleanPlayUserLine();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
    }

    public void logout() {
        ((ClearCacheContract.View) this.mRootView).showLoadingView();
        ((ClearCacheContract.Model) this.mModel).getLogout().compose(compose(this.mApplication, this.mRootView)).subscribe(new ResultHandleSubscriber<Loginp>(this.mApplication) { // from class: com.seven.movie.user.mvp.presenter.ClearCachePresenter.1
            public void onSuccessHandler(Loginp loginp) {
                if (ClearCachePresenter.this.mUploadService.isUploadTask()) {
                    ClearCachePresenter.this.mUploadService.cancelUploadTask();
                }
                SessionManager.getDefault().setUserId(loginp.getUid());
                ServiceTransfer.getInstance().setPackageCode(loginp.getPackageCode());
                ServiceTransfer.getInstance().setChannel(loginp.getPackageId());
                SessionToken sessionToken = new SessionToken();
                sessionToken.setAccessToken(loginp.getAccessToken());
                sessionToken.setAccessTokenExpired(loginp.getAccessTokenExpired());
                sessionToken.setRefreshToken(loginp.getRefreshToken());
                sessionToken.setRefreshTokenExpired(loginp.getRefreshTokenExpired());
                SessionManager.getDefault().setSessionToken(sessionToken);
                ClearCachePresenter.this.reEnterApp(2);
            }

            @Override // com.seven.movie.common.net.ResultHandleSubscriber
            public void onErrorHandlerCode(String str) {
                super.onErrorHandlerCode(str);
                ((ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView).hiddenLoading();
            }
        });
    }

    public void reEnterApp(final int i) {
        CacheManager.INSTANCE.cleanUserCache();
        EventBus.getDefault().post(Integer.valueOf(getReEnterAppType(i)), EventBusHub.MAIN.RELOAD_PAGE_DATA);
        long j = i == 5 ? 500L : 1000L;
        this.mLVideoModelService.clearSVideoData();
        new Handler().postDelayed(new Runnable() { // from class: com.seven.movie.user.mvp.presenter.ClearCachePresenter.2
            @Override // java.lang.Runnable
            public void run() {
                if (!(((BasePresenter) ClearCachePresenter.this).mRootView == null || i == 5)) {
                    ((ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView).hiddenLoading();
                }
                ((ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView).getHActivity().finish();
            }
        }, j);
    }

    public void getBrandInfo() {
        this.mSystemSettingModelService.getBrandInfo(composeNoLoading(), new NetModelCallback<SessionBrand>() { // from class: com.seven.movie.user.mvp.presenter.ClearCachePresenter.3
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

            public void onSuccess(SessionBrand sessionBrand) {
            }
        });
    }

    public void showBuyVideoTips() {
        JumpDialog jumpDialog = new JumpDialog(((ClearCacheContract.View) this.mRootView).getHActivity());
        jumpDialog.setTtitle("确定关闭视频购买提示？");
        jumpDialog.setContent("关闭后，观看视频时会直接扣款购买");
        jumpDialog.setRightText("确定");
        jumpDialog.setLeftText("取消");
        jumpDialog.onConfirmClickListener(new View.OnClickListener() { // from class: com.seven.movie.user.mvp.presenter.ClearCachePresenter.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                ((ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView).setUserBuyTipsClick();
            }
        });
        jumpDialog.show();
    }

    public void identifyCardSwitch(boolean z) {
        ((ClearCacheContract.View) this.mRootView).showLoadingView();
        this.mUserModelService.identifyCardSwitch(composeNoLoading(), new NetModelCallback<Integer>() { // from class: com.seven.movie.user.mvp.presenter.ClearCachePresenter.5
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Integer num) {
                ((ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView).hiddenLoading();
                ClearCacheContract.View view = (ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView;
                boolean z2 = true;
                if (num.intValue() != 1) {
                    z2 = false;
                }
                view.setIdentifySwitch(z2);
                EventBus.getDefault().post("", EventBusHub.REFRESH_USERINFO_UI);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView).hiddenLoading();
            }
        }, Integer.valueOf(z ? 1 : 0));
    }

    public void yellowStateSwith(boolean z) {
        ((ClearCacheContract.View) this.mRootView).showLoadingView();
        this.mUserModelService.yellowSwitch(composeNoLoading(), new NetModelCallback<Integer>() { // from class: com.seven.movie.user.mvp.presenter.ClearCachePresenter.6
            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onError(Throwable th) {
                NetModelCallback.CC.$default$onError(this, th);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public /* synthetic */ void onFail(String str, String str2) {
                NetModelCallback.CC.$default$onFail(this, str, str2);
            }

            public void onSuccess(Integer num) {
                ((ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView).hiddenLoading();
                SessionUser sessionUser = SessionManager.getDefault().getSessionUser();
                sessionUser.setYellowState(num.intValue());
                SessionManager.getDefault().setSessionUser(sessionUser);
                ClearCacheContract.View view = (ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView;
                boolean z2 = true;
                if (num.intValue() != 1) {
                    z2 = false;
                }
                view.setYellowStateSwitch(z2);
            }

            @Override // com.seven.movie.commonservice.common.NetModelCallback
            public void onFail(String str) {
                ((ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView).hiddenLoading();
            }
        }, Integer.valueOf(z ? 1 : 0));
    }

    public void initData() {
        this.mSessionUser = SessionManager.getDefault().getSessionUser();
        if (this.mSessionUser.isLogin()) {
            ((ClearCacheContract.View) this.mRootView).showSubmitBtn(true);
        } else {
            ((ClearCacheContract.View) this.mRootView).showSubmitBtn(false);
        }
        ((ClearCacheContract.View) this.mRootView).initSettingRed();
    }

    public void initClearCache() {
        int commonIntegerCache = SessionManager.getDefault().getCommonIntegerCache(ApiConstant.VIDEO_RESOLUTION, 1);
        String[] stringArray = ((ClearCacheContract.View) this.mRootView).getHActivity().getResources().getStringArray(C5753R.array.video_resolution);
        boolean clearCache = SessionManager.getDefault().getClearCache();
        ((ClearCacheContract.View) this.mRootView).setUserAutoClear(clearCache);
        ((ClearCacheContract.View) this.mRootView).setIdentifySwitch(this.mSessionUser.isCanIdentifyCard());
        ((ClearCacheContract.View) this.mRootView).setResolutionText(stringArray[commonIntegerCache]);
        this.sbYellowSwithDefualt = this.mSessionUser.isYellowState();
        ((ClearCacheContract.View) this.mRootView).setYellowStateSwitch(this.sbYellowSwithDefualt);
        if (CacheUtils.isClearCache(((ClearCacheContract.View) this.mRootView).getActivity(), clearCache)) {
            ((ClearCacheContract.View) this.mRootView).setUserSettingCacheText("0M");
        } else if (CacheUtils.getLongCacheSize(((ClearCacheContract.View) this.mRootView).getActivity()) < 1048576) {
            ((ClearCacheContract.View) this.mRootView).setUserSettingCacheText("0M");
        } else {
            V v = this.mRootView;
            ((ClearCacheContract.View) v).setUserSettingCacheText(CacheUtils.getCacheSize(((ClearCacheContract.View) v).getActivity()));
        }
    }

    public void initLine() {
        ((ClearCacheContract.View) this.mRootView).setLineText(SetCacheDataManager.INSTANCE.getLineSelectData(CacheManager.INSTANCE.fetchPlayerUserLine()));
    }

    public void initQuality() {
        ((ClearCacheContract.View) this.mRootView).setQualityText(SetCacheDataManager.INSTANCE.getQualityDatas()[CacheManager.INSTANCE.fetchResolutionType() - 1]);
    }

    public void initBuyVideoTips() {
        ((ClearCacheContract.View) this.mRootView).setUserBuyTips(VideoBuyTipsManager.INSTANCE.getVideoBuyTips());
    }

    public void initWifiWatch() {
        ((ClearCacheContract.View) this.mRootView).setWifiWatch(PosterRecyclerViewScrollListener.getInstance().isWifiDisable());
    }

    public boolean isSbYellowSwithDefualt() {
        return this.sbYellowSwithDefualt;
    }

    public void showResolutionView() {
        this.mPopupWindowService.resolutionView(((ClearCacheContract.View) this.mRootView).getHActivity(), new OnSelectResolution() { // from class: com.seven.movie.user.mvp.presenter.ClearCachePresenter.7
            @Override // com.seven.movie.commonservice.dialog.service.OnSelectResolution
            public void onSelect(String str, int i) {
                ((ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView).setResolutionText(str);
            }
        });
    }

    public void showQualityDialog() {
        this.mPopupWindowService.choosePicQuality(((ClearCacheContract.View) this.mRootView).getHActivity(), new OnSelect() { // from class: com.seven.movie.user.mvp.presenter.ClearCachePresenter.8
            @Override // com.seven.movie.commonservice.dialog.service.OnSelect
            public void select(int i) {
                String[] qualityDatas = SetCacheDataManager.INSTANCE.getQualityDatas();
                if (i != qualityDatas.length - 1) {
                    ((ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView).setQualityText(qualityDatas[i]);
                    CacheManager.INSTANCE.setResolutionType(i + 1);
                }
            }
        });
    }

    public void showLineDialog() {
        this.mPopupWindowService.chooseLine(((ClearCacheContract.View) this.mRootView).getHActivity(), "", new OnSelect() { // from class: com.seven.movie.user.mvp.presenter.ClearCachePresenter.9
            @Override // com.seven.movie.commonservice.dialog.service.OnSelect
            public void select(int i) {
                List<PlayerUserLine> fetchPlayerUserLine = CacheManager.INSTANCE.fetchPlayerUserLine();
                if (fetchPlayerUserLine.size() != i && fetchPlayerUserLine.size() != i) {
                    PlayerUserLine playerUserLine = fetchPlayerUserLine.get(i);
                    ((ClearCacheContract.View) ((BasePresenter) ClearCachePresenter.this).mRootView).setLineText(playerUserLine.getItemName());
                    CacheManager.INSTANCE.selectPlayerUserLine(playerUserLine.getItemId());
                }
            }
        });
    }

    public /* synthetic */ void lambda$showIdentifyCardDialog$0$ClearCachePresenter(View view) {
        ((ClearCacheContract.View) this.mRootView).killMyself();
    }

    public void showIdentifyCardDialog(final int i) {
        this.mPopupWindowService.resetIdentifyCardView(((ClearCacheContract.View) this.mRootView).getHActivity(), i, new View.OnClickListener() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$ClearCachePresenter$gVYcyOzEIPdYXno7cjTZBoIg9QE
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClearCachePresenter.this.lambda$showIdentifyCardDialog$0$ClearCachePresenter(view);
            }
        }, new View.OnClickListener() { // from class: com.seven.movie.user.mvp.presenter.-$$Lambda$ClearCachePresenter$U7LmnCA72j2jpqQz-o0cHLATV5o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ClearCachePresenter.this.lambda$showIdentifyCardDialog$1$ClearCachePresenter(i, view);
            }
        });
    }

    public /* synthetic */ void lambda$showIdentifyCardDialog$1$ClearCachePresenter(final int i, View view) {
        ((NetModelService) ARouterUtils.convertServiceForUri(RouterHub.NetComponent.NET_MODEL_SERVICE)).startup(Transformer.getInstance().composeNoLoading(), new NetModelCallback<Boolean>() { // from class: com.seven.movie.user.mvp.presenter.ClearCachePresenter.10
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

            public void onSuccess(Boolean bool) {
                ClearCachePresenter.this.reEnterApp(i);
            }
        });
    }

    @Subscriber(tag = "launcher_password")
    public void showRed(boolean z) {
        ((ClearCacheContract.View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(203).getCount() > 0);
    }

    @Subscriber(tag = EventBusHub.REFRESH_USERINFO)
    public void refreshUserInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            initData();
        }
    }
}
