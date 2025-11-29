package com.seven.movie.update.mvp.model.data;

import android.content.Context;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.dialog.service.OnUpdateListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.utils.ARouterUtils;

/* loaded from: classes5.dex */
public class UpdateManager {
    public static final int DOWNLOADING = 2;
    public static final int DOWNLOAD_BEFORE = 1;
    public static final int DOWNLOAD_COMPLETE = 3;
    public static final int DOWNLOAD_ERROR = 4;
    private static UpdateManager mUpdateManager;
    private PopupWindowService mPopupWindowService;

    public static UpdateManager getInstance() {
        if (mUpdateManager == null) {
            mUpdateManager = new UpdateManager();
        }
        return mUpdateManager;
    }

    public void initData() {
        this.mPopupWindowService = (PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE);
    }

    public void showDialog(Context context, boolean z, String str, String str2, String str3, String str4, OnUpdateListener onUpdateListener) {
        this.mPopupWindowService.upgradeView(context, z, str, str2, str3, str4, onUpdateListener);
    }

    public void showDialog(Context context, boolean z, String str, String str2, String str3, String str4, String str5, OnUpdateListener onUpdateListener) {
        if (!this.mPopupWindowService.isUpgradeViewShow()) {
            this.mPopupWindowService.upgradeView(context, z, str, str2, str3, str4, str5, false, onUpdateListener);
        }
    }

    public void setProgress(int i) {
        this.mPopupWindowService.setProgress(i);
    }

    public void setUpdateStatus(int i) {
        this.mPopupWindowService.setUpdateStatus(i);
    }

    public void setForceUpdate(Context context, boolean z) {
        this.mPopupWindowService.setForceUpdate(context, z);
    }
}
