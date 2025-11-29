package com.gen.mh.webapps.views;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.util.AttributeSet;
import android.view.View;
import android.webkit.JsResult;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.EditText;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.amazonaws.http.HttpHeader;
import com.gen.mh.webapps.listener.IWebBizOperation;
import com.gen.mh.webapps.listener.PageInjectListener;
import com.gen.mh.webapps.listener.PageLoadFinishListener;
import com.gen.mh.webapps.listener.PhotoSwitchListener;
import com.gen.mh.webapps.listener.WebViewClientLoadListener;
import com.gen.mh.webapps.utils.InjectJsContextUtils;
import com.gen.mh.webapps.utils.Logger;
import com.gen.mh.webapps.webEngine.WebEngineManager;
import com.microsoft.appcenter.http.DefaultHttpClient;
import java.util.Hashtable;
import java.util.Map;

public class DefaultWebView extends WebView {
    public static final String ERROR_FORMAT = "load page %s with errorCode %d errorMessage %s";
    DefaultWebChromeClient chromeClient;
    public String firstUrl;
    InjectJsContextUtils injectJsContextUtils;
    boolean isNeedInject = true;
    public Context mContext;
    public EditText mFocusDistraction;
    PageInjectListener pageInjectListener;
    PageLoadFinishListener pageLoadFinishListener;
    IWebBizOperation webViewCallback;
    WebViewClientLoadListener webViewClientLoadListener;

    public void setScroll(boolean z) {
    }

    public void loadUrl(String str) {
        super.loadUrl(str);
        this.firstUrl = str;
    }

    public void setNeedInject(boolean z) {
        this.isNeedInject = z;
    }

    public void setPageInjectListener(PageInjectListener pageInjectListener2) {
        this.pageInjectListener = pageInjectListener2;
        if (this.isNeedInject) {
            this.injectJsContextUtils = new InjectJsContextUtils(pageInjectListener2.provideDefaultPath(), pageInjectListener2.provideResourceType());
        }
    }

    public void setWebViewClientLoadListener(WebViewClientLoadListener webViewClientLoadListener2) {
        this.webViewClientLoadListener = webViewClientLoadListener2;
        DefaultWebChromeClient defaultWebChromeClient = this.chromeClient;
        if (defaultWebChromeClient != null) {
            defaultWebChromeClient.setWebViewClientLoadListener(webViewClientLoadListener2);
        }
    }

    public void setPageLoadFinishListener(PageLoadFinishListener pageLoadFinishListener2) {
        this.pageLoadFinishListener = pageLoadFinishListener2;
    }

    public void setWebViewCallback(IWebBizOperation iWebBizOperation) {
        this.webViewCallback = iWebBizOperation;
    }

    public DefaultWebView(Context context) {
        super(context);
        init(context);
    }

    public DefaultWebView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public DefaultWebView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    public void init(Context context) {
        if (!isInEditMode()) {
            this.mContext = context;
            this.mFocusDistraction = new EditText(context);
            this.mFocusDistraction.setBackgroundResource(17170445);
            addView(this.mFocusDistraction);
            this.mFocusDistraction.getLayoutParams().width = 1;
            this.mFocusDistraction.getLayoutParams().height = 1;
            initWebViewParams();
        }
    }

    private void initWebViewParams() {
        setScrollContainer(true);
        setVerticalScrollBarEnabled(false);
        setHorizontalScrollBarEnabled(false);
        getSettings().setDomStorageEnabled(true);
        getSettings().setGeolocationEnabled(true);
        getSettings().setJavaScriptEnabled(true);
        getSettings().setPluginState(WebSettings.PluginState.ON);
        getSettings().setCacheMode(-1);
        getSettings().setAppCacheEnabled(true);
        getSettings().setAllowFileAccess(true);
        if (Build.VERSION.SDK_INT >= 16) {
            getSettings().setAllowFileAccessFromFileURLs(true);
            getSettings().setAllowUniversalAccessFromFileURLs(true);
        }
        getSettings().setAllowContentAccess(true);
        if (Build.VERSION.SDK_INT >= 17) {
            getSettings().setMediaPlaybackRequiresUserGesture(false);
        }
        requestFocus(130);
        this.chromeClient = new DefaultWebChromeClient(getContext()) {
            /* class com.gen.mh.webapps.views.DefaultWebView.AnonymousClass1 */

            public void onShowCustomView(View view, WebChromeClient.CustomViewCallback customViewCallback) {
                super.onShowCustomView(view, customViewCallback);
            }

            public boolean onJsAlert(WebView webView, String str, String str2, final JsResult jsResult) {
                if (DefaultWebView.this.getContext() == null) {
                    return false;
                }
                new AlertDialog.Builder(DefaultWebView.this.getContext()).setMessage(str2).setPositiveButton("YES", new DialogInterface.OnClickListener() {
                    /* class com.gen.mh.webapps.views.DefaultWebView.AnonymousClass1.AnonymousClass3 */

                    public void onClick(DialogInterface dialogInterface, int i) {
                        jsResult.confirm();
                    }
                }).setNegativeButton("NO", new DialogInterface.OnClickListener() {
                    /* class com.gen.mh.webapps.views.DefaultWebView.AnonymousClass1.AnonymousClass2 */

                    public void onClick(DialogInterface dialogInterface, int i) {
                        jsResult.cancel();
                    }
                }).setCancelable(true).setOnCancelListener(new DialogInterface.OnCancelListener() {
                    /* class com.gen.mh.webapps.views.DefaultWebView.AnonymousClass1.AnonymousClass1 */

                    public void onCancel(DialogInterface dialogInterface) {
                        jsResult.cancel();
                    }
                }).create().show();
                return true;
            }

            @Override // com.gen.mh.webapps.views.DefaultWebChromeClient
            public void switchPhotoOrAlbum(PhotoSwitchListener photoSwitchListener) {
                if (DefaultWebView.this.webViewCallback != null) {
                    Logger.e("switchPhotoOrAlbum");
                    DefaultWebView.this.webViewCallback.doSwitchPhotoOrAlbum(photoSwitchListener);
                }
            }

            @Override // com.gen.mh.webapps.views.DefaultWebChromeClient
            public void startActivity(Intent intent, int i, PhotoSwitchListener photoSwitchListener) {
                if (DefaultWebView.this.webViewCallback != null) {
                    DefaultWebView.this.webViewCallback.checkPermissionAndStart(intent, i, photoSwitchListener);
                }
            }
        };
        setWebChromeClient(this.chromeClient);
        WebViewClientLoadListener webViewClientLoadListener2 = this.webViewClientLoadListener;
        if (webViewClientLoadListener2 != null) {
            this.chromeClient.setWebViewClientLoadListener(webViewClientLoadListener2);
        }
        if (Build.VERSION.SDK_INT >= 19) {
            WebView.setWebContentsDebuggingEnabled(WebEngineManager.WebViewDebug);
        }
        setWebViewClient(new WebViewClient() {
            /* class com.gen.mh.webapps.views.DefaultWebView.AnonymousClass2 */
            Map<String, Boolean> injectMap = new Hashtable();

            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }

            public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (DefaultWebView.this.pageLoadFinishListener != null && Build.VERSION.SDK_INT >= 23) {
                    DefaultWebView.this.pageLoadFinishListener.onLoadPageError(new RuntimeException(String.format(DefaultWebView.ERROR_FORMAT, webResourceRequest.getUrl().toString(), Integer.valueOf(webResourceError.getErrorCode()), webResourceError.getDescription())));
                }
            }

            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
                if (DefaultWebView.this.pageLoadFinishListener != null && str2.equals(DefaultWebView.this.firstUrl)) {
                    DefaultWebView.this.pageLoadFinishListener.onLoadPageError(new RuntimeException(String.format(DefaultWebView.ERROR_FORMAT, str2, Integer.valueOf(i), str)));
                }
            }

            public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (Build.VERSION.SDK_INT >= 21 && webResourceRequest.getUrl().toString().equals(DefaultWebView.this.firstUrl)) {
                    DefaultWebView.this.pageLoadFinishListener.onLoadPageError(new RuntimeException(String.format(DefaultWebView.ERROR_FORMAT, webResourceRequest.getUrl().toString(), Integer.valueOf(webResourceResponse.getStatusCode()), webResourceResponse.getReasonPhrase())));
                }
            }

            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                if (DefaultWebView.this.pageLoadFinishListener != null) {
                    DefaultWebView.this.pageLoadFinishListener.onLoadPageFinish(str);
                }
            }

            @Override // android.webkit.WebViewClient
            @RequiresApi(api = 21)
            public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                if (!DefaultWebView.this.isNeedInject || DefaultWebView.this.injectJsContextUtils == null || this.injectMap.containsKey(str)) {
                    this.injectMap.remove(str);
                    return super.shouldInterceptRequest(webView, str);
                }
                Logger.i("webView shouldInterceptRequest with url" + this.injectMap.toString());
                this.injectMap.remove(str);
                return DefaultWebView.this.injectJsContextUtils.loadingPage(webView, str);
            }

            @Override // android.webkit.WebViewClient
            @Nullable
            @RequiresApi(api = 21)
            public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                if (Build.VERSION.SDK_INT < 21) {
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
                if (!DefaultWebView.this.isNeedInject || DefaultWebView.this.injectJsContextUtils == null) {
                    return super.shouldInterceptRequest(webView, webResourceRequest);
                }
                boolean z = true;
                boolean z2 = webResourceRequest.getRequestHeaders().get(HttpHeader.ACCEPT) != null && webResourceRequest.getRequestHeaders().get(HttpHeader.ACCEPT).contains("text/html");
                if (!webResourceRequest.getMethod().equalsIgnoreCase(DefaultHttpClient.METHOD_GET) || !z2) {
                    z = false;
                }
                if (z) {
                    Logger.i("webView shouldInterceptRequest with request" + webResourceRequest.getUrl().toString());
                    return DefaultWebView.this.injectJsContextUtils.loadingPage(webView, webResourceRequest);
                }
                this.injectMap.put(webResourceRequest.getUrl().toString(), false);
                return super.shouldInterceptRequest(webView, webResourceRequest);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                Logger.e("shouldOverrideUrlLoading", str);
                return false;
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
                if (Build.VERSION.SDK_INT < 21) {
                    return false;
                }
                Logger.e("shouldOverrideUrlLoading", webResourceRequest.getUrl());
                return false;
            }

            public void onLoadResource(WebView webView, String str) {
                super.onLoadResource(webView, str);
            }
        });
    }

    public DefaultWebChromeClient getPaxWebChromeClient() {
        return this.chromeClient;
    }

    public void setUserAgent(String str) {
        getSettings().setUserAgentString(str);
    }

    /* access modifiers changed from: protected */
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
    }

    /* access modifiers changed from: protected */
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
    }

    public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        IWebBizOperation iWebBizOperation = this.webViewCallback;
        if (iWebBizOperation != null) {
            iWebBizOperation.onScrollerChange(i3, i4);
        }
        return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
    }

    public void scrollTo(int i, int i2) {
        super.scrollTo(i, i2);
    }
}
