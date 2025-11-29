package com.one.tomato.mvp.base.view;

import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.iceteck.silicompressorr.FileUtils;
import com.one.tomato.entity.HtmlConfig;
import com.one.tomato.mvp.base.presenter.MvpBasePresenter;
import com.one.tomato.utils.JavaAndJsMethod;
import java.io.Serializable;
import kotlin.TypeCastException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseHtmlActivity.kt */
public class BaseHtmlActivity extends MvpBaseActivity<IBaseView, MvpBasePresenter<IBaseView>> {
    private final int FILE_CHOOSER_RESULT_CODE = 1;
    private final int FILE_CHOOSER_RESULT_CODE_FOR_ANDROID_5 = 2;
    protected HtmlConfig htmlConfig;
    protected JavaAndJsMethod javaAndJsMethod;
    private ValueCallback<Uri> mUploadMessage;
    private ValueCallback<Uri[]> mUploadMessageForAndroid5;
    private final WebChromeClient webChromeClient = new BaseHtmlActivity$webChromeClient$1(this);
    private final WebViewClient webViewClient = new BaseHtmlActivity$webViewClient$1(this);

    static {
        new Companion(null);
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public int createLayoutView() {
        return 0;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public MvpBasePresenter<IBaseView> createPresenter() {
        return null;
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initData() {
    }

    @Override // com.one.tomato.mvp.base.view.MvpBaseActivity
    public void initView() {
    }

    @Override // android.support.p002v4.app.FragmentActivity
    public void onBackPressed() {
    }

    public void webViewPageFinished() {
    }

    public void webViewPageStarted() {
    }

    /* compiled from: BaseHtmlActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* access modifiers changed from: protected */
    public final HtmlConfig getHtmlConfig() {
        HtmlConfig htmlConfig2 = this.htmlConfig;
        if (htmlConfig2 != null) {
            return htmlConfig2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("htmlConfig");
        throw null;
    }

    /* access modifiers changed from: protected */
    public final void setHtmlConfig(HtmlConfig htmlConfig2) {
        Intrinsics.checkParameterIsNotNull(htmlConfig2, "<set-?>");
        this.htmlConfig = htmlConfig2;
    }

    /* access modifiers changed from: protected */
    @Override // android.support.p002v4.app.ComponentActivity, com.one.tomato.mvp.base.view.MvpBaseActivity, com.trello.rxlifecycle2.components.support.RxAppCompatActivity, android.support.p005v7.app.AppCompatActivity, android.support.p002v4.app.FragmentActivity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
    }

    /* access modifiers changed from: protected */
    public void initWebView(WebView webView) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        WebSettings settings = webView.getSettings();
        settings.setAllowFileAccess(true);
        settings.setBuiltInZoomControls(true);
        settings.setSupportZoom(true);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
        settings.setJavaScriptEnabled(true);
        settings.setCacheMode(2);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        settings.setBlockNetworkImage(false);
        settings.setGeolocationEnabled(true);
        settings.setDomStorageEnabled(true);
        this.javaAndJsMethod = new JavaAndJsMethod(this, webView);
        JavaAndJsMethod javaAndJsMethod2 = this.javaAndJsMethod;
        if (javaAndJsMethod2 != null) {
            webView.addJavascriptInterface(javaAndJsMethod2, "Android");
            webView.setWebChromeClient(this.webChromeClient);
            webView.setWebViewClient(this.webViewClient);
            if (Build.VERSION.SDK_INT >= 21) {
                settings.setMixedContentMode(0);
            }
            if (Build.VERSION.SDK_INT >= 11) {
                settings.setDisplayZoomControls(false);
            }
            webView.setDownloadListener(new BaseHtmlActivity$initWebView$1(this));
            return;
        }
        Intrinsics.throwUninitializedPropertyAccessException("javaAndJsMethod");
        throw null;
    }

    /* access modifiers changed from: protected */
    public void loadUrl(WebView webView) {
        Intrinsics.checkParameterIsNotNull(webView, "webView");
        Serializable serializableExtra = getIntent().getSerializableExtra("html_config");
        if (serializableExtra != null) {
            this.htmlConfig = (HtmlConfig) serializableExtra;
            HtmlConfig htmlConfig2 = this.htmlConfig;
            if (htmlConfig2 != null) {
                webView.loadUrl(htmlConfig2.getUrl());
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("htmlConfig");
                throw null;
            }
        } else {
            throw new TypeCastException("null cannot be cast to non-null type com.one.tomato.entity.HtmlConfig");
        }
    }

    /* access modifiers changed from: protected */
    public final WebChromeClient getWebChromeClient() {
        return this.webChromeClient;
    }

    /* access modifiers changed from: protected */
    public final WebViewClient getWebViewClient() {
        return this.webViewClient;
    }

    /* access modifiers changed from: protected */
    public final void openFileChooseImpleForAndroid(ValueCallback<Uri[]> valueCallback) {
        Intrinsics.checkParameterIsNotNull(valueCallback, "filePathCallback");
        this.mUploadMessageForAndroid5 = valueCallback;
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.addCategory("android.intent.category.OPENABLE");
        intent.setType(FileUtils.MIME_TYPE_IMAGE);
        Intent intent2 = new Intent("android.intent.action.CHOOSER");
        intent2.putExtra("android.intent.extra.INTENT", intent);
        intent2.putExtra("android.intent.extra.TITLE", "Image Chooser");
        startActivityForResult(intent2, this.FILE_CHOOSER_RESULT_CODE_FOR_ANDROID_5);
    }

    @Override // android.support.p002v4.app.FragmentActivity
    public void onActivityResult(int i, int i2, Intent intent) {
        ValueCallback<Uri[]> valueCallback;
        Uri data = (intent == null || i2 != -1) ? null : intent.getData();
        if (i == this.FILE_CHOOSER_RESULT_CODE) {
            ValueCallback<Uri> valueCallback2 = this.mUploadMessage;
            if (valueCallback2 != null) {
                if (valueCallback2 != null) {
                    valueCallback2.onReceiveValue(data);
                }
                this.mUploadMessage = null;
            }
        } else if (i == this.FILE_CHOOSER_RESULT_CODE_FOR_ANDROID_5 && (valueCallback = this.mUploadMessageForAndroid5) != null) {
            if (data != null) {
                if (valueCallback != null) {
                    valueCallback.onReceiveValue(new Uri[]{data});
                }
            } else if (valueCallback != null) {
                valueCallback.onReceiveValue(new Uri[0]);
            }
            this.mUploadMessageForAndroid5 = null;
        }
    }
}
