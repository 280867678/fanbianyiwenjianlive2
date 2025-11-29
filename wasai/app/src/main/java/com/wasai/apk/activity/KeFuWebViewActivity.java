package com.wasai.apk.activity;

import android.app.DownloadManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.support.p036v7.app.AlertDialog;
import android.text.TextUtils;
import android.util.Log;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.JsResult;
import android.webkit.URLUtil;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ProgressBar;
import android.widget.Toast;
import com.wasai.apk.R;
import com.wasai.apk.base.AppManager;
import com.wasai.apk.base.BaseActivity;
import com.wasai.apk.base.BaseResponse;
import com.wasai.apk.bean.ServiceBean;
import com.wasai.apk.bean.ServiceNumBean;
import com.wasai.apk.p427b.ChatApi;
import com.wasai.apk.p429d.FloatingMessageManager;
import com.wasai.apk.p429d.IMHelper;
import com.wasai.apk.p429d.SharedPreferenceHelper;
import com.wasai.apk.p430e.JSAndroid;
import com.wasai.apk.p432g.AjaxCallback;
import com.wasai.apk.p436j.C6047k;
import com.wasai.apk.p436j.ParamUtil;
import com.wasai.apk.p436j.ToastUtil;
import com.zhy.p455a.p456a.OkHttpUtils;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes2.dex */
public class KeFuWebViewActivity extends BaseActivity {
    private ProgressBar mProgressBar;
    private WebView mWebView;
    private String saveQQ;
    private WebViewClient webViewClient = new WebViewClient() { // from class: com.wasai.apk.activity.KeFuWebViewActivity.2
        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            if (KeFuWebViewActivity.this.mProgressBar != null) {
                KeFuWebViewActivity.this.mProgressBar.setVisibility(8);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            if (KeFuWebViewActivity.this.mProgressBar != null) {
                KeFuWebViewActivity.this.mProgressBar.setVisibility(0);
            }
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return super.shouldOverrideUrlLoading(webView, str);
        }
    };
    private WebChromeClient webChromeClient = new WebChromeClient() { // from class: com.wasai.apk.activity.KeFuWebViewActivity.3
        @Override // android.webkit.WebChromeClient
        public boolean onJsAlert(WebView webView, String str, String str2, JsResult jsResult) {
            AlertDialog.C0541a aVar = new AlertDialog.C0541a(webView.getContext());
            aVar.m23335b(str2).m23338a("确定", (DialogInterface.OnClickListener) null);
            aVar.m23337a(false);
            aVar.m23336b().show();
            jsResult.confirm();
            return true;
        }

        @Override // android.webkit.WebChromeClient
        public void onReceivedTitle(WebView webView, String str) {
            super.onReceivedTitle(webView, str);
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            if (KeFuWebViewActivity.this.mProgressBar != null) {
                KeFuWebViewActivity.this.mProgressBar.setProgress(i);
            }
        }
    };

    @Override // com.wasai.apk.base.BaseActivity
    protected View getContentView() {
        return inflate(R.layout.activity_kefu_web_view_layout);
    }

    private void initView() {
        this.mWebView = (WebView) findViewById(R.id.content_wb);
        this.mProgressBar = (ProgressBar) findViewById(R.id.progressbar);
        registerForContextMenu(this.mWebView);
    }

    @Override // com.wasai.apk.base.BaseActivity
    protected void onContentAdded() {
        needHeader(true);
        setTitle("客服");
        getAllConversations();
        this.saveQQ = SharedPreferenceHelper.m4325h(getApplicationContext());
        if (TextUtils.isEmpty(this.saveQQ)) {
            startActivity(new Intent(this, ServiceMsgActivity.class));
            finish();
        }
        initView();
        this.mWebView.addJavascriptInterface(new JSAndroid(this), "Android");
        this.mWebView.setWebChromeClient(this.webChromeClient);
        this.mWebView.setWebViewClient(this.webViewClient);
        if (Build.VERSION.SDK_INT >= 26) {
            this.mWebView.getSettings().setSafeBrowsingEnabled(false);
        }
        WebSettings settings = this.mWebView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(-1);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setMixedContentMode(0);
        this.mWebView.loadUrl(this.saveQQ);
        getQQNumber();
    }

    private void getQQNumber() {
        C6047k.m3851a(" -------------服务 getQQNumber");
        HashMap hashMap = new HashMap();
        hashMap.put("userId", Integer.valueOf(AppManager.m4489h().m4491f().t_id));
        OkHttpUtils.m387e().m380a(ChatApi.f21848bQ).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new AjaxCallback<BaseResponse<ServiceNumBean>>() { // from class: com.wasai.apk.activity.KeFuWebViewActivity.1
            /* renamed from: a */
            public void onResponse(BaseResponse<ServiceNumBean> baseResponse, int i) {
                if (baseResponse != null && baseResponse.m_istatus == 1 && !TextUtils.isEmpty(baseResponse.m_object.t_service_qq)) {
                    String str = baseResponse.m_object.t_service_qq;
                    C6047k.m3851a("QQ客服: " + str);
                    String h = SharedPreferenceHelper.m4325h(KeFuWebViewActivity.this.getApplicationContext());
                    if (!TextUtils.isEmpty(str) && !h.equals(str)) {
                        SharedPreferenceHelper.m4328f(KeFuWebViewActivity.this.getApplicationContext(), str);
                    }
                }
            }
        });
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (!this.mWebView.canGoBack() || i != 4) {
            return super.onKeyDown(i, keyEvent);
        }
        this.mWebView.goBack();
        return true;
    }

    @JavascriptInterface
    public void getClient(String str) {
        Log.i("ansen", "html调用客户端:" + str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.wasai.apk.base.BaseActivity, android.support.p025v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        WebView webView = this.mWebView;
        if (webView != null) {
            webView.destroy();
            this.mWebView = null;
        }
        if (this.webChromeClient != null) {
            this.webChromeClient = null;
        }
        if (this.webViewClient != null) {
            this.webViewClient = null;
        }
    }

    @Override // android.app.Activity, android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        super.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        final WebView.HitTestResult hitTestResult = this.mWebView.getHitTestResult();
        if (hitTestResult.getType() == 5 || hitTestResult.getType() == 8) {
            contextMenu.setHeaderTitle("网页中下载图片");
            contextMenu.add(0, 1, 0, "点击保存").setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.wasai.apk.activity.KeFuWebViewActivity.4
                @Override // android.view.MenuItem.OnMenuItemClickListener
                public boolean onMenuItemClick(MenuItem menuItem) {
                    String extra = hitTestResult.getExtra();
                    if (URLUtil.isValidUrl(extra)) {
                        DownloadManager.Request request = new DownloadManager.Request(Uri.parse(extra));
                        request.allowScanningByMediaScanner();
                        request.setDestinationInExternalFilesDir(KeFuWebViewActivity.this, Environment.DIRECTORY_DCIM, "/a.png");
                        ((DownloadManager) KeFuWebViewActivity.this.getSystemService("download")).enqueue(request);
                        Toast.makeText(KeFuWebViewActivity.this, "下载成功", 1).show();
                        return false;
                    }
                    Toast.makeText(KeFuWebViewActivity.this, "下载失败", 1).show();
                    return false;
                }
            });
        }
    }

    private void getAllConversations() {
        HashMap hashMap = new HashMap();
        hashMap.put("userId", String.valueOf(AppManager.m4489h().m4491f().t_id));
        hashMap.put("page", String.valueOf(1));
        OkHttpUtils.m387e().m380a(ChatApi.f21849bR).m377a("param", ParamUtil.m3839a(hashMap)).m378a().m350b(new C50255());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.wasai.apk.activity.KeFuWebViewActivity$5 */
    /* loaded from: classes2.dex */
    public class C50255 extends AjaxCallback<BaseResponse<List<ServiceBean>>> {
        C50255() {
        }

        /* renamed from: a */
        public void onResponse(BaseResponse<List<ServiceBean>> baseResponse, int i) {
            if (baseResponse == null || baseResponse.m_istatus != 1) {
                ToastUtil.m3822a(KeFuWebViewActivity.this, (int) R.string.system_error);
            } else if (baseResponse.m_object != null) {
                final List<ServiceBean> list = baseResponse.m_object;
                KeFuWebViewActivity.this.runOnUiThread(new Runnable() { // from class: com.wasai.apk.activity.KeFuWebViewActivity.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (list.size() >= 1) {
                            KeFuWebViewActivity.this.setRightText(R.string.tab_service);
                            KeFuWebViewActivity.this.mRightTv.setTextColor(KeFuWebViewActivity.this.getResources().getColor(R.color.main));
                            KeFuWebViewActivity.this.mRightTv.setOnClickListener(new View.OnClickListener() { // from class: com.wasai.apk.activity.KeFuWebViewActivity.5.1.1
                                @Override // android.view.View.OnClickListener
                                public void onClick(View view) {
                                    int parseInt;
                                    if (list.size() != 1 || list.get(0) == null) {
                                        KeFuWebViewActivity.this.startActivity(new Intent(KeFuWebViewActivity.this, ServiceMsgActivity.class));
                                        KeFuWebViewActivity.this.finish();
                                        return;
                                    }
                                    String valueOf = String.valueOf(((ServiceBean) list.get(0)).t_id);
                                    if (!TextUtils.isEmpty(valueOf) && TextUtils.isDigitsOnly(valueOf) && (parseInt = Integer.parseInt(valueOf)) > 0) {
                                        String str = ((ServiceBean) list.get(0)).nickName;
                                        if (TextUtils.isEmpty(str) || str.contains("null")) {
                                            str = "在线客服";
                                        }
                                        IMHelper.m4421a(KeFuWebViewActivity.this.mContext, str, parseInt, true);
                                        FloatingMessageManager.m4437a(valueOf);
                                    }
                                }
                            });
                        }
                    }
                });
            }
        }
    }
}
