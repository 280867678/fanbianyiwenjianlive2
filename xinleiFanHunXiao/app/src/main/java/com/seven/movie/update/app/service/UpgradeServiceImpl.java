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

@Route(name = "升级服务", path = RouterHub.UpdateComponent.UPGRADE_SERVICE)
/* loaded from: classes5.dex */
public class UpgradeServiceImpl extends HBizService implements UpgradeService {
    @Override // com.seven.movie.commonservice.update.service.UpgradeService
    public void upgradeViewForErrorInfo(Context context, NormalListener normalListener) {
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeService
    public void upgradeView(BizCallback<String> bizCallback) {
        ApkUpgrade apkUpgrade = SystemConfigMrg.INSTANCE.getApkUpgrade();
        ApkUpgradeCtl apkUpgradeCtl = new ApkUpgradeCtl(apkUpgrade, 1);
        ((PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE)).showUpgradeView(apkUpgrade, apkUpgradeCtl);
        apkUpgradeCtl.download();
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeService
    public void upgradeRes(BizCallback<String> bizCallback) {
        ApkLibrary apkLibrary = new ApkLibrary(SystemConfigMrg.INSTANCE.getApkUpgrade());
        ((PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE)).showUpdateResource(apkLibrary);
        apkLibrary.setMainBizCallback(bizCallback);
        apkLibrary.checkLibrary();
    }

    /* renamed from: com.seven.movie.update.app.service.UpgradeServiceImpl$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass1 implements OnConfirm {
        final /* synthetic */ Activity val$context;

        AnonymousClass1(Activity activity) {
            this.val$context = activity;
        }

        @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
        public void onConfirm() {
            WebViewUtils.startWebViewActivity(this.val$context, StringUtils.valueOrEmpty(SessionManager.getDefault().getSessionBrand().getH5Url()), "官网地址错误");
            Handler handler = new Handler();
            final Activity activity = this.val$context;
            handler.postDelayed(new Runnable() { // from class: com.seven.movie.update.app.service.-$$Lambda$UpgradeServiceImpl$1$GSidyy2hkmvNE_O5L1P-k1PklCg
                @Override // java.lang.Runnable
                public final void run() {
                    activity.finish();
                }
            }, 1000L);
        }
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeService
    public void openUpgradeOfficeWebsite(Activity activity) {
        ((PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE)).centerPopupOneConfirm(activity, "请到官网重新下载APP", "重新下载", new AnonymousClass1(activity));
    }
}
