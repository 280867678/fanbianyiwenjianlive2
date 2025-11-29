package com.seven.movie.user.mvp.presenter;

import android.app.Application;
import android.app.Dialog;
import android.content.Intent;
import android.os.Handler;
import android.view.View;
import com.jess.arms.di.scope.ActivityScope;
import com.jess.arms.http.imageloader.ImageLoader;
import com.jess.arms.integration.AppManager;
import com.jess.arms.mvp.IView;
import com.jess.arms.utils.CacheUtils;
import com.seven.movie.common.base.HLWBasePresenter;
import com.seven.movie.common.hview.PosterRecyclerViewScrollListener;
import com.seven.movie.commondata.redpoint.BadgeManager;
import com.seven.movie.commonres.utils.SetCaheDataManager;
import com.seven.movie.commonres.utils.VideoBuyTipsManager;
import com.seven.movie.commonres.widget.dialog.JumpDialog;
import com.seven.movie.commonsdk.core.EventBusHub.MAIN;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.core.RouterHub.CacheComponent;
import com.seven.movie.commonsdk.core.RouterHub.DialogComponent;
import com.seven.movie.commonsdk.core.RouterHub.LittleVideoComponent;
import com.seven.movie.commonsdk.core.RouterHub.SystemSettingComponent;
import com.seven.movie.commonsdk.core.RouterHub.UpdateComponent;
import com.seven.movie.commonsdk.core.RouterHub.UploadComponent;
import com.seven.movie.commonsdk.utils.Singleton;
import com.seven.movie.commonservice.CacheManager;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.commonservice.cache.entity.SessionUser;
import com.seven.movie.commonservice.cache.service.CacheService;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.LVideoModelService;
import com.seven.movie.commonservice.lvideo.service.UploadService;
import com.seven.movie.commonservice.systemsetting.service.SystemSettingModelService;
import com.seven.movie.commonservice.update.service.UpdateService;
import com.seven.movie.commonservice.user.service.UserModelService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.user.R;
import com.seven.movie.user.mvp.contract.ClearCacheContract$Model;
import com.seven.movie.user.mvp.contract.ClearCacheContract$View;
import javax.inject.Inject;
import me.jessyan.rxerrorhandler.core.RxErrorHandler;
import org.simple.eventbus.EventBus;
import org.simple.eventbus.Subscriber;

@ActivityScope
public class ClearCachePresenter extends HLWBasePresenter<ClearCacheContract$Model, ClearCacheContract$View> {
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
            i = 3;
        }
        return i;
    }

    public void init(Intent intent) {
        super.init(intent);
        this.mSystemSettingModelService = (SystemSettingModelService) ARouterUtils.convertServiceForUri(SystemSettingComponent.SYSTEM_SETTING_MODEL_SERVICE);
        this.mCacheService = (CacheService) ARouterUtils.convertServiceForUri(CacheComponent.CACHE_SERVICE);
        this.mUserModelService = (UserModelService) ARouterUtils.convertServiceForUri(RouterHub.USER_MODEL_SERVICE);
        this.mUpdateService = (UpdateService) ARouterUtils.convertServiceForUri(UpdateComponent.UPDATE_SERVICE);
        this.mUploadService = (UploadService) ARouterUtils.convertServiceForUri(UploadComponent.UPLOAD_SERVICE);
        this.mLVideoModelService = (LVideoModelService) ARouterUtils.convertServiceForUri(LittleVideoComponent.LVIDEO_MODEL_SERVICE);
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(DialogComponent.POPUP_WINDOW_SERVICE);
        initData();
        initClearCache();
        initBuyVideoTips();
        initWifiWatch();
        initLine();
        initQuality();
    }

    @Inject
    public ClearCachePresenter(ClearCacheContract$Model clearCacheContract$Model, ClearCacheContract$View clearCacheContract$View) {
        super(clearCacheContract$Model, clearCacheContract$View);
    }

    public void onDestroy() {
        super.onDestroy();
        CacheManager.INSTANCE.cleanPlayUserLine();
        this.mErrorHandler = null;
        this.mAppManager = null;
        this.mImageLoader = null;
        this.mApplication = null;
    }

    public void logout() {
        ((ClearCacheContract$View) this.mRootView).showLoadingView();
        ((ClearCacheContract$Model) this.mModel).getLogout().compose(compose(this.mApplication, this.mRootView)).subscribe(new ClearCachePresenter$1(this, this.mApplication));
    }

    public void reEnterApp(int i) {
        CacheManager.INSTANCE.cleanUserCache();
        EventBus.getDefault().post(Integer.valueOf(getReEnterAppType(i)), MAIN.RELOAD_PAGE_DATA);
        long j = i == 5 ? 500 : 1000;
        this.mLVideoModelService.clearSVideoData();
        new Handler().postDelayed(new ClearCachePresenter$2(this, i), j);
    }

    public void getBrandInfo() {
        this.mSystemSettingModelService.getBrandInfo(composeNoLoading(), new ClearCachePresenter$3(this));
    }

    public void showBuyVideoTips() {
        Dialog jumpDialog = new JumpDialog(((ClearCacheContract$View) this.mRootView).getHActivity());
        jumpDialog.setTtitle("确定关闭视频购买提示？");
        jumpDialog.setContent("关闭后，观看视频时会直接扣款购买");
        jumpDialog.setRightText("确定");
        jumpDialog.setLeftText("取消");
        jumpDialog.onConfirmClickListener(new ClearCachePresenter$4(this));
        jumpDialog.show();
    }

    public void identifyCardSwitch(boolean z) {
        ((ClearCacheContract$View) this.mRootView).showLoadingView();
        this.mUserModelService.identifyCardSwitch(composeNoLoading(), new ClearCachePresenter$5(this), Integer.valueOf(z));
    }

    public void yellowStateSwith(boolean z) {
        ((ClearCacheContract$View) this.mRootView).showLoadingView();
        this.mUserModelService.yellowSwitch(composeNoLoading(), new ClearCachePresenter$6(this), Integer.valueOf(z));
    }

    public void initData() {
        this.mSessionUser = SessionManager.getDefault().getSessionUser();
        if (this.mSessionUser.isLogin()) {
            ((ClearCacheContract$View) this.mRootView).showSubmitBtn(true);
        } else {
            ((ClearCacheContract$View) this.mRootView).showSubmitBtn(false);
        }
        ((ClearCacheContract$View) this.mRootView).initSettingRed();
    }

    public void initClearCache() {
        int commonIntegerCache = SessionManager.getDefault().getCommonIntegerCache(ApiConstant.VIDEO_RESOLUTION, 1);
        String[] stringArray = ((ClearCacheContract$View) this.mRootView).getHActivity().getResources().getStringArray(R.array.video_resolution);
        boolean clearCache = SessionManager.getDefault().getClearCache();
        ((ClearCacheContract$View) this.mRootView).setUserAutoClear(clearCache);
        ((ClearCacheContract$View) this.mRootView).setIdentifySwitch(this.mSessionUser.isCanIdentifyCard());
        ((ClearCacheContract$View) this.mRootView).setResolutionText(stringArray[commonIntegerCache]);
        this.sbYellowSwithDefualt = this.mSessionUser.isYellowState();
        ((ClearCacheContract$View) this.mRootView).setYellowStateSwitch(this.sbYellowSwithDefualt);
        String str = "0M";
        if (CacheUtils.isClearCache(((ClearCacheContract$View) this.mRootView).getActivity(), clearCache)) {
            ((ClearCacheContract$View) this.mRootView).setUserSettingCacheText(str);
        } else if (CacheUtils.getLongCacheSize(((ClearCacheContract$View) this.mRootView).getActivity()) < 1048576) {
            ((ClearCacheContract$View) this.mRootView).setUserSettingCacheText(str);
        } else {
            IView iView = this.mRootView;
            ((ClearCacheContract$View) iView).setUserSettingCacheText(CacheUtils.getCacheSize(((ClearCacheContract$View) iView).getActivity()));
        }
    }

    public void initLine() {
        ((ClearCacheContract$View) this.mRootView).setLineText(SetCaheDataManager.INSTANCE.getLineSelectData(CacheManager.INSTANCE.fetchPlayerUserLine()));
    }

    public void initQuality() {
        ((ClearCacheContract$View) this.mRootView).setQualityText(SetCaheDataManager.INSTANCE.getQualityDatas()[CacheManager.INSTANCE.fetchResolutionType() - 1]);
    }

    public void initBuyVideoTips() {
        ((ClearCacheContract$View) this.mRootView).setUserBuyTips(VideoBuyTipsManager.INSTANCE.getVideoBuyTips());
    }

    public void initWifiWatch() {
        ((ClearCacheContract$View) this.mRootView).setWifiWatch(PosterRecyclerViewScrollListener.getInstance().isWifiDisable());
    }

    public boolean isSbYellowSwithDefualt() {
        return this.sbYellowSwithDefualt;
    }

    public void showResolutionView() {
        this.mPopupWindowService.resolutionView(((ClearCacheContract$View) this.mRootView).getHActivity(), new ClearCachePresenter$7(this));
    }

    public void showQualityDialog() {
        this.mPopupWindowService.choosePicQuality(((ClearCacheContract$View) this.mRootView).getHActivity(), new ClearCachePresenter$8(this));
    }

    public void showLineDialog() {
        this.mPopupWindowService.chooseLine(((ClearCacheContract$View) this.mRootView).getHActivity(), "", new ClearCachePresenter$9(this));
    }

    public /* synthetic */ void lambda$showIdentifyCardDialog$0$ClearCachePresenter(View view) {
        ((ClearCacheContract$View) this.mRootView).killMyself();
    }

    public void showIdentifyCardDialog(int i) {
        this.mPopupWindowService.resetIdentifyCardView(((ClearCacheContract$View) this.mRootView).getHActivity(), i, new -$$Lambda$ClearCachePresenter$gVYcyOzEIPdYXno7cjTZBoIg9QE(this), new -$$Lambda$ClearCachePresenter$U7LmnCA72j2jpqQz-o0cHLATV5o(this, i));
    }

    public /* synthetic */ void lambda$showIdentifyCardDialog$1$ClearCachePresenter(int i, View view) {
        reEnterApp(i);
    }

    @Subscriber(tag = "launcher_password")
    public void showRed(boolean z) {
        ((ClearCacheContract$View) this.mRootView).showRedPoint(((BadgeManager) Singleton.getSingleton(BadgeManager.class)).countByGroup(203).getCount() > 0);
    }

    @Subscriber(tag = "refresh_userInfo")
    public void refreshUserInfo(int i) {
        if (i == 3 || i == 4 || i == 2) {
            initData();
        }
    }
}
