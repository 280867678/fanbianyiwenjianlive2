package com.seven.movie.dialog.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.flyco.roundview.RoundTextView;
import com.seven.movie.commonservice.update.service.UpgradeListener;
import com.seven.movie.commonservice.update.service.UpgradeViewCallback;
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
public class ApkResDownloadDialog extends Dialog implements UpgradeViewCallback {
    public static final int DOWNLOAD_STATUS_FAIL = 3;
    public static final int DOWNLOAD_STATUS_ING = 2;
    public static final int DOWNLOAD_STATUS_INSTAll = 5;
    public static final int DOWNLOAD_STATUS_NORMAL = 1;
    public static final int DOWNLOAD_STATUS_SUCCESS = 4;
    private RoundTextView btnStartDownload;
    private int downloadStatus = 1;
    private ProgressBar progressBar;
    private TextView tvDownloadError;
    private TextView tvDownloadTip;
    private TextView tvGoWebsite;
    private UpgradeListener upgradeListener;

    private void showControlFile() {
    }

    public ApkResDownloadDialog(@NonNull Context context, UpgradeListener upgradeListener) {
        super(context, C4417R.C4425style.Dialog_base);
        this.upgradeListener = upgradeListener;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4417R.C4424layout.m_apk_res_dl);
        getWindow().setWindowAnimations(C4417R.C4425style.dialogWindowAnim);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        initView();
    }

    public void initView() {
        this.btnStartDownload = (RoundTextView) findViewById(C4417R.C4422id.rtv_btn_start_download);
        this.tvDownloadTip = (TextView) findViewById(C4417R.C4422id.tv_download_tip);
        this.progressBar = (ProgressBar) findViewById(C4417R.C4422id.pb_progress);
        this.tvGoWebsite = (TextView) findViewById(C4417R.C4422id.tv_go_website);
        this.tvDownloadError = (TextView) findViewById(C4417R.C4422id.tv_download_error);
        showStartDownload();
        this.btnStartDownload.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.ApkResDownloadDialog.1
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                ApkResDownloadDialog.this.showDownloadProgress();
                if (ApkResDownloadDialog.this.upgradeListener != null) {
                    int i = ApkResDownloadDialog.this.downloadStatus;
                    if (i == 1) {
                        ApkResDownloadDialog.this.downloadStatus = 2;
                        ApkResDownloadDialog.this.upgradeListener.onStartDownload();
                    } else if (i == 3) {
                        ApkResDownloadDialog.this.upgradeListener.onStartDownload();
                    } else if (i == 5) {
                        ApkResDownloadDialog.this.upgradeListener.onInstallApk();
                    }
                }
            }
        });
        this.tvGoWebsite.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.ApkResDownloadDialog.2
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (ApkResDownloadDialog.this.upgradeListener != null) {
                    ApkResDownloadDialog.this.upgradeListener.onGoWebsite();
                }
            }
        });
    }

    private void showStartDownload() {
        this.btnStartDownload.setVisibility(0);
        this.btnStartDownload.setText("开始下载");
        this.tvDownloadTip.setVisibility(8);
        this.progressBar.setVisibility(8);
        this.progressBar.setProgress(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showDownloadProgress() {
        this.tvDownloadError.setVisibility(8);
        this.btnStartDownload.setVisibility(8);
        this.tvDownloadTip.setVisibility(0);
        this.progressBar.setVisibility(0);
    }

    private void showRetryDownload() {
        showStartDownload();
        this.btnStartDownload.setText("点击重试");
    }

    public void showInstallApk() {
        this.btnStartDownload.setVisibility(0);
        this.btnStartDownload.setText("安装应用");
        this.tvDownloadTip.setVisibility(8);
        this.progressBar.setVisibility(8);
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeViewCallback
    public void onProgress(int i) {
        if (i >= 0 || i <= 100) {
            this.progressBar.setProgress(i);
        }
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeViewCallback
    public void showUpgradeViewStatus(int i) {
        if (i == 1) {
            showStartDownload();
            this.downloadStatus = 1;
        } else if (i == 2) {
            showDownloadProgress();
            this.downloadStatus = 2;
        } else if (i == 3) {
            dismiss();
            this.downloadStatus = 4;
        } else if (i == 4) {
            showRetryDownload();
            this.downloadStatus = 3;
        } else if (i == 5) {
            showInstallApk();
            this.downloadStatus = 5;
        }
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeViewCallback
    public void showErrorMsg(String str) {
        if (StringUtils.isEmpty(str) || StringUtils.equalsIgnoreCase(str, "点击重试")) {
            this.tvDownloadError.setVisibility(8);
            return;
        }
        this.tvDownloadError.setVisibility(0);
        this.tvDownloadError.setText(str);
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeViewCallback
    public boolean isViewShowing() {
        return isShowing();
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeViewCallback
    public void showView() {
        show();
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeViewCallback
    public void dismissView() {
        dismiss();
    }
}
