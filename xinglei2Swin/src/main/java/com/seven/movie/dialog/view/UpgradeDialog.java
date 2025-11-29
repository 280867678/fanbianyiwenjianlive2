package com.seven.movie.dialog.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebSettings.PluginState;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.LayoutToBitmapUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.OnUpgradeListener;
import com.seven.movie.commonservice.update.service.UpgradeViewCallback;
import com.seven.movie.commonservice.update.service.UpgradeViewCallback.-CC;
import com.seven.movie.dialog.R;

public class UpgradeDialog extends Dialog implements UpgradeViewCallback {
    private Context context;
    private String downloadUrl;
    private String h5DownUrl;
    private boolean isUpdateQ;
    private ImageView ivClose;
    private LinearLayout llBg;
    private LinearLayout llDialog;
    private LinearLayout llProgress;
    private LinearLayout llUpdate;
    private PMWebview pmUpdataWebview;
    private ProgressBar progressBar;
    private boolean showRegister = true;
    private TextView tvIdentifyCard;
    private TextView tvNetworkLink;
    private TextView tvProgress;
    private TextView tvRegister;
    private TextView tvTips;
    private TextView tvUpdataQ;
    private TextView tvVersion;
    private String updateInfo;
    private OnUpgradeListener updateListener;
    private String version;

    public /* synthetic */ void dismissView() {
        -CC.$default$dismissView(this);
    }

    public UpgradeDialog(Context context, boolean z, String str, String str2, String str3, OnUpgradeListener onUpgradeListener) {
        super(context, R.style.Dialog_base);
        this.context = context;
        this.isUpdateQ = z;
        this.h5DownUrl = str;
        this.version = str2;
        this.updateInfo = str3;
        this.updateListener = onUpgradeListener;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.m_upgrade);
        getWindow().setWindowAnimations(R.style.dialogWindowAnim);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        initView();
    }

    public void initView() {
        this.llDialog = (LinearLayout) findViewById(R.id.llDialog);
        this.tvVersion = (TextView) findViewById(R.id.tvVersion);
        this.pmUpdataWebview = (PMWebview) findViewById(R.id.pmUpdataWebview);
        this.llUpdate = (LinearLayout) findViewById(R.id.llUpdate);
        this.tvRegister = (TextView) findViewById(R.id.tvRegister);
        this.tvUpdataQ = (TextView) findViewById(R.id.tvUpdataQ);
        this.llProgress = (LinearLayout) findViewById(R.id.llProgress);
        this.tvProgress = (TextView) findViewById(R.id.tvProgress);
        this.progressBar = (ProgressBar) findViewById(R.id.progress);
        this.tvTips = (TextView) findViewById(R.id.tvTips);
        this.tvNetworkLink = (TextView) findViewById(R.id.tvNetworkLink);
        this.ivClose = (ImageView) findViewById(R.id.ivClose);
        this.llBg = (LinearLayout) findViewById(R.id.llBg);
        this.tvIdentifyCard = (TextView) findViewById(R.id.tvIdentifyCard);
        this.progressBar.setProgressDrawable(ContextCompat.getDrawable(getContext(), R.drawable.progress_bar_bg_new));
        this.tvUpdataQ.setBackgroundResource(R.drawable.btn_update_pressed_new);
        initWebview();
        showVersionView(this.version);
        showDownloadBefore(this.isUpdateQ);
        loadHtmlText(this.updateInfo);
        showWebsiteLink();
        this.ivClose.setOnClickListener(new UpgradeDialog$1(this));
        if (SessionManager.getDefault().isLogin() || !this.showRegister) {
            this.tvRegister.setVisibility(8);
            this.tvTips.setVisibility(8);
            this.tvIdentifyCard.setVisibility(8);
        } else {
            this.tvRegister.setVisibility(0);
            this.tvTips.setVisibility(0);
            if (SessionManager.getDefault().getSessionUser().isCanIdentifyCardItem()) {
                this.tvIdentifyCard.setVisibility(0);
                this.tvTips.setText("*游客账号请先绑定或是领取身份卡，避免更新版本之后账号遗失");
            } else {
                this.tvTips.setText("*游客账号请先绑定，避免更新版本之后账号遗失");
                this.tvIdentifyCard.setVisibility(8);
            }
        }
        this.tvRegister.setOnClickListener(new UpgradeDialog$2(this));
        this.tvIdentifyCard.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                BitmapUtil.save2Album(AppManager.getAppManager().getTopActivity(), LayoutToBitmapUtils.INSTANCE.identifyCardViewToBitmap(UpgradeDialog.this.context));
            }
        });
    }

    public void showVersionView(String str) {
        this.version = str;
        TextView textView = this.tvVersion;
        if (textView != null) {
            textView.setText(StringUtils.emptyString(str));
        }
    }

    public void showDownloadBefore(boolean z) {
        showUpdateBtn(true);
        showProgress(false);
        showCloseBtn(z ^ true);
        this.tvUpdataQ.setText("立即更新");
        this.tvUpdataQ.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                UpgradeDialog.this.showCloseBtn(true);
                if (UpgradeDialog.this.updateListener != null) {
                    UpgradeDialog.this.updateListener.onUpdateDownloadClick();
                }
            }
        });
    }

    private void showDownloading() {
        showUpdateBtn(false);
        showProgress(true);
    }

    private void showDownLoadComplete() {
        showUpdateBtn(true);
        showProgress(false);
        this.tvUpdataQ.setText("立即安装");
        this.tvUpdataQ.setOnClickListener(new UpgradeDialog$5(this));
    }

    private void showDownLoadError(boolean z) {
        showDownloadBefore(z);
        this.tvUpdataQ.setText("点击重试");
    }

    private void showUpdateBtn(boolean z) {
        this.llUpdate.setVisibility(z ? false : true);
    }

    private void showProgress(boolean z) {
        this.llProgress.setVisibility(z ? false : true);
    }

    private void showCloseBtn(boolean z) {
        this.ivClose.setVisibility(z ? false : true);
    }

    private void showWebsiteLink() {
        this.tvNetworkLink.setText(StringUtils.emptyString(this.h5DownUrl));
        this.tvNetworkLink.setVisibility(this.showRegister ? 0 : 8);
        this.tvNetworkLink.setOnClickListener(new HOnClickListener() {
            public void onMultiClick(View view) {
                WebViewUtils.startNoInvitationCodeWebViewActivity(UpgradeDialog.this.context, StringUtils.emptyString(UpgradeDialog.this.h5DownUrl), "官网地址错误");
            }
        });
    }

    private void showDownloadStatus(int i) {
        if (i == 1) {
            showDownloadBefore(this.isUpdateQ);
        } else if (i == 2) {
            showDownloading();
        } else if (i == 3) {
            showDownLoadComplete();
            this.ivClose.setVisibility(this.isUpdateQ ? 8 : 0);
        } else if (i == 4) {
            showDownLoadError(this.isUpdateQ);
        }
    }

    public void initWebview() {
        WebSettings settings = this.pmUpdataWebview.getSettings();
        settings.setUseWideViewPort(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(false);
        settings.setPluginState(PluginState.ON);
        settings.setCacheMode(1);
        this.pmUpdataWebview.setLayerType(1, null);
        this.pmUpdataWebview.setScrollBarStyle(0);
        this.pmUpdataWebview.setVerticalScrollBarEnabled(true);
        this.pmUpdataWebview.setHorizontalScrollBarEnabled(false);
        this.pmUpdataWebview.setWebViewClient(new UpgradeDialog$7(this));
    }

    public void loadHtmlText(String str) {
        str = StringUtils.emptyString(str);
        if (!str.startsWith("http")) {
            if (!str.startsWith("https")) {
                this.pmUpdataWebview.loadDataWithBaseURL(null, str.replace("\r\n", ""), "text/html", "UTF-8", null);
                return;
            }
        }
        this.pmUpdataWebview.loadUrl(str);
    }

    public boolean isViewShowing() {
        return isShowing();
    }

    public void onProgress(int i) {
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null && this.tvProgress != null) {
            progressBar.setProgress(i);
            TextView textView = this.tvProgress;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("下载中");
            stringBuilder.append(i);
            stringBuilder.append("%");
            textView.setText(stringBuilder.toString());
        }
    }

    public void showUpgradeViewStatus(int i) {
        showDownloadStatus(i);
    }

    public void showView() {
        show();
    }
}
