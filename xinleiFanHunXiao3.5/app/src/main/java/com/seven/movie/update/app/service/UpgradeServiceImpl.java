package com.seven.movie.update.app.service;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.cache.SystemConfigMrg;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.BizCallback;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.systemsetting.bean.ApkUpgrade;
import com.seven.movie.commonservice.update.service.UpgradeService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.hotfix.p081so.InstallLibrary;

@Route(name = "升级服务", path = RouterHub.UpdateComponent.UPGRADE_SERVICE)
/* loaded from: classes5.dex */
public class UpgradeServiceImpl extends HBizService implements UpgradeService {
    @Override // com.seven.movie.commonservice.update.service.UpgradeService
    public void upgradeViewForErrorInfo(Context context, NormalListener normalListener) {
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeService
    public void upgradeView(boolean z, NormalListener normalListener) {
        ApkUpgrade apkUpgrade = SystemConfigMrg.INSTANCE.getApkUpgrade();
        ApkUpgradeCtl apkUpgradeCtl = new ApkUpgradeCtl(apkUpgrade, z ? 3 : 1);
        apkUpgradeCtl.setNormalListener(normalListener);
        ((PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE)).showUpgradeView(apkUpgrade, z, apkUpgradeCtl);
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeService
    public void upgradeRes(final BizCallback<String> bizCallback) {
        ApkLibrary apkLibrary = new ApkLibrary(SystemConfigMrg.INSTANCE.getApkUpgrade());
        ((PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE)).showUpdateResource(apkLibrary);
        apkLibrary.setMainBizCallback(new BizCallback<String>() { // from class: com.seven.movie.update.app.service.UpgradeServiceImpl.1
            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError() {
                BizCallback.CC.$default$onError(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onError(String str) {
                BizCallback.CC.$default$onError(this, str);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onProgress() {
                BizCallback.CC.$default$onProgress(this);
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public /* synthetic */ void onSuccess() {
                BizCallback.CC.$default$onSuccess(this);
            }

            public void onSuccess(String str) {
                BizCallback bizCallback2 = bizCallback;
                if (bizCallback2 != null) {
                    bizCallback2.onSuccess(str);
                }
            }

            @Override // com.seven.movie.commonservice.common.BizCallback
            public void onError(int i) {
                if (i == 11) {
                    UpgradeServiceImpl.this.upgradeView(true, new NormalListener() { // from class: com.seven.movie.update.app.service.UpgradeServiceImpl.1.1
                        @Override // com.seven.movie.commonservice.dialog.service.NormalListener
                        public void onClick() {
                        }
                    });
                }
            }
        });
        apkLibrary.checkLibrary();
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeService
    public void checkInternalLibrary(BizCallback<Boolean> bizCallback) {
        if (StringUtils.isEmpty(ApkUpgrade.getLibraryVersion())) {
            bizCallback.onSuccess(true);
        } else if (new InstallLibrary().checkInstallLibrary()) {
            bizCallback.onSuccess(true);
        } else {
            bizCallback.onError(10);
        }
    }

    /* renamed from: com.seven.movie.update.app.service.UpgradeServiceImpl$2 */
    /* loaded from: classes5.dex */
    class C57222 implements OnConfirm {
        final /* synthetic */ Activity val$context;

        C57222(Activity activity) {
            this.val$context = activity;
        }

        @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
        public void onConfirm() {
            WebViewUtils.startWebViewActivity(this.val$context, StringUtils.valueOrEmpty(SessionManager.getDefault().getSessionBrand().getH5Url()), "官网地址错误");
            Handler handler = new Handler();
            final Activity activity = this.val$context;
            handler.postDelayed(new Runnable() { // from class: com.seven.movie.update.app.service.-$$Lambda$UpgradeServiceImpl$2$K16uz-cYaMvfU6qhvvXJnk-Z-Uo
                @Override // java.lang.Runnable
                public final void run() {
                    activity.finish();
                }
            }, 1000L);
        }
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeService
    public void openUpgradeOfficeWebsite(Activity activity) {
        ((PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE)).centerPopupOneConfirm(activity, "请到官网重新下载APP", "重新下载", new C57222(activity));
    }
}
