package com.seven.movie.dialog.view;

import android.app.Dialog;
import android.content.Context;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.delayclick.HOnClickListener;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.loading2.SmoothProgressBar;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.utils.LayoutToBitmapUtils;
import com.seven.movie.commonres.utils.PayIsInstallUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.OnUpgradeListener;
import com.seven.movie.commonservice.update.service.UpgradeViewCallback;
import com.seven.movie.dialog.C4417R;

/* loaded from: classes11.dex */
public class UpgradeDialog extends Dialog implements UpgradeViewCallback {
    private SmoothProgressBar apkModifySpb;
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
    private boolean showRegister;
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

    @Override // com.seven.movie.commonservice.update.service.UpgradeViewCallback
    public void showErrorMsg(String str) {
    }

    public UpgradeDialog(Context context, boolean z, String str, String str2, String str3, OnUpgradeListener onUpgradeListener) {
        super(context, C4417R.C4425style.Dialog_base);
        this.showRegister = true;
        this.context = context;
        this.isUpdateQ = z;
        this.h5DownUrl = str;
        this.version = str2;
        this.updateInfo = str3;
        this.updateListener = onUpgradeListener;
    }

    public UpgradeDialog(Context context, boolean z, String str, String str2, String str3, boolean z2, OnUpgradeListener onUpgradeListener) {
        super(context, C4417R.C4425style.Dialog_base);
        this.showRegister = true;
        this.context = context;
        this.isUpdateQ = z;
        this.h5DownUrl = str;
        this.version = str2;
        this.updateInfo = str3;
        this.updateListener = onUpgradeListener;
        this.showRegister = !z2;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4417R.C4424layout.m_upgrade);
        getWindow().setWindowAnimations(C4417R.C4425style.dialogWindowAnim);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        initView();
    }

    public void initView() {
        this.llDialog = (LinearLayout) findViewById(C4417R.C4422id.llDialog);
        this.tvVersion = (TextView) findViewById(C4417R.C4422id.tvVersion);
        this.pmUpdataWebview = (PMWebview) findViewById(C4417R.C4422id.pmUpdataWebview);
        this.llUpdate = (LinearLayout) findViewById(C4417R.C4422id.llUpdate);
        this.tvRegister = (TextView) findViewById(C4417R.C4422id.tvRegister);
        this.tvUpdataQ = (TextView) findViewById(C4417R.C4422id.tvUpdataQ);
        this.llProgress = (LinearLayout) findViewById(C4417R.C4422id.llProgress);
        this.tvProgress = (TextView) findViewById(C4417R.C4422id.tvProgress);
        this.progressBar = (ProgressBar) findViewById(C4417R.C4422id.progress);
        this.tvTips = (TextView) findViewById(C4417R.C4422id.tvTips);
        this.tvNetworkLink = (TextView) findViewById(C4417R.C4422id.tvNetworkLink);
        this.ivClose = (ImageView) findViewById(C4417R.C4422id.ivClose);
        this.llBg = (LinearLayout) findViewById(C4417R.C4422id.llBg);
        this.tvIdentifyCard = (TextView) findViewById(C4417R.C4422id.tvIdentifyCard);
        this.apkModifySpb = (SmoothProgressBar) findViewById(C4417R.C4422id.spb_apk_modify_progress_bar);
        this.progressBar.setProgressDrawable(ContextCompat.getDrawable(getContext(), C4417R.C4421drawable.progress_bar_bg_new));
        this.tvUpdataQ.setBackgroundResource(C4417R.C4421drawable.btn_update_pressed_new);
        initWebview();
        showVersionView(this.version);
        showDownloadBefore(this.isUpdateQ);
        loadHtmlText(this.updateInfo);
        showWebsiteLink();
        this.ivClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.UpgradeDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (UpgradeDialog.this.updateListener != null) {
                    UpgradeDialog.this.updateListener.onCloseDialogClick();
                }
                UpgradeDialog.this.dismiss();
            }
        });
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
        this.tvRegister.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.UpgradeDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (UpgradeDialog.this.updateListener != null) {
                    UpgradeDialog.this.updateListener.onRegisterClick();
                }
            }
        });
        this.tvIdentifyCard.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.UpgradeDialog.3
            @Override // com.common.use.delayclick.HOnClickListener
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
        showCloseBtn(!z);
        this.tvUpdataQ.setText("立即更新");
        this.tvUpdataQ.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.UpgradeDialog.4
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                if (UpgradeDialog.this.showRegister) {
                    UpgradeDialog.this.showCloseBtn(true);
                }
                if (UpgradeDialog.this.updateListener != null) {
                    UpgradeDialog.this.updateListener.onUpdateDownloadClick();
                }
            }
        });
    }

    private void showDownloading() {
        showUpdateBtn(false);
        showProgress(true);
        showCloseBtn(false);
    }

    private void showDownLoadComplete() {
        showUpdateBtn(true);
        showProgress(false);
        this.tvUpdataQ.setText("立即安装");
        this.tvUpdataQ.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.dialog.view.UpgradeDialog.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (UpgradeDialog.this.updateListener != null) {
                    UpgradeDialog.this.updateListener.onUpdateCompleteClick();
                    UpgradeDialog.this.ivClose.setVisibility(8);
                }
            }
        });
    }

    private void showDownLoadError(boolean z) {
        showDownloadBefore(z);
        this.tvUpdataQ.setText("点击重试");
    }

    private void showUpdateBtn(boolean z) {
        this.llUpdate.setVisibility(z ? 0 : 8);
    }

    private void showProgress(boolean z) {
        this.llProgress.setVisibility(z ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showCloseBtn(boolean z) {
        this.ivClose.setVisibility(z ? 0 : 8);
    }

    private void showApkModifyView() {
        this.llProgress.setVisibility(0);
        this.progressBar.setVisibility(8);
        showUpdateBtn(false);
        showCloseBtn(false);
        this.tvProgress.setText("正在安装应用，请稍等");
        this.apkModifySpb.setVisibility(0);
    }

    private void showWebsiteLink() {
        this.tvNetworkLink.setText(StringUtils.emptyString(this.h5DownUrl));
        this.tvNetworkLink.setVisibility(this.showRegister ? 0 : 8);
        this.tvNetworkLink.setOnClickListener(new HOnClickListener() { // from class: com.seven.movie.dialog.view.UpgradeDialog.6
            @Override // com.common.use.delayclick.HOnClickListener
            public void onMultiClick(View view) {
                WebViewUtils.startNoInvitationCodeWebViewActivity(UpgradeDialog.this.context, StringUtils.emptyString(UpgradeDialog.this.h5DownUrl), "官网地址错误");
            }
        });
    }

    private void showDownloadStatus(int i) {
        switch (i) {
            case 1:
                showDownloadBefore(this.isUpdateQ);
                return;
            case 2:
                showDownloading();
                return;
            case 3:
            case 5:
                showDownLoadComplete();
                showCloseBtn(!this.isUpdateQ);
                return;
            case 4:
                showDownLoadError(this.isUpdateQ);
                return;
            case 6:
                showApkModifyView();
                return;
            default:
                return;
        }
    }

    public void initWebview() {
        WebSettings settings = this.pmUpdataWebview.getSettings();
        settings.setUseWideViewPort(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(false);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setCacheMode(1);
        this.pmUpdataWebview.setLayerType(1, null);
        this.pmUpdataWebview.setScrollBarStyle(0);
        this.pmUpdataWebview.setVerticalScrollBarEnabled(true);
        this.pmUpdataWebview.setHorizontalScrollBarEnabled(false);
        this.pmUpdataWebview.setWebViewClient(new WebViewClient() { // from class: com.seven.movie.dialog.view.UpgradeDialog.7
            @Override // android.webkit.WebViewClient
            public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
                super.doUpdateVisitedHistory(webView, str, z);
            }

            @Override // android.webkit.WebViewClient
            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (str.startsWith("weixin://wap/pay?")) {
                    if (PayIsInstallUtils.isWeixinAvilible(UpgradeDialog.this.context)) {
                        PayIsInstallUtils.weixinPay(AppManager.getAppManager().getTopActivity(), str);
                    } else {
                        ToastUtils.showShort("未安装微信客户端");
                    }
                    return true;
                } else if (str.startsWith("alipays://platformapi/startApp")) {
                    if (PayIsInstallUtils.checkAliPayInstalled(UpgradeDialog.this.context)) {
                        PayIsInstallUtils.aliPay(AppManager.getAppManager().getTopActivity(), str);
                    } else {
                        ToastUtils.showShort("未安装支付宝客户端");
                    }
                    return true;
                } else if (!str.startsWith("http") && !str.startsWith("https")) {
                    return super.shouldOverrideUrlLoading(webView, str);
                } else {
                    WebViewUtils.startWebViewActivity(UpgradeDialog.this.getContext(), StringUtils.emptyString(str), "链接地址错误");
                    return true;
                }
            }
        });
    }

    public void loadHtmlText(String str) {
        String emptyString = StringUtils.emptyString(str);
        if (emptyString.startsWith("http") || emptyString.startsWith("https")) {
            this.pmUpdataWebview.loadUrl(emptyString);
        } else {
            this.pmUpdataWebview.loadDataWithBaseURL(null, emptyString.replace("\r\n", ""), "text/html", "UTF-8", null);
        }
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeViewCallback
    public boolean isViewShowing() {
        return isShowing();
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeViewCallback
    public void onProgress(int i) {
        ProgressBar progressBar = this.progressBar;
        if (progressBar != null && this.tvProgress != null) {
            progressBar.setProgress(i);
            TextView textView = this.tvProgress;
            textView.setText("下载中" + i + "%");
        }
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeViewCallback
    public void showUpgradeViewStatus(int i) {
        showDownloadStatus(i);
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeViewCallback
    public void showView() {
        show();
    }

    @Override // com.seven.movie.commonservice.update.service.UpgradeViewCallback
    public void dismissView() {
        dismiss();
    }

    public void setShowRegister(boolean z) {
        this.showRegister = z;
    }
}
