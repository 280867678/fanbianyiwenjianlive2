package com.seven.movie.ad.mvp.ui.activity;

import android.content.Context;
import android.content.DialogInterface;
import android.content.DialogInterface.OnClickListener;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.View.OnLongClickListener;
import android.webkit.DownloadListener;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebSettings.PluginState;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog.Builder;
import butterknife.BindView;
import butterknife.ButterKnife;
import com.common.use.util.AppUtils;
import com.common.use.util.ToastUtils;
import com.jess.arms.di.component.AppComponent;
import com.jess.arms.utils.DeviceUtils;
import com.seven.movie.ad.R$layout;
import com.seven.movie.common.base.HLWBaseActivity;
import com.seven.movie.commonres.utils.BitmapUtil;
import com.seven.movie.commonres.widget.PMWebview;
import com.seven.movie.commonres.widget.dialog.LoadingDialog;
import com.seven.movie.commonservice.api.ApiConstant;
import com.wang.avi.AVLoadingIndicatorView;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;

public class WebViewActivity extends HLWBaseActivity {
    private static final String TAG = "WebViewActivity";
    AVLoadingIndicatorView avi;
    @BindView(2131427701)
    LinearLayout llShare;
    LoadingDialog mLoadingDialog;
    private Map<String, String> parameterMap;
    @BindView(2131427799)
    ProgressBar pbWebview;
    private String web_url;
    @BindView(2131428160)
    PMWebview webview;

    public void setupActivityComponent(@NonNull AppComponent appComponent) {
    }

    public static void startWebViewActivity(Context context, String str, HashMap<String, String> hashMap) {
        if (!TextUtils.isEmpty(str)) {
            if (hashMap == null) {
                hashMap = new HashMap();
            }
            Intent intent = new Intent(context, WebViewActivity.class);
            intent.putExtra(ApiConstant.WEB_URL, str);
            intent.putExtra(ApiConstant.PARAMETER_MAP, hashMap);
            context.startActivity(intent);
        }
    }

    protected int getLayoutId() {
        return R$layout.activity_web_view;
    }

    protected void initTitleBarView() {
        this.mTitleBarView.hasBackAndTitle(AppUtils.getAppName());
    }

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
        this.webview.getSettings().setPluginState(PluginState.ON);
        this.webview.setWebViewClient(new WebViewClient());
        this.webview.setDownloadListener(new DownloadListener() {
            public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                WebViewActivity.this.openSysWebView(str);
            }
        });
        this.webview.setWebChromeClient(new WebChromeClient() {
            public void onReceivedTitle(WebView webView, String str) {
                super.onReceivedTitle(webView, str);
                if (!(str.startsWith("https://") == null && str.startsWith("http://") == null)) {
                    str = AppUtils.getAppName();
                }
                WebViewActivity.this.mTitleBarView.updateTitle(str);
            }

            public void onReceivedIcon(WebView webView, Bitmap bitmap) {
                super.onReceivedIcon(webView, bitmap);
            }

            public void onProgressChanged(WebView webView, int i) {
                WebViewActivity.this.pbWebview.setVisibility(8);
                WebViewActivity.this.pbWebview.setProgress(i);
                if (i == 100) {
                    WebViewActivity.this.mLoadingDialog.hiddenDialog();
                    WebViewActivity.this.pbWebview.setVisibility(8);
                }
            }
        });
        this.webview.setWebViewClient(new WebViewClient() {
            public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
                super.doUpdateVisitedHistory(webView, str, z);
            }

            public void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                sslErrorHandler.proceed();
            }

            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
        this.webview.setOnLongClickListener(new OnLongClickListener() {
            public boolean onLongClick(View view) {
                view = WebViewActivity.this.webview.getHitTestResult();
                if (view.getType() != 5) {
                    if (view.getType() != 8) {
                        return null;
                    }
                }
                Builder builder = new Builder(WebViewActivity.this);
                builder.setTitle("提示");
                builder.setMessage("保存图片到本地");
                builder.setPositiveButton("确认", new OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                        dialogInterface = view.getExtra();
                        new Thread(new Runnable() {
                            public void run() {
                                BitmapUtil.url2bitmap(WebViewActivity.this, dialogInterface);
                            }
                        }).start();
                    }
                });
                builder.setNegativeButton("取消", new OnClickListener() {
                    public void onClick(DialogInterface dialogInterface, int i) {
                    }
                });
                builder.create().show();
                return true;
            }
        });
        loadUrl();
    }

    public Uri buildURI(String str, Map<String, String> map) {
        str = Uri.parse(str).buildUpon();
        if (map != null) {
            map = map.entrySet().iterator();
            while (map.hasNext()) {
                Entry entry = (Entry) map.next();
                str.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return str.build();
    }

    private void loadUrl() {
        this.web_url = buildURI(this.web_url, this.parameterMap).toString();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("webUrl---->");
        stringBuilder.append(this.web_url);
        Log.i(TAG, stringBuilder.toString());
        if (DeviceUtils.hasInternet(this)) {
            this.webview.loadUrl(this.web_url);
        } else {
            ToastUtils.showShort("没有网络");
        }
    }

    private void openSysWebView(String str) {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        startActivity(intent);
    }

    protected void onDestroy() {
        WebView webView = this.webview;
        if (webView != null) {
            webView.destroy();
        }
        super.onDestroy();
    }
}
