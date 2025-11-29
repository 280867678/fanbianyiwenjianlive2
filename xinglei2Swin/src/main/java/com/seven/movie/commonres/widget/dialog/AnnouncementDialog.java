package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.View.OnClickListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebSettings.PluginState;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.R$id;
import com.seven.movie.commonres.R$layout;
import com.seven.movie.commonres.R$style;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.HashMap;

public class AnnouncementDialog extends Dialog {
    private boolean isOutLink;
    private ImageView mClose;
    private Context mContext;
    private OnClickListener mOnClickListener;
    private ImageView mTvShadow;
    private String url;
    private PMWebview webview;

    public AnnouncementDialog(@NonNull Context context, boolean z) {
        super(context, R$style.Dialog_base);
        this.isOutLink = z;
        this.mContext = context;
    }

    public void setCloseOnClickListener(OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R$layout.dialog_announcement);
        getWindow().setWindowAnimations(R$style.dialogWindowAnim);
        initView();
    }

    public void initView() {
        this.mClose = (ImageView) findViewById(R$id.iv_close);
        this.webview = (PMWebview) findViewById(R$id.wv_notice);
        this.mTvShadow = (ImageView) findViewById(R$id.iv_shadow);
        this.mTvShadow.setVisibility(8);
        initWebview();
        if (!TextUtils.isEmpty(this.url)) {
            this.webview.loadUrl(this.url);
        }
        this.mClose.setOnClickListener(new -$$Lambda$AnnouncementDialog$AyfYT2e0_TPht62Syt-oqBY_Fuk());
    }

    public /* synthetic */ void lambda$initView$0$AnnouncementDialog(View view) {
        OnClickListener onClickListener = this.mOnClickListener;
        if (onClickListener != null) {
            onClickListener.onClick(view);
        }
        dismiss();
    }

    public void initWebview() {
        WebSettings settings = this.webview.getSettings();
        settings.setUseWideViewPort(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        settings.setAppCacheEnabled(false);
        settings.setPluginState(PluginState.ON);
        settings.setCacheMode(1);
        this.webview.setLayerType(1, null);
        this.webview.setScrollBarStyle(0);
        this.webview.setVerticalScrollBarEnabled(true);
        this.webview.setHorizontalScrollBarEnabled(false);
        this.webview.setWebViewClient(new WebViewClient() {
            public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
                super.doUpdateVisitedHistory(webView, str, z);
            }

            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }

            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (!str.startsWith("http")) {
                    if (!str.startsWith("https")) {
                        return super.shouldOverrideUrlLoading(webView, str);
                    }
                }
                if (AnnouncementDialog.this.isOutLink != null) {
                    WebViewUtils.startWebViewActivity(AnnouncementDialog.this.getContext(), StringUtils.emptyString(str), "链接地址错误");
                } else {
                    webView = new Bundle();
                    webView.putString(ApiConstant.WEB_URL, str);
                    webView.putSerializable(ApiConstant.PARAMETER_MAP, new HashMap());
                    Utils.navigation(AnnouncementDialog.this.mContext, RouterHub.SHARE_NORMAL_ACTIVITY_WEB, webView);
                }
                return true;
            }
        });
    }

    public void setUrl(String str) {
        this.url = str;
        if (this.webview != null && !TextUtils.isEmpty(str)) {
            this.webview.loadUrl(str);
        }
    }
}
