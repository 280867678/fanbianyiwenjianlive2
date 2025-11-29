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
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebChromeClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebSettingsExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.export.external.extension.proxy.X5ProxyWebViewClientExtension;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.stat.C4848b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.C4878d;
import com.tencent.smtt.utils.C4902i;
import com.tencent.smtt.utils.C4908n;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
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

    /* renamed from: a */
    public int f33437a;

    /* renamed from: b */
    public final String f33438b;

    /* renamed from: e */
    public boolean f33439e;

    /* renamed from: f */
    public IX5WebViewBase f33440f;

    /* renamed from: g */
    public C4804a f33441g;

    /* renamed from: h */
    public WebSettings f33442h;

    /* renamed from: i */
    public Context f33443i;

    /* renamed from: k */
    public boolean f33444k;
    public WebViewCallbackClient mWebViewCallbackClient;

    /* renamed from: n */
    public WebViewClient f33445n;

    /* renamed from: o */
    public WebChromeClient f33446o;

    /* renamed from: q */
    public final int f33447q;

    /* renamed from: r */
    public final int f33448r;

    /* renamed from: s */
    public final int f33449s;

    /* renamed from: t */
    public final String f33450t;

    /* renamed from: u */
    public final String f33451u;

    /* renamed from: x */
    public Object f33452x;

    /* renamed from: y */
    public View.OnLongClickListener f33453y;

    /* renamed from: c */
    public static final Lock f33429c = new ReentrantLock();

    /* renamed from: d */
    public static OutputStream f33430d = null;

    /* renamed from: j */
    public static Context f33431j = null;
    public static boolean mWebViewCreated = false;

    /* renamed from: l */
    public static C4908n f33432l = null;

    /* renamed from: m */
    public static Method f33433m = null;

    /* renamed from: p */
    public static String f33434p = null;
    public static boolean mSysWebviewCreated = false;

    /* renamed from: v */
    public static Paint f33435v = null;

    /* renamed from: w */
    public static boolean f33436w = true;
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

        /* renamed from: a */
        public IX5WebViewBase.HitTestResult f33465a;

        /* renamed from: b */
        public WebView.HitTestResult f33466b;

        public HitTestResult() {
            this.f33466b = null;
            this.f33465a = null;
            this.f33466b = null;
        }

        public HitTestResult(WebView.HitTestResult hitTestResult) {
            this.f33466b = null;
            this.f33465a = null;
            this.f33466b = hitTestResult;
        }

        public HitTestResult(IX5WebViewBase.HitTestResult hitTestResult) {
            this.f33466b = null;
            this.f33465a = hitTestResult;
            this.f33466b = null;
        }

        public String getExtra() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f33465a;
            if (hitTestResult != null) {
                return hitTestResult.getExtra();
            }
            WebView.HitTestResult hitTestResult2 = this.f33466b;
            return hitTestResult2 != null ? hitTestResult2.getExtra() : "";
        }

        public int getType() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f33465a;
            if (hitTestResult != null) {
                return hitTestResult.getType();
            }
            WebView.HitTestResult hitTestResult2 = this.f33466b;
            if (hitTestResult2 != null) {
                return hitTestResult2.getType();
            }
            return 0;
        }
    }

    /* loaded from: classes2.dex */
    public interface PictureListener {
        void onNewPicture(WebView webView, Picture picture);
    }

    /* loaded from: classes2.dex */
    public class WebViewTransport {

        /* renamed from: b */
        public WebView f33468b;

        public WebViewTransport() {
        }

        public synchronized WebView getWebView() {
            return this.f33468b;
        }

        public synchronized void setWebView(WebView webView) {
            this.f33468b = webView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.WebView$a */
    /* loaded from: classes2.dex */
    public class C4804a extends android.webkit.WebView {
        public C4804a(WebView webView, Context context) {
            this(context, null);
        }

        public C4804a(Context context, AttributeSet attributeSet) {
            super(WebView.this.m8062d(context), attributeSet);
            if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
                CookieSyncManager.createInstance(WebView.this.f33443i).startSync();
                try {
                    Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
                    declaredMethod.setAccessible(true);
                    ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new C4811e());
                    WebView.mSysWebviewCreated = true;
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: a */
        public void m8055a() {
            super.computeScroll();
        }

        /* renamed from: a */
        public void m8054a(int i, int i2, int i3, int i4) {
            super.onScrollChanged(i, i2, i3, i4);
        }

        @TargetApi(9)
        /* renamed from: a */
        public void m8052a(int i, int i2, boolean z, boolean z2) {
            if (Build.VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i, i2, z, z2);
            }
        }

        @TargetApi(9)
        /* renamed from: a */
        public boolean m8053a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
            if (Build.VERSION.SDK_INT >= 9) {
                return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
            }
            return false;
        }

        /* renamed from: a */
        public boolean m8051a(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        /* renamed from: b */
        public boolean m8050b(MotionEvent motionEvent) {
            return super.dispatchTouchEvent(motionEvent);
        }

        /* renamed from: c */
        public boolean m8049c(MotionEvent motionEvent) {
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
                if (!WebView.f33436w && WebView.f33435v != null) {
                    canvas.save();
                    canvas.drawPaint(WebView.f33435v);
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
            } catch (Exception e) {
                e.printStackTrace();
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
        public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.onOverScrolled(i, i2, z, z2, this);
            } else if (Build.VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i, i2, z, z2);
            }
        }

        @Override // android.webkit.WebView, android.view.View
        public void onScrollChanged(int i, int i2, int i3, int i4) {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.onScrollChanged(i, i2, i3, i4, this);
                return;
            }
            super.onScrollChanged(i, i2, i3, i4);
            WebView.this.onScrollChanged(i, i2, i3, i4);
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
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        }

        @Override // android.view.View
        @TargetApi(9)
        public boolean overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                return webViewCallbackClient.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z, this);
            }
            if (Build.VERSION.SDK_INT >= 9) {
                return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
            }
            return false;
        }

        @Override // android.webkit.WebView, android.view.View
        public void setOverScrollMode(int i) {
            try {
                super.setOverScrollMode(i);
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

    public WebView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, false);
    }

    @TargetApi(11)
    public WebView(Context context, AttributeSet attributeSet, int i, Map<String, Object> map, boolean z) {
        super(context, attributeSet, i);
        this.f33438b = "WebView";
        this.f33439e = false;
        this.f33442h = null;
        this.f33443i = null;
        this.f33437a = 0;
        this.f33444k = false;
        this.f33445n = null;
        this.f33446o = null;
        this.f33447q = 1;
        this.f33448r = 2;
        this.f33449s = 3;
        this.f33450t = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.f33451u = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.f33452x = null;
        this.f33453y = null;
        mWebViewCreated = true;
        if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.setWriteLogJIT(true);
            } else {
                TbsLog.setWriteLogJIT(false);
            }
            TbsLog.initIfNeed(context);
            if (context != null) {
                if (f33432l == null) {
                    f33432l = C4908n.m7487a(context);
                }
                if (f33432l.f33889a) {
                    TbsLog.m7613e("WebView", "sys WebView: debug.conf force syswebview", true);
                    QbSdk.m8199a(context, "debug.conf force syswebview!");
                }
                m8064c(context);
                this.f33443i = context;
                if (context != null) {
                    f33431j = context.getApplicationContext();
                }
                if (!this.f33439e || QbSdk.f33194a) {
                    this.f33440f = null;
                    if (TbsShareManager.isThirdPartyApp(this.f33443i)) {
                        this.f33441g = new C4804a(context, attributeSet);
                    } else {
                        this.f33441g = new C4804a(this, context);
                    }
                    TbsLog.m7612i("WebView", "SystemWebView Created Success! #2");
                    CookieManager.getInstance().m8218a(context, true, false);
                    CookieManager.getInstance().m8219a();
                    this.f33441g.setFocusableInTouchMode(true);
                    addView(this.f33441g, new FrameLayout.LayoutParams(-1, -1));
                    setDownloadListener(null);
                    TbsLog.writeLogToDisk();
                    C4828m.m7947a(context);
                } else {
                    this.f33440f = C4851u.m7803a().m7801a(true).m7735a(context);
                    IX5WebViewBase iX5WebViewBase = this.f33440f;
                    if (iX5WebViewBase == null || iX5WebViewBase.getView() == null) {
                        TbsLog.m7613e("WebView", "sys WebView: failed to createTBSWebview", true);
                        this.f33440f = null;
                        this.f33439e = false;
                        QbSdk.m8199a(context, "failed to createTBSWebview!");
                        m8064c(context);
                        if (TbsShareManager.isThirdPartyApp(this.f33443i)) {
                            this.f33441g = new C4804a(context, attributeSet);
                        } else {
                            this.f33441g = new C4804a(this, context);
                        }
                        TbsLog.m7612i("WebView", "SystemWebView Created Success! #1");
                        CookieManager.getInstance().m8218a(context, true, false);
                        CookieManager.getInstance().m8219a();
                        this.f33441g.setFocusableInTouchMode(true);
                        addView(this.f33441g, new FrameLayout.LayoutParams(-1, -1));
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
                        C4828m.m7947a(context);
                        return;
                    }
                    TbsLog.m7612i("WebView", "X5 WebView Created Success!!");
                    this.f33440f.getView().setFocusableInTouchMode(true);
                    m8075a(attributeSet);
                    addView(this.f33440f.getView(), new FrameLayout.LayoutParams(-1, -1));
                    this.f33440f.setDownloadListener(new C4808b(this, null, this.f33439e));
                    this.f33440f.getX5WebViewExtension().setWebViewClientExtension(new X5ProxyWebViewClientExtension(C4851u.m7803a().m7801a(true).m7691k()) { // from class: com.tencent.smtt.sdk.WebView.1
                        @Override // com.tencent.smtt.export.external.extension.proxy.ProxyWebViewClientExtension, com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension
                        public void invalidate() {
                        }

                        @Override // com.tencent.smtt.export.external.extension.proxy.ProxyWebViewClientExtension, com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension
                        public void onScrollChanged(int i2, int i3, int i4, int i5) {
                            super.onScrollChanged(i2, i3, i4, i5);
                            WebView.this.onScrollChanged(i4, i5, i2, i3);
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
                if ((TbsConfig.APP_QQ.equals(this.f33443i.getApplicationInfo().packageName) || TbsConfig.APP_WX.equals(this.f33443i.getApplicationInfo().packageName)) && C4810d.m8036a(true).m8027h() && Build.VERSION.SDK_INT >= 11) {
                    setLayerType(1, null);
                }
                if (this.f33440f != null) {
                    TbsLog.writeLogToDisk();
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        int i2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                        if (i2 <= 0 || i2 == C4828m.m7949a().m7897h(context) || i2 != C4828m.m7949a().m7895i(context)) {
                            TbsLog.m7612i("WebView", "webview construction #1 deCoupleCoreVersion is " + i2 + " getTbsCoreShareDecoupleCoreVersion is " + C4828m.m7949a().m7897h(context) + " getTbsCoreInstalledVerInNolock is " + C4828m.m7949a().m7895i(context));
                        } else {
                            C4828m.m7949a().m7888n(context);
                        }
                    }
                }
                QbSdk.continueLoadSo(context);
                return;
            }
            throw new IllegalArgumentException("Invalid context argument");
        }
        this.f33443i = context;
        this.f33440f = null;
        this.f33439e = false;
        QbSdk.m8199a(context, "failed to createTBSWebview!");
        this.f33441g = new C4804a(context, attributeSet);
        CookieManager.getInstance().m8218a(context, true, false);
        CookieSyncManager.createInstance(this.f33443i).startSync();
        try {
            Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
            declaredMethod.setAccessible(true);
            ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new C4811e());
            mSysWebviewCreated = true;
        } catch (Exception unused) {
        }
        CookieManager.getInstance().m8219a();
        this.f33441g.setFocusableInTouchMode(true);
        addView(this.f33441g, new FrameLayout.LayoutParams(-1, -1));
        TbsLog.m7612i("WebView", "SystemWebView Created Success! #3");
        TbsLog.m7613e("WebView", "sys WebView: IsSysWebViewForcedByOuter = true", true);
        TbsCoreLoadStat.getInstance().m8178a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, new Throwable());
    }

    public WebView(Context context, AttributeSet attributeSet, int i, boolean z) {
        this(context, attributeSet, i, null, z);
    }

    public WebView(Context context, boolean z) {
        super(context);
        this.f33438b = "WebView";
        this.f33439e = false;
        this.f33442h = null;
        this.f33443i = null;
        this.f33437a = 0;
        this.f33444k = false;
        this.f33445n = null;
        this.f33446o = null;
        this.f33447q = 1;
        this.f33448r = 2;
        this.f33449s = 3;
        this.f33450t = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.f33451u = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.f33452x = null;
        this.f33453y = null;
    }

    /* renamed from: a */
    private void m8075a(AttributeSet attributeSet) {
        View view;
        if (attributeSet != null) {
            try {
                int attributeCount = attributeSet.getAttributeCount();
                for (int i = 0; i < attributeCount; i++) {
                    if (attributeSet.getAttributeName(i).equalsIgnoreCase("scrollbars")) {
                        int[] intArray = getResources().getIntArray(16842974);
                        int attributeIntValue = attributeSet.getAttributeIntValue(i, -1);
                        if (attributeIntValue == intArray[1]) {
                            this.f33440f.getView().setVerticalScrollBarEnabled(false);
                            view = this.f33440f.getView();
                        } else if (attributeIntValue == intArray[2]) {
                            this.f33440f.getView().setVerticalScrollBarEnabled(false);
                        } else if (attributeIntValue == intArray[3]) {
                            view = this.f33440f.getView();
                        }
                        view.setHorizontalScrollBarEnabled(false);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    private boolean m8074a(View view) {
        Object a;
        Context context = this.f33443i;
        if ((context == null || getTbsCoreVersion(context) <= 36200) && (a = C4902i.m7518a(this.f33452x, "onLongClick", new Class[]{View.class}, view)) != null) {
            return ((Boolean) a).booleanValue();
        }
        return false;
    }

    /* renamed from: b */
    private boolean m8067b(Context context) {
        try {
            return context.getPackageName().indexOf(TbsConfig.APP_QQ) >= 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    private void m8064c(Context context) {
        if (QbSdk.f33202i && TbsShareManager.isThirdPartyApp(context)) {
            TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
        }
        C4851u a = C4851u.m7803a();
        a.m7802a(context);
        this.f33439e = a.m7800b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Context m8062d(Context context) {
        int i = Build.VERSION.SDK_INT;
        return (i < 21 || i > 22) ? context : context.createConfigurationContext(new Configuration());
    }

    /* renamed from: d */
    public static void m8063d() {
        try {
            new Thread(new Runnable() { // from class: com.tencent.smtt.sdk.WebView.8
                @Override // java.lang.Runnable
                public void run() {
                    if (WebView.f33431j == null) {
                        TbsLog.m7616d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--mAppContext == null");
                        return;
                    }
                    C4810d a = C4810d.m8036a(true);
                    if (C4810d.f33493b) {
                        TbsLog.m7616d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--needReboot = true");
                        return;
                    }
                    C4826k a2 = C4826k.m7971a(WebView.f33431j);
                    int c = a2.m7963c();
                    TbsLog.m7616d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--installStatus = " + c);
                    if (c == 2) {
                        TbsLog.m7616d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--install setTbsNeedReboot true");
                        a.m8037a(String.valueOf(a2.m7967b()));
                        a.m8033b(true);
                        return;
                    }
                    int b = a2.m7964b("copy_status");
                    TbsLog.m7616d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copyStatus = " + b);
                    if (b == 1) {
                        TbsLog.m7616d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copy setTbsNeedReboot true");
                        a.m8037a(String.valueOf(a2.m7960c("copy_core_ver")));
                        a.m8033b(true);
                    } else if (C4851u.m7803a().m7800b()) {
                    } else {
                        if (c == 3 || b == 3) {
                            TbsLog.m7616d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--setTbsNeedReboot true");
                            a.m8037a(String.valueOf(C4810d.m8031d()));
                            a.m8033b(true);
                        }
                    }
                }
            }).start();
        } catch (Throwable th) {
            TbsLog.m7614e("webview", "updateRebootStatus excpetion: " + th);
        }
    }

    @Deprecated
    public static void disablePlatformNotifications() {
        if (!C4851u.m7803a().m7800b()) {
            C4902i.m7517a("android.webkit.WebView", "disablePlatformNotifications");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    private int m8060e(Context context) {
        FileLock a;
        Throwable th;
        Exception e;
        StringBuilder sb;
        FileOutputStream b = FileUtil.m7631b(context, true, "tbslock.txt");
        if (b == null || (a = FileUtil.m7651a(context, b)) == null) {
            return -1;
        }
        if (f33429c.tryLock()) {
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
                                } catch (IOException e2) {
                                    e = e2;
                                    sb = new StringBuilder();
                                    sb.append("TbsInstaller--getTbsCorePV IOException=");
                                    sb.append(e.toString());
                                    TbsLog.m7614e("getTbsCorePV", sb.toString());
                                    f33429c.unlock();
                                    FileUtil.m7634a(a, b);
                                    return -1;
                                }
                            } else {
                                int parseInt = Integer.parseInt(property);
                                try {
                                    fileInputStream3.close();
                                } catch (IOException e3) {
                                    TbsLog.m7614e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e3.toString());
                                }
                                f33429c.unlock();
                                FileUtil.m7634a(a, b);
                                return parseInt;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            fileInputStream2 = fileInputStream3;
                            TbsLog.m7614e("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
                            fileInputStream = fileInputStream2;
                            if (fileInputStream2 != null) {
                                try {
                                    fileInputStream2.close();
                                    fileInputStream = fileInputStream2;
                                } catch (IOException e5) {
                                    e = e5;
                                    sb = new StringBuilder();
                                    sb.append("TbsInstaller--getTbsCorePV IOException=");
                                    sb.append(e.toString());
                                    TbsLog.m7614e("getTbsCorePV", sb.toString());
                                    f33429c.unlock();
                                    FileUtil.m7634a(a, b);
                                    return -1;
                                }
                            }
                            f33429c.unlock();
                            FileUtil.m7634a(a, b);
                            return -1;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream3;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e6) {
                                    TbsLog.m7614e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e6.toString());
                                }
                            }
                            f33429c.unlock();
                            FileUtil.m7634a(a, b);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e7) {
                e = e7;
            }
            f33429c.unlock();
            FileUtil.m7634a(a, b);
            return -1;
        }
        FileUtil.m7634a(a, b);
        return -1;
    }

    @Deprecated
    public static void enablePlatformNotifications() {
        if (!C4851u.m7803a().m7800b()) {
            C4902i.m7517a("android.webkit.WebView", "enablePlatformNotifications");
        }
    }

    /* renamed from: f */
    private void m8058f(Context context) {
        try {
            File tbsFolderDir = QbSdk.getTbsFolderDir(context);
            File file = new File(tbsFolderDir + File.separator + "core_private", "pv.db");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            TbsLog.m7612i("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
        }
    }

    public static String findAddress(String str) {
        if (!C4851u.m7803a().m7800b()) {
            return android.webkit.WebView.findAddress(str);
        }
        return null;
    }

    public static String getCrashExtraMessage(Context context) {
        Map<String, Object> map;
        if (context == null) {
            return "";
        }
        String str = "tbs_core_version:" + QbSdk.getTbsVersionForCrash(context) + ";tbs_sdk_version:43939;";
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
        sb.append(C4810d.m8036a(true).m8030e());
        sb.append("\n");
        sb.append(str);
        if (!TbsShareManager.isThirdPartyApp(context) && (map = QbSdk.f33207n) != null && map.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) && QbSdk.f33207n.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY)) {
            sb.append("\n");
            sb.append("weapp_id:" + QbSdk.f33207n.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) + ";" + TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY + ":" + QbSdk.f33207n.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY) + ";");
        }
        return sb.length() > 8192 ? sb.substring(sb.length() - 8192) : sb.toString();
    }

    public static PackageInfo getCurrentWebViewPackage() {
        if (C4851u.m7803a().m7800b() || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            return (PackageInfo) C4902i.m7517a("android.webkit.WebView", "getCurrentWebViewPackage");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Deprecated
    public static synchronized Object getPluginList() {
        synchronized (WebView.class) {
            if (C4851u.m7803a().m7800b()) {
                return null;
            }
            return C4902i.m7517a("android.webkit.WebView", "getPluginList");
        }
    }

    public static int getTbsCoreVersion(Context context) {
        return QbSdk.getTbsVersion(context);
    }

    public static boolean getTbsNeedReboot() {
        m8063d();
        return C4810d.m8036a(true).m8029f();
    }

    public static int getTbsSDKVersion(Context context) {
        return 43939;
    }

    /* renamed from: h */
    private long m8056h() {
        long j;
        synchronized (QbSdk.f33201h) {
            if (QbSdk.f33198e) {
                QbSdk.f33200g += System.currentTimeMillis() - QbSdk.f33199f;
                TbsLog.m7616d("sdkreport", "pv report, WebView.getWifiConnectedTime QbSdk.sWifiConnectedTime=" + QbSdk.f33200g);
            }
            j = QbSdk.f33200g / 1000;
            QbSdk.f33200g = 0L;
            QbSdk.f33199f = System.currentTimeMillis();
        }
        return j;
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                C4902i.m7521a(Class.forName("android.webkit.WebView"), "setDataDirectorySuffix", (Class<?>[]) new Class[]{String.class}, str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        HashMap hashMap = new HashMap();
        hashMap.put("data_directory_suffix", str);
        QbSdk.initTbsSettings(hashMap);
    }

    public static synchronized void setSysDayOrNight(boolean z) {
        int i;
        Paint paint;
        synchronized (WebView.class) {
            if (z != f33436w) {
                f33436w = z;
                if (f33435v == null) {
                    f33435v = new Paint();
                    f33435v.setColor(NIGHT_MODE_COLOR);
                }
                if (!z) {
                    if (f33435v.getAlpha() != NIGHT_MODE_ALPHA) {
                        paint = f33435v;
                        i = NIGHT_MODE_ALPHA;
                        paint.setAlpha(i);
                    }
                    return;
                }
                i = 255;
                if (f33435v.getAlpha() != 255) {
                    paint = f33435v;
                    paint.setAlpha(i);
                }
                return;
            }
        }
    }

    public static void setWebContentsDebuggingEnabled(boolean z) {
        C4851u a = C4851u.m7803a();
        if (a != null && a.m7800b()) {
            a.m7798c().m7723a(z);
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                f33433m = Class.forName("android.webkit.WebView").getDeclaredMethod("setWebContentsDebuggingEnabled", Boolean.TYPE);
                if (f33433m != null) {
                    f33433m.setAccessible(true);
                    f33433m.invoke(null, Boolean.valueOf(z));
                }
            } catch (Exception e) {
                TbsLog.m7614e("QbSdk", "Exception:" + e.getStackTrace());
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m8077a() {
        String str;
        String str2;
        boolean z;
        Bundle sdkQBStatisticsInfo;
        if (!this.f33444k && this.f33437a != 0) {
            this.f33444k = true;
            String str3 = "";
            if (!this.f33439e || (sdkQBStatisticsInfo = this.f33440f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                str2 = str3;
                str = str2;
            } else {
                str3 = sdkQBStatisticsInfo.getString("guid");
                str2 = sdkQBStatisticsInfo.getString("qua2");
                str = sdkQBStatisticsInfo.getString("lc");
            }
            if (TbsConfig.APP_QZONE.equals(this.f33443i.getApplicationInfo().packageName)) {
                int e = m8060e(this.f33443i);
                if (e == -1) {
                    e = this.f33437a;
                }
                this.f33437a = e;
                m8058f(this.f33443i);
            }
            try {
                z = this.f33440f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.m7608w("tbsOnDetachedFromWindow", "exception: " + th);
                z = false;
            }
            C4848b.m7813a(this.f33443i, str3, str2, str, this.f33437a, this.f33439e, m8056h(), z);
            this.f33437a = 0;
            this.f33444k = false;
        }
        super.onDetachedFromWindow();
    }

    /* renamed from: a */
    public void m8076a(Context context) {
        int e;
        String str;
        if (m8060e(context) != -1) {
            str = "PV=" + String.valueOf(e + 1);
        } else {
            str = "PV=1";
        }
        File file = new File(QbSdk.getTbsFolderDir(context) + File.separator + "core_private", "pv.db");
        try {
            file.getParentFile().mkdirs();
            if (!file.isFile() || !file.exists()) {
                file.createNewFile();
            }
            f33430d = new FileOutputStream(file, false);
            f33430d.write(str.getBytes());
            if (f33430d != null) {
                f33430d.flush();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m8073a(android.webkit.WebView webView) {
        boolean z = this.f33439e;
    }

    /* renamed from: a */
    public void m8072a(IX5WebViewBase iX5WebViewBase) {
        this.f33440f = iX5WebViewBase;
    }

    public void addJavascriptInterface(Object obj, String str) {
        if (!this.f33439e) {
            this.f33441g.addJavascriptInterface(obj, str);
        } else {
            this.f33440f.addJavascriptInterface(obj, str);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (!this.f33439e) {
            this.f33441g.addView(view);
            return;
        }
        View view2 = this.f33440f.getView();
        try {
            Method a = C4902i.m7519a(view2, "addView", View.class);
            a.setAccessible(true);
            a.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public android.webkit.WebView m8068b() {
        if (!this.f33439e) {
            return this.f33441g;
        }
        return null;
    }

    /* renamed from: c */
    public IX5WebViewBase m8065c() {
        return this.f33440f;
    }

    public boolean canGoBack() {
        return !this.f33439e ? this.f33441g.canGoBack() : this.f33440f.canGoBack();
    }

    public boolean canGoBackOrForward(int i) {
        return !this.f33439e ? this.f33441g.canGoBackOrForward(i) : this.f33440f.canGoBackOrForward(i);
    }

    public boolean canGoForward() {
        return !this.f33439e ? this.f33441g.canGoForward() : this.f33440f.canGoForward();
    }

    @Deprecated
    public boolean canZoomIn() {
        Object a;
        if (this.f33439e) {
            return this.f33440f.canZoomIn();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C4902i.m7520a(this.f33441g, "canZoomIn")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @Deprecated
    public boolean canZoomOut() {
        Object a;
        if (this.f33439e) {
            return this.f33440f.canZoomOut();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C4902i.m7520a(this.f33441g, "canZoomOut")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @Deprecated
    public Picture capturePicture() {
        if (this.f33439e) {
            return this.f33440f.capturePicture();
        }
        Object a = C4902i.m7520a(this.f33441g, "capturePicture");
        if (a == null) {
            return null;
        }
        return (Picture) a;
    }

    public void clearCache(boolean z) {
        if (!this.f33439e) {
            this.f33441g.clearCache(z);
        } else {
            this.f33440f.clearCache(z);
        }
    }

    public void clearFormData() {
        if (!this.f33439e) {
            this.f33441g.clearFormData();
        } else {
            this.f33440f.clearFormData();
        }
    }

    public void clearHistory() {
        if (!this.f33439e) {
            this.f33441g.clearHistory();
        } else {
            this.f33440f.clearHistory();
        }
    }

    @TargetApi(3)
    public void clearMatches() {
        if (!this.f33439e) {
            this.f33441g.clearMatches();
        } else {
            this.f33440f.clearMatches();
        }
    }

    public void clearSslPreferences() {
        if (!this.f33439e) {
            this.f33441g.clearSslPreferences();
        } else {
            this.f33440f.clearSslPreferences();
        }
    }

    @Deprecated
    public void clearView() {
        if (!this.f33439e) {
            C4902i.m7520a(this.f33441g, "clearView");
        } else {
            this.f33440f.clearView();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        try {
            if (this.f33439e) {
                Method a = C4902i.m7519a(this.f33440f.getView(), "computeHorizontalScrollExtent", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f33440f.getView(), new Object[0])).intValue();
            }
            Method a2 = C4902i.m7519a(this.f33441g, "computeHorizontalScrollExtent", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f33441g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        try {
            if (this.f33439e) {
                Method a = C4902i.m7519a(this.f33440f.getView(), "computeHorizontalScrollOffset", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f33440f.getView(), new Object[0])).intValue();
            }
            Method a2 = C4902i.m7519a(this.f33441g, "computeHorizontalScrollOffset", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f33441g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        try {
            if (this.f33439e) {
                return ((Integer) C4902i.m7518a(this.f33440f.getView(), "computeHorizontalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a = C4902i.m7519a(this.f33441g, "computeHorizontalScrollRange", new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.f33441g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.f33439e) {
            this.f33441g.computeScroll();
        } else {
            this.f33440f.computeScroll();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        try {
            if (this.f33439e) {
                Method a = C4902i.m7519a(this.f33440f.getView(), "computeVerticalScrollExtent", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f33440f.getView(), new Object[0])).intValue();
            }
            Method a2 = C4902i.m7519a(this.f33441g, "computeVerticalScrollExtent", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f33441g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        try {
            if (this.f33439e) {
                Method a = C4902i.m7519a(this.f33440f.getView(), "computeVerticalScrollOffset", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f33440f.getView(), new Object[0])).intValue();
            }
            Method a2 = C4902i.m7519a(this.f33441g, "computeVerticalScrollOffset", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f33441g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        try {
            if (this.f33439e) {
                return ((Integer) C4902i.m7518a(this.f33440f.getView(), "computeVerticalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a = C4902i.m7519a(this.f33441g, "computeVerticalScrollRange", new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.f33441g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public WebBackForwardList copyBackForwardList() {
        return this.f33439e ? WebBackForwardList.m8083a(this.f33440f.copyBackForwardList()) : WebBackForwardList.m8084a(this.f33441g.copyBackForwardList());
    }

    public Object createPrintDocumentAdapter(String str) {
        if (this.f33439e) {
            try {
                return this.f33440f.createPrintDocumentAdapter(str);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        } else if (Build.VERSION.SDK_INT < 21) {
            return null;
        } else {
            return C4902i.m7518a(this.f33441g, "createPrintDocumentAdapter", new Class[]{String.class}, str);
        }
    }

    public void customDiskCachePathEnabled(boolean z, String str) {
        if (this.f33439e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("enabled", z);
            bundle.putString("path", str);
            getX5WebViewExtension().invokeMiscMethod("customDiskCachePathEnabled", bundle);
        }
    }

    public void destroy() {
        try {
            if ("com.xunmeng.pinduoduo".equals(this.f33443i.getApplicationInfo().packageName)) {
                new Thread("WebviewDestroy") { // from class: com.tencent.smtt.sdk.WebView.2
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        WebView.this.tbsWebviewDestroy(false);
                    }
                }.start();
                if (this.f33439e) {
                    this.f33440f.destroy();
                } else {
                    this.f33441g.destroy();
                }
            } else {
                tbsWebviewDestroy(true);
            }
        } catch (Throwable unused) {
            tbsWebviewDestroy(true);
        }
    }

    public void documentHasImages(Message message) {
        if (!this.f33439e) {
            this.f33441g.documentHasImages(message);
        } else {
            this.f33440f.documentHasImages(message);
        }
    }

    public void dumpViewHierarchyWithProperties(BufferedWriter bufferedWriter, int i) {
        if (!this.f33439e) {
            C4902i.m7518a(this.f33441g, "dumpViewHierarchyWithProperties", new Class[]{BufferedWriter.class, Integer.TYPE}, bufferedWriter, Integer.valueOf(i));
        } else {
            this.f33440f.dumpViewHierarchyWithProperties(bufferedWriter, i);
        }
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (this.f33439e) {
            try {
                Method a = C4902i.m7519a(this.f33440f.getView(), "evaluateJavascript", String.class, ValueCallback.class);
                a.setAccessible(true);
                a.invoke(this.f33440f.getView(), str, valueCallback);
            } catch (Exception e) {
                e.printStackTrace();
                loadUrl(str);
            }
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                Method declaredMethod = Class.forName("android.webkit.WebView").getDeclaredMethod("evaluateJavascript", String.class, ValueCallback.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this.f33441g, str, valueCallback);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Deprecated
    public int findAll(String str) {
        if (this.f33439e) {
            return this.f33440f.findAll(str);
        }
        Object a = C4902i.m7518a(this.f33441g, "findAll", new Class[]{String.class}, str);
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    @TargetApi(16)
    public void findAllAsync(String str) {
        if (this.f33439e) {
            this.f33440f.findAllAsync(str);
        } else if (Build.VERSION.SDK_INT >= 16) {
            C4902i.m7518a(this.f33441g, "findAllAsync", new Class[]{String.class}, str);
        }
    }

    public View findHierarchyView(String str, int i) {
        return !this.f33439e ? (View) C4902i.m7518a(this.f33441g, "findHierarchyView", new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i)) : this.f33440f.findHierarchyView(str, i);
    }

    @TargetApi(3)
    public void findNext(boolean z) {
        if (!this.f33439e) {
            this.f33441g.findNext(z);
        } else {
            this.f33440f.findNext(z);
        }
    }

    public void flingScroll(int i, int i2) {
        if (!this.f33439e) {
            this.f33441g.flingScroll(i, i2);
        } else {
            this.f33440f.flingScroll(i, i2);
        }
    }

    @Deprecated
    public void freeMemory() {
        if (!this.f33439e) {
            C4902i.m7520a(this.f33441g, "freeMemory");
        } else {
            this.f33440f.freeMemory();
        }
    }

    public SslCertificate getCertificate() {
        return !this.f33439e ? this.f33441g.getCertificate() : this.f33440f.getCertificate();
    }

    public int getContentHeight() {
        return !this.f33439e ? this.f33441g.getContentHeight() : this.f33440f.getContentHeight();
    }

    public int getContentWidth() {
        if (this.f33439e) {
            return this.f33440f.getContentWidth();
        }
        Object a = C4902i.m7520a(this.f33441g, "getContentWidth");
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    public Bitmap getFavicon() {
        return !this.f33439e ? this.f33441g.getFavicon() : this.f33440f.getFavicon();
    }

    public HitTestResult getHitTestResult() {
        return !this.f33439e ? new HitTestResult(this.f33441g.getHitTestResult()) : new HitTestResult(this.f33440f.getHitTestResult());
    }

    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        return !this.f33439e ? this.f33441g.getHttpAuthUsernamePassword(str, str2) : this.f33440f.getHttpAuthUsernamePassword(str, str2);
    }

    @TargetApi(3)
    public String getOriginalUrl() {
        return !this.f33439e ? this.f33441g.getOriginalUrl() : this.f33440f.getOriginalUrl();
    }

    public int getProgress() {
        return !this.f33439e ? this.f33441g.getProgress() : this.f33440f.getProgress();
    }

    public boolean getRendererPriorityWaivedWhenNotVisible() {
        Object a;
        try {
            if (!this.f33439e && Build.VERSION.SDK_INT >= 26 && (a = C4902i.m7520a(this.f33441g, "getRendererPriorityWaivedWhenNotVisible")) != null) {
                return ((Boolean) a).booleanValue();
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getRendererRequestedPriority() {
        Object a;
        try {
            if (!this.f33439e && Build.VERSION.SDK_INT >= 26 && (a = C4902i.m7520a(this.f33441g, "getRendererRequestedPriority")) != null) {
                return ((Integer) a).intValue();
            }
            return 0;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Deprecated
    public float getScale() {
        if (this.f33439e) {
            return this.f33440f.getScale();
        }
        Object a = C4902i.m7520a(this.f33441g, "getScale");
        if (a == null) {
            return 0.0f;
        }
        return ((Float) a).floatValue();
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
        WebSettings webSettings = this.f33442h;
        if (webSettings != null) {
            return webSettings;
        }
        WebSettings webSettings2 = this.f33439e ? new WebSettings(this.f33440f.getSettings()) : new WebSettings(this.f33441g.getSettings());
        this.f33442h = webSettings2;
        return webSettings2;
    }

    public IX5WebSettingsExtension getSettingsExtension() {
        if (!this.f33439e) {
            return null;
        }
        return this.f33440f.getX5WebViewExtension().getSettingsExtension();
    }

    public int getSysNightModeAlpha() {
        return NIGHT_MODE_ALPHA;
    }

    public String getTitle() {
        return !this.f33439e ? this.f33441g.getTitle() : this.f33440f.getTitle();
    }

    public String getUrl() {
        return !this.f33439e ? this.f33441g.getUrl() : this.f33440f.getUrl();
    }

    public View getView() {
        return !this.f33439e ? this.f33441g : this.f33440f.getView();
    }

    public int getVisibleTitleHeight() {
        if (this.f33439e) {
            return this.f33440f.getVisibleTitleHeight();
        }
        Object a = C4902i.m7520a(this.f33441g, "getVisibleTitleHeight");
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    public WebChromeClient getWebChromeClient() {
        return this.f33446o;
    }

    public IX5WebChromeClientExtension getWebChromeClientExtension() {
        if (!this.f33439e) {
            return null;
        }
        return this.f33440f.getX5WebViewExtension().getWebChromeClientExtension();
    }

    public int getWebScrollX() {
        return this.f33439e ? this.f33440f.getView().getScrollX() : this.f33441g.getScrollX();
    }

    public int getWebScrollY() {
        return this.f33439e ? this.f33440f.getView().getScrollY() : this.f33441g.getScrollY();
    }

    public WebViewClient getWebViewClient() {
        return this.f33445n;
    }

    public IX5WebViewClientExtension getWebViewClientExtension() {
        if (!this.f33439e) {
            return null;
        }
        return this.f33440f.getX5WebViewExtension().getWebViewClientExtension();
    }

    public IX5WebViewBase.HitTestResult getX5HitTestResult() {
        if (!this.f33439e) {
            return null;
        }
        return this.f33440f.getHitTestResult();
    }

    public IX5WebViewExtension getX5WebViewExtension() {
        if (!this.f33439e) {
            return null;
        }
        return this.f33440f.getX5WebViewExtension();
    }

    @Deprecated
    public View getZoomControls() {
        return !this.f33439e ? (View) C4902i.m7520a(this.f33441g, "getZoomControls") : this.f33440f.getZoomControls();
    }

    public void goBack() {
        if (!this.f33439e) {
            this.f33441g.goBack();
        } else {
            this.f33440f.goBack();
        }
    }

    public void goBackOrForward(int i) {
        if (!this.f33439e) {
            this.f33441g.goBackOrForward(i);
        } else {
            this.f33440f.goBackOrForward(i);
        }
    }

    public void goForward() {
        if (!this.f33439e) {
            this.f33441g.goForward();
        } else {
            this.f33440f.goForward();
        }
    }

    public void invokeZoomPicker() {
        if (!this.f33439e) {
            this.f33441g.invokeZoomPicker();
        } else {
            this.f33440f.invokeZoomPicker();
        }
    }

    public boolean isDayMode() {
        return f33436w;
    }

    public boolean isPrivateBrowsingEnabled() {
        Object a;
        if (this.f33439e) {
            return this.f33440f.isPrivateBrowsingEnable();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C4902i.m7520a(this.f33441g, "isPrivateBrowsingEnabled")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public void loadData(String str, String str2, String str3) {
        if (!this.f33439e) {
            this.f33441g.loadData(str, str2, str3);
        } else {
            this.f33440f.loadData(str, str2, str3);
        }
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!this.f33439e) {
            this.f33441g.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            this.f33440f.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    public void loadUrl(String str) {
        boolean z = this.f33439e;
        if (str != null && !showDebugView(str)) {
            if (!this.f33439e) {
                this.f33441g.loadUrl(str);
            } else {
                this.f33440f.loadUrl(str);
            }
        }
    }

    @TargetApi(8)
    public void loadUrl(String str, Map<String, String> map) {
        boolean z = this.f33439e;
        if (str != null && !showDebugView(str)) {
            if (this.f33439e) {
                this.f33440f.loadUrl(str, map);
            } else if (Build.VERSION.SDK_INT >= 8) {
                this.f33441g.loadUrl(str, map);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        try {
            if ("com.xunmeng.pinduoduo".equals(this.f33443i.getApplicationInfo().packageName)) {
                new Thread("onDetachedFromWindow") { // from class: com.tencent.smtt.sdk.WebView.7
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            WebView.this.m8077a();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }.start();
            } else {
                m8077a();
            }
        } catch (Throwable unused) {
            m8077a();
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        View.OnLongClickListener onLongClickListener = this.f33453y;
        if (onLongClickListener == null || !onLongClickListener.onLongClick(view)) {
            return m8074a(view);
        }
        return true;
    }

    public void onPause() {
        if (!this.f33439e) {
            C4902i.m7520a(this.f33441g, "onPause");
        } else {
            this.f33440f.onPause();
        }
    }

    public void onResume() {
        if (!this.f33439e) {
            C4902i.m7520a(this.f33441g, "onResume");
        } else {
            this.f33440f.onResume();
        }
    }

    @Override // android.view.View
    @TargetApi(11)
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 21 && m8067b(this.f33443i) && isHardwareAccelerated() && i > 0 && i2 > 0) {
            getLayerType();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        String str;
        String str2;
        boolean z;
        Bundle sdkQBStatisticsInfo;
        Context context = this.f33443i;
        if (context == null) {
            super.onVisibilityChanged(view, i);
            return;
        }
        if (f33434p == null) {
            f33434p = context.getApplicationInfo().packageName;
        }
        String str3 = f33434p;
        if (str3 == null || (!str3.equals(TbsConfig.APP_WX) && !f33434p.equals(TbsConfig.APP_QQ))) {
            if (!(i == 0 || this.f33444k || this.f33437a == 0)) {
                this.f33444k = true;
                String str4 = "";
                if (!this.f33439e || (sdkQBStatisticsInfo = this.f33440f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                    str2 = str4;
                    str = str2;
                } else {
                    str4 = sdkQBStatisticsInfo.getString("guid");
                    str2 = sdkQBStatisticsInfo.getString("qua2");
                    str = sdkQBStatisticsInfo.getString("lc");
                }
                if (TbsConfig.APP_QZONE.equals(this.f33443i.getApplicationInfo().packageName)) {
                    int e = m8060e(this.f33443i);
                    if (e == -1) {
                        e = this.f33437a;
                    }
                    this.f33437a = e;
                    m8058f(this.f33443i);
                }
                try {
                    z = this.f33440f.getX5WebViewExtension().isX5CoreSandboxMode();
                } catch (Throwable th) {
                    TbsLog.m7608w("onVisibilityChanged", "exception: " + th);
                    z = false;
                }
                C4848b.m7813a(this.f33443i, str4, str2, str, this.f33437a, this.f33439e, m8056h(), z);
                this.f33437a = 0;
                this.f33444k = false;
            }
            super.onVisibilityChanged(view, i);
            return;
        }
        super.onVisibilityChanged(view, i);
    }

    public boolean overlayHorizontalScrollbar() {
        return !this.f33439e ? this.f33441g.overlayHorizontalScrollbar() : this.f33440f.overlayHorizontalScrollbar();
    }

    public boolean overlayVerticalScrollbar() {
        return this.f33439e ? this.f33440f.overlayVerticalScrollbar() : this.f33441g.overlayVerticalScrollbar();
    }

    public boolean pageDown(boolean z) {
        return !this.f33439e ? this.f33441g.pageDown(z) : this.f33440f.pageDown(z, -1);
    }

    public boolean pageUp(boolean z) {
        return !this.f33439e ? this.f33441g.pageUp(z) : this.f33440f.pageUp(z, -1);
    }

    public void pauseTimers() {
        if (!this.f33439e) {
            this.f33441g.pauseTimers();
        } else {
            this.f33440f.pauseTimers();
        }
    }

    @TargetApi(5)
    public void postUrl(String str, byte[] bArr) {
        if (!this.f33439e) {
            this.f33441g.postUrl(str, bArr);
        } else {
            this.f33440f.postUrl(str, bArr);
        }
    }

    @Deprecated
    public void refreshPlugins(boolean z) {
        if (!this.f33439e) {
            C4902i.m7518a(this.f33441g, "refreshPlugins", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } else {
            this.f33440f.refreshPlugins(z);
        }
    }

    public void reload() {
        if (!this.f33439e) {
            this.f33441g.reload();
        } else {
            this.f33440f.reload();
        }
    }

    @TargetApi(11)
    public void removeJavascriptInterface(String str) {
        if (this.f33439e) {
            this.f33440f.removeJavascriptInterface(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C4902i.m7518a(this.f33441g, "removeJavascriptInterface", new Class[]{String.class}, str);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (!this.f33439e) {
            this.f33441g.removeView(view);
            return;
        }
        View view2 = this.f33440f.getView();
        try {
            Method a = C4902i.m7519a(view2, "removeView", View.class);
            a.setAccessible(true);
            a.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    public JSONObject reportInitPerformance(long j, int i, long j2, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("IS_X5", this.f33439e);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.f33439e) {
            View view2 = this.f33440f.getView();
            if (!(view2 instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view2;
            if (view == this) {
                view = view2;
            }
            return viewGroup.requestChildRectangleOnScreen(view, rect, z);
        }
        C4804a aVar = this.f33441g;
        if (view == this) {
            view = aVar;
        }
        return aVar.requestChildRectangleOnScreen(view, rect, z);
    }

    public void requestFocusNodeHref(Message message) {
        if (!this.f33439e) {
            this.f33441g.requestFocusNodeHref(message);
        } else {
            this.f33440f.requestFocusNodeHref(message);
        }
    }

    public void requestImageRef(Message message) {
        if (!this.f33439e) {
            this.f33441g.requestImageRef(message);
        } else {
            this.f33440f.requestImageRef(message);
        }
    }

    @Deprecated
    public boolean restorePicture(Bundle bundle, File file) {
        if (this.f33439e) {
            return this.f33440f.restorePicture(bundle, file);
        }
        Object a = C4902i.m7518a(this.f33441g, "restorePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public WebBackForwardList restoreState(Bundle bundle) {
        return !this.f33439e ? WebBackForwardList.m8084a(this.f33441g.restoreState(bundle)) : WebBackForwardList.m8083a(this.f33440f.restoreState(bundle));
    }

    public void resumeTimers() {
        if (!this.f33439e) {
            this.f33441g.resumeTimers();
        } else {
            this.f33440f.resumeTimers();
        }
    }

    @Deprecated
    public void savePassword(String str, String str2, String str3) {
        if (!this.f33439e) {
            C4902i.m7518a(this.f33441g, "savePassword", new Class[]{String.class, String.class, String.class}, str, str2, str3);
        } else {
            this.f33440f.savePassword(str, str2, str3);
        }
    }

    @Deprecated
    public boolean savePicture(Bundle bundle, File file) {
        if (this.f33439e) {
            return this.f33440f.savePicture(bundle, file);
        }
        Object a = C4902i.m7518a(this.f33441g, "savePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public WebBackForwardList saveState(Bundle bundle) {
        return !this.f33439e ? WebBackForwardList.m8084a(this.f33441g.saveState(bundle)) : WebBackForwardList.m8083a(this.f33440f.saveState(bundle));
    }

    @TargetApi(11)
    public void saveWebArchive(String str) {
        if (this.f33439e) {
            this.f33440f.saveWebArchive(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C4902i.m7518a(this.f33441g, "saveWebArchive", new Class[]{String.class}, str);
        }
    }

    @TargetApi(11)
    public void saveWebArchive(String str, boolean z, ValueCallback<String> valueCallback) {
        if (this.f33439e) {
            this.f33440f.saveWebArchive(str, z, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C4902i.m7518a(this.f33441g, "saveWebArchive", new Class[]{String.class, Boolean.TYPE, ValueCallback.class}, str, Boolean.valueOf(z), valueCallback);
        }
    }

    public void setARModeEnable(boolean z) {
        try {
            if (this.f33439e) {
                getSettingsExtension().setARModeEnable(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!this.f33439e) {
            this.f33441g.setBackgroundColor(i);
        } else {
            this.f33440f.setBackgroundColor(i);
        }
        super.setBackgroundColor(i);
    }

    @Deprecated
    public void setCertificate(SslCertificate sslCertificate) {
        if (!this.f33439e) {
            this.f33441g.setCertificate(sslCertificate);
        } else {
            this.f33440f.setCertificate(sslCertificate);
        }
    }

    public void setDayOrNight(boolean z) {
        try {
            if (this.f33439e) {
                getSettingsExtension().setDayOrNight(z);
            }
            setSysDayOrNight(z);
            getView().postInvalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setDownloadListener(final DownloadListener downloadListener) {
        boolean z = this.f33439e;
        if (!z) {
            this.f33441g.setDownloadListener(new DownloadListener() { // from class: com.tencent.smtt.sdk.WebView.4
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    DownloadListener downloadListener2 = downloadListener;
                    if (downloadListener2 == null) {
                        ApplicationInfo applicationInfo = WebView.this.f33443i == null ? null : WebView.this.f33443i.getApplicationInfo();
                        if (applicationInfo == null || !TbsConfig.APP_WX.equals(applicationInfo.packageName)) {
                            MttLoader.loadUrl(WebView.this.f33443i, str, null, null);
                            return;
                        }
                        return;
                    }
                    downloadListener2.onDownloadStart(str, str2, str3, str4, j);
                }
            });
        } else {
            this.f33440f.setDownloadListener(new C4808b(this, downloadListener, z));
        }
    }

    @TargetApi(16)
    public void setFindListener(final IX5WebViewBase.FindListener findListener) {
        if (this.f33439e) {
            this.f33440f.setFindListener(findListener);
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f33441g.setFindListener(new WebView.FindListener() { // from class: com.tencent.smtt.sdk.WebView.3
                @Override // android.webkit.WebView.FindListener
                public void onFindResultReceived(int i, int i2, boolean z) {
                    findListener.onFindResultReceived(i, i2, z);
                }
            });
        }
    }

    public void setHorizontalScrollbarOverlay(boolean z) {
        if (!this.f33439e) {
            this.f33441g.setHorizontalScrollbarOverlay(z);
        } else {
            this.f33440f.setHorizontalScrollbarOverlay(z);
        }
    }

    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        if (!this.f33439e) {
            this.f33441g.setHttpAuthUsernamePassword(str, str2, str3, str4);
        } else {
            this.f33440f.setHttpAuthUsernamePassword(str, str2, str3, str4);
        }
    }

    public void setInitialScale(int i) {
        if (!this.f33439e) {
            this.f33441g.setInitialScale(i);
        } else {
            this.f33440f.setInitialScale(i);
        }
    }

    @Deprecated
    public void setMapTrackballToArrowKeys(boolean z) {
        if (!this.f33439e) {
            C4902i.m7518a(this.f33441g, "setMapTrackballToArrowKeys", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } else {
            this.f33440f.setMapTrackballToArrowKeys(z);
        }
    }

    public void setNetworkAvailable(boolean z) {
        if (this.f33439e) {
            this.f33440f.setNetworkAvailable(z);
        } else if (Build.VERSION.SDK_INT >= 3) {
            this.f33441g.setNetworkAvailable(z);
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        if (!this.f33439e) {
            this.f33441g.setOnLongClickListener(onLongClickListener);
            return;
        }
        View view = this.f33440f.getView();
        try {
            if (this.f33452x == null) {
                Method a = C4902i.m7519a(view, "getListenerInfo", new Class[0]);
                a.setAccessible(true);
                Object invoke = a.invoke(view, null);
                Field declaredField = invoke.getClass().getDeclaredField("mOnLongClickListener");
                declaredField.setAccessible(true);
                this.f33452x = declaredField.get(invoke);
            }
            this.f33453y = onLongClickListener;
            getView().setOnLongClickListener(this);
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.View
    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        getView().setOnTouchListener(onTouchListener);
    }

    public void setPictureListener(final PictureListener pictureListener) {
        if (!this.f33439e) {
            if (pictureListener == null) {
                this.f33441g.setPictureListener(null);
            } else {
                this.f33441g.setPictureListener(new WebView.PictureListener() { // from class: com.tencent.smtt.sdk.WebView.5
                    @Override // android.webkit.WebView.PictureListener
                    public void onNewPicture(android.webkit.WebView webView, Picture picture) {
                        WebView.this.m8073a(webView);
                        pictureListener.onNewPicture(WebView.this, picture);
                    }
                });
            }
        } else if (pictureListener == null) {
            this.f33440f.setPictureListener(null);
        } else {
            this.f33440f.setPictureListener(new IX5WebViewBase.PictureListener() { // from class: com.tencent.smtt.sdk.WebView.6
                @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewBase.PictureListener
                public void onNewPicture(IX5WebViewBase iX5WebViewBase, Picture picture, boolean z) {
                    WebView.this.m8072a(iX5WebViewBase);
                    pictureListener.onNewPicture(WebView.this, picture);
                }

                @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewBase.PictureListener
                public void onNewPictureIfHaveContent(IX5WebViewBase iX5WebViewBase, Picture picture) {
                }
            });
        }
    }

    public void setRendererPriorityPolicy(int i, boolean z) {
        try {
            if (!this.f33439e && Build.VERSION.SDK_INT >= 26) {
                C4902i.m7518a(this.f33441g, "setRendererPriorityPolicy", new Class[]{Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Boolean.valueOf(z));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public void setScrollBarStyle(int i) {
        if (this.f33439e) {
            this.f33440f.getView().setScrollBarStyle(i);
        } else {
            this.f33441g.setScrollBarStyle(i);
        }
    }

    public void setSysNightModeAlpha(int i) {
        NIGHT_MODE_ALPHA = i;
    }

    public void setVerticalScrollbarOverlay(boolean z) {
        if (!this.f33439e) {
            this.f33441g.setVerticalScrollbarOverlay(z);
        } else {
            this.f33440f.setVerticalScrollbarOverlay(z);
        }
    }

    public boolean setVideoFullScreen(Context context, boolean z) {
        if (!context.getApplicationInfo().processName.contains("com.tencent.android.qqdownloader") || this.f33440f == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (z) {
            bundle.putInt("DefaultVideoScreen", 2);
        } else {
            bundle.putInt("DefaultVideoScreen", 1);
        }
        this.f33440f.getX5WebViewExtension().invokeMiscMethod("setVideoParams", bundle);
        return true;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (getView() != null) {
            getView().setVisibility(i);
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        SystemWebChromeClient systemWebChromeClient = null;
        C4812f fVar = null;
        if (this.f33439e) {
            IX5WebViewBase iX5WebViewBase = this.f33440f;
            if (webChromeClient != null) {
                fVar = new C4812f(C4851u.m7803a().m7801a(true).m7696i(), this, webChromeClient);
            }
            iX5WebViewBase.setWebChromeClient(fVar);
        } else {
            C4804a aVar = this.f33441g;
            if (webChromeClient != null) {
                systemWebChromeClient = new SystemWebChromeClient(this, webChromeClient);
            }
            aVar.setWebChromeClient(systemWebChromeClient);
        }
        this.f33446o = webChromeClient;
    }

    public void setWebChromeClientExtension(IX5WebChromeClientExtension iX5WebChromeClientExtension) {
        if (this.f33439e) {
            this.f33440f.getX5WebViewExtension().setWebChromeClientExtension(iX5WebChromeClientExtension);
        }
    }

    public void setWebViewCallbackClient(WebViewCallbackClient webViewCallbackClient) {
        this.mWebViewCallbackClient = webViewCallbackClient;
        if (this.f33439e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("flag", true);
            getX5WebViewExtension().invokeMiscMethod("setWebViewCallbackClientFlag", bundle);
        }
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        SystemWebViewClient systemWebViewClient = null;
        C4818g gVar = null;
        if (this.f33439e) {
            IX5WebViewBase iX5WebViewBase = this.f33440f;
            if (webViewClient != null) {
                gVar = new C4818g(C4851u.m7803a().m7801a(true).m7693j(), this, webViewClient);
            }
            iX5WebViewBase.setWebViewClient(gVar);
        } else {
            C4804a aVar = this.f33441g;
            if (webViewClient != null) {
                systemWebViewClient = new SystemWebViewClient(this, webViewClient);
            }
            aVar.setWebViewClient(systemWebViewClient);
        }
        this.f33445n = webViewClient;
    }

    public void setWebViewClientExtension(IX5WebViewClientExtension iX5WebViewClientExtension) {
        if (this.f33439e) {
            this.f33440f.getX5WebViewExtension().setWebViewClientExtension(iX5WebViewClientExtension);
        }
    }

    @SuppressLint({"NewApi"})
    public boolean showDebugView(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("https://debugtbs.qq.com")) {
            getView().setVisibility(4);
            C4878d.m7566a(this.f33443i).m7564a(lowerCase, this, this.f33443i, HandlerThreadC4827l.m7955a().getLooper());
            return true;
        } else if (!lowerCase.startsWith("https://debugx5.qq.com") || this.f33439e) {
            return false;
        } else {
            loadDataWithBaseURL(null, "<!DOCTYPE html><html><body><head><title>无法打开debugx5</title><meta name=\"viewport\" content=\"width=device-width, user-scalable=no\" /></head><br/><br /><h2>debugx5页面仅在使用了X5内核时有效，由于当前没有使用X5内核，无法打开debugx5！</h2><br />尝试<a href=\"http://debugtbs.qq.com?10000\">进入DebugTbs安装或打开X5内核</a></body></html>", "text/html", "utf-8", null);
            return true;
        }
    }

    public boolean showFindDialog(String str, boolean z) {
        return false;
    }

    public void stopLoading() {
        if (!this.f33439e) {
            this.f33441g.stopLoading();
        } else {
            this.f33440f.stopLoading();
        }
    }

    public void super_computeScroll() {
        if (!this.f33439e) {
            this.f33441g.m8055a();
            return;
        }
        try {
            C4902i.m7520a(this.f33440f.getView(), "super_computeScroll");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.f33439e) {
            return this.f33441g.m8050b(motionEvent);
        }
        try {
            Object a = C4902i.m7518a(this.f33440f.getView(), "super_dispatchTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f33439e) {
            return this.f33441g.m8049c(motionEvent);
        }
        try {
            Object a = C4902i.m7518a(this.f33440f.getView(), "super_onInterceptTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void super_onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (!this.f33439e) {
            this.f33441g.m8052a(i, i2, z, z2);
            return;
        }
        try {
            C4902i.m7518a(this.f33440f.getView(), "super_onOverScrolled", new Class[]{Integer.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void super_onScrollChanged(int i, int i2, int i3, int i4) {
        if (!this.f33439e) {
            this.f33441g.m8054a(i, i2, i3, i4);
            return;
        }
        try {
            C4902i.m7518a(this.f33440f.getView(), "super_onScrollChanged", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_onTouchEvent(MotionEvent motionEvent) {
        if (!this.f33439e) {
            return this.f33441g.m8051a(motionEvent);
        }
        try {
            Object a = C4902i.m7518a(this.f33440f.getView(), "super_onTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        if (!this.f33439e) {
            return this.f33441g.m8053a(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
        try {
            Object a = C4902i.m7518a(this.f33440f.getView(), "super_overScrollBy", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Boolean.valueOf(z));
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void switchNightMode(boolean z) {
        String str;
        if (z != f33436w) {
            f33436w = z;
            if (f33436w) {
                TbsLog.m7614e("QB_SDK", "deleteNightMode");
                str = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
            } else {
                TbsLog.m7614e("QB_SDK", "nightMode");
                str = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
            }
            loadUrl(str);
        }
    }

    public void switchToNightMode() {
        TbsLog.m7614e("QB_SDK", "switchToNightMode 01");
        if (!f33436w) {
            TbsLog.m7614e("QB_SDK", "switchToNightMode");
            loadUrl("javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);");
        }
    }

    public void tbsWebviewDestroy(boolean z) {
        String str;
        String str2;
        String str3;
        boolean z2;
        Bundle sdkQBStatisticsInfo;
        if (!this.f33444k && this.f33437a != 0) {
            this.f33444k = true;
            if (!this.f33439e || (sdkQBStatisticsInfo = this.f33440f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                str2 = "";
                str = "";
                str3 = "";
            } else {
                str2 = sdkQBStatisticsInfo.getString("guid");
                str = sdkQBStatisticsInfo.getString("qua2");
                str3 = sdkQBStatisticsInfo.getString("lc");
            }
            String str4 = str3;
            String str5 = str2;
            String str6 = str;
            if (TbsConfig.APP_QZONE.equals(this.f33443i.getApplicationInfo().packageName)) {
                int e = m8060e(this.f33443i);
                if (e == -1) {
                    e = this.f33437a;
                }
                this.f33437a = e;
                m8058f(this.f33443i);
            }
            try {
                z2 = this.f33440f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.m7608w("tbsWebviewDestroy", "exception: " + th);
                z2 = false;
            }
            C4848b.m7813a(this.f33443i, str5, str6, str4, this.f33437a, this.f33439e, m8056h(), z2);
            this.f33437a = 0;
            this.f33444k = false;
        }
        if (!this.f33439e) {
            try {
                Class<?> cls = Class.forName("android.webkit.WebViewClassic");
                Method method = cls.getMethod("fromWebView", android.webkit.WebView.class);
                method.setAccessible(true);
                Object invoke = method.invoke(null, this.f33441g);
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
                this.f33441g.destroy();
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
            this.f33440f.destroy();
        }
        TbsLog.m7612i("WebView", "X5 GUID = " + QbSdk.m8192b());
    }

    public boolean zoomIn() {
        return !this.f33439e ? this.f33441g.zoomIn() : this.f33440f.zoomIn();
    }

    public boolean zoomOut() {
        return !this.f33439e ? this.f33441g.zoomOut() : this.f33440f.zoomOut();
    }
}
