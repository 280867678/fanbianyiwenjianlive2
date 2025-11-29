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
import com.alipay.sdk.util.C2794j;
import com.one.cucumber.utils.C10723w;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebChromeClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebSettingsExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.export.external.extension.proxy.X5ProxyWebViewClientExtension;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.stat.C13235b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.C13267d;
import com.tencent.smtt.utils.C13291i;
import com.tencent.smtt.utils.C13297n;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.xiaomi.mipush.sdk.C16737c;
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

/* loaded from: classes3.dex */
public class WebView extends FrameLayout implements View.OnLongClickListener {
    public static final int GETPVERROR = -1;
    public static final int NIGHT_MODE_COLOR = -16777216;
    public static final int NORMAL_MODE_ALPHA = 255;
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_TEL = "tel:";

    /* renamed from: a */
    int f46074a;

    /* renamed from: b */
    private final String f46075b;

    /* renamed from: e */
    private boolean f46076e;

    /* renamed from: f */
    private IX5WebViewBase f46077f;

    /* renamed from: g */
    private C13179a f46078g;

    /* renamed from: h */
    private WebSettings f46079h;

    /* renamed from: i */
    private Context f46080i;

    /* renamed from: k */
    private boolean f46081k;
    public WebViewCallbackClient mWebViewCallbackClient;

    /* renamed from: n */
    private WebViewClient f46082n;

    /* renamed from: o */
    private WebChromeClient f46083o;

    /* renamed from: q */
    private final int f46084q;

    /* renamed from: r */
    private final int f46085r;

    /* renamed from: s */
    private final int f46086s;

    /* renamed from: t */
    private final String f46087t;

    /* renamed from: u */
    private final String f46088u;

    /* renamed from: x */
    private Object f46089x;

    /* renamed from: y */
    private View.OnLongClickListener f46090y;

    /* renamed from: c */
    private static final Lock f46066c = new ReentrantLock();

    /* renamed from: d */
    private static OutputStream f46067d = null;

    /* renamed from: j */
    private static Context f46068j = null;
    public static boolean mWebViewCreated = false;

    /* renamed from: l */
    private static C13297n f46069l = null;

    /* renamed from: m */
    private static Method f46070m = null;

    /* renamed from: p */
    private static String f46071p = null;
    public static boolean mSysWebviewCreated = false;

    /* renamed from: v */
    private static Paint f46072v = null;

    /* renamed from: w */
    private static boolean f46073w = true;
    public static int NIGHT_MODE_ALPHA = 153;

    /* loaded from: classes3.dex */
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
        private IX5WebViewBase.HitTestResult f46102a;

        /* renamed from: b */
        private WebView.HitTestResult f46103b;

        public HitTestResult() {
            this.f46103b = null;
            this.f46102a = null;
            this.f46103b = null;
        }

        public HitTestResult(WebView.HitTestResult hitTestResult) {
            this.f46103b = null;
            this.f46102a = null;
            this.f46103b = hitTestResult;
        }

        public HitTestResult(IX5WebViewBase.HitTestResult hitTestResult) {
            this.f46103b = null;
            this.f46102a = hitTestResult;
            this.f46103b = null;
        }

        public String getExtra() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f46102a;
            if (hitTestResult != null) {
                return hitTestResult.getExtra();
            }
            WebView.HitTestResult hitTestResult2 = this.f46103b;
            return hitTestResult2 != null ? hitTestResult2.getExtra() : "";
        }

        public int getType() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f46102a;
            if (hitTestResult != null) {
                return hitTestResult.getType();
            }
            WebView.HitTestResult hitTestResult2 = this.f46103b;
            if (hitTestResult2 != null) {
                return hitTestResult2.getType();
            }
            return 0;
        }
    }

    @Deprecated
    /* loaded from: classes3.dex */
    public interface PictureListener {
        @Deprecated
        void onNewPicture(WebView webView, Picture picture);
    }

    /* loaded from: classes5.dex */
    public class WebViewTransport {

        /* renamed from: b */
        private WebView f46105b;

        public WebViewTransport() {
        }

        public synchronized WebView getWebView() {
            return this.f46105b;
        }

        public synchronized void setWebView(WebView webView) {
            this.f46105b = webView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.WebView$a */
    /* loaded from: classes3.dex */
    public class C13179a extends android.webkit.WebView {
        public C13179a(WebView webView, Context context) {
            this(context, null);
        }

        public C13179a(Context context, AttributeSet attributeSet) {
            super(WebView.this.m27102d(context), attributeSet);
            if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
                CookieSyncManager.createInstance(WebView.this.f46080i).startSync();
                try {
                    Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
                    declaredMethod.setAccessible(true);
                    ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new C13200g());
                    WebView.mSysWebviewCreated = true;
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: a */
        public void m27095a() {
            super.computeScroll();
        }

        /* renamed from: a */
        public void m27094a(int i, int i2, int i3, int i4) {
            super.onScrollChanged(i, i2, i3, i4);
        }

        @TargetApi(9)
        /* renamed from: a */
        public void m27092a(int i, int i2, boolean z, boolean z2) {
            if (Build.VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i, i2, z, z2);
            }
        }

        @TargetApi(9)
        /* renamed from: a */
        public boolean m27093a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
            if (Build.VERSION.SDK_INT >= 9) {
                return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
            }
            return false;
        }

        /* renamed from: a */
        public boolean m27091a(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        /* renamed from: b */
        public boolean m27090b(MotionEvent motionEvent) {
            return super.dispatchTouchEvent(motionEvent);
        }

        /* renamed from: c */
        public boolean m27089c(MotionEvent motionEvent) {
            return super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.webkit.WebView, android.view.View
        public void computeScroll() {
            if (WebView.this.mWebViewCallbackClient != null) {
                WebView.this.mWebViewCallbackClient.computeScroll(this);
            } else {
                super.computeScroll();
            }
        }

        @Override // android.webkit.WebView, android.view.ViewGroup, android.view.View
        protected void dispatchDraw(Canvas canvas) {
            try {
                super.dispatchDraw(canvas);
                if (!WebView.f46073w && WebView.f46072v != null) {
                    canvas.save();
                    canvas.drawPaint(WebView.f46072v);
                    canvas.restore();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // android.view.ViewGroup, android.view.View
        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            return WebView.this.mWebViewCallbackClient != null ? WebView.this.mWebViewCallbackClient.dispatchTouchEvent(motionEvent, this) : super.dispatchTouchEvent(motionEvent);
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
            if (WebView.this.mWebViewCallbackClient != null) {
                WebView.this.mWebViewCallbackClient.invalidate();
            }
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            return WebView.this.mWebViewCallbackClient != null ? WebView.this.mWebViewCallbackClient.onInterceptTouchEvent(motionEvent, this) : super.onInterceptTouchEvent(motionEvent);
        }

        @Override // android.webkit.WebView, android.view.View
        @TargetApi(9)
        public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
            if (WebView.this.mWebViewCallbackClient != null) {
                WebView.this.mWebViewCallbackClient.onOverScrolled(i, i2, z, z2, this);
            } else if (Build.VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i, i2, z, z2);
            }
        }

        @Override // android.webkit.WebView, android.view.View
        protected void onScrollChanged(int i, int i2, int i3, int i4) {
            if (WebView.this.mWebViewCallbackClient != null) {
                WebView.this.mWebViewCallbackClient.onScrollChanged(i, i2, i3, i4, this);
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
            if (WebView.this.mWebViewCallbackClient != null) {
                return WebView.this.mWebViewCallbackClient.onTouchEvent(motionEvent, this);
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
            if (WebView.this.mWebViewCallbackClient != null) {
                return WebView.this.mWebViewCallbackClient.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z, this);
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
        this.f46075b = "WebView";
        this.f46076e = false;
        this.f46079h = null;
        this.f46080i = null;
        this.f46074a = 0;
        this.f46081k = false;
        this.f46082n = null;
        this.f46083o = null;
        this.f46084q = 1;
        this.f46085r = 2;
        this.f46086s = 3;
        this.f46087t = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.f46088u = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.f46089x = null;
        this.f46090y = null;
        mWebViewCreated = true;
        if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.setWriteLogJIT(true);
            } else {
                TbsLog.setWriteLogJIT(false);
            }
            TbsLog.initIfNeed(context);
            if (context != null) {
                if (f46069l == null) {
                    f46069l = C13297n.m26466a(context);
                }
                if (f46069l.f46580a) {
                    TbsLog.m26596e("WebView", "sys WebView: debug.conf force syswebview", true);
                    QbSdk.m27239a(context, "debug.conf force syswebview!");
                }
                m27104c(context);
                this.f46080i = context;
                if (context != null) {
                    f46068j = context.getApplicationContext();
                }
                if (!this.f46076e || QbSdk.f45831a) {
                    this.f46077f = null;
                    if (TbsShareManager.isThirdPartyApp(this.f46080i)) {
                        this.f46078g = new C13179a(context, attributeSet);
                    } else {
                        this.f46078g = new C13179a(this, context);
                    }
                    TbsLog.m26595i("WebView", "SystemWebView Created Success! #2");
                    CookieManager.getInstance().m27259a(context, true, false);
                    CookieManager.getInstance().m27260a();
                    this.f46078g.setFocusableInTouchMode(true);
                    addView(this.f46078g, new FrameLayout.LayoutParams(-1, -1));
                    setDownloadListener(null);
                    TbsLog.writeLogToDisk();
                    C13217o.m26931a(context);
                } else {
                    this.f46077f = C13253w.m26727a().m26725a(true).m26718a(context);
                    IX5WebViewBase iX5WebViewBase = this.f46077f;
                    if (iX5WebViewBase == null || iX5WebViewBase.getView() == null) {
                        TbsLog.m26596e("WebView", "sys WebView: failed to createTBSWebview", true);
                        this.f46077f = null;
                        this.f46076e = false;
                        QbSdk.m27239a(context, "failed to createTBSWebview!");
                        m27104c(context);
                        if (TbsShareManager.isThirdPartyApp(this.f46080i)) {
                            this.f46078g = new C13179a(context, attributeSet);
                        } else {
                            this.f46078g = new C13179a(this, context);
                        }
                        TbsLog.m26595i("WebView", "SystemWebView Created Success! #1");
                        CookieManager.getInstance().m27259a(context, true, false);
                        CookieManager.getInstance().m27260a();
                        this.f46078g.setFocusableInTouchMode(true);
                        addView(this.f46078g, new FrameLayout.LayoutParams(-1, -1));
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
                        C13217o.m26931a(context);
                        return;
                    }
                    TbsLog.m26595i("WebView", "X5 WebView Created Success!!");
                    this.f46077f.getView().setFocusableInTouchMode(true);
                    m27115a(attributeSet);
                    addView(this.f46077f.getView(), new FrameLayout.LayoutParams(-1, -1));
                    this.f46077f.setDownloadListener(new C13193b(this, null, this.f46076e));
                    this.f46077f.getX5WebViewExtension().setWebViewClientExtension(new X5ProxyWebViewClientExtension(C13253w.m26727a().m26725a(true).m26674k()) { // from class: com.tencent.smtt.sdk.WebView.1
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
                if ((TbsConfig.APP_QQ.equals(this.f46080i.getApplicationInfo().packageName) || "com.tencent.mm".equals(this.f46080i.getApplicationInfo().packageName)) && C13199f.m27023a(true).m27014h() && Build.VERSION.SDK_INT >= 11) {
                    setLayerType(1, null);
                }
                if (this.f46077f != null) {
                    TbsLog.writeLogToDisk();
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        int i2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                        if (i2 <= 0 || i2 == C13217o.m26933a().m26881h(context) || i2 != C13217o.m26933a().m26879i(context)) {
                            TbsLog.m26595i("WebView", "webview construction #1 deCoupleCoreVersion is " + i2 + " getTbsCoreShareDecoupleCoreVersion is " + C13217o.m26933a().m26881h(context) + " getTbsCoreInstalledVerInNolock is " + C13217o.m26933a().m26879i(context));
                        } else {
                            C13217o.m26933a().m26872n(context);
                        }
                    }
                }
                QbSdk.continueLoadSo(context);
                return;
            }
            throw new IllegalArgumentException("Invalid context argument");
        }
        this.f46080i = context;
        this.f46077f = null;
        this.f46076e = false;
        QbSdk.m27239a(context, "failed to createTBSWebview!");
        this.f46078g = new C13179a(context, attributeSet);
        CookieManager.getInstance().m27259a(context, true, false);
        CookieSyncManager.createInstance(this.f46080i).startSync();
        try {
            Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
            declaredMethod.setAccessible(true);
            ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new C13200g());
            mSysWebviewCreated = true;
        } catch (Exception unused) {
        }
        CookieManager.getInstance().m27260a();
        this.f46078g.setFocusableInTouchMode(true);
        addView(this.f46078g, new FrameLayout.LayoutParams(-1, -1));
        TbsLog.m26595i("WebView", "SystemWebView Created Success! #3");
        TbsLog.m26596e("WebView", "sys WebView: IsSysWebViewForcedByOuter = true", true);
        TbsCoreLoadStat.getInstance().m27218a(context, 402, new Throwable());
    }

    @Deprecated
    public WebView(Context context, AttributeSet attributeSet, int i, boolean z) {
        this(context, attributeSet, i, null, z);
    }

    public WebView(Context context, boolean z) {
        super(context);
        this.f46075b = "WebView";
        this.f46076e = false;
        this.f46079h = null;
        this.f46080i = null;
        this.f46074a = 0;
        this.f46081k = false;
        this.f46082n = null;
        this.f46083o = null;
        this.f46084q = 1;
        this.f46085r = 2;
        this.f46086s = 3;
        this.f46087t = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.f46088u = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.f46089x = null;
        this.f46090y = null;
    }

    /* renamed from: a */
    private void m27115a(AttributeSet attributeSet) {
        View view;
        if (attributeSet != null) {
            try {
                int attributeCount = attributeSet.getAttributeCount();
                for (int i = 0; i < attributeCount; i++) {
                    if (attributeSet.getAttributeName(i).equalsIgnoreCase("scrollbars")) {
                        int[] intArray = getResources().getIntArray(16842974);
                        int attributeIntValue = attributeSet.getAttributeIntValue(i, -1);
                        if (attributeIntValue == intArray[1]) {
                            this.f46077f.getView().setVerticalScrollBarEnabled(false);
                            view = this.f46077f.getView();
                        } else if (attributeIntValue == intArray[2]) {
                            this.f46077f.getView().setVerticalScrollBarEnabled(false);
                        } else if (attributeIntValue == intArray[3]) {
                            view = this.f46077f.getView();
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
    private boolean m27114a(View view) {
        Object a;
        Context context = this.f46080i;
        if ((context == null || getTbsCoreVersion(context) <= 36200) && (a = C13291i.m26498a(this.f46089x, "onLongClick", new Class[]{View.class}, view)) != null) {
            return ((Boolean) a).booleanValue();
        }
        return false;
    }

    /* renamed from: b */
    private boolean m27107b(Context context) {
        try {
            return context.getPackageName().indexOf(TbsConfig.APP_QQ) >= 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    private void m27104c(Context context) {
        if (QbSdk.f45839i && TbsShareManager.isThirdPartyApp(context)) {
            TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
        }
        C13253w a = C13253w.m26727a();
        a.m26726a(context);
        this.f46076e = a.m26724b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Context m27102d(Context context) {
        return (Build.VERSION.SDK_INT < 21 || Build.VERSION.SDK_INT > 22) ? context : context.createConfigurationContext(new Configuration());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m27103d() {
        try {
            new Thread(new Runnable() { // from class: com.tencent.smtt.sdk.WebView.8
                @Override // java.lang.Runnable
                public void run() {
                    if (WebView.f46068j == null) {
                        TbsLog.m26599d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--mAppContext == null");
                        return;
                    }
                    C13199f a = C13199f.m27023a(true);
                    if (C13199f.f46182b) {
                        TbsLog.m26599d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--needReboot = true");
                        return;
                    }
                    C13215m a2 = C13215m.m26955a(WebView.f46068j);
                    int c = a2.m26947c();
                    TbsLog.m26599d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--installStatus = " + c);
                    if (c == 2) {
                        TbsLog.m26599d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--install setTbsNeedReboot true");
                        a.m27024a(String.valueOf(a2.m26951b()));
                        a.m27020b(true);
                        return;
                    }
                    int b = a2.m26948b("copy_status");
                    TbsLog.m26599d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copyStatus = " + b);
                    if (b == 1) {
                        TbsLog.m26599d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copy setTbsNeedReboot true");
                        a.m27024a(String.valueOf(a2.m26944c("copy_core_ver")));
                        a.m27020b(true);
                    } else if (C13253w.m26727a().m26724b()) {
                    } else {
                        if (c == 3 || b == 3) {
                            TbsLog.m26599d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--setTbsNeedReboot true");
                            a.m27024a(String.valueOf(C13199f.m27018d()));
                            a.m27020b(true);
                        }
                    }
                }
            }).start();
        } catch (Throwable th) {
            TbsLog.m26597e(C10723w.f36410i, "updateRebootStatus excpetion: " + th);
        }
    }

    @Deprecated
    public static void disablePlatformNotifications() {
        if (!C13253w.m26727a().m26724b()) {
            C13291i.m26497a("android.webkit.WebView", "disablePlatformNotifications");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    private int m27100e(Context context) {
        FileLock a;
        Throwable th;
        Exception e;
        StringBuilder sb;
        FileOutputStream b = FileUtil.m26614b(context, true, "tbslock.txt");
        if (b == null || (a = FileUtil.m26634a(context, b)) == null) {
            return -1;
        }
        if (f46066c.tryLock()) {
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
                                    TbsLog.m26597e("getTbsCorePV", sb.toString());
                                    f46066c.unlock();
                                    FileUtil.m26617a(a, b);
                                    return -1;
                                }
                            } else {
                                int parseInt = Integer.parseInt(property);
                                try {
                                    fileInputStream3.close();
                                } catch (IOException e3) {
                                    TbsLog.m26597e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e3.toString());
                                }
                                f46066c.unlock();
                                FileUtil.m26617a(a, b);
                                return parseInt;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            fileInputStream2 = fileInputStream3;
                            TbsLog.m26597e("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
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
                                    TbsLog.m26597e("getTbsCorePV", sb.toString());
                                    f46066c.unlock();
                                    FileUtil.m26617a(a, b);
                                    return -1;
                                }
                            }
                            f46066c.unlock();
                            FileUtil.m26617a(a, b);
                            return -1;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream3;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e6) {
                                    TbsLog.m26597e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e6.toString());
                                }
                            }
                            f46066c.unlock();
                            FileUtil.m26617a(a, b);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e7) {
                e = e7;
            }
            f46066c.unlock();
            FileUtil.m26617a(a, b);
            return -1;
        }
        FileUtil.m26617a(a, b);
        return -1;
    }

    @Deprecated
    public static void enablePlatformNotifications() {
        if (!C13253w.m26727a().m26724b()) {
            C13291i.m26497a("android.webkit.WebView", "enablePlatformNotifications");
        }
    }

    /* renamed from: f */
    private void m27098f(Context context) {
        try {
            File tbsFolderDir = QbSdk.getTbsFolderDir(context);
            File file = new File(tbsFolderDir + File.separator + "core_private", "pv.db");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            TbsLog.m26595i("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
        }
    }

    @Deprecated
    public static String findAddress(String str) {
        if (!C13253w.m26727a().m26724b()) {
            return android.webkit.WebView.findAddress(str);
        }
        return null;
    }

    public static String getCrashExtraMessage(Context context) {
        if (context == null) {
            return "";
        }
        String str = "tbs_core_version:" + QbSdk.getTbsVersionForCrash(context) + C2794j.f5764b + "tbs_sdk_version:43967" + C2794j.f5764b;
        boolean z = false;
        if ("com.tencent.mm".equals(context.getApplicationInfo().packageName)) {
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
        sb.append(C13199f.m27023a(true).m27017e());
        sb.append("\n");
        sb.append(str);
        if (!TbsShareManager.isThirdPartyApp(context) && QbSdk.f45844n != null && QbSdk.f45844n.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) && QbSdk.f45844n.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY)) {
            sb.append("\n");
            sb.append("weapp_id:" + QbSdk.f45844n.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) + C2794j.f5764b + TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY + C16737c.f52579I + QbSdk.f45844n.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY) + C2794j.f5764b);
        }
        return sb.length() > 8192 ? sb.substring(sb.length() - 8192) : sb.toString();
    }

    public static PackageInfo getCurrentWebViewPackage() {
        if (C13253w.m26727a().m26724b() || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            return (PackageInfo) C13291i.m26497a("android.webkit.WebView", "getCurrentWebViewPackage");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Deprecated
    public static synchronized Object getPluginList() {
        synchronized (WebView.class) {
            if (C13253w.m26727a().m26724b()) {
                return null;
            }
            return C13291i.m26497a("android.webkit.WebView", "getPluginList");
        }
    }

    public static int getTbsCoreVersion(Context context) {
        return QbSdk.getTbsVersion(context);
    }

    public static boolean getTbsNeedReboot() {
        m27103d();
        return C13199f.m27023a(true).m27016f();
    }

    public static int getTbsSDKVersion(Context context) {
        return 43967;
    }

    /* renamed from: h */
    private long m27096h() {
        long j;
        synchronized (QbSdk.f45838h) {
            if (QbSdk.f45835e) {
                QbSdk.f45837g += System.currentTimeMillis() - QbSdk.f45836f;
                TbsLog.m26599d("sdkreport", "pv report, WebView.getWifiConnectedTime QbSdk.sWifiConnectedTime=" + QbSdk.f45837g);
            }
            j = QbSdk.f45837g / 1000;
            QbSdk.f45837g = 0L;
            QbSdk.f45836f = System.currentTimeMillis();
        }
        return j;
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                C13291i.m26501a(Class.forName("android.webkit.WebView"), "setDataDirectorySuffix", (Class<?>[]) new Class[]{String.class}, str);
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
            if (z != f46073w) {
                f46073w = z;
                if (f46072v == null) {
                    f46072v = new Paint();
                    f46072v.setColor(-16777216);
                }
                if (!z) {
                    if (f46072v.getAlpha() != NIGHT_MODE_ALPHA) {
                        paint = f46072v;
                        i = NIGHT_MODE_ALPHA;
                        paint.setAlpha(i);
                    }
                    return;
                }
                i = 255;
                if (f46072v.getAlpha() != 255) {
                    paint = f46072v;
                    paint.setAlpha(i);
                }
                return;
            }
        }
    }

    public static void setWebContentsDebuggingEnabled(boolean z) {
        C13253w a = C13253w.m26727a();
        if (a != null && a.m26724b()) {
            a.m26722c().m26706a(z);
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                f46070m = Class.forName("android.webkit.WebView").getDeclaredMethod("setWebContentsDebuggingEnabled", Boolean.TYPE);
                if (f46070m != null) {
                    f46070m.setAccessible(true);
                    f46070m.invoke(null, Boolean.valueOf(z));
                }
            } catch (Exception e) {
                TbsLog.m26597e("QbSdk", "Exception:" + e.getStackTrace());
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    protected void m27117a() {
        String str;
        String str2;
        boolean z;
        Bundle sdkQBStatisticsInfo;
        if (!this.f46081k && this.f46074a != 0) {
            this.f46081k = true;
            String str3 = "";
            if (!this.f46076e || (sdkQBStatisticsInfo = this.f46077f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                str2 = str3;
                str = str2;
            } else {
                str3 = sdkQBStatisticsInfo.getString("guid");
                str2 = sdkQBStatisticsInfo.getString("qua2");
                str = sdkQBStatisticsInfo.getString("lc");
            }
            if (TbsConfig.APP_QZONE.equals(this.f46080i.getApplicationInfo().packageName)) {
                int e = m27100e(this.f46080i);
                if (e == -1) {
                    e = this.f46074a;
                }
                this.f46074a = e;
                m27098f(this.f46080i);
            }
            try {
                z = this.f46077f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.m26590w("tbsOnDetachedFromWindow", "exception: " + th);
                z = false;
            }
            C13235b.m26812a(this.f46080i, str3, str2, str, this.f46074a, this.f46076e, m27096h(), z);
            this.f46074a = 0;
            this.f46081k = false;
        }
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m27116a(Context context) {
        int e;
        String str;
        if (m27100e(context) != -1) {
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
            f46067d = new FileOutputStream(file, false);
            f46067d.write(str.getBytes());
            if (f46067d != null) {
                f46067d.flush();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m27113a(android.webkit.WebView webView) {
        boolean z = this.f46076e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m27112a(IX5WebViewBase iX5WebViewBase) {
        this.f46077f = iX5WebViewBase;
    }

    public void addJavascriptInterface(Object obj, String str) {
        if (!this.f46076e) {
            this.f46078g.addJavascriptInterface(obj, str);
        } else {
            this.f46077f.addJavascriptInterface(obj, str);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (!this.f46076e) {
            this.f46078g.addView(view);
            return;
        }
        View view2 = this.f46077f.getView();
        try {
            Method a = C13291i.m26499a(view2, "addView", View.class);
            a.setAccessible(true);
            a.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public android.webkit.WebView m27108b() {
        if (!this.f46076e) {
            return this.f46078g;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public IX5WebViewBase m27105c() {
        return this.f46077f;
    }

    public boolean canGoBack() {
        return !this.f46076e ? this.f46078g.canGoBack() : this.f46077f.canGoBack();
    }

    public boolean canGoBackOrForward(int i) {
        return !this.f46076e ? this.f46078g.canGoBackOrForward(i) : this.f46077f.canGoBackOrForward(i);
    }

    public boolean canGoForward() {
        return !this.f46076e ? this.f46078g.canGoForward() : this.f46077f.canGoForward();
    }

    @Deprecated
    public boolean canZoomIn() {
        Object a;
        if (this.f46076e) {
            return this.f46077f.canZoomIn();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C13291i.m26500a(this.f46078g, "canZoomIn")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @Deprecated
    public boolean canZoomOut() {
        Object a;
        if (this.f46076e) {
            return this.f46077f.canZoomOut();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C13291i.m26500a(this.f46078g, "canZoomOut")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @Deprecated
    public Picture capturePicture() {
        if (this.f46076e) {
            return this.f46077f.capturePicture();
        }
        Object a = C13291i.m26500a(this.f46078g, "capturePicture");
        if (a == null) {
            return null;
        }
        return (Picture) a;
    }

    public void clearCache(boolean z) {
        if (!this.f46076e) {
            this.f46078g.clearCache(z);
        } else {
            this.f46077f.clearCache(z);
        }
    }

    public void clearFormData() {
        if (!this.f46076e) {
            this.f46078g.clearFormData();
        } else {
            this.f46077f.clearFormData();
        }
    }

    public void clearHistory() {
        if (!this.f46076e) {
            this.f46078g.clearHistory();
        } else {
            this.f46077f.clearHistory();
        }
    }

    @TargetApi(3)
    public void clearMatches() {
        if (!this.f46076e) {
            this.f46078g.clearMatches();
        } else {
            this.f46077f.clearMatches();
        }
    }

    public void clearSslPreferences() {
        if (!this.f46076e) {
            this.f46078g.clearSslPreferences();
        } else {
            this.f46077f.clearSslPreferences();
        }
    }

    @Deprecated
    public void clearView() {
        if (!this.f46076e) {
            C13291i.m26500a(this.f46078g, "clearView");
        } else {
            this.f46077f.clearView();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        try {
            if (this.f46076e) {
                Method a = C13291i.m26499a(this.f46077f.getView(), "computeHorizontalScrollExtent", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f46077f.getView(), new Object[0])).intValue();
            }
            Method a2 = C13291i.m26499a(this.f46078g, "computeHorizontalScrollExtent", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f46078g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        try {
            if (this.f46076e) {
                Method a = C13291i.m26499a(this.f46077f.getView(), "computeHorizontalScrollOffset", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f46077f.getView(), new Object[0])).intValue();
            }
            Method a2 = C13291i.m26499a(this.f46078g, "computeHorizontalScrollOffset", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f46078g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        try {
            if (this.f46076e) {
                return ((Integer) C13291i.m26498a(this.f46077f.getView(), "computeHorizontalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a = C13291i.m26499a(this.f46078g, "computeHorizontalScrollRange", new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.f46078g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.f46076e) {
            this.f46078g.computeScroll();
        } else {
            this.f46077f.computeScroll();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        try {
            if (this.f46076e) {
                Method a = C13291i.m26499a(this.f46077f.getView(), "computeVerticalScrollExtent", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f46077f.getView(), new Object[0])).intValue();
            }
            Method a2 = C13291i.m26499a(this.f46078g, "computeVerticalScrollExtent", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f46078g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        try {
            if (this.f46076e) {
                Method a = C13291i.m26499a(this.f46077f.getView(), "computeVerticalScrollOffset", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f46077f.getView(), new Object[0])).intValue();
            }
            Method a2 = C13291i.m26499a(this.f46078g, "computeVerticalScrollOffset", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f46078g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        try {
            if (this.f46076e) {
                return ((Integer) C13291i.m26498a(this.f46077f.getView(), "computeVerticalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a = C13291i.m26499a(this.f46078g, "computeVerticalScrollRange", new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.f46078g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public WebBackForwardList copyBackForwardList() {
        return this.f46076e ? WebBackForwardList.m27123a(this.f46077f.copyBackForwardList()) : WebBackForwardList.m27124a(this.f46078g.copyBackForwardList());
    }

    public Object createPrintDocumentAdapter(String str) {
        if (this.f46076e) {
            try {
                return this.f46077f.createPrintDocumentAdapter(str);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        } else if (Build.VERSION.SDK_INT < 21) {
            return null;
        } else {
            return C13291i.m26498a(this.f46078g, "createPrintDocumentAdapter", new Class[]{String.class}, str);
        }
    }

    public void customDiskCachePathEnabled(boolean z, String str) {
        if (this.f46076e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("enabled", z);
            bundle.putString("path", str);
            getX5WebViewExtension().invokeMiscMethod("customDiskCachePathEnabled", bundle);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.tencent.smtt.sdk.WebView$2] */
    public void destroy() {
        try {
            if ("com.xunmeng.pinduoduo".equals(this.f46080i.getApplicationInfo().packageName)) {
                new Thread("WebviewDestroy") { // from class: com.tencent.smtt.sdk.WebView.2
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        WebView.this.tbsWebviewDestroy(false);
                    }
                }.start();
                if (this.f46076e) {
                    this.f46077f.destroy();
                } else {
                    this.f46078g.destroy();
                }
            } else {
                tbsWebviewDestroy(true);
            }
        } catch (Throwable unused) {
            tbsWebviewDestroy(true);
        }
    }

    public void documentHasImages(Message message) {
        if (!this.f46076e) {
            this.f46078g.documentHasImages(message);
        } else {
            this.f46077f.documentHasImages(message);
        }
    }

    public void dumpViewHierarchyWithProperties(BufferedWriter bufferedWriter, int i) {
        if (!this.f46076e) {
            C13291i.m26498a(this.f46078g, "dumpViewHierarchyWithProperties", new Class[]{BufferedWriter.class, Integer.TYPE}, bufferedWriter, Integer.valueOf(i));
        } else {
            this.f46077f.dumpViewHierarchyWithProperties(bufferedWriter, i);
        }
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (this.f46076e) {
            try {
                Method a = C13291i.m26499a(this.f46077f.getView(), "evaluateJavascript", String.class, ValueCallback.class);
                a.setAccessible(true);
                a.invoke(this.f46077f.getView(), str, valueCallback);
            } catch (Exception e) {
                e.printStackTrace();
                loadUrl(str);
            }
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                Method declaredMethod = Class.forName("android.webkit.WebView").getDeclaredMethod("evaluateJavascript", String.class, ValueCallback.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this.f46078g, str, valueCallback);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Deprecated
    public int findAll(String str) {
        if (this.f46076e) {
            return this.f46077f.findAll(str);
        }
        Object a = C13291i.m26498a(this.f46078g, "findAll", new Class[]{String.class}, str);
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    @TargetApi(16)
    public void findAllAsync(String str) {
        if (this.f46076e) {
            this.f46077f.findAllAsync(str);
        } else if (Build.VERSION.SDK_INT >= 16) {
            C13291i.m26498a(this.f46078g, "findAllAsync", new Class[]{String.class}, str);
        }
    }

    public View findHierarchyView(String str, int i) {
        return !this.f46076e ? (View) C13291i.m26498a(this.f46078g, "findHierarchyView", new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i)) : this.f46077f.findHierarchyView(str, i);
    }

    @TargetApi(3)
    public void findNext(boolean z) {
        if (!this.f46076e) {
            this.f46078g.findNext(z);
        } else {
            this.f46077f.findNext(z);
        }
    }

    public void flingScroll(int i, int i2) {
        if (!this.f46076e) {
            this.f46078g.flingScroll(i, i2);
        } else {
            this.f46077f.flingScroll(i, i2);
        }
    }

    @Deprecated
    public void freeMemory() {
        if (!this.f46076e) {
            C13291i.m26500a(this.f46078g, "freeMemory");
        } else {
            this.f46077f.freeMemory();
        }
    }

    public SslCertificate getCertificate() {
        return !this.f46076e ? this.f46078g.getCertificate() : this.f46077f.getCertificate();
    }

    public int getContentHeight() {
        return !this.f46076e ? this.f46078g.getContentHeight() : this.f46077f.getContentHeight();
    }

    public int getContentWidth() {
        if (this.f46076e) {
            return this.f46077f.getContentWidth();
        }
        Object a = C13291i.m26500a(this.f46078g, "getContentWidth");
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    public Bitmap getFavicon() {
        return !this.f46076e ? this.f46078g.getFavicon() : this.f46077f.getFavicon();
    }

    public HitTestResult getHitTestResult() {
        return !this.f46076e ? new HitTestResult(this.f46078g.getHitTestResult()) : new HitTestResult(this.f46077f.getHitTestResult());
    }

    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        return !this.f46076e ? this.f46078g.getHttpAuthUsernamePassword(str, str2) : this.f46077f.getHttpAuthUsernamePassword(str, str2);
    }

    @TargetApi(3)
    public String getOriginalUrl() {
        return !this.f46076e ? this.f46078g.getOriginalUrl() : this.f46077f.getOriginalUrl();
    }

    public int getProgress() {
        return !this.f46076e ? this.f46078g.getProgress() : this.f46077f.getProgress();
    }

    public boolean getRendererPriorityWaivedWhenNotVisible() {
        Object a;
        try {
            if (!this.f46076e && Build.VERSION.SDK_INT >= 26 && (a = C13291i.m26500a(this.f46078g, "getRendererPriorityWaivedWhenNotVisible")) != null) {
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
            if (!this.f46076e && Build.VERSION.SDK_INT >= 26 && (a = C13291i.m26500a(this.f46078g, "getRendererRequestedPriority")) != null) {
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
        if (this.f46076e) {
            return this.f46077f.getScale();
        }
        Object a = C13291i.m26500a(this.f46078g, "getScale");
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
        WebSettings webSettings = this.f46079h;
        if (webSettings != null) {
            return webSettings;
        }
        WebSettings webSettings2 = this.f46076e ? new WebSettings(this.f46077f.getSettings()) : new WebSettings(this.f46078g.getSettings());
        this.f46079h = webSettings2;
        return webSettings2;
    }

    public IX5WebSettingsExtension getSettingsExtension() {
        if (!this.f46076e) {
            return null;
        }
        return this.f46077f.getX5WebViewExtension().getSettingsExtension();
    }

    public int getSysNightModeAlpha() {
        return NIGHT_MODE_ALPHA;
    }

    public String getTitle() {
        return !this.f46076e ? this.f46078g.getTitle() : this.f46077f.getTitle();
    }

    public String getUrl() {
        return !this.f46076e ? this.f46078g.getUrl() : this.f46077f.getUrl();
    }

    public View getView() {
        return !this.f46076e ? this.f46078g : this.f46077f.getView();
    }

    public int getVisibleTitleHeight() {
        if (this.f46076e) {
            return this.f46077f.getVisibleTitleHeight();
        }
        Object a = C13291i.m26500a(this.f46078g, "getVisibleTitleHeight");
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    public WebChromeClient getWebChromeClient() {
        return this.f46083o;
    }

    public IX5WebChromeClientExtension getWebChromeClientExtension() {
        if (!this.f46076e) {
            return null;
        }
        return this.f46077f.getX5WebViewExtension().getWebChromeClientExtension();
    }

    public int getWebScrollX() {
        return this.f46076e ? this.f46077f.getView().getScrollX() : this.f46078g.getScrollX();
    }

    public int getWebScrollY() {
        return this.f46076e ? this.f46077f.getView().getScrollY() : this.f46078g.getScrollY();
    }

    public WebViewClient getWebViewClient() {
        return this.f46082n;
    }

    public IX5WebViewClientExtension getWebViewClientExtension() {
        if (!this.f46076e) {
            return null;
        }
        return this.f46077f.getX5WebViewExtension().getWebViewClientExtension();
    }

    public IX5WebViewBase.HitTestResult getX5HitTestResult() {
        if (!this.f46076e) {
            return null;
        }
        return this.f46077f.getHitTestResult();
    }

    public IX5WebViewExtension getX5WebViewExtension() {
        if (!this.f46076e) {
            return null;
        }
        return this.f46077f.getX5WebViewExtension();
    }

    @Deprecated
    public View getZoomControls() {
        return !this.f46076e ? (View) C13291i.m26500a(this.f46078g, "getZoomControls") : this.f46077f.getZoomControls();
    }

    public void goBack() {
        if (!this.f46076e) {
            this.f46078g.goBack();
        } else {
            this.f46077f.goBack();
        }
    }

    public void goBackOrForward(int i) {
        if (!this.f46076e) {
            this.f46078g.goBackOrForward(i);
        } else {
            this.f46077f.goBackOrForward(i);
        }
    }

    public void goForward() {
        if (!this.f46076e) {
            this.f46078g.goForward();
        } else {
            this.f46077f.goForward();
        }
    }

    public void invokeZoomPicker() {
        if (!this.f46076e) {
            this.f46078g.invokeZoomPicker();
        } else {
            this.f46077f.invokeZoomPicker();
        }
    }

    public boolean isDayMode() {
        return f46073w;
    }

    public boolean isPrivateBrowsingEnabled() {
        Object a;
        if (this.f46076e) {
            return this.f46077f.isPrivateBrowsingEnable();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C13291i.m26500a(this.f46078g, "isPrivateBrowsingEnabled")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public void loadData(String str, String str2, String str3) {
        if (!this.f46076e) {
            this.f46078g.loadData(str, str2, str3);
        } else {
            this.f46077f.loadData(str, str2, str3);
        }
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!this.f46076e) {
            this.f46078g.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            this.f46077f.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    public void loadUrl(String str) {
        boolean z = this.f46076e;
        if (str != null && !showDebugView(str)) {
            if (!this.f46076e) {
                this.f46078g.loadUrl(str);
            } else {
                this.f46077f.loadUrl(str);
            }
        }
    }

    @TargetApi(8)
    public void loadUrl(String str, Map<String, String> map) {
        boolean z = this.f46076e;
        if (str != null && !showDebugView(str)) {
            if (this.f46076e) {
                this.f46077f.loadUrl(str, map);
            } else if (Build.VERSION.SDK_INT >= 8) {
                this.f46078g.loadUrl(str, map);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.smtt.sdk.WebView$7] */
    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        try {
            if ("com.xunmeng.pinduoduo".equals(this.f46080i.getApplicationInfo().packageName)) {
                new Thread("onDetachedFromWindow") { // from class: com.tencent.smtt.sdk.WebView.7
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            WebView.this.m27117a();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }.start();
            } else {
                m27117a();
            }
        } catch (Throwable unused) {
            m27117a();
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        View.OnLongClickListener onLongClickListener = this.f46090y;
        if (onLongClickListener == null || !onLongClickListener.onLongClick(view)) {
            return m27114a(view);
        }
        return true;
    }

    public void onPause() {
        if (!this.f46076e) {
            C13291i.m26500a(this.f46078g, "onPause");
        } else {
            this.f46077f.onPause();
        }
    }

    public void onResume() {
        if (!this.f46076e) {
            C13291i.m26500a(this.f46078g, "onResume");
        } else {
            this.f46077f.onResume();
        }
    }

    @Override // android.view.View
    @TargetApi(11)
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 21 && m27107b(this.f46080i) && isHardwareAccelerated() && i > 0 && i2 > 0) {
            getLayerType();
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        String str;
        String str2;
        boolean z;
        Bundle sdkQBStatisticsInfo;
        Context context = this.f46080i;
        if (context == null) {
            super.onVisibilityChanged(view, i);
            return;
        }
        if (f46071p == null) {
            f46071p = context.getApplicationInfo().packageName;
        }
        String str3 = f46071p;
        if (str3 == null || (!str3.equals("com.tencent.mm") && !f46071p.equals(TbsConfig.APP_QQ))) {
            if (!(i == 0 || this.f46081k || this.f46074a == 0)) {
                this.f46081k = true;
                String str4 = "";
                if (!this.f46076e || (sdkQBStatisticsInfo = this.f46077f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                    str2 = str4;
                    str = str2;
                } else {
                    str4 = sdkQBStatisticsInfo.getString("guid");
                    str2 = sdkQBStatisticsInfo.getString("qua2");
                    str = sdkQBStatisticsInfo.getString("lc");
                }
                if (TbsConfig.APP_QZONE.equals(this.f46080i.getApplicationInfo().packageName)) {
                    int e = m27100e(this.f46080i);
                    if (e == -1) {
                        e = this.f46074a;
                    }
                    this.f46074a = e;
                    m27098f(this.f46080i);
                }
                try {
                    z = this.f46077f.getX5WebViewExtension().isX5CoreSandboxMode();
                } catch (Throwable th) {
                    TbsLog.m26590w("onVisibilityChanged", "exception: " + th);
                    z = false;
                }
                C13235b.m26812a(this.f46080i, str4, str2, str, this.f46074a, this.f46076e, m27096h(), z);
                this.f46074a = 0;
                this.f46081k = false;
            }
            super.onVisibilityChanged(view, i);
            return;
        }
        super.onVisibilityChanged(view, i);
    }

    public boolean overlayHorizontalScrollbar() {
        return !this.f46076e ? this.f46078g.overlayHorizontalScrollbar() : this.f46077f.overlayHorizontalScrollbar();
    }

    public boolean overlayVerticalScrollbar() {
        return this.f46076e ? this.f46077f.overlayVerticalScrollbar() : this.f46078g.overlayVerticalScrollbar();
    }

    public boolean pageDown(boolean z) {
        return !this.f46076e ? this.f46078g.pageDown(z) : this.f46077f.pageDown(z, -1);
    }

    public boolean pageUp(boolean z) {
        return !this.f46076e ? this.f46078g.pageUp(z) : this.f46077f.pageUp(z, -1);
    }

    public void pauseTimers() {
        if (!this.f46076e) {
            this.f46078g.pauseTimers();
        } else {
            this.f46077f.pauseTimers();
        }
    }

    @TargetApi(5)
    public void postUrl(String str, byte[] bArr) {
        if (!this.f46076e) {
            this.f46078g.postUrl(str, bArr);
        } else {
            this.f46077f.postUrl(str, bArr);
        }
    }

    @Deprecated
    public void refreshPlugins(boolean z) {
        if (!this.f46076e) {
            C13291i.m26498a(this.f46078g, "refreshPlugins", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } else {
            this.f46077f.refreshPlugins(z);
        }
    }

    public void reload() {
        if (!this.f46076e) {
            this.f46078g.reload();
        } else {
            this.f46077f.reload();
        }
    }

    @TargetApi(11)
    public void removeJavascriptInterface(String str) {
        if (this.f46076e) {
            this.f46077f.removeJavascriptInterface(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C13291i.m26498a(this.f46078g, "removeJavascriptInterface", new Class[]{String.class}, str);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (!this.f46076e) {
            this.f46078g.removeView(view);
            return;
        }
        View view2 = this.f46077f.getView();
        try {
            Method a = C13291i.m26499a(view2, "removeView", View.class);
            a.setAccessible(true);
            a.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    public JSONObject reportInitPerformance(long j, int i, long j2, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("IS_X5", this.f46076e);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.f46076e) {
            View view2 = this.f46077f.getView();
            if (!(view2 instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view2;
            if (view == this) {
                view = view2;
            }
            return viewGroup.requestChildRectangleOnScreen(view, rect, z);
        }
        C13179a aVar = this.f46078g;
        if (view == this) {
            view = aVar;
        }
        return aVar.requestChildRectangleOnScreen(view, rect, z);
    }

    public void requestFocusNodeHref(Message message) {
        if (!this.f46076e) {
            this.f46078g.requestFocusNodeHref(message);
        } else {
            this.f46077f.requestFocusNodeHref(message);
        }
    }

    public void requestImageRef(Message message) {
        if (!this.f46076e) {
            this.f46078g.requestImageRef(message);
        } else {
            this.f46077f.requestImageRef(message);
        }
    }

    @Deprecated
    public boolean restorePicture(Bundle bundle, File file) {
        if (this.f46076e) {
            return this.f46077f.restorePicture(bundle, file);
        }
        Object a = C13291i.m26498a(this.f46078g, "restorePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public WebBackForwardList restoreState(Bundle bundle) {
        return !this.f46076e ? WebBackForwardList.m27124a(this.f46078g.restoreState(bundle)) : WebBackForwardList.m27123a(this.f46077f.restoreState(bundle));
    }

    public void resumeTimers() {
        if (!this.f46076e) {
            this.f46078g.resumeTimers();
        } else {
            this.f46077f.resumeTimers();
        }
    }

    @Deprecated
    public void savePassword(String str, String str2, String str3) {
        if (!this.f46076e) {
            C13291i.m26498a(this.f46078g, "savePassword", new Class[]{String.class, String.class, String.class}, str, str2, str3);
        } else {
            this.f46077f.savePassword(str, str2, str3);
        }
    }

    @Deprecated
    public boolean savePicture(Bundle bundle, File file) {
        if (this.f46076e) {
            return this.f46077f.savePicture(bundle, file);
        }
        Object a = C13291i.m26498a(this.f46078g, "savePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public WebBackForwardList saveState(Bundle bundle) {
        return !this.f46076e ? WebBackForwardList.m27124a(this.f46078g.saveState(bundle)) : WebBackForwardList.m27123a(this.f46077f.saveState(bundle));
    }

    @TargetApi(11)
    public void saveWebArchive(String str) {
        if (this.f46076e) {
            this.f46077f.saveWebArchive(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C13291i.m26498a(this.f46078g, "saveWebArchive", new Class[]{String.class}, str);
        }
    }

    @TargetApi(11)
    public void saveWebArchive(String str, boolean z, ValueCallback<String> valueCallback) {
        if (this.f46076e) {
            this.f46077f.saveWebArchive(str, z, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C13291i.m26498a(this.f46078g, "saveWebArchive", new Class[]{String.class, Boolean.TYPE, ValueCallback.class}, str, Boolean.valueOf(z), valueCallback);
        }
    }

    public void setARModeEnable(boolean z) {
        try {
            if (this.f46076e) {
                getSettingsExtension().setARModeEnable(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!this.f46076e) {
            this.f46078g.setBackgroundColor(i);
        } else {
            this.f46077f.setBackgroundColor(i);
        }
        super.setBackgroundColor(i);
    }

    @Deprecated
    public void setCertificate(SslCertificate sslCertificate) {
        if (!this.f46076e) {
            this.f46078g.setCertificate(sslCertificate);
        } else {
            this.f46077f.setCertificate(sslCertificate);
        }
    }

    public void setDayOrNight(boolean z) {
        try {
            if (this.f46076e) {
                getSettingsExtension().setDayOrNight(z);
            }
            setSysDayOrNight(z);
            getView().postInvalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setDownloadListener(final DownloadListener downloadListener) {
        boolean z = this.f46076e;
        if (!z) {
            this.f46078g.setDownloadListener(new DownloadListener() { // from class: com.tencent.smtt.sdk.WebView.4
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    DownloadListener downloadListener2 = downloadListener;
                    if (downloadListener2 == null) {
                        ApplicationInfo applicationInfo = WebView.this.f46080i == null ? null : WebView.this.f46080i.getApplicationInfo();
                        if (applicationInfo == null || !"com.tencent.mm".equals(applicationInfo.packageName)) {
                            MttLoader.loadUrl(WebView.this.f46080i, str, null, null);
                            return;
                        }
                        return;
                    }
                    downloadListener2.onDownloadStart(str, str2, str3, str4, j);
                }
            });
        } else {
            this.f46077f.setDownloadListener(new C13193b(this, downloadListener, z));
        }
    }

    @TargetApi(16)
    public void setFindListener(final IX5WebViewBase.FindListener findListener) {
        if (this.f46076e) {
            this.f46077f.setFindListener(findListener);
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f46078g.setFindListener(new WebView.FindListener() { // from class: com.tencent.smtt.sdk.WebView.3
                @Override // android.webkit.WebView.FindListener
                public void onFindResultReceived(int i, int i2, boolean z) {
                    findListener.onFindResultReceived(i, i2, z);
                }
            });
        }
    }

    public void setHorizontalScrollbarOverlay(boolean z) {
        if (!this.f46076e) {
            this.f46078g.setHorizontalScrollbarOverlay(z);
        } else {
            this.f46077f.setHorizontalScrollbarOverlay(z);
        }
    }

    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        if (!this.f46076e) {
            this.f46078g.setHttpAuthUsernamePassword(str, str2, str3, str4);
        } else {
            this.f46077f.setHttpAuthUsernamePassword(str, str2, str3, str4);
        }
    }

    public void setInitialScale(int i) {
        if (!this.f46076e) {
            this.f46078g.setInitialScale(i);
        } else {
            this.f46077f.setInitialScale(i);
        }
    }

    @Deprecated
    public void setMapTrackballToArrowKeys(boolean z) {
        if (!this.f46076e) {
            C13291i.m26498a(this.f46078g, "setMapTrackballToArrowKeys", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } else {
            this.f46077f.setMapTrackballToArrowKeys(z);
        }
    }

    public void setNetworkAvailable(boolean z) {
        if (this.f46076e) {
            this.f46077f.setNetworkAvailable(z);
        } else if (Build.VERSION.SDK_INT >= 3) {
            this.f46078g.setNetworkAvailable(z);
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        if (!this.f46076e) {
            this.f46078g.setOnLongClickListener(onLongClickListener);
            return;
        }
        View view = this.f46077f.getView();
        try {
            if (this.f46089x == null) {
                Method a = C13291i.m26499a(view, "getListenerInfo", new Class[0]);
                a.setAccessible(true);
                Object invoke = a.invoke(view, null);
                Field declaredField = invoke.getClass().getDeclaredField("mOnLongClickListener");
                declaredField.setAccessible(true);
                this.f46089x = declaredField.get(invoke);
            }
            this.f46090y = onLongClickListener;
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
        if (!this.f46076e) {
            if (pictureListener == null) {
                this.f46078g.setPictureListener(null);
            } else {
                this.f46078g.setPictureListener(new WebView.PictureListener() { // from class: com.tencent.smtt.sdk.WebView.5
                    @Override // android.webkit.WebView.PictureListener
                    public void onNewPicture(android.webkit.WebView webView, Picture picture) {
                        WebView.this.m27113a(webView);
                        pictureListener.onNewPicture(WebView.this, picture);
                    }
                });
            }
        } else if (pictureListener == null) {
            this.f46077f.setPictureListener(null);
        } else {
            this.f46077f.setPictureListener(new IX5WebViewBase.PictureListener() { // from class: com.tencent.smtt.sdk.WebView.6
                @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewBase.PictureListener
                public void onNewPicture(IX5WebViewBase iX5WebViewBase, Picture picture, boolean z) {
                    WebView.this.m27112a(iX5WebViewBase);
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
            if (!this.f46076e && Build.VERSION.SDK_INT >= 26) {
                C13291i.m26498a(this.f46078g, "setRendererPriorityPolicy", new Class[]{Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Boolean.valueOf(z));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public void setScrollBarStyle(int i) {
        if (this.f46076e) {
            this.f46077f.getView().setScrollBarStyle(i);
        } else {
            this.f46078g.setScrollBarStyle(i);
        }
    }

    public void setSysNightModeAlpha(int i) {
        NIGHT_MODE_ALPHA = i;
    }

    public void setVerticalScrollbarOverlay(boolean z) {
        if (!this.f46076e) {
            this.f46078g.setVerticalScrollbarOverlay(z);
        } else {
            this.f46077f.setVerticalScrollbarOverlay(z);
        }
    }

    public boolean setVideoFullScreen(Context context, boolean z) {
        if (!context.getApplicationInfo().processName.contains("com.tencent.android.qqdownloader") || this.f46077f == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (z) {
            bundle.putInt("DefaultVideoScreen", 2);
        } else {
            bundle.putInt("DefaultVideoScreen", 1);
        }
        this.f46077f.getX5WebViewExtension().invokeMiscMethod("setVideoParams", bundle);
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
        C13201h hVar = null;
        if (this.f46076e) {
            IX5WebViewBase iX5WebViewBase = this.f46077f;
            if (webChromeClient != null) {
                hVar = new C13201h(C13253w.m26727a().m26725a(true).m26679i(), this, webChromeClient);
            }
            iX5WebViewBase.setWebChromeClient(hVar);
        } else {
            C13179a aVar = this.f46078g;
            if (webChromeClient != null) {
                systemWebChromeClient = new SystemWebChromeClient(this, webChromeClient);
            }
            aVar.setWebChromeClient(systemWebChromeClient);
        }
        this.f46083o = webChromeClient;
    }

    public void setWebChromeClientExtension(IX5WebChromeClientExtension iX5WebChromeClientExtension) {
        if (this.f46076e) {
            this.f46077f.getX5WebViewExtension().setWebChromeClientExtension(iX5WebChromeClientExtension);
        }
    }

    public void setWebViewCallbackClient(WebViewCallbackClient webViewCallbackClient) {
        this.mWebViewCallbackClient = webViewCallbackClient;
        if (this.f46076e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("flag", true);
            getX5WebViewExtension().invokeMiscMethod("setWebViewCallbackClientFlag", bundle);
        }
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        SystemWebViewClient systemWebViewClient = null;
        C13207i iVar = null;
        if (this.f46076e) {
            IX5WebViewBase iX5WebViewBase = this.f46077f;
            if (webViewClient != null) {
                iVar = new C13207i(C13253w.m26727a().m26725a(true).m26676j(), this, webViewClient);
            }
            iX5WebViewBase.setWebViewClient(iVar);
        } else {
            C13179a aVar = this.f46078g;
            if (webViewClient != null) {
                systemWebViewClient = new SystemWebViewClient(this, webViewClient);
            }
            aVar.setWebViewClient(systemWebViewClient);
        }
        this.f46082n = webViewClient;
    }

    public void setWebViewClientExtension(IX5WebViewClientExtension iX5WebViewClientExtension) {
        if (this.f46076e) {
            this.f46077f.getX5WebViewExtension().setWebViewClientExtension(iX5WebViewClientExtension);
        }
    }

    @SuppressLint({"NewApi"})
    public boolean showDebugView(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("https://debugtbs.qq.com")) {
            getView().setVisibility(4);
            C13267d.m26546a(this.f46080i).m26544a(lowerCase, this, this.f46080i, HandlerThreadC13216n.m26939a().getLooper());
            return true;
        } else if (!lowerCase.startsWith("https://debugx5.qq.com") || this.f46076e) {
            return false;
        } else {
            loadDataWithBaseURL(null, "<!DOCTYPE html><html><body><head><title>无法打开debugx5</title><meta name=\"viewport\" content=\"width=device-width, user-scalable=no\" /></head><br/><br /><h2>debugx5页面仅在使用了X5内核时有效，由于当前没有使用X5内核，无法打开debugx5！</h2><br />尝试<a href=\"https://debugtbs.qq.com?10000\">进入DebugTbs安装或打开X5内核</a></body></html>", "text/html", "utf-8", null);
            return true;
        }
    }

    public boolean showFindDialog(String str, boolean z) {
        return false;
    }

    public void stopLoading() {
        if (!this.f46076e) {
            this.f46078g.stopLoading();
        } else {
            this.f46077f.stopLoading();
        }
    }

    public void super_computeScroll() {
        if (!this.f46076e) {
            this.f46078g.m27095a();
            return;
        }
        try {
            C13291i.m26500a(this.f46077f.getView(), "super_computeScroll");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.f46076e) {
            return this.f46078g.m27090b(motionEvent);
        }
        try {
            Object a = C13291i.m26498a(this.f46077f.getView(), "super_dispatchTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f46076e) {
            return this.f46078g.m27089c(motionEvent);
        }
        try {
            Object a = C13291i.m26498a(this.f46077f.getView(), "super_onInterceptTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void super_onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (!this.f46076e) {
            this.f46078g.m27092a(i, i2, z, z2);
            return;
        }
        try {
            C13291i.m26498a(this.f46077f.getView(), "super_onOverScrolled", new Class[]{Integer.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void super_onScrollChanged(int i, int i2, int i3, int i4) {
        if (!this.f46076e) {
            this.f46078g.m27094a(i, i2, i3, i4);
            return;
        }
        try {
            C13291i.m26498a(this.f46077f.getView(), "super_onScrollChanged", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_onTouchEvent(MotionEvent motionEvent) {
        if (!this.f46076e) {
            return this.f46078g.m27091a(motionEvent);
        }
        try {
            Object a = C13291i.m26498a(this.f46077f.getView(), "super_onTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        if (!this.f46076e) {
            return this.f46078g.m27093a(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
        try {
            Object a = C13291i.m26498a(this.f46077f.getView(), "super_overScrollBy", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Boolean.valueOf(z));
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
        if (z != f46073w) {
            f46073w = z;
            if (f46073w) {
                TbsLog.m26597e("QB_SDK", "deleteNightMode");
                str = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
            } else {
                TbsLog.m26597e("QB_SDK", "nightMode");
                str = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
            }
            loadUrl(str);
        }
    }

    public void switchToNightMode() {
        TbsLog.m26597e("QB_SDK", "switchToNightMode 01");
        if (!f46073w) {
            TbsLog.m26597e("QB_SDK", "switchToNightMode");
            loadUrl("javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);");
        }
    }

    public void tbsWebviewDestroy(boolean z) {
        String str;
        String str2;
        String str3;
        boolean z2;
        Bundle sdkQBStatisticsInfo;
        if (!this.f46081k && this.f46074a != 0) {
            this.f46081k = true;
            if (!this.f46076e || (sdkQBStatisticsInfo = this.f46077f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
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
            if (TbsConfig.APP_QZONE.equals(this.f46080i.getApplicationInfo().packageName)) {
                int e = m27100e(this.f46080i);
                if (e == -1) {
                    e = this.f46074a;
                }
                this.f46074a = e;
                m27098f(this.f46080i);
            }
            try {
                z2 = this.f46077f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.m26590w("tbsWebviewDestroy", "exception: " + th);
                z2 = false;
            }
            C13235b.m26812a(this.f46080i, str5, str6, str4, this.f46074a, this.f46076e, m27096h(), z2);
            this.f46074a = 0;
            this.f46081k = false;
        }
        if (!this.f46076e) {
            try {
                Class<?> cls = Class.forName("android.webkit.WebViewClassic");
                Method method = cls.getMethod("fromWebView", android.webkit.WebView.class);
                method.setAccessible(true);
                Object invoke = method.invoke(null, this.f46078g);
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
                this.f46078g.destroy();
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
            this.f46077f.destroy();
        }
        TbsLog.m26595i("WebView", "X5 GUID = " + QbSdk.m27232b());
    }

    public boolean zoomIn() {
        return !this.f46076e ? this.f46078g.zoomIn() : this.f46077f.zoomIn();
    }

    public boolean zoomOut() {
        return !this.f46076e ? this.f46078g.zoomOut() : this.f46077f.zoomOut();
    }
}
