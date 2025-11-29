package com.seven.movie.update.app.service;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.jess.arms.utils.DataHelper;
import com.jess.arms.utils.PermissionUtil;
import com.seven.movie.common.utils.StartActivityUtils;
import com.seven.movie.commonres.R;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonservice.ad.service.NoticePopManager;
import com.seven.movie.commonservice.api.ClientIdentity;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.common.HBizService;
import com.seven.movie.commonservice.dialog.service.NormalListener;
import com.seven.movie.commonservice.dialog.service.OnUpdateListener;
import com.seven.movie.commonservice.dialog.service.PopupWindowService;
import com.seven.movie.commonservice.lvideo.service.OnConfirm;
import com.seven.movie.commonservice.systemsetting.bean.ChannelErrorInfo;
import com.seven.movie.commonservice.systemsetting.bean.ChannelInfop;
import com.seven.movie.commonservice.update.service.UpdateService;
import com.seven.movie.commonservice.utils.ARouterUtils;
import com.seven.movie.update.mvp.model.data.UpdateManager;
import com.seven.movie.update.mvp.model.listener.UpdateHttpManger;
import com.vector.update_app.UpdateAppBean;
import com.vector.update_app.UpdateAppManager;
import com.vector.update_app.service.DownloadService;
import java.io.File;
import java.util.List;

@Route(name = "升级服务", path = RouterHub.UpdateComponent.UPDATE_SERVICE)
/* loaded from: classes5.dex */
public class UpdateServiceImpl extends HBizService implements UpdateService {
    @Override // com.seven.movie.commonservice.update.service.UpdateService
    public void upgradeView(final Context context, final ChannelInfop channelInfop, final View.OnClickListener onClickListener) {
        final String bagDownloadUrl = channelInfop.getBagDownloadUrl();
        if (channelInfop.getAudit() != 1) {
            if (onClickListener != null) {
                onClickListener.onClick(null);
            }
        } else if (!isUpdate(channelInfop.getBagVersion(), ClientIdentity.getDefault().getVersioinId())) {
            if (onClickListener != null) {
                onClickListener.onClick(null);
            }
        } else if (!TextUtils.isEmpty(bagDownloadUrl)) {
            DataHelper.deleteUrl(channelInfop.getBagVersion(), bagDownloadUrl);
            UpdateManager.getInstance().initData();
            UpdateManager.getInstance().showDialog(context, channelInfop.getIsUpdate() == 1, SessionManager.getDefault().getSessionBrand().getH5Url(), SessionManager.getDefault().getSessionBrand().getH5Url(), channelInfop.getBagVersion(), channelInfop.getDescRich(), new OnUpdateListener() { // from class: com.seven.movie.update.app.service.UpdateServiceImpl.1
                @Override // com.seven.movie.commonservice.dialog.service.OnUpdateListener
                public void onRegisterClick() {
                }

                @Override // com.seven.movie.commonservice.dialog.service.OnUpdateListener
                public void onUpdateDownloadClick() {
                    UpdateManager.getInstance().setForceUpdate(context, true);
                    UpdateServiceImpl.this.getPermission(bagDownloadUrl, channelInfop.getBagVersion());
                }

                @Override // com.seven.movie.commonservice.dialog.service.OnUpdateListener
                public void onUpdateCompleteClick() {
                    UpdateServiceImpl.this.getPermission(bagDownloadUrl, channelInfop.getBagVersion());
                }

                @Override // com.seven.movie.commonservice.dialog.service.OnUpdateListener
                public void onCloseDialogClick() {
                    View.OnClickListener onClickListener2 = onClickListener;
                    if (onClickListener2 != null) {
                        onClickListener2.onClick(null);
                    }
                }
            });
        } else if (onClickListener != null) {
            onClickListener.onClick(null);
        }
    }

    @Override // com.seven.movie.commonservice.update.service.UpdateService
    public void upgradeView(final Context context, final ChannelInfop channelInfop, final NormalListener normalListener) {
        if (channelInfop != null) {
            String bagVersion = channelInfop.getBagVersion();
            final String bagDownloadUrl = channelInfop.getBagDownloadUrl();
            boolean isForceUpdate = channelInfop.isForceUpdate();
            String descRich = channelInfop.getDescRich();
            DataHelper.deleteUrl(bagVersion, bagDownloadUrl);
            UpdateManager.getInstance().initData();
            UpdateManager.getInstance().showDialog(context, isForceUpdate, SessionManager.getDefault().getSessionBrand().getH5Url(), SessionManager.getDefault().getSessionBrand().getH5Url(), bagVersion, descRich, new OnUpdateListener() { // from class: com.seven.movie.update.app.service.UpdateServiceImpl.2
                @Override // com.seven.movie.commonservice.dialog.service.OnUpdateListener
                public void onUpdateDownloadClick() {
                    UpdateManager.getInstance().setForceUpdate(context, true);
                    UpdateServiceImpl.this.getPermission(bagDownloadUrl, channelInfop.getBagVersion());
                }

                @Override // com.seven.movie.commonservice.dialog.service.OnUpdateListener
                public void onUpdateCompleteClick() {
                    UpdateServiceImpl.this.getPermission(bagDownloadUrl, channelInfop.getBagVersion());
                }

                @Override // com.seven.movie.commonservice.dialog.service.OnUpdateListener
                public void onCloseDialogClick() {
                    NormalListener normalListener2 = normalListener;
                    if (normalListener2 != null) {
                        normalListener2.onClick();
                    }
                }

                @Override // com.seven.movie.commonservice.dialog.service.OnUpdateListener
                public void onRegisterClick() {
                    NoticePopManager.getInstance().setHasNewGroupPop(true);
                    NoticePopManager.getInstance().pushPop(channelInfop);
                    StartActivityUtils.registerFromUpdate();
                }
            });
        }
    }

    @Override // com.seven.movie.commonservice.update.service.UpdateService
    public void upgradeView(final Context context, final ChannelErrorInfo channelErrorInfo, final NormalListener normalListener) {
        DataHelper.deleteUrl(channelErrorInfo.getBagVersion(), channelErrorInfo.getApkUrl());
        UpdateManager.getInstance().initData();
        final String[] split = channelErrorInfo.getApkUrl().split("##");
        UpdateManager.getInstance().showDialog(context, channelErrorInfo.isForceUpdate(), SessionManager.getDefault().getSessionBrand().getH5Url(), SessionManager.getDefault().getSessionBrand().getH5Url(), "请下载最新客户端", channelErrorInfo.getUpdateDesc(), (split == null || split.length < 2) ? "" : split[1], new OnUpdateListener() { // from class: com.seven.movie.update.app.service.UpdateServiceImpl.3
            @Override // com.seven.movie.commonservice.dialog.service.OnUpdateListener
            public void onRegisterClick() {
            }

            @Override // com.seven.movie.commonservice.dialog.service.OnUpdateListener
            public void onUpdateDownloadClick() {
                UpdateManager.getInstance().setForceUpdate(context, true);
                String[] strArr = split;
                if (strArr != null && strArr.length >= 1) {
                    UpdateServiceImpl.this.getPermission(strArr[0], channelErrorInfo.getBagVersion());
                }
            }

            @Override // com.seven.movie.commonservice.dialog.service.OnUpdateListener
            public void onUpdateCompleteClick() {
                String[] strArr = split;
                if (strArr != null && strArr.length >= 1) {
                    UpdateServiceImpl.this.getPermission(strArr[0], channelErrorInfo.getBagVersion());
                }
            }

            @Override // com.seven.movie.commonservice.dialog.service.OnUpdateListener
            public void onCloseDialogClick() {
                NormalListener normalListener2 = normalListener;
                if (normalListener2 != null) {
                    normalListener2.onClick();
                }
            }
        });
    }

    @Override // com.seven.movie.commonservice.update.service.UpdateService
    public void setProgress(int i) {
        UpdateManager.getInstance().setProgress(i);
    }

    @Override // com.seven.movie.commonservice.update.service.UpdateService
    public boolean isUpdate(String str, String str2) {
        try {
            String[] split = str.split("\\.");
            String[] split2 = str2.split("\\.");
            int length = split.length >= split2.length ? split2.length : split.length;
            for (int i = 0; i < length; i++) {
                int intValue = Integer.valueOf(split[i]).intValue();
                int intValue2 = Integer.valueOf(split2[i]).intValue();
                if (intValue > intValue2) {
                    return true;
                }
                if (intValue < intValue2) {
                    return false;
                }
            }
        } catch (Exception unused) {
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void download(String str, String str2) {
        UpdateAppBean updateAppBean = new UpdateAppBean();
        updateAppBean.setApkFileUrl(str);
        updateAppBean.setNewVersion(str2);
        updateAppBean.setTargetPath(Environment.getExternalStorageDirectory().getAbsolutePath() + File.separator + AppManager.getAppManager().getTopActivity().getResources().getString(R.string.apk_dir_name));
        updateAppBean.setHttpManager(new UpdateHttpManger());
        UpdateAppManager.download(this.mContext, updateAppBean, new DownloadService.DownloadCallback() { // from class: com.seven.movie.update.app.service.UpdateServiceImpl.4
            @Override // com.vector.update_app.service.DownloadService.DownloadCallback
            public boolean onInstallAppAndAppOnForeground(File file) {
                return false;
            }

            @Override // com.vector.update_app.service.DownloadService.DownloadCallback
            public void onStart() {
            }

            @Override // com.vector.update_app.service.DownloadService.DownloadCallback
            public void setMax(long j) {
            }

            @Override // com.vector.update_app.service.DownloadService.DownloadCallback
            public void onProgress(float f, long j) {
                UpdateServiceImpl.this.setProgress((int) ((f * 100.0f) / ((float) j)));
            }

            @Override // com.vector.update_app.service.DownloadService.DownloadCallback
            public boolean onFinish(File file) {
                UpdateManager.getInstance().setUpdateStatus(3);
                return true;
            }

            @Override // com.vector.update_app.service.DownloadService.DownloadCallback
            public void onError(String str3) {
                UpdateManager.getInstance().setUpdateStatus(4);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getPermission(final String str, final String str2) {
        final Activity topActivity = AppManager.getAppManager().getTopActivity();
        PermissionUtil.externalStorage(topActivity, new PermissionUtil.RequestPermission() { // from class: com.seven.movie.update.app.service.UpdateServiceImpl.5
            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionSuccess() {
                UpdateManager.getInstance().setUpdateStatus(2);
                UpdateServiceImpl.this.download(str, str2);
            }

            @Override // com.jess.arms.utils.PermissionUtil.RequestPermission
            public void onRequestPermissionFailure(List<String> list) {
                PermissionUtil.showPmsExternalStorage(topActivity);
            }
        });
    }

    /* renamed from: com.seven.movie.update.app.service.UpdateServiceImpl$6  reason: invalid class name */
    /* loaded from: classes5.dex */
    class AnonymousClass6 implements OnConfirm {
        final /* synthetic */ Activity val$context;

        AnonymousClass6(Activity activity) {
            this.val$context = activity;
        }

        @Override // com.seven.movie.commonservice.lvideo.service.OnConfirm
        public void onConfirm() {
            WebViewUtils.startWebViewActivity(this.val$context, StringUtils.valueOrEmpty(SessionManager.getDefault().getSessionBrand().getH5Url()), "官网地址错误");
            Handler handler = new Handler();
            final Activity activity = this.val$context;
            handler.postDelayed(new Runnable() { // from class: com.seven.movie.update.app.service.-$$Lambda$UpdateServiceImpl$6$TlgoJNpV4ARYLgqelU10nxA-DYM
                @Override // java.lang.Runnable
                public final void run() {
                    activity.finish();
                }
            }, 1000L);
        }
    }

    @Override // com.seven.movie.commonservice.update.service.UpdateService
    public void openUpgradeOfficeWebsite(Activity activity) {
        ((PopupWindowService) ARouterUtils.convertServiceForUri(RouterHub.DialogComponent.POPUP_WINDOW_SERVICE)).centerPopupOneConfirm(activity, "请到官网重新下载APP", "重新下载", new AnonymousClass6(activity));
    }
}
