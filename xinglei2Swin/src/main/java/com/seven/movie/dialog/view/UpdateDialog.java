package com.seven.movie.dialog.view;

import android.app.Dialog;
import android.content.Context;
import android.net.http.SslError;
import android.os.Bundle;
import android.os.Environment;
import android.view.View;
import android.view.View.OnClickListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebSettings.PluginState;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.common.use.util.StringUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.integration.AppManager;
import com.seven.movie.commonres.R$string;
import com.seven.movie.commonres.utils.FileUtil;
import com.seven.movie.commonres.utils.PayIsInstallUtils;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonservice.cache.session.SessionManager;
import com.seven.movie.commonservice.dialog.service.OnUpdateListener;
import com.seven.movie.dialog.R;
import java.io.File;

public class UpdateDialog extends Dialog {
    private static final int downloadBefore = 1;
    private static final int downloadComplete = 3;
    private static final int downloadError = 4;
    private static final int downloading = 2;
    private Context context;
    private String downloadUrl;
    private String h5DownUrl;
    private boolean isUpdateQ;
    private ImageView ivClose;
    private String link;
    private LinearLayout llBg;
    private LinearLayout llDialog;
    private LinearLayout llProgress;
    private LinearLayout llUpdate;
    private PMWebview pmUpdataWebview;
    private ProgressBar progress;
    private boolean showRegister;
    private TextView tvIdentifyCard;
    private TextView tvNetworkLink;
    private TextView tvProgress;
    private TextView tvRegister;
    private TextView tvTips;
    private TextView tvUpdataQ;
    private TextView tvVersion;
    private String updateInfo;
    private OnUpdateListener updateListener;
    private String version;

    public UpdateDialog(Context context, boolean z, String str, String str2, String str3, String str4, OnUpdateListener onUpdateListener) {
        super(context, R.style.Dialog_base);
        this.showRegister = true;
        this.context = context;
        this.isUpdateQ = z;
        this.link = str;
        this.h5DownUrl = str2;
        this.version = str3;
        this.updateInfo = str4;
        this.updateListener = onUpdateListener;
    }

    public UpdateDialog(Context context, boolean z, String str, String str2, String str3, String str4, String str5, boolean z2, OnUpdateListener onUpdateListener) {
        this(context, z, str, str2, str3, str4, onUpdateListener);
        this.downloadUrl = str5;
        this.showRegister = z2;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.m_upgrade);
        getWindow().setWindowAnimations(R.style.dialogWindowAnim);
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        initView();
        deleteDir();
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
        this.progress = (ProgressBar) findViewById(R.id.progress);
        this.tvTips = (TextView) findViewById(R.id.tvTips);
        this.tvNetworkLink = (TextView) findViewById(R.id.tvNetworkLink);
        this.ivClose = (ImageView) findViewById(R.id.ivClose);
        this.llBg = (LinearLayout) findViewById(R.id.llBg);
        this.tvIdentifyCard = (TextView) findViewById(R.id.tvIdentifyCard);
        this.progress.setProgressDrawable(ContextCompat.getDrawable(getContext(), R.drawable.progress_bar_bg_new));
        this.tvUpdataQ.setBackgroundResource(R.drawable.btn_update_pressed_new);
        initWebview();
        setVersion(this.version);
        showDownloadBefore(this.isUpdateQ);
        loadHtmlText(this.updateInfo);
        this.tvUpdataQ.setText("立即更新");
        this.ivClose.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (UpdateDialog.this.updateListener != null) {
                    UpdateDialog.this.updateListener.onCloseDialogClick();
                }
                UpdateDialog.this.dismiss();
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
        this.tvRegister.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (UpdateDialog.this.updateListener != null) {
                    UpdateDialog.this.updateListener.onRegisterClick();
                }
                UpdateDialog.this.dismiss();
            }
        });
        this.tvIdentifyCard.setOnClickListener(new UpdateDialog$3(this));
    }

    public void deleteDir() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(Environment.getExternalStorageDirectory().getAbsolutePath());
        stringBuilder.append(File.separator);
        stringBuilder.append(this.context.getResources().getString(R$string.apk_dir_name));
        FileUtil.deleteFile(stringBuilder.toString());
    }

    public void setVersion(String str) {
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
        this.tvUpdataQ.setOnClickListener(new UpdateDialog$4(this));
    }

    public void showDownloading() {
        showUpdateBtn(false);
        showProgress(true);
    }

    public void showDownLoadComplete() {
        showUpdateBtn(true);
        showProgress(false);
        this.tvUpdataQ.setText("立即安装");
        this.tvUpdataQ.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                if (UpdateDialog.this.updateListener != null) {
                    UpdateDialog.this.updateListener.onUpdateCompleteClick();
                    UpdateDialog.this.ivClose.setVisibility(8);
                }
            }
        });
    }

    public void showDownLoadError(boolean z) {
        showDownloadBefore(z);
        this.tvUpdataQ.setText("点击重试");
    }

    public void showUpdateBtn(boolean z) {
        this.llUpdate.setVisibility(z ? false : true);
    }

    public void showProgress(boolean z) {
        this.llProgress.setVisibility(z ? false : true);
    }

    public void showCloseBtn(boolean z) {
        int i = 0;
        this.ivClose.setVisibility(z ? false : true);
        this.tvNetworkLink.setText(StringUtils.emptyString(this.h5DownUrl));
        z = this.tvNetworkLink;
        if (!this.showRegister) {
            i = 8;
        }
        z.setVisibility(i);
        this.tvNetworkLink.setOnClickListener(new UpdateDialog$6(this));
    }

    public void setUpdataInfo() {
        this.pmUpdataWebview.loadUrl(this.updateInfo);
    }

    public void setProgress(int i) {
        ProgressBar progressBar = this.progress;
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

    public void showDownloadStatus(int i) {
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
        this.pmUpdataWebview.setWebViewClient(new WebViewClient() {
            public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
                super.doUpdateVisitedHistory(webView, str, z);
            }

            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }

            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (str.startsWith("weixin://wap/pay?")) {
                    if (PayIsInstallUtils.isWeixinAvilible(UpdateDialog.this.context) != null) {
                        PayIsInstallUtils.weixinPay(AppManager.getAppManager().getTopActivity(), str);
                    } else {
                        ToastUtils.showShort("未安装微信客户端");
                    }
                    return true;
                } else if (str.startsWith("alipays://platformapi/startApp")) {
                    if (PayIsInstallUtils.checkAliPayInstalled(UpdateDialog.this.context) != null) {
                        PayIsInstallUtils.aliPay(AppManager.getAppManager().getTopActivity(), str);
                    } else {
                        ToastUtils.showShort("未安装支付宝客户端");
                    }
                    return true;
                } else {
                    if (!str.startsWith("http")) {
                        if (!str.startsWith("https")) {
                            return super.shouldOverrideUrlLoading(webView, str);
                        }
                    }
                    WebViewUtils.startWebViewActivity(UpdateDialog.this.getContext(), StringUtils.emptyString(str), "链接地址错误");
                    return true;
                }
            }
        });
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
}
