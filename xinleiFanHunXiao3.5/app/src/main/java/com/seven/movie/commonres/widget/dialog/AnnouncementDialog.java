package com.seven.movie.commonres.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.net.http.SslError;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.SslErrorHandler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.common.use.util.StringUtils;
import com.seven.movie.commonres.C4053R;
import com.seven.movie.commonres.utils.WebViewUtils;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonsdk.core.RouterHub;
import com.seven.movie.commonsdk.utils.Utils;
import com.seven.movie.commonservice.api.ApiConstant;
import java.util.HashMap;

/* loaded from: classes10.dex */
public class AnnouncementDialog extends Dialog {
    private boolean isOutLink;
    private ImageView mClose;
    private Context mContext;
    private View.OnClickListener mOnClickListener;
    private ImageView mTvShadow;
    private String url;
    private PMWebview webview;

    public AnnouncementDialog(@NonNull Context context, boolean z) {
        super(context, C4053R.C4061style.Dialog_base);
        this.isOutLink = z;
        this.mContext = context;
    }

    public void setCloseOnClickListener(View.OnClickListener onClickListener) {
        this.mOnClickListener = onClickListener;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C4053R.C4060layout.dialog_announcement);
        getWindow().setWindowAnimations(C4053R.C4061style.dialogWindowAnim);
        initView();
    }

    public void initView() {
        this.mClose = (ImageView) findViewById(C4053R.C4058id.iv_close);
        this.webview = (PMWebview) findViewById(C4053R.C4058id.wv_notice);
        this.mTvShadow = (ImageView) findViewById(C4053R.C4058id.iv_shadow);
        this.mTvShadow.setVisibility(8);
        initWebview();
        if (!TextUtils.isEmpty(this.url)) {
            this.webview.loadUrl(this.url);
        }
        this.mClose.setOnClickListener(new View.OnClickListener() { // from class: com.seven.movie.commonres.widget.dialog.-$$Lambda$AnnouncementDialog$AyfYT2e0_TPht62Syt-oqBY_Fuk
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AnnouncementDialog.this.lambda$initView$0$AnnouncementDialog(view);
            }
        });
    }

    public /* synthetic */ void lambda$initView$0$AnnouncementDialog(View view) {
        View.OnClickListener onClickListener = this.mOnClickListener;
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
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setCacheMode(1);
        this.webview.setLayerType(1, null);
        this.webview.setScrollBarStyle(0);
        this.webview.setVerticalScrollBarEnabled(true);
        this.webview.setHorizontalScrollBarEnabled(false);
        this.webview.setWebViewClient(new WebViewClient() { // from class: com.seven.movie.commonres.widget.dialog.AnnouncementDialog.1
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
                if (!str.startsWith("http") && !str.startsWith("https")) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                if (AnnouncementDialog.this.isOutLink) {
                    WebViewUtils.startWebViewActivity(AnnouncementDialog.this.getContext(), StringUtils.emptyString(str), "链接地址错误");
                    return true;
                }
                Bundle bundle = new Bundle();
                bundle.putString(ApiConstant.WEB_URL, str);
                bundle.putSerializable(ApiConstant.PARAMETER_MAP, new HashMap());
                Utils.navigation(AnnouncementDialog.this.mContext, RouterHub.SHARE_NORMAL_ACTIVITY_WEB, bundle);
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
