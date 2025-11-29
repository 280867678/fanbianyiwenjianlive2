package com.tencent.smtt.sdk;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
import android.app.Dialog;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Picture;
import android.graphics.Rect;
import android.net.http.SslCertificate;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.qcloud.core.util.IOUtils;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebChromeClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebSettingsExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.export.external.extension.proxy.X5ProxyWebViewClientExtension;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.sdk.stat.b;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.d;
import com.tencent.smtt.utils.i;
import com.tencent.smtt.utils.n;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class WebView extends FrameLayout implements View.OnLongClickListener {
    public static final int GETPVERROR = -1;
    public static final int NIGHT_MODE_COLOR = -16777216;
    public static final int NORMAL_MODE_ALPHA = 255;
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_TEL = "tel:";

    /* renamed from: a  reason: collision with root package name */
    public int f6955a;

    /* renamed from: b  reason: collision with root package name */
    public final String f6956b;

    /* renamed from: e  reason: collision with root package name */
    public boolean f6957e;

    /* renamed from: f  reason: collision with root package name */
    public IX5WebViewBase f6958f;

    /* renamed from: g  reason: collision with root package name */
    public a f6959g;

    /* renamed from: h  reason: collision with root package name */
    public WebSettings f6960h;

    /* renamed from: i  reason: collision with root package name */
    public Context f6961i;
    public boolean k;
    public WebViewCallbackClient mWebViewCallbackClient;
    public WebViewClient n;
    public WebChromeClient o;
    public final int q;
    public final int r;
    public final int s;
    public final String t;
    public final String u;
    public Object x;
    public View.OnLongClickListener y;

    /* renamed from: c  reason: collision with root package name */
    public static final Lock f6953c = new ReentrantLock();

    /* renamed from: d  reason: collision with root package name */
    public static OutputStream f6954d = null;
    public static Context j = null;
    public static boolean mWebViewCreated = false;
    public static n l = null;
    public static Method m = null;
    public static String p = null;
    public static boolean mSysWebviewCreated = false;
    public static Paint v = null;
    public static boolean w = true;
    public static int NIGHT_MODE_ALPHA = 153;

    /* loaded from: classes2.dex */
    public static class HitTestResult {
        @Deprecated
        public static final int ANCHOR_TYPE = 1;
        public static final int EDIT_TEXT_TYPE = 9;
        public static final int EMAIL_TYPE = 4;
        public static final int GEO_TYPE = 3;
        @Deprecated
        public static final int IMAGE_ANCHOR_TYPE = 6;
        public static final int IMAGE_TYPE = 5;
        public static final int PHONE_TYPE = 2;
        public static final int SRC_ANCHOR_TYPE = 7;
        public static final int SRC_IMAGE_ANCHOR_TYPE = 8;
        public static final int UNKNOWN_TYPE = 0;

        /* renamed from: a  reason: collision with root package name */
        public IX5WebViewBase.HitTestResult f6973a;

        /* renamed from: b  reason: collision with root package name */
        public WebView.HitTestResult f6974b;

        public HitTestResult() {
            this.f6974b = null;
            this.f6973a = null;
            this.f6974b = null;
        }

        public HitTestResult(WebView.HitTestResult hitTestResult) {
            this.f6974b = null;
            this.f6973a = null;
            this.f6974b = hitTestResult;
        }

        public HitTestResult(IX5WebViewBase.HitTestResult hitTestResult) {
            this.f6974b = null;
            this.f6973a = hitTestResult;
            this.f6974b = null;
        }

        public String getExtra() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f6973a;
            if (hitTestResult != null) {
                return hitTestResult.getExtra();
            }
            WebView.HitTestResult hitTestResult2 = this.f6974b;
            return hitTestResult2 != null ? hitTestResult2.getExtra() : "";
        }

        public int getType() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f6973a;
            if (hitTestResult != null) {
                return hitTestResult.getType();
            }
            WebView.HitTestResult hitTestResult2 = this.f6974b;
            if (hitTestResult2 != null) {
                return hitTestResult2.getType();
            }
            return 0;
        }
    }

    @Deprecated
    /* loaded from: classes2.dex */
    public interface PictureListener {
        @Deprecated
        void onNewPicture(WebView webView, Picture picture);
    }

    /* loaded from: classes2.dex */
    public class WebViewTransport {

        /* renamed from: b  reason: collision with root package name */
        public WebView f6976b;

        public WebViewTransport() {
        }

        public synchronized WebView getWebView() {
            return this.f6976b;
        }

        public synchronized void setWebView(WebView webView) {
            this.f6976b = webView;
        }
    }

    /* loaded from: classes2.dex */
    public class a extends android.webkit.WebView {
        public a(WebView webView, Context context) {
            this(context, null);
        }

        public a(Context context, AttributeSet attributeSet) {
            super(WebView.this.d(context), attributeSet);
            if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
                CookieSyncManager.createInstance(WebView.this.f6961i).startSync();
                try {
                    Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
                    declaredMethod.setAccessible(true);
                    ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new g());
                    WebView.mSysWebviewCreated = true;
                } catch (Exception unused) {
                }
            }
        }

        public void a() {
            super.computeScroll();
        }

        public void a(int i2, int i3, int i4, int i5) {
            super.onScrollChanged(i2, i3, i4, i5);
        }

        @TargetApi(9)
        public void a(int i2, int i3, boolean z, boolean z2) {
            if (Build.VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i2, i3, z, z2);
            }
        }

        @TargetApi(9)
        public boolean a(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z) {
            if (Build.VERSION.SDK_INT >= 9) {
                return super.overScrollBy(i2, i3, i4, i5, i6, i7, i8, i9, z);
            }
            return false;
        }

        public boolean a(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        public boolean b(MotionEvent motionEvent) {
            return super.dispatchTouchEvent(motionEvent);
        }

        public boolean c(MotionEvent motionEvent) {
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.webkit.WebView, android.view.View
        public void computeScroll() {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.computeScroll(this);
            } else {
                super.computeScroll();
            }
        }

        @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
        public void dispatchDraw(Canvas canvas) {
            try {
                super.dispatchDraw(canvas);
                if (!WebView.w && WebView.v != null) {
                    canvas.save();
                    canvas.drawPaint(WebView.v);
                    canvas.restore();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            return webViewCallbackClient != null ? webViewCallbackClient.dispatchTouchEvent(motionEvent, this) : super.dispatchTouchEvent(motionEvent);
        }

        @Override // android.webkit.WebView
        public WebSettings getSettings() {
            try {
                return super.getSettings();
            } catch (Exception e2) {
                e2.printStackTrace();
                return null;
            }
        }

        @Override // android.view.View
        public void invalidate() {
            super.invalidate();
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.invalidate();
            }
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            return webViewCallbackClient != null ? webViewCallbackClient.onInterceptTouchEvent(motionEvent, this) : super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.webkit.WebView, android.view.View
        @TargetApi(9)
        public void onOverScrolled(int i2, int i3, boolean z, boolean z2) {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.onOverScrolled(i2, i3, z, z2, this);
            } else if (Build.VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i2, i3, z, z2);
            }
        }

        @Override // android.webkit.WebView, android.view.View
        public void onScrollChanged(int i2, int i3, int i4, int i5) {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.onScrollChanged(i2, i3, i4, i5, this);
                return;
            }
            super.onScrollChanged(i2, i3, i4, i5);
            WebView.this.onScrollChanged(i2, i3, i4, i5);
        }

        @Override // android.webkit.WebView, android.view.View
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!hasFocus()) {
                requestFocus();
            }
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                return webViewCallbackClient.onTouchEvent(motionEvent, this);
            }
            try {
                return super.onTouchEvent(motionEvent);
            } catch (Exception e2) {
                e2.printStackTrace();
                return false;
            }
        }

        @Override // android.view.View
        @TargetApi(9)
        public boolean overScrollBy(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z) {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                return webViewCallbackClient.overScrollBy(i2, i3, i4, i5, i6, i7, i8, i9, z, this);
            }
            if (Build.VERSION.SDK_INT >= 9) {
                return super.overScrollBy(i2, i3, i4, i5, i6, i7, i8, i9, z);
            }
            return false;
        }

        @Override // android.webkit.WebView, android.view.View
        public void setOverScrollMode(int i2) {
            try {
                super.setOverScrollMode(i2);
            } catch (Exception unused) {
            }
        }
    }

    public WebView(Context context) {
        this(context, (AttributeSet) null);
    }

    public WebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WebView(Context context, AttributeSet attributeSet, int i2) {
        this(context, attributeSet, i2, false);
    }

    @TargetApi(11)
    public WebView(Context context, AttributeSet attributeSet, int i2, Map<String, Object> map, boolean z) {
        super(context, attributeSet, i2);
        this.f6956b = "WebView";
        this.f6957e = false;
        this.f6960h = null;
        this.f6961i = null;
        this.f6955a = 0;
        this.k = false;
        this.n = null;
        this.o = null;
        this.q = 1;
        this.r = 2;
        this.s = 3;
        this.t = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.u = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.x = null;
        this.y = null;
        mWebViewCreated = true;
        if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.setWriteLogJIT(true);
            } else {
                TbsLog.setWriteLogJIT(false);
            }
            TbsLog.initIfNeed(context);
            if (context != null) {
                if (l == null) {
                    l = n.a(context);
                }
                if (l.f7386a) {
                    TbsLog.e("WebView", "sys WebView: debug.conf force syswebview", true);
                    QbSdk.a(context, "debug.conf force syswebview!");
                }
                c(context);
                this.f6961i = context;
                if (context != null) {
                    j = context.getApplicationContext();
                }
                if (!this.f6957e || QbSdk.f6754a) {
                    this.f6958f = null;
                    if (TbsShareManager.isThirdPartyApp(this.f6961i)) {
                        this.f6959g = new a(context, attributeSet);
                    } else {
                        this.f6959g = new a(this, context);
                    }
                    TbsLog.i("WebView", "SystemWebView Created Success! #2");
                    CookieManager.getInstance().a(context, true, false);
                    CookieManager.getInstance().a();
                    this.f6959g.setFocusableInTouchMode(true);
                    addView(this.f6959g, new FrameLayout.LayoutParams(-1, -1));
                    setDownloadListener(null);
                    TbsLog.writeLogToDisk();
                    o.a(context);
                } else {
                    this.f6958f = w.a().a(true).a(context);
                    IX5WebViewBase iX5WebViewBase = this.f6958f;
                    if (iX5WebViewBase == null || iX5WebViewBase.getView() == null) {
                        TbsLog.e("WebView", "sys WebView: failed to createTBSWebview", true);
                        this.f6958f = null;
                        this.f6957e = false;
                        QbSdk.a(context, "failed to createTBSWebview!");
                        c(context);
                        if (TbsShareManager.isThirdPartyApp(this.f6961i)) {
                            this.f6959g = new a(context, attributeSet);
                        } else {
                            this.f6959g = new a(this, context);
                        }
                        TbsLog.i("WebView", "SystemWebView Created Success! #1");
                        CookieManager.getInstance().a(context, true, false);
                        CookieManager.getInstance().a();
                        this.f6959g.setFocusableInTouchMode(true);
                        addView(this.f6959g, new FrameLayout.LayoutParams(-1, -1));
                        try {
                            if (Build.VERSION.SDK_INT >= 11) {
                                removeJavascriptInterface("searchBoxJavaBridge_");
                                removeJavascriptInterface("accessibility");
                                removeJavascriptInterface("accessibilityTraversal");
                            }
                        } catch (Throwable th) {
                            th.printStackTrace();
                        }
                        TbsLog.writeLogToDisk();
                        o.a(context);
                        return;
                    }
                    TbsLog.i("WebView", "X5 WebView Created Success!!");
                    this.f6958f.getView().setFocusableInTouchMode(true);
                    a(attributeSet);
                    addView(this.f6958f.getView(), new FrameLayout.LayoutParams(-1, -1));
                    this.f6958f.setDownloadListener(new b(this, null, this.f6957e));
                    this.f6958f.getX5WebViewExtension().setWebViewClientExtension(new X5ProxyWebViewClientExtension(w.a().a(true).k()) { // from class: com.tencent.smtt.sdk.WebView.1
                        @Override // com.tencent.smtt.export.external.extension.proxy.ProxyWebViewClientExtension, com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension
                        public void invalidate() {
                        }

                        @Override // com.tencent.smtt.export.external.extension.proxy.ProxyWebViewClientExtension, com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension
                        public void onScrollChanged(int i3, int i4, int i5, int i6) {
                            super.onScrollChanged(i3, i4, i5, i6);
                            WebView.this.onScrollChanged(i5, i6, i3, i4);
                        }
                    });
                }
                try {
                    if (Build.VERSION.SDK_INT >= 11) {
                        removeJavascriptInterface("searchBoxJavaBridge_");
                        removeJavascriptInterface("accessibility");
                        removeJavascriptInterface("accessibilityTraversal");
                    }
                } catch (Throwable th2) {
                    th2.printStackTrace();
                }
                if ((TbsConfig.APP_QQ.equals(this.f6961i.getApplicationInfo().packageName) || TbsConfig.APP_WX.equals(this.f6961i.getApplicationInfo().packageName)) && f.a(true).h() && Build.VERSION.SDK_INT >= 11) {
                    setLayerType(1, null);
                }
                if (this.f6958f != null) {
                    TbsLog.writeLogToDisk();
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        int i3 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                        if (i3 <= 0 || i3 == o.a().h(context) || i3 != o.a().i(context)) {
                            TbsLog.i("WebView", "webview construction #1 deCoupleCoreVersion is " + i3 + " getTbsCoreShareDecoupleCoreVersion is " + o.a().h(context) + " getTbsCoreInstalledVerInNolock is " + o.a().i(context));
                        } else {
                            o.a().n(context);
                        }
                    }
                }
                QbSdk.continueLoadSo(context);
                return;
            }
            throw new IllegalArgumentException("Invalid context argument");
        }
        this.f6961i = context;
        this.f6958f = null;
        this.f6957e = false;
        QbSdk.a(context, "failed to createTBSWebview!");
        this.f6959g = new a(context, attributeSet);
        CookieManager.getInstance().a(context, true, false);
        CookieSyncManager.createInstance(this.f6961i).startSync();
        try {
            Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
            declaredMethod.setAccessible(true);
            ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new g());
            mSysWebviewCreated = true;
        } catch (Exception unused) {
        }
        CookieManager.getInstance().a();
        this.f6959g.setFocusableInTouchMode(true);
        addView(this.f6959g, new FrameLayout.LayoutParams(-1, -1));
        TbsLog.i("WebView", "SystemWebView Created Success! #3");
        TbsLog.e("WebView", "sys WebView: IsSysWebViewForcedByOuter = true", true);
        TbsCoreLoadStat.getInstance().a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, new Throwable());
    }

    @Deprecated
    public WebView(Context context, AttributeSet attributeSet, int i2, boolean z) {
        this(context, attributeSet, i2, null, z);
    }

    public WebView(Context context, boolean z) {
        super(context);
        this.f6956b = "WebView";
        this.f6957e = false;
        this.f6960h = null;
        this.f6961i = null;
        this.f6955a = 0;
        this.k = false;
        this.n = null;
        this.o = null;
        this.q = 1;
        this.r = 2;
        this.s = 3;
        this.t = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.u = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.x = null;
        this.y = null;
    }

    private void a(AttributeSet attributeSet) {
        View view;
        if (attributeSet != null) {
            try {
                int attributeCount = attributeSet.getAttributeCount();
                for (int i2 = 0; i2 < attributeCount; i2++) {
                    if (attributeSet.getAttributeName(i2).equalsIgnoreCase("scrollbars")) {
                        int[] intArray = getResources().getIntArray(16842974);
                        int attributeIntValue = attributeSet.getAttributeIntValue(i2, -1);
                        if (attributeIntValue == intArray[1]) {
                            this.f6958f.getView().setVerticalScrollBarEnabled(false);
                            view = this.f6958f.getView();
                        } else if (attributeIntValue == intArray[2]) {
                            this.f6958f.getView().setVerticalScrollBarEnabled(false);
                        } else if (attributeIntValue == intArray[3]) {
                            view = this.f6958f.getView();
                        }
                        view.setHorizontalScrollBarEnabled(false);
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    private boolean a(View view) {
        Object a2;
        Context context = this.f6961i;
        if ((context == null || getTbsCoreVersion(context) <= 36200) && (a2 = i.a(this.x, "onLongClick", new Class[]{View.class}, view)) != null) {
            return ((Boolean) a2).booleanValue();
        }
        return false;
    }

    private boolean b(Context context) {
        try {
            return context.getPackageName().indexOf(TbsConfig.APP_QQ) >= 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    private void c(Context context) {
        if (QbSdk.f6762i && TbsShareManager.isThirdPartyApp(context)) {
            TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
        }
        w a2 = w.a();
        a2.a(context);
        this.f6957e = a2.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Context d(Context context) {
        int i2 = Build.VERSION.SDK_INT;
        return (i2 < 21 || i2 > 22) ? context : context.createConfigurationContext(new Configuration());
    }

    public static void d() {
        try {
            new Thread(new Runnable() { // from class: com.tencent.smtt.sdk.WebView.8
                @Override // java.lang.Runnable
                public void run() {
                    if (WebView.j == null) {
                        TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--mAppContext == null");
                        return;
                    }
                    f a2 = f.a(true);
                    if (f.f7050b) {
                        TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--needReboot = true");
                        return;
                    }
                    m a3 = m.a(WebView.j);
                    int c2 = a3.c();
                    TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--installStatus = " + c2);
                    if (c2 == 2) {
                        TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--install setTbsNeedReboot true");
                        a2.a(String.valueOf(a3.b()));
                        a2.b(true);
                        return;
                    }
                    int b2 = a3.b("copy_status");
                    TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copyStatus = " + b2);
                    if (b2 == 1) {
                        TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copy setTbsNeedReboot true");
                        a2.a(String.valueOf(a3.c("copy_core_ver")));
                        a2.b(true);
                    } else if (w.a().b()) {
                    } else {
                        if (c2 == 3 || b2 == 3) {
                            TbsLog.d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--setTbsNeedReboot true");
                            a2.a(String.valueOf(f.d()));
                            a2.b(true);
                        }
                    }
                }
            }).start();
        } catch (Throwable th) {
            TbsLog.e("webview", "updateRebootStatus excpetion: " + th);
        }
    }

    @Deprecated
    public static void disablePlatformNotifications() {
        if (!w.a().b()) {
            i.a("android.webkit.WebView", "disablePlatformNotifications");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private int e(Context context) {
        FileLock a2;
        Throwable th;
        Exception e2;
        StringBuilder sb;
        FileOutputStream b2 = FileUtil.b(context, true, "tbslock.txt");
        if (b2 == null || (a2 = FileUtil.a(context, b2)) == null) {
            return -1;
        }
        if (f6953c.tryLock()) {
            FileInputStream fileInputStream = null;
            fileInputStream = null;
            FileInputStream fileInputStream2 = null;
            try {
                try {
                    File tbsFolderDir = QbSdk.getTbsFolderDir(context);
                    File file = new File(tbsFolderDir + File.separator + "core_private", "pv.db");
                    if (file.exists()) {
                        Properties properties = new Properties();
                        FileInputStream fileInputStream3 = new FileInputStream(file);
                        try {
                            properties.load(fileInputStream3);
                            fileInputStream3.close();
                            String str = "PV";
                            String property = properties.getProperty(str);
                            if (property == null) {
                                try {
                                    fileInputStream3.close();
                                    fileInputStream = str;
                                } catch (IOException e3) {
                                    e = e3;
                                    sb = new StringBuilder();
                                    sb.append("TbsInstaller--getTbsCorePV IOException=");
                                    sb.append(e.toString());
                                    TbsLog.e("getTbsCorePV", sb.toString());
                                    f6953c.unlock();
                                    FileUtil.a(a2, b2);
                                    return -1;
                                }
                            } else {
                                int parseInt = Integer.parseInt(property);
                                try {
                                    fileInputStream3.close();
                                } catch (IOException e4) {
                                    TbsLog.e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e4.toString());
                                }
                                f6953c.unlock();
                                FileUtil.a(a2, b2);
                                return parseInt;
                            }
                        } catch (Exception e5) {
                            e2 = e5;
                            fileInputStream2 = fileInputStream3;
                            TbsLog.e("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e2.toString());
                            fileInputStream = fileInputStream2;
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                    fileInputStream = fileInputStream2;
                                } catch (IOException e6) {
                                    e = e6;
                                    sb = new StringBuilder();
                                    sb.append("TbsInstaller--getTbsCorePV IOException=");
                                    sb.append(e.toString());
                                    TbsLog.e("getTbsCorePV", sb.toString());
                                    f6953c.unlock();
                                    FileUtil.a(a2, b2);
                                    return -1;
                                }
                            }
                            f6953c.unlock();
                            FileUtil.a(a2, b2);
                            return -1;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream3;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e7) {
                                    TbsLog.e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e7.toString());
                                }
                            }
                            f6953c.unlock();
                            FileUtil.a(a2, b2);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e8) {
                e2 = e8;
            }
            f6953c.unlock();
            FileUtil.a(a2, b2);
            return -1;
        }
        FileUtil.a(a2, b2);
        return -1;
    }

    @Deprecated
    public static void enablePlatformNotifications() {
        if (!w.a().b()) {
            i.a("android.webkit.WebView", "enablePlatformNotifications");
        }
    }

    private void f(Context context) {
        try {
            File tbsFolderDir = QbSdk.getTbsFolderDir(context);
            File file = new File(tbsFolderDir + File.separator + "core_private", "pv.db");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e2) {
            TbsLog.i("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e2.toString());
        }
    }

    @Deprecated
    public static String findAddress(String str) {
        if (!w.a().b()) {
            return android.webkit.WebView.findAddress(str);
        }
        return null;
    }

    public static String getCrashExtraMessage(Context context) {
        Map<String, Object> map;
        if (context == null) {
            return "";
        }
        String str = "tbs_core_version:" + QbSdk.getTbsVersionForCrash(context) + ";tbs_sdk_version:43967;";
        boolean z = false;
        if (TbsConfig.APP_WX.equals(context.getApplicationInfo().packageName)) {
            try {
                Class.forName("de.robv.android.xposed.XposedBridge");
                z = true;
            } catch (ClassNotFoundException unused) {
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        if (z) {
            return str + "isXposed=true;";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(f.a(true).e());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(str);
        if (!TbsShareManager.isThirdPartyApp(context) && (map = QbSdk.n) != null && map.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) && QbSdk.n.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY)) {
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            sb.append("weapp_id:" + QbSdk.n.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) + ";" + TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY + ":" + QbSdk.n.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY) + ";");
        }
        return sb.length() > 8192 ? sb.substring(sb.length() - 8192) : sb.toString();
    }

    public static PackageInfo getCurrentWebViewPackage() {
        if (w.a().b() || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            return (PackageInfo) i.a("android.webkit.WebView", "getCurrentWebViewPackage");
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    @Deprecated
    public static synchronized Object getPluginList() {
        synchronized (WebView.class) {
            if (w.a().b()) {
                return null;
            }
            return i.a("android.webkit.WebView", "getPluginList");
        }
    }

    public static int getTbsCoreVersion(Context context) {
        return QbSdk.getTbsVersion(context);
    }

    public static boolean getTbsNeedReboot() {
        d();
        return f.a(true).f();
    }

    public static int getTbsSDKVersion(Context context) {
        return 43967;
    }

    private long h() {
        long j2;
        synchronized (QbSdk.f6761h) {
            if (QbSdk.f6758e) {
                QbSdk.f6760g += System.currentTimeMillis() - QbSdk.f6759f;
                TbsLog.d("sdkreport", "pv report, WebView.getWifiConnectedTime QbSdk.sWifiConnectedTime=" + QbSdk.f6760g);
            }
            j2 = QbSdk.f6760g / 1000;
            QbSdk.f6760g = 0L;
            QbSdk.f6759f = System.currentTimeMillis();
        }
        return j2;
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                i.a(Class.forName("android.webkit.WebView"), "setDataDirectorySuffix", (Class<?>[]) new Class[]{String.class}, str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("data_directory_suffix", str);
        QbSdk.initTbsSettings(hashMap);
    }

    public static synchronized void setSysDayOrNight(boolean z) {
        int i2;
        Paint paint;
        synchronized (WebView.class) {
            if (z != w) {
                w = z;
                if (v == null) {
                    v = new Paint();
                    v.setColor(-16777216);
                }
                if (!z) {
                    if (v.getAlpha() != NIGHT_MODE_ALPHA) {
                        paint = v;
                        i2 = NIGHT_MODE_ALPHA;
                        paint.setAlpha(i2);
                    }
                    return;
                }
                i2 = 255;
                if (v.getAlpha() != 255) {
                    paint = v;
                    paint.setAlpha(i2);
                }
                return;
            }
        }
    }

    public static void setWebContentsDebuggingEnabled(boolean z) {
        w a2 = w.a();
        if (a2 != null && a2.b()) {
            a2.c().a(z);
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                m = Class.forName("android.webkit.WebView").getDeclaredMethod("setWebContentsDebuggingEnabled", Boolean.TYPE);
                if (m != null) {
                    m.setAccessible(true);
                    m.invoke(null, Boolean.valueOf(z));
                }
            } catch (Exception e2) {
                TbsLog.e("QbSdk", "Exception:" + e2.getStackTrace());
                e2.printStackTrace();
            }
        }
    }

    public void a() {
        String str;
        String str2;
        boolean z;
        Bundle sdkQBStatisticsInfo;
        if (!this.k && this.f6955a != 0) {
            this.k = true;
            String str3 = "";
            if (!this.f6957e || (sdkQBStatisticsInfo = this.f6958f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                str2 = str3;
                str = str2;
            } else {
                str3 = sdkQBStatisticsInfo.getString("guid");
                str2 = sdkQBStatisticsInfo.getString("qua2");
                str = sdkQBStatisticsInfo.getString("lc");
            }
            if (TbsConfig.APP_QZONE.equals(this.f6961i.getApplicationInfo().packageName)) {
                int e2 = e(this.f6961i);
                if (e2 == -1) {
                    e2 = this.f6955a;
                }
                this.f6955a = e2;
                f(this.f6961i);
            }
            try {
                z = this.f6958f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.w("tbsOnDetachedFromWindow", "exception: " + th);
                z = false;
            }
            b.a(this.f6961i, str3, str2, str, this.f6955a, this.f6957e, h(), z);
            this.f6955a = 0;
            this.k = false;
        }
        super.onDetachedFromWindow();
    }

    public void a(Context context) {
        int e2;
        String str;
        if (e(context) != -1) {
            str = "PV=" + String.valueOf(e2 + 1);
        } else {
            str = "PV=1";
        }
        File file = new File(QbSdk.getTbsFolderDir(context) + File.separator + "core_private", "pv.db");
        try {
            file.getParentFile().mkdirs();
            if (!file.isFile() || !file.exists()) {
                file.createNewFile();
            }
            f6954d = new FileOutputStream(file, false);
            f6954d.write(str.getBytes());
            if (f6954d != null) {
                f6954d.flush();
            }
        } catch (Throwable unused) {
        }
    }

    public void a(android.webkit.WebView webView) {
    }

    public void a(IX5WebViewBase iX5WebViewBase) {
        this.f6958f = iX5WebViewBase;
    }

    public void addJavascriptInterface(Object obj, String str) {
        if (!this.f6957e) {
            this.f6959g.addJavascriptInterface(obj, str);
        } else {
            this.f6958f.addJavascriptInterface(obj, str);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (!this.f6957e) {
            this.f6959g.addView(view);
            return;
        }
        View view2 = this.f6958f.getView();
        try {
            Method a2 = i.a(view2, "addView", View.class);
            a2.setAccessible(true);
            a2.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    public android.webkit.WebView b() {
        if (!this.f6957e) {
            return this.f6959g;
        }
        return null;
    }

    public IX5WebViewBase c() {
        return this.f6958f;
    }

    public boolean canGoBack() {
        return !this.f6957e ? this.f6959g.canGoBack() : this.f6958f.canGoBack();
    }

    public boolean canGoBackOrForward(int i2) {
        return !this.f6957e ? this.f6959g.canGoBackOrForward(i2) : this.f6958f.canGoBackOrForward(i2);
    }

    public boolean canGoForward() {
        return !this.f6957e ? this.f6959g.canGoForward() : this.f6958f.canGoForward();
    }

    @Deprecated
    public boolean canZoomIn() {
        Object a2;
        if (this.f6957e) {
            return this.f6958f.canZoomIn();
        }
        if (Build.VERSION.SDK_INT < 11 || (a2 = i.a(this.f6959g, "canZoomIn")) == null) {
            return false;
        }
        return ((Boolean) a2).booleanValue();
    }

    @Deprecated
    public boolean canZoomOut() {
        Object a2;
        if (this.f6957e) {
            return this.f6958f.canZoomOut();
        }
        if (Build.VERSION.SDK_INT < 11 || (a2 = i.a(this.f6959g, "canZoomOut")) == null) {
            return false;
        }
        return ((Boolean) a2).booleanValue();
    }

    @Deprecated
    public Picture capturePicture() {
        if (this.f6957e) {
            return this.f6958f.capturePicture();
        }
        Object a2 = i.a(this.f6959g, "capturePicture");
        if (a2 == null) {
            return null;
        }
        return (Picture) a2;
    }

    public void clearCache(boolean z) {
        if (!this.f6957e) {
            this.f6959g.clearCache(z);
        } else {
            this.f6958f.clearCache(z);
        }
    }

    public void clearFormData() {
        if (!this.f6957e) {
            this.f6959g.clearFormData();
        } else {
            this.f6958f.clearFormData();
        }
    }

    public void clearHistory() {
        if (!this.f6957e) {
            this.f6959g.clearHistory();
        } else {
            this.f6958f.clearHistory();
        }
    }

    @TargetApi(3)
    public void clearMatches() {
        if (!this.f6957e) {
            this.f6959g.clearMatches();
        } else {
            this.f6958f.clearMatches();
        }
    }

    public void clearSslPreferences() {
        if (!this.f6957e) {
            this.f6959g.clearSslPreferences();
        } else {
            this.f6958f.clearSslPreferences();
        }
    }

    @Deprecated
    public void clearView() {
        if (!this.f6957e) {
            i.a(this.f6959g, "clearView");
        } else {
            this.f6958f.clearView();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        try {
            if (this.f6957e) {
                Method a2 = i.a(this.f6958f.getView(), "computeHorizontalScrollExtent", new Class[0]);
                a2.setAccessible(true);
                return ((Integer) a2.invoke(this.f6958f.getView(), new Object[0])).intValue();
            }
            Method a3 = i.a(this.f6959g, "computeHorizontalScrollExtent", new Class[0]);
            a3.setAccessible(true);
            return ((Integer) a3.invoke(this.f6959g, new Object[0])).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        try {
            if (this.f6957e) {
                Method a2 = i.a(this.f6958f.getView(), "computeHorizontalScrollOffset", new Class[0]);
                a2.setAccessible(true);
                return ((Integer) a2.invoke(this.f6958f.getView(), new Object[0])).intValue();
            }
            Method a3 = i.a(this.f6959g, "computeHorizontalScrollOffset", new Class[0]);
            a3.setAccessible(true);
            return ((Integer) a3.invoke(this.f6959g, new Object[0])).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        try {
            if (this.f6957e) {
                return ((Integer) i.a(this.f6958f.getView(), "computeHorizontalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a2 = i.a(this.f6959g, "computeHorizontalScrollRange", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f6959g, new Object[0])).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.f6957e) {
            this.f6959g.computeScroll();
        } else {
            this.f6958f.computeScroll();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        try {
            if (this.f6957e) {
                Method a2 = i.a(this.f6958f.getView(), "computeVerticalScrollExtent", new Class[0]);
                a2.setAccessible(true);
                return ((Integer) a2.invoke(this.f6958f.getView(), new Object[0])).intValue();
            }
            Method a3 = i.a(this.f6959g, "computeVerticalScrollExtent", new Class[0]);
            a3.setAccessible(true);
            return ((Integer) a3.invoke(this.f6959g, new Object[0])).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        try {
            if (this.f6957e) {
                Method a2 = i.a(this.f6958f.getView(), "computeVerticalScrollOffset", new Class[0]);
                a2.setAccessible(true);
                return ((Integer) a2.invoke(this.f6958f.getView(), new Object[0])).intValue();
            }
            Method a3 = i.a(this.f6959g, "computeVerticalScrollOffset", new Class[0]);
            a3.setAccessible(true);
            return ((Integer) a3.invoke(this.f6959g, new Object[0])).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        try {
            if (this.f6957e) {
                return ((Integer) i.a(this.f6958f.getView(), "computeVerticalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a2 = i.a(this.f6959g, "computeVerticalScrollRange", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f6959g, new Object[0])).intValue();
        } catch (Exception e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public WebBackForwardList copyBackForwardList() {
        return this.f6957e ? WebBackForwardList.a(this.f6958f.copyBackForwardList()) : WebBackForwardList.a(this.f6959g.copyBackForwardList());
    }

    public Object createPrintDocumentAdapter(String str) {
        if (this.f6957e) {
            try {
                return this.f6958f.createPrintDocumentAdapter(str);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        } else if (Build.VERSION.SDK_INT < 21) {
            return null;
        } else {
            return i.a(this.f6959g, "createPrintDocumentAdapter", new Class[]{String.class}, str);
        }
    }

    public void customDiskCachePathEnabled(boolean z, String str) {
        if (this.f6957e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("enabled", z);
            bundle.putString("path", str);
            getX5WebViewExtension().invokeMiscMethod("customDiskCachePathEnabled", bundle);
        }
    }

    public void destroy() {
        try {
            if ("com.xunmeng.pinduoduo".equals(this.f6961i.getApplicationInfo().packageName)) {
                new Thread("WebviewDestroy") { // from class: com.tencent.smtt.sdk.WebView.2
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        WebView.this.tbsWebviewDestroy(false);
                    }
                }.start();
                if (this.f6957e) {
                    this.f6958f.destroy();
                } else {
                    this.f6959g.destroy();
                }
            } else {
                tbsWebviewDestroy(true);
            }
        } catch (Throwable unused) {
            tbsWebviewDestroy(true);
        }
    }

    public void documentHasImages(Message message) {
        if (!this.f6957e) {
            this.f6959g.documentHasImages(message);
        } else {
            this.f6958f.documentHasImages(message);
        }
    }

    public void dumpViewHierarchyWithProperties(BufferedWriter bufferedWriter, int i2) {
        if (!this.f6957e) {
            i.a(this.f6959g, "dumpViewHierarchyWithProperties", new Class[]{BufferedWriter.class, Integer.TYPE}, bufferedWriter, Integer.valueOf(i2));
        } else {
            this.f6958f.dumpViewHierarchyWithProperties(bufferedWriter, i2);
        }
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (this.f6957e) {
            try {
                Method a2 = i.a(this.f6958f.getView(), "evaluateJavascript", String.class, ValueCallback.class);
                a2.setAccessible(true);
                a2.invoke(this.f6958f.getView(), str, valueCallback);
            } catch (Exception e2) {
                e2.printStackTrace();
                loadUrl(str);
            }
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                Method declaredMethod = Class.forName("android.webkit.WebView").getDeclaredMethod("evaluateJavascript", String.class, ValueCallback.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this.f6959g, str, valueCallback);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    @Deprecated
    public int findAll(String str) {
        if (this.f6957e) {
            return this.f6958f.findAll(str);
        }
        Object a2 = i.a(this.f6959g, "findAll", new Class[]{String.class}, str);
        if (a2 == null) {
            return 0;
        }
        return ((Integer) a2).intValue();
    }

    @TargetApi(16)
    public void findAllAsync(String str) {
        if (this.f6957e) {
            this.f6958f.findAllAsync(str);
        } else if (Build.VERSION.SDK_INT >= 16) {
            i.a(this.f6959g, "findAllAsync", new Class[]{String.class}, str);
        }
    }

    public View findHierarchyView(String str, int i2) {
        return !this.f6957e ? (View) i.a(this.f6959g, "findHierarchyView", new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i2)) : this.f6958f.findHierarchyView(str, i2);
    }

    @TargetApi(3)
    public void findNext(boolean z) {
        if (!this.f6957e) {
            this.f6959g.findNext(z);
        } else {
            this.f6958f.findNext(z);
        }
    }

    public void flingScroll(int i2, int i3) {
        if (!this.f6957e) {
            this.f6959g.flingScroll(i2, i3);
        } else {
            this.f6958f.flingScroll(i2, i3);
        }
    }

    @Deprecated
    public void freeMemory() {
        if (!this.f6957e) {
            i.a(this.f6959g, "freeMemory");
        } else {
            this.f6958f.freeMemory();
        }
    }

    public SslCertificate getCertificate() {
        return !this.f6957e ? this.f6959g.getCertificate() : this.f6958f.getCertificate();
    }

    public int getContentHeight() {
        return !this.f6957e ? this.f6959g.getContentHeight() : this.f6958f.getContentHeight();
    }

    public int getContentWidth() {
        if (this.f6957e) {
            return this.f6958f.getContentWidth();
        }
        Object a2 = i.a(this.f6959g, "getContentWidth");
        if (a2 == null) {
            return 0;
        }
        return ((Integer) a2).intValue();
    }

    public Bitmap getFavicon() {
        return !this.f6957e ? this.f6959g.getFavicon() : this.f6958f.getFavicon();
    }

    public HitTestResult getHitTestResult() {
        return !this.f6957e ? new HitTestResult(this.f6959g.getHitTestResult()) : new HitTestResult(this.f6958f.getHitTestResult());
    }

    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        return !this.f6957e ? this.f6959g.getHttpAuthUsernamePassword(str, str2) : this.f6958f.getHttpAuthUsernamePassword(str, str2);
    }

    @TargetApi(3)
    public String getOriginalUrl() {
        return !this.f6957e ? this.f6959g.getOriginalUrl() : this.f6958f.getOriginalUrl();
    }

    public int getProgress() {
        return !this.f6957e ? this.f6959g.getProgress() : this.f6958f.getProgress();
    }

    public boolean getRendererPriorityWaivedWhenNotVisible() {
        Object a2;
        try {
            if (!this.f6957e && Build.VERSION.SDK_INT >= 26 && (a2 = i.a(this.f6959g, "getRendererPriorityWaivedWhenNotVisible")) != null) {
                return ((Boolean) a2).booleanValue();
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public int getRendererRequestedPriority() {
        Object a2;
        try {
            if (!this.f6957e && Build.VERSION.SDK_INT >= 26 && (a2 = i.a(this.f6959g, "getRendererRequestedPriority")) != null) {
                return ((Integer) a2).intValue();
            }
            return 0;
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    @Deprecated
    public float getScale() {
        if (this.f6957e) {
            return this.f6958f.getScale();
        }
        Object a2 = i.a(this.f6959g, "getScale");
        if (a2 == null) {
            return 0.0f;
        }
        return ((Float) a2).floatValue();
    }

    @Override // android.view.View
    public int getScrollBarDefaultDelayBeforeFade() {
        if (getView() == null) {
            return 0;
        }
        return getView().getScrollBarDefaultDelayBeforeFade();
    }

    @Override // android.view.View
    public int getScrollBarFadeDuration() {
        if (getView() == null) {
            return 0;
        }
        return getView().getScrollBarFadeDuration();
    }

    @Override // android.view.View
    public int getScrollBarSize() {
        if (getView() == null) {
            return 0;
        }
        return getView().getScrollBarSize();
    }

    @Override // android.view.View
    public int getScrollBarStyle() {
        if (getView() == null) {
            return 0;
        }
        return getView().getScrollBarStyle();
    }

    public WebSettings getSettings() {
        WebSettings webSettings = this.f6960h;
        if (webSettings != null) {
            return webSettings;
        }
        WebSettings webSettings2 = this.f6957e ? new WebSettings(this.f6958f.getSettings()) : new WebSettings(this.f6959g.getSettings());
        this.f6960h = webSettings2;
        return webSettings2;
    }

    public IX5WebSettingsExtension getSettingsExtension() {
        if (!this.f6957e) {
            return null;
        }
        return this.f6958f.getX5WebViewExtension().getSettingsExtension();
    }

    public int getSysNightModeAlpha() {
        return NIGHT_MODE_ALPHA;
    }

    public String getTitle() {
        return !this.f6957e ? this.f6959g.getTitle() : this.f6958f.getTitle();
    }

    public String getUrl() {
        return !this.f6957e ? this.f6959g.getUrl() : this.f6958f.getUrl();
    }

    public View getView() {
        return !this.f6957e ? this.f6959g : this.f6958f.getView();
    }

    public int getVisibleTitleHeight() {
        if (this.f6957e) {
            return this.f6958f.getVisibleTitleHeight();
        }
        Object a2 = i.a(this.f6959g, "getVisibleTitleHeight");
        if (a2 == null) {
            return 0;
        }
        return ((Integer) a2).intValue();
    }

    public WebChromeClient getWebChromeClient() {
        return this.o;
    }

    public IX5WebChromeClientExtension getWebChromeClientExtension() {
        if (!this.f6957e) {
            return null;
        }
        return this.f6958f.getX5WebViewExtension().getWebChromeClientExtension();
    }

    public int getWebScrollX() {
        return this.f6957e ? this.f6958f.getView().getScrollX() : this.f6959g.getScrollX();
    }

    public int getWebScrollY() {
        return this.f6957e ? this.f6958f.getView().getScrollY() : this.f6959g.getScrollY();
    }

    public WebViewClient getWebViewClient() {
        return this.n;
    }

    public IX5WebViewClientExtension getWebViewClientExtension() {
        if (!this.f6957e) {
            return null;
        }
        return this.f6958f.getX5WebViewExtension().getWebViewClientExtension();
    }

    public IX5WebViewBase.HitTestResult getX5HitTestResult() {
        if (!this.f6957e) {
            return null;
        }
        return this.f6958f.getHitTestResult();
    }

    public IX5WebViewExtension getX5WebViewExtension() {
        if (!this.f6957e) {
            return null;
        }
        return this.f6958f.getX5WebViewExtension();
    }

    @Deprecated
    public View getZoomControls() {
        return !this.f6957e ? (View) i.a(this.f6959g, "getZoomControls") : this.f6958f.getZoomControls();
    }

    public void goBack() {
        if (!this.f6957e) {
            this.f6959g.goBack();
        } else {
            this.f6958f.goBack();
        }
    }

    public void goBackOrForward(int i2) {
        if (!this.f6957e) {
            this.f6959g.goBackOrForward(i2);
        } else {
            this.f6958f.goBackOrForward(i2);
        }
    }

    public void goForward() {
        if (!this.f6957e) {
            this.f6959g.goForward();
        } else {
            this.f6958f.goForward();
        }
    }

    public void invokeZoomPicker() {
        if (!this.f6957e) {
            this.f6959g.invokeZoomPicker();
        } else {
            this.f6958f.invokeZoomPicker();
        }
    }

    public boolean isDayMode() {
        return w;
    }

    public boolean isPrivateBrowsingEnabled() {
        Object a2;
        if (this.f6957e) {
            return this.f6958f.isPrivateBrowsingEnable();
        }
        if (Build.VERSION.SDK_INT < 11 || (a2 = i.a(this.f6959g, "isPrivateBrowsingEnabled")) == null) {
            return false;
        }
        return ((Boolean) a2).booleanValue();
    }

    public void loadData(String str, String str2, String str3) {
        if (!this.f6957e) {
            this.f6959g.loadData(str, str2, str3);
        } else {
            this.f6958f.loadData(str, str2, str3);
        }
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!this.f6957e) {
            this.f6959g.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            this.f6958f.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    public void loadUrl(String str) {
        if (str != null && !showDebugView(str)) {
            if (!this.f6957e) {
                this.f6959g.loadUrl(str);
            } else {
                this.f6958f.loadUrl(str);
            }
        }
    }

    @TargetApi(8)
    public void loadUrl(String str, Map<String, String> map) {
        if (str != null && !showDebugView(str)) {
            if (this.f6957e) {
                this.f6958f.loadUrl(str, map);
            } else if (Build.VERSION.SDK_INT >= 8) {
                this.f6959g.loadUrl(str, map);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        try {
            if ("com.xunmeng.pinduoduo".equals(this.f6961i.getApplicationInfo().packageName)) {
                new Thread("onDetachedFromWindow") { // from class: com.tencent.smtt.sdk.WebView.7
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            WebView.this.a();
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                }.start();
            } else {
                a();
            }
        } catch (Throwable unused) {
            a();
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        View.OnLongClickListener onLongClickListener = this.y;
        if (onLongClickListener == null || !onLongClickListener.onLongClick(view)) {
            return a(view);
        }
        return true;
    }

    public void onPause() {
        if (!this.f6957e) {
            i.a(this.f6959g, "onPause");
        } else {
            this.f6958f.onPause();
        }
    }

    public void onResume() {
        if (!this.f6957e) {
            i.a(this.f6959g, "onResume");
        } else {
            this.f6958f.onResume();
        }
    }

    @Override // android.view.View
    @TargetApi(11)
    public void onSizeChanged(int i2, int i3, int i4, int i5) {
        super.onSizeChanged(i2, i3, i4, i5);
        if (Build.VERSION.SDK_INT >= 21 && b(this.f6961i) && isHardwareAccelerated() && i2 > 0 && i3 > 0) {
            getLayerType();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i2) {
        String str;
        String str2;
        boolean z;
        Bundle sdkQBStatisticsInfo;
        Context context = this.f6961i;
        if (context == null) {
            super.onVisibilityChanged(view, i2);
            return;
        }
        if (p == null) {
            p = context.getApplicationInfo().packageName;
        }
        String str3 = p;
        if (str3 == null || (!str3.equals(TbsConfig.APP_WX) && !p.equals(TbsConfig.APP_QQ))) {
            if (!(i2 == 0 || this.k || this.f6955a == 0)) {
                this.k = true;
                String str4 = "";
                if (!this.f6957e || (sdkQBStatisticsInfo = this.f6958f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                    str2 = str4;
                    str = str2;
                } else {
                    str4 = sdkQBStatisticsInfo.getString("guid");
                    str2 = sdkQBStatisticsInfo.getString("qua2");
                    str = sdkQBStatisticsInfo.getString("lc");
                }
                if (TbsConfig.APP_QZONE.equals(this.f6961i.getApplicationInfo().packageName)) {
                    int e2 = e(this.f6961i);
                    if (e2 == -1) {
                        e2 = this.f6955a;
                    }
                    this.f6955a = e2;
                    f(this.f6961i);
                }
                try {
                    z = this.f6958f.getX5WebViewExtension().isX5CoreSandboxMode();
                } catch (Throwable th) {
                    TbsLog.w("onVisibilityChanged", "exception: " + th);
                    z = false;
                }
                b.a(this.f6961i, str4, str2, str, this.f6955a, this.f6957e, h(), z);
                this.f6955a = 0;
                this.k = false;
            }
            super.onVisibilityChanged(view, i2);
            return;
        }
        super.onVisibilityChanged(view, i2);
    }

    public boolean overlayHorizontalScrollbar() {
        return !this.f6957e ? this.f6959g.overlayHorizontalScrollbar() : this.f6958f.overlayHorizontalScrollbar();
    }

    public boolean overlayVerticalScrollbar() {
        return this.f6957e ? this.f6958f.overlayVerticalScrollbar() : this.f6959g.overlayVerticalScrollbar();
    }

    public boolean pageDown(boolean z) {
        return !this.f6957e ? this.f6959g.pageDown(z) : this.f6958f.pageDown(z, -1);
    }

    public boolean pageUp(boolean z) {
        return !this.f6957e ? this.f6959g.pageUp(z) : this.f6958f.pageUp(z, -1);
    }

    public void pauseTimers() {
        if (!this.f6957e) {
            this.f6959g.pauseTimers();
        } else {
            this.f6958f.pauseTimers();
        }
    }

    @TargetApi(5)
    public void postUrl(String str, byte[] bArr) {
        if (!this.f6957e) {
            this.f6959g.postUrl(str, bArr);
        } else {
            this.f6958f.postUrl(str, bArr);
        }
    }

    @Deprecated
    public void refreshPlugins(boolean z) {
        if (!this.f6957e) {
            i.a(this.f6959g, "refreshPlugins", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } else {
            this.f6958f.refreshPlugins(z);
        }
    }

    public void reload() {
        if (!this.f6957e) {
            this.f6959g.reload();
        } else {
            this.f6958f.reload();
        }
    }

    @TargetApi(11)
    public void removeJavascriptInterface(String str) {
        if (this.f6957e) {
            this.f6958f.removeJavascriptInterface(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            i.a(this.f6959g, "removeJavascriptInterface", new Class[]{String.class}, str);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (!this.f6957e) {
            this.f6959g.removeView(view);
            return;
        }
        View view2 = this.f6958f.getView();
        try {
            Method a2 = i.a(view2, "removeView", View.class);
            a2.setAccessible(true);
            a2.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    public JSONObject reportInitPerformance(long j2, int i2, long j3, long j4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("IS_X5", this.f6957e);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.f6957e) {
            View view2 = this.f6958f.getView();
            if (!(view2 instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view2;
            if (view == this) {
                view = view2;
            }
            return viewGroup.requestChildRectangleOnScreen(view, rect, z);
        }
        a aVar = this.f6959g;
        if (view == this) {
            view = aVar;
        }
        return aVar.requestChildRectangleOnScreen(view, rect, z);
    }

    public void requestFocusNodeHref(Message message) {
        if (!this.f6957e) {
            this.f6959g.requestFocusNodeHref(message);
        } else {
            this.f6958f.requestFocusNodeHref(message);
        }
    }

    public void requestImageRef(Message message) {
        if (!this.f6957e) {
            this.f6959g.requestImageRef(message);
        } else {
            this.f6958f.requestImageRef(message);
        }
    }

    @Deprecated
    public boolean restorePicture(Bundle bundle, File file) {
        if (this.f6957e) {
            return this.f6958f.restorePicture(bundle, file);
        }
        Object a2 = i.a(this.f6959g, "restorePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a2 == null) {
            return false;
        }
        return ((Boolean) a2).booleanValue();
    }

    public WebBackForwardList restoreState(Bundle bundle) {
        return !this.f6957e ? WebBackForwardList.a(this.f6959g.restoreState(bundle)) : WebBackForwardList.a(this.f6958f.restoreState(bundle));
    }

    public void resumeTimers() {
        if (!this.f6957e) {
            this.f6959g.resumeTimers();
        } else {
            this.f6958f.resumeTimers();
        }
    }

    @Deprecated
    public void savePassword(String str, String str2, String str3) {
        if (!this.f6957e) {
            i.a(this.f6959g, "savePassword", new Class[]{String.class, String.class, String.class}, str, str2, str3);
        } else {
            this.f6958f.savePassword(str, str2, str3);
        }
    }

    @Deprecated
    public boolean savePicture(Bundle bundle, File file) {
        if (this.f6957e) {
            return this.f6958f.savePicture(bundle, file);
        }
        Object a2 = i.a(this.f6959g, "savePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a2 == null) {
            return false;
        }
        return ((Boolean) a2).booleanValue();
    }

    public WebBackForwardList saveState(Bundle bundle) {
        return !this.f6957e ? WebBackForwardList.a(this.f6959g.saveState(bundle)) : WebBackForwardList.a(this.f6958f.saveState(bundle));
    }

    @TargetApi(11)
    public void saveWebArchive(String str) {
        if (this.f6957e) {
            this.f6958f.saveWebArchive(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            i.a(this.f6959g, "saveWebArchive", new Class[]{String.class}, str);
        }
    }

    @TargetApi(11)
    public void saveWebArchive(String str, boolean z, ValueCallback<String> valueCallback) {
        if (this.f6957e) {
            this.f6958f.saveWebArchive(str, z, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 11) {
            i.a(this.f6959g, "saveWebArchive", new Class[]{String.class, Boolean.TYPE, ValueCallback.class}, str, Boolean.valueOf(z), valueCallback);
        }
    }

    public void setARModeEnable(boolean z) {
        try {
            if (this.f6957e) {
                getSettingsExtension().setARModeEnable(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i2) {
        if (!this.f6957e) {
            this.f6959g.setBackgroundColor(i2);
        } else {
            this.f6958f.setBackgroundColor(i2);
        }
        super.setBackgroundColor(i2);
    }

    @Deprecated
    public void setCertificate(SslCertificate sslCertificate) {
        if (!this.f6957e) {
            this.f6959g.setCertificate(sslCertificate);
        } else {
            this.f6958f.setCertificate(sslCertificate);
        }
    }

    public void setDayOrNight(boolean z) {
        try {
            if (this.f6957e) {
                getSettingsExtension().setDayOrNight(z);
            }
            setSysDayOrNight(z);
            getView().postInvalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setDownloadListener(final DownloadListener downloadListener) {
        boolean z = this.f6957e;
        if (!z) {
            this.f6959g.setDownloadListener(new DownloadListener() { // from class: com.tencent.smtt.sdk.WebView.4
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j2) {
                    DownloadListener downloadListener2 = downloadListener;
                    if (downloadListener2 == null) {
                        ApplicationInfo applicationInfo = WebView.this.f6961i == null ? null : WebView.this.f6961i.getApplicationInfo();
                        if (applicationInfo == null || !TbsConfig.APP_WX.equals(applicationInfo.packageName)) {
                            MttLoader.loadUrl(WebView.this.f6961i, str, null, null);
                            return;
                        }
                        return;
                    }
                    downloadListener2.onDownloadStart(str, str2, str3, str4, j2);
                }
            });
        } else {
            this.f6958f.setDownloadListener(new b(this, downloadListener, z));
        }
    }

    @TargetApi(16)
    public void setFindListener(final IX5WebViewBase.FindListener findListener) {
        if (this.f6957e) {
            this.f6958f.setFindListener(findListener);
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f6959g.setFindListener(new WebView.FindListener() { // from class: com.tencent.smtt.sdk.WebView.3
                @Override // android.webkit.WebView.FindListener
                public void onFindResultReceived(int i2, int i3, boolean z) {
                    findListener.onFindResultReceived(i2, i3, z);
                }
            });
        }
    }

    public void setHorizontalScrollbarOverlay(boolean z) {
        if (!this.f6957e) {
            this.f6959g.setHorizontalScrollbarOverlay(z);
        } else {
            this.f6958f.setHorizontalScrollbarOverlay(z);
        }
    }

    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        if (!this.f6957e) {
            this.f6959g.setHttpAuthUsernamePassword(str, str2, str3, str4);
        } else {
            this.f6958f.setHttpAuthUsernamePassword(str, str2, str3, str4);
        }
    }

    public void setInitialScale(int i2) {
        if (!this.f6957e) {
            this.f6959g.setInitialScale(i2);
        } else {
            this.f6958f.setInitialScale(i2);
        }
    }

    @Deprecated
    public void setMapTrackballToArrowKeys(boolean z) {
        if (!this.f6957e) {
            i.a(this.f6959g, "setMapTrackballToArrowKeys", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } else {
            this.f6958f.setMapTrackballToArrowKeys(z);
        }
    }

    public void setNetworkAvailable(boolean z) {
        if (this.f6957e) {
            this.f6958f.setNetworkAvailable(z);
        } else if (Build.VERSION.SDK_INT >= 3) {
            this.f6959g.setNetworkAvailable(z);
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        if (!this.f6957e) {
            this.f6959g.setOnLongClickListener(onLongClickListener);
            return;
        }
        View view = this.f6958f.getView();
        try {
            if (this.x == null) {
                Method a2 = i.a(view, "getListenerInfo", new Class[0]);
                a2.setAccessible(true);
                Object invoke = a2.invoke(view, null);
                Field declaredField = invoke.getClass().getDeclaredField("mOnLongClickListener");
                declaredField.setAccessible(true);
                this.x = declaredField.get(invoke);
            }
            this.y = onLongClickListener;
            getView().setOnLongClickListener(this);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        getView().setOnTouchListener(onTouchListener);
    }

    @Deprecated
    public void setPictureListener(final PictureListener pictureListener) {
        if (!this.f6957e) {
            if (pictureListener == null) {
                this.f6959g.setPictureListener(null);
            } else {
                this.f6959g.setPictureListener(new WebView.PictureListener() { // from class: com.tencent.smtt.sdk.WebView.5
                    @Override // android.webkit.WebView.PictureListener
                    public void onNewPicture(android.webkit.WebView webView, Picture picture) {
                        WebView.this.a(webView);
                        pictureListener.onNewPicture(WebView.this, picture);
                    }
                });
            }
        } else if (pictureListener == null) {
            this.f6958f.setPictureListener(null);
        } else {
            this.f6958f.setPictureListener(new IX5WebViewBase.PictureListener() { // from class: com.tencent.smtt.sdk.WebView.6
                @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewBase.PictureListener
                public void onNewPicture(IX5WebViewBase iX5WebViewBase, Picture picture, boolean z) {
                    WebView.this.a(iX5WebViewBase);
                    pictureListener.onNewPicture(WebView.this, picture);
                }

                @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewBase.PictureListener
                public void onNewPictureIfHaveContent(IX5WebViewBase iX5WebViewBase, Picture picture) {
                }
            });
        }
    }

    public void setRendererPriorityPolicy(int i2, boolean z) {
        try {
            if (!this.f6957e && Build.VERSION.SDK_INT >= 26) {
                i.a(this.f6959g, "setRendererPriorityPolicy", new Class[]{Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i2), Boolean.valueOf(z));
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View
    public void setScrollBarStyle(int i2) {
        if (this.f6957e) {
            this.f6958f.getView().setScrollBarStyle(i2);
        } else {
            this.f6959g.setScrollBarStyle(i2);
        }
    }

    public void setSysNightModeAlpha(int i2) {
        NIGHT_MODE_ALPHA = i2;
    }

    public void setVerticalScrollbarOverlay(boolean z) {
        if (!this.f6957e) {
            this.f6959g.setVerticalScrollbarOverlay(z);
        } else {
            this.f6958f.setVerticalScrollbarOverlay(z);
        }
    }

    public boolean setVideoFullScreen(Context context, boolean z) {
        if (!context.getApplicationInfo().processName.contains("com.tencent.android.qqdownloader") || this.f6958f == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (z) {
            bundle.putInt("DefaultVideoScreen", 2);
        } else {
            bundle.putInt("DefaultVideoScreen", 1);
        }
        this.f6958f.getX5WebViewExtension().invokeMiscMethod("setVideoParams", bundle);
        return true;
    }

    @Override // android.view.View
    public void setVisibility(int i2) {
        super.setVisibility(i2);
        if (getView() != null) {
            getView().setVisibility(i2);
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        SystemWebChromeClient systemWebChromeClient = null;
        h hVar = null;
        if (this.f6957e) {
            IX5WebViewBase iX5WebViewBase = this.f6958f;
            if (webChromeClient != null) {
                hVar = new h(w.a().a(true).i(), this, webChromeClient);
            }
            iX5WebViewBase.setWebChromeClient(hVar);
        } else {
            a aVar = this.f6959g;
            if (webChromeClient != null) {
                systemWebChromeClient = new SystemWebChromeClient(this, webChromeClient);
            }
            aVar.setWebChromeClient(systemWebChromeClient);
        }
        this.o = webChromeClient;
    }

    public void setWebChromeClientExtension(IX5WebChromeClientExtension iX5WebChromeClientExtension) {
        if (this.f6957e) {
            this.f6958f.getX5WebViewExtension().setWebChromeClientExtension(iX5WebChromeClientExtension);
        }
    }

    public void setWebViewCallbackClient(WebViewCallbackClient webViewCallbackClient) {
        this.mWebViewCallbackClient = webViewCallbackClient;
        if (this.f6957e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("flag", true);
            getX5WebViewExtension().invokeMiscMethod("setWebViewCallbackClientFlag", bundle);
        }
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        SystemWebViewClient systemWebViewClient = null;
        i iVar = null;
        if (this.f6957e) {
            IX5WebViewBase iX5WebViewBase = this.f6958f;
            if (webViewClient != null) {
                iVar = new i(w.a().a(true).j(), this, webViewClient);
            }
            iX5WebViewBase.setWebViewClient(iVar);
        } else {
            a aVar = this.f6959g;
            if (webViewClient != null) {
                systemWebViewClient = new SystemWebViewClient(this, webViewClient);
            }
            aVar.setWebViewClient(systemWebViewClient);
        }
        this.n = webViewClient;
    }

    public void setWebViewClientExtension(IX5WebViewClientExtension iX5WebViewClientExtension) {
        if (this.f6957e) {
            this.f6958f.getX5WebViewExtension().setWebViewClientExtension(iX5WebViewClientExtension);
        }
    }

    @SuppressLint({"NewApi"})
    public boolean showDebugView(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("https://debugtbs.qq.com")) {
            getView().setVisibility(4);
            d.a(this.f6961i).a(lowerCase, this, this.f6961i, n.a().getLooper());
            return true;
        } else if (!lowerCase.startsWith("https://debugx5.qq.com") || this.f6957e) {
            return false;
        } else {
            loadDataWithBaseURL(null, "<!DOCTYPE html><html><body><head><title>无法打开debugx5</title><meta name=\"viewport\" content=\"width=device-width, user-scalable=no\" /></head><br/><br /><h2>debugx5页面仅在使用了X5内核时有效，由于当前没有使用X5内核，无法打开debugx5！</h2><br />尝试<a href=\"https://debugtbs.qq.com?10000\">进入DebugTbs安装或打开X5内核</a></body></html>", "text/html", EncryptUtil.CHARSET, null);
            return true;
        }
    }

    public boolean showFindDialog(String str, boolean z) {
        return false;
    }

    public void stopLoading() {
        if (!this.f6957e) {
            this.f6959g.stopLoading();
        } else {
            this.f6958f.stopLoading();
        }
    }

    public void super_computeScroll() {
        if (!this.f6957e) {
            this.f6959g.a();
            return;
        }
        try {
            i.a(this.f6958f.getView(), "super_computeScroll");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.f6957e) {
            return this.f6959g.b(motionEvent);
        }
        try {
            Object a2 = i.a(this.f6958f.getView(), "super_dispatchTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a2 == null) {
                return false;
            }
            return ((Boolean) a2).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f6957e) {
            return this.f6959g.c(motionEvent);
        }
        try {
            Object a2 = i.a(this.f6958f.getView(), "super_onInterceptTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a2 == null) {
                return false;
            }
            return ((Boolean) a2).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void super_onOverScrolled(int i2, int i3, boolean z, boolean z2) {
        if (!this.f6957e) {
            this.f6959g.a(i2, i3, z, z2);
            return;
        }
        try {
            i.a(this.f6958f.getView(), "super_onOverScrolled", new Class[]{Integer.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE}, Integer.valueOf(i2), Integer.valueOf(i3), Boolean.valueOf(z), Boolean.valueOf(z2));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void super_onScrollChanged(int i2, int i3, int i4, int i5) {
        if (!this.f6957e) {
            this.f6959g.a(i2, i3, i4, i5);
            return;
        }
        try {
            i.a(this.f6958f.getView(), "super_onScrollChanged", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE}, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_onTouchEvent(MotionEvent motionEvent) {
        if (!this.f6957e) {
            return this.f6959g.a(motionEvent);
        }
        try {
            Object a2 = i.a(this.f6958f.getView(), "super_onTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a2 == null) {
                return false;
            }
            return ((Boolean) a2).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_overScrollBy(int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, boolean z) {
        if (!this.f6957e) {
            return this.f6959g.a(i2, i3, i4, i5, i6, i7, i8, i9, z);
        }
        try {
            Object a2 = i.a(this.f6958f.getView(), "super_overScrollBy", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Boolean.valueOf(z));
            if (a2 == null) {
                return false;
            }
            return ((Boolean) a2).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void switchNightMode(boolean z) {
        String str;
        if (z != w) {
            w = z;
            if (w) {
                TbsLog.e("QB_SDK", "deleteNightMode");
                str = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
            } else {
                TbsLog.e("QB_SDK", "nightMode");
                str = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
            }
            loadUrl(str);
        }
    }

    public void switchToNightMode() {
        TbsLog.e("QB_SDK", "switchToNightMode 01");
        if (!w) {
            TbsLog.e("QB_SDK", "switchToNightMode");
            loadUrl("javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);");
        }
    }

    public void tbsWebviewDestroy(boolean z) {
        String str;
        String str2;
        String str3;
        boolean z2;
        Bundle sdkQBStatisticsInfo;
        if (!this.k && this.f6955a != 0) {
            this.k = true;
            if (!this.f6957e || (sdkQBStatisticsInfo = this.f6958f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                str2 = "";
                str = "";
                str3 = "";
            } else {
                str2 = sdkQBStatisticsInfo.getString("guid");
                str = sdkQBStatisticsInfo.getString("qua2");
                str3 = sdkQBStatisticsInfo.getString("lc");
            }
            if (TbsConfig.APP_QZONE.equals(this.f6961i.getApplicationInfo().packageName)) {
                int e2 = e(this.f6961i);
                if (e2 == -1) {
                    e2 = this.f6955a;
                }
                this.f6955a = e2;
                f(this.f6961i);
            }
            try {
                z2 = this.f6958f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.w("tbsWebviewDestroy", "exception: " + th);
                z2 = false;
            }
            b.a(this.f6961i, str2, str, str3, this.f6955a, this.f6957e, h(), z2);
            this.f6955a = 0;
            this.k = false;
        }
        if (!this.f6957e) {
            try {
                Class<?> cls = Class.forName("android.webkit.WebViewClassic");
                Method method = cls.getMethod("fromWebView", android.webkit.WebView.class);
                method.setAccessible(true);
                Object invoke = method.invoke(null, this.f6959g);
                if (invoke != null) {
                    Field declaredField = cls.getDeclaredField("mListBoxDialog");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(invoke);
                    if (obj != null) {
                        Dialog dialog = (Dialog) obj;
                        dialog.setOnCancelListener(null);
                        Class<?> cls2 = Class.forName("android.app.Dialog");
                        Field declaredField2 = cls2.getDeclaredField("CANCEL");
                        declaredField2.setAccessible(true);
                        int intValue = ((Integer) declaredField2.get(dialog)).intValue();
                        Field declaredField3 = cls2.getDeclaredField("mListenersHandler");
                        declaredField3.setAccessible(true);
                        ((Handler) declaredField3.get(dialog)).removeMessages(intValue);
                    }
                }
            } catch (Exception unused) {
            }
            if (z) {
                this.f6959g.destroy();
            }
            try {
                Field declaredField4 = Class.forName("android.webkit.BrowserFrame").getDeclaredField("sConfigCallback");
                declaredField4.setAccessible(true);
                ComponentCallbacks componentCallbacks = (ComponentCallbacks) declaredField4.get(null);
                if (componentCallbacks != null) {
                    declaredField4.set(null, null);
                    Field declaredField5 = Class.forName("android.view.ViewRoot").getDeclaredField("sConfigCallbacks");
                    declaredField5.setAccessible(true);
                    Object obj2 = declaredField5.get(null);
                    if (obj2 != null) {
                        List list = (List) obj2;
                        synchronized (list) {
                            list.remove(componentCallbacks);
                        }
                    }
                }
            } catch (Exception unused2) {
            }
        } else if (z) {
            this.f6958f.destroy();
        }
        TbsLog.i("WebView", "X5 GUID = " + QbSdk.b());
    }

    public boolean zoomIn() {
        return !this.f6957e ? this.f6959g.zoomIn() : this.f6958f.zoomIn();
    }

    public boolean zoomOut() {
        return !this.f6957e ? this.f6959g.zoomOut() : this.f6958f.zoomOut();
    }
}
