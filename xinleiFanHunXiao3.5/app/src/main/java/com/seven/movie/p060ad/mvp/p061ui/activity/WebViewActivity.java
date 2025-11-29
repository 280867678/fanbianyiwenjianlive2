package com.seven.movie.p060ad.mvp.p061ui.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.common.use.util.AppUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.p047di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.api.ApiConstant;
import com.seven.movie.p060ad.C3673R;
import com.wang.avi.AVLoadingIndicatorView;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.seven.movie.ad.mvp.ui.activity.WebViewActivity */
/* loaded from: classes8.dex */
public class WebViewActivity extends HLWBaseActivity {
    private static final String TAG = "WebViewActivity";
    AVLoadingIndicatorView avi;
    @BindView(2131427705)
    LinearLayout llShare;
    LoadingDialog mLoadingDialog;
    private Map<String, String> parameterMap;
    @BindView(2131427803)
    ProgressBar pbWebview;
    private String web_url;
    @BindView(2131428166)
    PMWebview webview;

    @Override // com.jess.arms.base.delegate.IActivity
    public void setupActivityComponent(@NonNull AppComponent appComponent) {
    }

    public static void startWebViewActivity(Context context, String str, HashMap<String, String> hashMap) {
        if (!TextUtils.isEmpty(str)) {
            if (hashMap == null) {
                hashMap = new HashMap<>();
            }
            Intent intent = new Intent(context, WebViewActivity.class);
            intent.putExtra(ApiConstant.WEB_URL, str);
            intent.putExtra(ApiConstant.PARAMETER_MAP, hashMap);
            context.startActivity(intent);
        }
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected int getLayoutId() {
        return C3673R.C3680layout.activity_web_view;
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(AppUtils.getAppName());
    }

    @Override // com.seven.movie.common.base.HLWBaseActivity
    public void initWidget() {
        super.initWidget();
        ButterKnife.bind(this);
        this.mLoadingDialog = new LoadingDialog(this);
        this.mLoadingDialog.showDialog();
        this.web_url = getIntent().getStringExtra(ApiConstant.WEB_URL).trim();
        this.parameterMap = (Map) getIntent().getSerializableExtra(ApiConstant.PARAMETER_MAP);
        WebSettings settings = this.webview.getSettings();
        settings.setUseWideViewPort(true);
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setAllowFileAccess(true);
        this.webview.getSettings().setAppCacheEnabled(true);
        this.webview.getSettings().setPluginState(WebSettings.PluginState.ON);
        this.webview.setWebViewClient(new WebViewClient());
        this.webview.setDownloadListener(new DownloadListener() { // from class: com.seven.movie.ad.mvp.ui.activity.WebViewActivity.1
            @Override // android.webkit.DownloadListener
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                WebViewActivity.this.openSysWebView(str);
            }
        });
        this.webview.setWebChromeClient(new WebChromeClient() { // from class: com.seven.movie.ad.mvp.ui.activity.WebViewActivity.2
            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                if (str.startsWith("https://") || str.startsWith("http://")) {
                    str = AppUtils.getAppName();
                }
                ((HLWBaseActivity) WebViewActivity.this).mTitleBarView.updateTitle(str);
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedIcon(WebView webView, Bitmap bitmap) {
                super.onReceivedIcon(webView, bitmap);
            }

            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                WebViewActivity.this.pbWebview.setVisibility(8);
                WebViewActivity.this.pbWebview.setProgress(i);
                if (i == 100) {
                    WebViewActivity.this.mLoadingDialog.hiddenDialog();
                    WebViewActivity.this.pbWebview.setVisibility(8);
                }
            }
        });
        this.webview.setWebViewClient(new WebViewClient() { // from class: com.seven.movie.ad.mvp.ui.activity.WebViewActivity.3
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
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
        this.webview.setOnLongClickListener(new View$OnLongClickListenerC37114());
        loadUrl();
    }

    /* renamed from: com.seven.movie.ad.mvp.ui.activity.WebViewActivity$4 */
    /* loaded from: classes8.dex */
    class View$OnLongClickListenerC37114 implements View.OnLongClickListener {
        View$OnLongClickListenerC37114() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            final WebView.HitTestResult hitTestResult = WebViewActivity.this.webview.getHitTestResult();
            if (hitTestResult.getType() != 5 && hitTestResult.getType() != 8) {
                return false;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(WebViewActivity.this);
            builder.setTitle("提示");
            builder.setMessage("保存图片到本地");
            builder.setPositiveButton("确认", new DialogInterface.OnClickListener() { // from class: com.seven.movie.ad.mvp.ui.activity.WebViewActivity.4.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    final String extra = hitTestResult.getExtra();
                    new Thread(new Runnable() { // from class: com.seven.movie.ad.mvp.ui.activity.WebViewActivity.4.1.1
                        @Override // java.lang.Runnable
                        public void run() {
                            BitmapUtil.url2bitmap(WebViewActivity.this, extra);
                        }
                    }).start();
                }
            });
            builder.setNegativeButton("取消", new DialogInterface.OnClickListener() { // from class: com.seven.movie.ad.mvp.ui.activity.WebViewActivity.4.2
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                }
            });
            builder.create().show();
            return true;
        }
    }

    public Uri buildURI(String str, Map<String, String> map) {
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                buildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
        }
        return buildUpon.build();
    }

    private void loadUrl() {
        this.web_url = buildURI(this.web_url, this.parameterMap).toString();
        Log.i(TAG, "webUrl---->" + this.web_url);
        if (DeviceUtils.hasInternet(this)) {
            this.webview.loadUrl(this.web_url);
        } else {
            ToastUtils.showShort("没有网络");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openSysWebView(String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.seven.movie.common.base.HLWBaseActivity, com.jess.arms.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        PMWebview pMWebview = this.webview;
        if (pMWebview != null) {
            pMWebview.destroy();
        }
        super.onDestroy();
    }
}
