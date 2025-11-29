package com.slzhibo.library.ui.view.dialog;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build.VERSION;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnTouchListener;
import android.webkit.JavascriptInterface;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.slzhibo.library.R;
import com.slzhibo.library.SLLiveSDK;
import com.slzhibo.library.SLLiveSDK.OnCommonCallbackListener;
import com.slzhibo.library.model.ComponentsEntity;
import com.slzhibo.library.ui.interfaces.WebViewJSCallback;
import com.slzhibo.library.ui.view.dialog.base.BaseGeneralDialog;
import com.slzhibo.library.ui.view.widget.Html5WebView;
import com.slzhibo.library.ui.view.widget.Html5WebView.BaseWebViewClient;
import com.slzhibo.library.utils.AppUtils;
import com.tencent.smtt.export.external.interfaces.WebResourceError;
import com.tencent.smtt.export.external.interfaces.WebResourceRequest;
import com.tencent.smtt.sdk.WebView;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
import org.reactivestreams.Subscription;

public class ComponentsWebViewDialog extends BaseGeneralDialog {
    private final int CONTENT_TYPE_CONTENT = 2;
    private final int CONTENT_TYPE_FAIL = 3;
    private final int CONTENT_TYPE_LOADING = 1;
    private final String JsMsgAc = "action";
    private final String JsMsgAcKey = "change_webview_frame";
    private final String JsMsgAcKeyBalance = "live_money_changed";
    private final String JsMsgAcKeyRecharge = "live_open_recharge";
    private String JsMsgAcKeyUrl = "open_url";
    private final String JsMsgAcValue = "proportion";
    private String JsMsgAcValueUrl = "url";
    private final String JsMsgHandlerName = "messageHandlers";
    private String anchorAppId;
    private String anchorOpenId;
    private ComponentsEntity componentsEntity;
    private double heightProportion = 1.0d;
    private volatile boolean isLoadError = false;
    private boolean isOneMinuteValidEnable = false;
    private boolean isSendRequest = false;
    private Disposable mDisposable;
    private String mUrl;
    private Html5WebView mWebView;
    private Handler mainHandler;
    private String ratio;
    private TextView tvLoading;
    private TextView tvLoadingFail;
    private WebViewJSCallback webViewJSCallback;

    private class Html5WebViewClient extends BaseWebViewClient {
        private Html5WebViewClient() {
        }

        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            ComponentsWebViewDialog.this.isLoadError = null;
            if (ComponentsWebViewDialog.this.isSendRequest != null) {
                ComponentsWebViewDialog.this.initContentView(1);
            }
        }

        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            if (!str.startsWith("http") && !str.startsWith("https")) {
                return true;
            }
            if (VERSION.SDK_INT >= 26) {
                return null;
            }
            webView.loadUrl(str);
            return true;
        }

        public void onReceivedError(WebView webView, int i, String str, String str2) {
            super.onReceivedError(webView, i, str, str2);
            if (VERSION.SDK_INT < 23) {
                ComponentsWebViewDialog.this.isLoadError = 1;
                ComponentsWebViewDialog.this.initContentView(3);
            }
        }

        @TargetApi(23)
        public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
            super.onReceivedError(webView, webResourceRequest, webResourceError);
            if (webResourceRequest.isForMainFrame() != null) {
                ComponentsWebViewDialog.this.isLoadError = true;
                ComponentsWebViewDialog.this.initContentView(3);
            }
        }

        public void onPageFinished(WebView webView, String str) {
            super.onPageFinished(webView, str);
            if (ComponentsWebViewDialog.this.isLoadError == null) {
                ComponentsWebViewDialog.this.initContentView(2);
            }
        }
    }

    public float getDimAmount() {
        return 0.0f;
    }

    protected boolean isDynamicSetWindowHeight() {
        return true;
    }

    public ComponentsWebViewDialog(@NonNull Context context, WebViewJSCallback webViewJSCallback) {
        super(context);
        this.webViewJSCallback = webViewJSCallback;
        this.mainHandler = new Handler(Looper.getMainLooper());
    }

    protected int getLayoutRes() {
        return R.layout.fq_dialog_bottom_webview_game;
    }

    public void initView() {
        this.mWebView = (Html5WebView) findViewById(R.id.web_view);
        this.tvLoadingFail = (TextView) findViewById(R.id.tv_loading_fail);
        this.tvLoading = (TextView) findViewById(R.id.tv_loading_view);
        initWebView();
    }

    public void initListener() {
        this.mWebView.setOnTouchListener(new OnTouchListener() {
            public boolean onTouch(View view, MotionEvent motionEvent) {
                motionEvent = motionEvent.getAction();
                if (motionEvent == null || motionEvent == 1) {
                    if (view.hasFocus() == null) {
                        view.requestFocus();
                    }
                }
                return null;
            }
        });
        this.tvLoadingFail.setOnClickListener(new OnClickListener() {
            public void onClick(View view) {
                view = ComponentsWebViewDialog.this;
                view.initSendRequest(view.componentsEntity);
            }
        });
    }

    private void initWebView() {
        this.mWebView.setBackgroundColor(0);
        this.mWebView.setWebViewClient(new Html5WebViewClient());
        this.mWebView.addJavascriptInterface(this, "messageHandlers");
    }

    private void initContentView(int i) {
        int i2 = 0;
        this.tvLoading.setVisibility(i == 1 ? 0 : 4);
        this.tvLoadingFail.setVisibility(i == 3 ? 0 : 4);
        WebView webView = this.mWebView;
        if (webView != null) {
            if (i != 2) {
                i2 = 4;
            }
            webView.setVisibility(i2);
        }
    }

    public void showDialog(boolean z, String str, String str2, ComponentsEntity componentsEntity) {
        this.isSendRequest = z;
        this.anchorOpenId = str;
        this.anchorAppId = str2;
        z = this.componentsEntity;
        if (!z) {
            initSendRequest(componentsEntity);
        } else if (TextUtils.equals(z.id, componentsEntity.id)) {
            this.componentsEntity = componentsEntity;
            z = this.componentsEntity;
            this.heightProportion = z ? z.getHeightProportion() : 4607182418800017408L;
            z = this.componentsEntity;
            str = "";
            this.mUrl = z ? z.targetUrl : str;
            z = this.componentsEntity;
            if (z) {
                str = z.ratio;
            }
            this.ratio = str;
            if (!this.isOneMinuteValidEnable) {
                initSendRequest(componentsEntity);
            }
        } else {
            initSendRequest(componentsEntity);
        }
        setWindowHeightByProportion(this.heightProportion);
        show();
    }

    public void onRelease() {
        Disposable disposable = this.mDisposable;
        if (disposable != null && !disposable.isDisposed()) {
            this.isOneMinuteValidEnable = false;
            this.mDisposable.dispose();
        }
    }

    public void setWebViewJSCallback(WebViewJSCallback webViewJSCallback) {
        this.webViewJSCallback = webViewJSCallback;
    }

    private void initSendRequest(ComponentsEntity componentsEntity) {
        onRelease();
        this.componentsEntity = componentsEntity;
        componentsEntity = this.componentsEntity;
        this.heightProportion = componentsEntity != null ? componentsEntity.getHeightProportion() : 1.0d;
        componentsEntity = this.componentsEntity;
        String str = "";
        this.mUrl = componentsEntity != null ? componentsEntity.targetUrl : str;
        componentsEntity = this.componentsEntity;
        if (componentsEntity != null) {
            str = componentsEntity.ratio;
        }
        this.ratio = str;
        if (this.isOneMinuteValidEnable == null) {
            sendRequest();
            showCountDown();
        }
    }

    @JavascriptInterface
    public double receiveMessageFromJS(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            str = jSONObject.getString("action");
            if (str.equals("change_webview_frame")) {
                double d = jSONObject.getDouble("proportion");
                double d2 = (double) this.mWidthPixels;
                double d3 = (double) this.mHeightPixels;
                Double.isNaN(d2);
                Double.isNaN(d3);
                d2 /= d3;
                if (d < d2) {
                    d = d2;
                }
                this.mainHandler.post(new Runnable() {
                    public void run() {
                        BaseGeneralDialog baseGeneralDialog = ComponentsWebViewDialog.this;
                        baseGeneralDialog.setWindowHeightByProportion(baseGeneralDialog.heightProportion);
                    }
                });
                return d;
            }
            if (TextUtils.equals(str, this.JsMsgAcKeyUrl)) {
                str = jSONObject.getString(this.JsMsgAcValueUrl);
                this.mainHandler.post(new Runnable() {
                    public void run() {
                        ComponentsWebViewDialog.this.mContext.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(str)));
                    }
                });
            } else if (TextUtils.equals(str, "live_money_changed")) {
                this.mainHandler.post(new Runnable() {
                    public void run() {
                        if (ComponentsWebViewDialog.this.webViewJSCallback != null) {
                            ComponentsWebViewDialog.this.webViewJSCallback.onLiveBalanceUpdate();
                        }
                    }
                });
            } else if (TextUtils.equals(str, "live_open_recharge") != null) {
                this.mainHandler.post(new Runnable() {
                    public void run() {
                        ComponentsWebViewDialog.this.dismiss();
                        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
                            SLLiveSDK.getSingleton().sdkCallbackListener.onLiveGameJSListener(ComponentsWebViewDialog.this.mContext, "live_open_recharge");
                        }
                    }
                });
            }
            return 0.0d;
        } catch (String str2) {
            str2.printStackTrace();
        }
    }

    private void sendRequest() {
        if (this.isSendRequest) {
            sendGameRequest();
            return;
        }
        Html5WebView html5WebView = this.mWebView;
        if (html5WebView != null) {
            html5WebView.loadUrl(this.mUrl);
        }
    }

    private void sendGameRequest() {
        initContentView(1);
        if (SLLiveSDK.getSingleton().sdkCallbackListener != null) {
            SLLiveSDK.getSingleton().sdkCallbackListener.onAppCommonCallbackListener(this.mContext, 273, new OnCommonCallbackListener() {
                public void onDataSuccess(Context context, Object obj) {
                    if ((obj instanceof String) != null) {
                        ComponentsWebViewDialog.this.sendDataRequest((String) obj);
                    }
                }

                public void onDataFail(Throwable th, int i) {
                    ComponentsWebViewDialog.this.sendDataRequest(0);
                }
            });
        }
    }

    private void sendDataRequest(String str) {
        if (TextUtils.isEmpty(str)) {
            initContentView(3);
            return;
        }
        this.mUrl = AppUtils.getComponentsGameWebUrl(this.componentsEntity, str, this.anchorOpenId, this.anchorAppId, this.ratio);
        str = this.mWebView;
        if (str != null) {
            str.loadUrl(this.mUrl);
        }
    }

    private void showCountDown() {
        this.mDisposable = Flowable.intervalRange(0, 61, 0, 1, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).doOnSubscribe(new Consumer<Subscription>() {
            public void accept(Subscription subscription) throws Exception {
                ComponentsWebViewDialog.this.isOneMinuteValidEnable = true;
            }
        }).doOnNext(new Consumer<Long>() {
            public void accept(Long l) throws Exception {
            }
        }).doOnComplete(new Action() {
            public void run() throws Exception {
                ComponentsWebViewDialog.this.isOneMinuteValidEnable = false;
            }
        }).subscribe();
    }
}
