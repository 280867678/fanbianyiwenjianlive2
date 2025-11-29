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
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.widget.FrameLayout;
import com.google.android.exoplayer2.text.cea.Cea708Decoder;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebChromeClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebSettingsExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.export.external.extension.proxy.X5ProxyWebViewClientExtension;
import com.tencent.smtt.export.external.interfaces.IX5WebChromeClient;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.stat.C2642b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.C2681d;
import com.tencent.smtt.utils.C2705i;
import com.tencent.smtt.utils.C2713o;
import com.tencent.smtt.utils.C2717q;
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

/* loaded from: classes4.dex */
public class WebView extends FrameLayout implements View.OnLongClickListener {
    public static final int GETPVERROR = -1;
    public static final int NIGHT_MODE_COLOR = -16777216;
    public static final int NORMAL_MODE_ALPHA = 255;
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_TEL = "tel:";

    /* renamed from: a */
    public volatile int f1587a;

    /* renamed from: b */
    public final String f1588b;

    /* renamed from: e */
    public boolean f1589e;

    /* renamed from: f */
    public IX5WebViewBase f1590f;

    /* renamed from: g */
    public C2587a f1591g;

    /* renamed from: h */
    public WebSettings f1592h;

    /* renamed from: i */
    public Context f1593i;

    /* renamed from: k */
    public volatile boolean f1594k;

    /* renamed from: m */
    public boolean f1595m;
    public WebViewCallbackClient mWebViewCallbackClient;

    /* renamed from: o */
    public WebViewClient f1596o;

    /* renamed from: p */
    public WebChromeClient f1597p;

    /* renamed from: r */
    public final int f1598r;

    /* renamed from: s */
    public final int f1599s;

    /* renamed from: t */
    public final int f1600t;

    /* renamed from: u */
    public final String f1601u;

    /* renamed from: v */
    public final String f1602v;

    /* renamed from: y */
    public Object f1603y;

    /* renamed from: z */
    public View.OnLongClickListener f1604z;

    /* renamed from: c */
    public static final Lock f1579c = new ReentrantLock();

    /* renamed from: d */
    public static OutputStream f1580d = null;

    /* renamed from: j */
    public static Context f1581j = null;
    public static boolean mWebViewCreated = false;

    /* renamed from: l */
    public static C2713o f1582l = null;

    /* renamed from: n */
    public static Method f1583n = null;

    /* renamed from: q */
    public static String f1584q = null;
    public static boolean mSysWebviewCreated = false;

    /* renamed from: w */
    public static Paint f1585w = null;

    /* renamed from: x */
    public static boolean f1586x = true;
    public static int NIGHT_MODE_ALPHA = Cea708Decoder.COMMAND_DF1;

    /* loaded from: classes4.dex */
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
        public IX5WebViewBase.HitTestResult f1616a;

        /* renamed from: b */
        public WebView.HitTestResult f1617b;

        public HitTestResult() {
            this.f1617b = null;
            this.f1616a = null;
            this.f1617b = null;
        }

        public HitTestResult(WebView.HitTestResult hitTestResult) {
            this.f1617b = null;
            this.f1616a = null;
            this.f1617b = hitTestResult;
        }

        public HitTestResult(IX5WebViewBase.HitTestResult hitTestResult) {
            this.f1617b = null;
            this.f1616a = hitTestResult;
            this.f1617b = null;
        }

        public String getExtra() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f1616a;
            if (hitTestResult != null) {
                return hitTestResult.getExtra();
            }
            WebView.HitTestResult hitTestResult2 = this.f1617b;
            return hitTestResult2 != null ? hitTestResult2.getExtra() : "";
        }

        public int getType() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f1616a;
            if (hitTestResult != null) {
                return hitTestResult.getType();
            }
            WebView.HitTestResult hitTestResult2 = this.f1617b;
            if (hitTestResult2 != null) {
                return hitTestResult2.getType();
            }
            return 0;
        }
    }

    @Deprecated
    /* loaded from: classes4.dex */
    public interface PictureListener {
        @Deprecated
        void onNewPicture(WebView webView, Picture picture);
    }

    /* loaded from: classes4.dex */
    public class WebViewTransport {

        /* renamed from: b */
        public WebView f1619b;

        public WebViewTransport() {
        }

        public synchronized WebView getWebView() {
            return this.f1619b;
        }

        public synchronized void setWebView(WebView webView) {
            this.f1619b = webView;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.WebView$a */
    /* loaded from: classes4.dex */
    public class C2587a extends android.webkit.WebView {
        public C2587a(WebView webView, Context context) {
            this(context, null);
        }

        public C2587a(Context context, AttributeSet attributeSet) {
            super(WebView.this.m744d(context), attributeSet);
            if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
                CookieSyncManager.createInstance(WebView.this.f1593i).startSync();
                try {
                    Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
                    declaredMethod.setAccessible(true);
                    ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new C2609h());
                    WebView.mSysWebviewCreated = true;
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: a */
        public void m733a() {
            super.computeScroll();
        }

        /* renamed from: a */
        public void m732a(int i, int i2, int i3, int i4) {
            super.onScrollChanged(i, i2, i3, i4);
        }

        @TargetApi(9)
        /* renamed from: a */
        public void m730a(int i, int i2, boolean z, boolean z2) {
            if (Build.VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i, i2, z, z2);
            }
        }

        @TargetApi(9)
        /* renamed from: a */
        public boolean m731a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
            if (Build.VERSION.SDK_INT >= 9) {
                return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
            }
            return false;
        }

        /* renamed from: a */
        public boolean m729a(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        /* renamed from: b */
        public boolean m728b(MotionEvent motionEvent) {
            return super.dispatchTouchEvent(motionEvent);
        }

        /* renamed from: c */
        public boolean m727c(MotionEvent motionEvent) {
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
                if (!WebView.f1586x && WebView.f1585w != null) {
                    canvas.save();
                    canvas.drawPaint(WebView.f1585w);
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
        this.f1588b = "WebView";
        this.f1589e = false;
        this.f1592h = null;
        this.f1593i = null;
        this.f1587a = 0;
        this.f1594k = false;
        this.f1595m = false;
        this.f1596o = null;
        this.f1597p = null;
        this.f1598r = 1;
        this.f1599s = 2;
        this.f1600t = 3;
        this.f1601u = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.f1602v = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.f1603y = null;
        this.f1604z = null;
        mWebViewCreated = true;
        C2717q.m48a("0");
        if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.setWriteLogJIT(true);
            } else {
                TbsLog.setWriteLogJIT(false);
            }
            TbsLog.initIfNeed(context);
            if (context != null) {
                if (f1582l == null) {
                    f1582l = C2713o.m67a(context);
                }
                if (f1582l.f2124a) {
                    TbsLog.m216e("WebView", "sys WebView: debug.conf force syswebview", true);
                    QbSdk.m892a(context, "debug.conf force syswebview!");
                }
                m748c(context);
                this.f1593i = context;
                if (context != null) {
                    f1581j = context.getApplicationContext();
                }
                if (!this.f1589e || QbSdk.f1334a) {
                    this.f1590f = null;
                    if (TbsShareManager.isThirdPartyApp(this.f1593i)) {
                        this.f1591g = new C2587a(context, attributeSet);
                    } else {
                        this.f1591g = new C2587a(this, context);
                    }
                    TbsLog.m215i("WebView", "SystemWebView Created Success! #2");
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        C2717q.m49a(context, "x5_webview_fail", "");
                    }
                    CookieManager.getInstance().m912a(context, true, false);
                    CookieManager.getInstance().m913a();
                    this.f1591g.setFocusableInTouchMode(true);
                    addView(this.f1591g, new FrameLayout.LayoutParams(-1, -1));
                    setDownloadListener(null);
                    TbsLog.writeLogToDisk();
                    C2626p.m561a(context);
                } else {
                    IX5WebViewBase a = C2661x.m354a().m352a(true).m345a(context);
                    this.f1590f = a;
                    if (a == null || a.getView() == null) {
                        TbsLog.m216e("WebView", "sys WebView: failed to createTBSWebview", true);
                        this.f1590f = null;
                        this.f1589e = false;
                        QbSdk.m892a(context, "failed to createTBSWebview!");
                        m748c(context);
                        if (TbsShareManager.isThirdPartyApp(this.f1593i)) {
                            this.f1591g = new C2587a(context, attributeSet);
                        } else {
                            this.f1591g = new C2587a(this, context);
                        }
                        TbsLog.m215i("WebView", "SystemWebView Created Success! #1");
                        CookieManager.getInstance().m912a(context, true, false);
                        CookieManager.getInstance().m913a();
                        this.f1591g.setFocusableInTouchMode(true);
                        addView(this.f1591g, new FrameLayout.LayoutParams(-1, -1));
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
                        C2626p.m561a(context);
                        return;
                    }
                    TbsLog.m215i("WebView", "X5 WebView Created Success!!");
                    if (TbsShareManager.isThirdPartyApp(context)) {
                        C2717q.m49a(context, "x5_webview_ok", "" + QbSdk.getTbsVersion(context));
                    }
                    C2717q.m48a("20");
                    this.f1590f.getView().setFocusableInTouchMode(true);
                    m765a(attributeSet);
                    addView(this.f1590f.getView(), new FrameLayout.LayoutParams(-1, -1));
                    this.f1590f.setDownloadListener(new C2600b(this, null, this.f1589e));
                    this.f1590f.getX5WebViewExtension().setWebViewClientExtension(new X5ProxyWebViewClientExtension(C2661x.m354a().m352a(true).m301k()) { // from class: com.tencent.smtt.sdk.WebView.1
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
                if ((TbsConfig.APP_QQ.equals(this.f1593i.getApplicationInfo().packageName) || TbsConfig.APP_WX.equals(this.f1593i.getApplicationInfo().packageName)) && C2608g.m657a(true).m648h() && Build.VERSION.SDK_INT >= 11) {
                    setLayerType(1, null);
                }
                if (this.f1590f != null) {
                    TbsLog.writeLogToDisk();
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        int i2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                        if (i2 <= 0 || i2 == C2626p.m563a().m508i(context) || i2 != C2626p.m563a().m506j(context)) {
                            TbsLog.m215i("WebView", "webview construction #1 deCoupleCoreVersion is " + i2 + " getTbsCoreShareDecoupleCoreVersion is " + C2626p.m563a().m508i(context) + " getTbsCoreInstalledVerInNolock is " + C2626p.m563a().m506j(context));
                        } else {
                            C2626p.m563a().m500o(context);
                        }
                    }
                }
                QbSdk.continueLoadSo(context);
                return;
            }
            throw new IllegalArgumentException("Invalid context argument");
        }
        this.f1593i = context;
        this.f1590f = null;
        this.f1589e = false;
        QbSdk.m892a(context, "failed to createTBSWebview!");
        this.f1591g = new C2587a(context, attributeSet);
        CookieManager.getInstance().m912a(context, true, false);
        CookieSyncManager.createInstance(this.f1593i).startSync();
        try {
            Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
            declaredMethod.setAccessible(true);
            ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new C2609h());
            mSysWebviewCreated = true;
        } catch (Exception unused) {
        }
        CookieManager.getInstance().m913a();
        this.f1591g.setFocusableInTouchMode(true);
        addView(this.f1591g, new FrameLayout.LayoutParams(-1, -1));
        TbsLog.m215i("WebView", "SystemWebView Created Success! #3, SysWebViewForcedByOuter.");
        TbsLog.m216e("WebView", "sys WebView: IsSysWebViewForcedByOuter = true", true);
        TbsCoreLoadStat.getInstance().m874a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER);
    }

    @Deprecated
    public WebView(Context context, AttributeSet attributeSet, int i, boolean z) {
        this(context, attributeSet, i, null, z);
    }

    public WebView(Context context, boolean z) {
        super(context);
        this.f1588b = "WebView";
        this.f1589e = false;
        this.f1592h = null;
        this.f1593i = null;
        this.f1587a = 0;
        this.f1594k = false;
        this.f1595m = false;
        this.f1596o = null;
        this.f1597p = null;
        this.f1598r = 1;
        this.f1599s = 2;
        this.f1600t = 3;
        this.f1601u = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.f1602v = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.f1603y = null;
        this.f1604z = null;
    }

    /* renamed from: a */
    private void m765a(AttributeSet attributeSet) {
        View view;
        if (attributeSet != null) {
            try {
                int attributeCount = attributeSet.getAttributeCount();
                for (int i = 0; i < attributeCount; i++) {
                    if (attributeSet.getAttributeName(i).equalsIgnoreCase("scrollbars")) {
                        int[] intArray = getResources().getIntArray(16842974);
                        int attributeIntValue = attributeSet.getAttributeIntValue(i, -1);
                        if (attributeIntValue == intArray[1]) {
                            this.f1590f.getView().setVerticalScrollBarEnabled(false);
                            view = this.f1590f.getView();
                        } else if (attributeIntValue == intArray[2]) {
                            this.f1590f.getView().setVerticalScrollBarEnabled(false);
                        } else if (attributeIntValue == intArray[3]) {
                            view = this.f1590f.getView();
                        }
                        view.setHorizontalScrollBarEnabled(false);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m756a(boolean z) {
        boolean z2;
        C2717q.m44b("old03");
        if (!this.f1594k && this.f1587a != 0) {
            C2717q.m44b("old04");
            this.f1594k = true;
            String str = "";
            String str2 = "";
            String str3 = "";
            if (this.f1589e) {
                C2717q.m44b("old05");
                Bundle sdkQBStatisticsInfo = this.f1590f.getX5WebViewExtension().getSdkQBStatisticsInfo();
                if (sdkQBStatisticsInfo != null) {
                    str = sdkQBStatisticsInfo.getString("guid");
                    str2 = sdkQBStatisticsInfo.getString("qua2");
                    str3 = sdkQBStatisticsInfo.getString("lc");
                }
                C2717q.m44b("old06");
            }
            String str4 = str;
            String str5 = str2;
            String str6 = str3;
            if (TbsConfig.APP_QZONE.equals(this.f1593i.getApplicationInfo().packageName)) {
                int e = m741e(this.f1593i);
                if (e == -1) {
                    e = this.f1587a;
                }
                this.f1587a = e;
                m738f(this.f1593i);
            }
            try {
                C2717q.m44b("old07");
                z2 = this.f1590f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.m208w("tbsWebviewDestroy", "exception: " + th);
                z2 = false;
            }
            C2717q.m44b("old08");
            C2642b.m444a(this.f1593i, str4, str5, str6, this.f1587a, this.f1589e, m735i(), z2);
            C2717q.m44b("old09");
            this.f1587a = 0;
            this.f1594k = false;
        }
        C2717q.m44b("old10");
        if (!this.f1589e) {
            try {
                C2717q.m44b("old11");
                Class<?> cls = Class.forName("android.webkit.WebViewClassic");
                Method method = cls.getMethod("fromWebView", android.webkit.WebView.class);
                method.setAccessible(true);
                Object invoke = method.invoke(null, this.f1591g);
                if (invoke != null) {
                    C2717q.m44b("old12");
                    Field declaredField = cls.getDeclaredField("mListBoxDialog");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(invoke);
                    if (obj != null) {
                        C2717q.m44b("old13");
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
            C2717q.m44b("old14");
            if (z) {
                this.f1591g.destroy();
            }
            try {
                C2717q.m44b("old15");
                TbsLog.m215i("sdkreport", "webview.tbsWebviewDestroy mQQMusicCrashFix is " + this.f1595m);
                if (!this.f1595m) {
                    Field declaredField4 = Class.forName("android.webkit.BrowserFrame").getDeclaredField("sConfigCallback");
                    declaredField4.setAccessible(true);
                    ComponentCallbacks componentCallbacks = (ComponentCallbacks) declaredField4.get(null);
                    if (componentCallbacks != null) {
                        C2717q.m44b("old16");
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
                    C2717q.m44b("old17");
                } else {
                    return;
                }
            } catch (Exception unused2) {
            }
        } else {
            C2717q.m44b("old18");
            if (z) {
                this.f1590f.destroy();
            }
            C2717q.m44b("old19");
        }
        TbsLog.m215i("WebView", "X5 GUID = " + QbSdk.m886b());
    }

    /* renamed from: a */
    private boolean m764a(View view) {
        Object a;
        Context context = this.f1593i;
        if ((context == null || getTbsCoreVersion(context) <= 36200) && (a = C2705i.m111a(this.f1603y, "onLongClick", new Class[]{View.class}, view)) != null) {
            return ((Boolean) a).booleanValue();
        }
        return false;
    }

    /* renamed from: a */
    private boolean m761a(WebChromeClient webChromeClient) {
        if (webChromeClient == null) {
            return false;
        }
        boolean z = false;
        boolean z2 = false;
        for (Class<?> cls = webChromeClient.getClass(); cls != WebChromeClient.class && (!z || !z2); cls = cls.getSuperclass()) {
            if (!z) {
                try {
                    cls.getDeclaredMethod("onShowCustomView", View.class, IX5WebChromeClient.CustomViewCallback.class);
                    z = true;
                } catch (NoSuchMethodException unused) {
                }
            }
            if (!z2) {
                try {
                    cls.getDeclaredMethod("onHideCustomView", new Class[0]);
                    z2 = true;
                } catch (NoSuchMethodException unused2) {
                }
            }
        }
        return z && z2;
    }

    /* renamed from: b */
    private boolean m754b(Context context) {
        try {
            return context.getPackageName().indexOf(TbsConfig.APP_QQ) >= 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    public static void m749c() {
        try {
            new Thread(new Runnable() { // from class: com.tencent.smtt.sdk.WebView.8
                @Override // java.lang.Runnable
                public void run() {
                    if (WebView.f1581j == null) {
                        TbsLog.m221d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--mAppContext == null");
                        return;
                    }
                    C2608g a = C2608g.m657a(true);
                    if (C2608g.f1700b) {
                        TbsLog.m221d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--needReboot = true");
                        return;
                    }
                    C2624n a2 = C2624n.m586a(WebView.f1581j);
                    int c = a2.m578c();
                    TbsLog.m221d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--installStatus = " + c);
                    if (c == 2) {
                        TbsLog.m221d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--install setTbsNeedReboot true");
                        a.m658a(String.valueOf(a2.m582b()));
                        a.m654b(true);
                        return;
                    }
                    int b = a2.m579b("copy_status");
                    TbsLog.m221d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copyStatus = " + b);
                    if (b == 1) {
                        TbsLog.m221d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copy setTbsNeedReboot true");
                        a.m658a(String.valueOf(a2.m575c("copy_core_ver")));
                        a.m654b(true);
                    } else if (C2661x.m354a().m351b()) {
                    } else {
                        if (c == 3 || b == 3) {
                            TbsLog.m221d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--setTbsNeedReboot true");
                            a.m658a(String.valueOf(C2608g.m652d()));
                            a.m654b(true);
                        }
                    }
                }
            }).start();
        } catch (Throwable th) {
            TbsLog.m218e("webview", "updateRebootStatus excpetion: " + th);
        }
    }

    /* renamed from: c */
    private void m748c(Context context) {
        if (QbSdk.f1342i && TbsShareManager.isThirdPartyApp(context)) {
            TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
        }
        C2661x a = C2661x.m354a();
        a.m353a(context);
        this.f1589e = a.m351b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Context m744d(Context context) {
        int i = Build.VERSION.SDK_INT;
        return (i < 21 || i > 22) ? context : context.createConfigurationContext(new Configuration());
    }

    @Deprecated
    public static void disablePlatformNotifications() {
        if (!C2661x.m354a().m351b()) {
            C2705i.m110a("android.webkit.WebView", "disablePlatformNotifications");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    public int m741e(Context context) {
        FileLock a;
        Throwable th;
        Exception e;
        StringBuilder sb;
        FileOutputStream b = FileUtil.m236b(context, true, "tbslock.txt");
        if (b == null || (a = FileUtil.m257a(context, b)) == null) {
            return -1;
        }
        if (f1579c.tryLock()) {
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
                                    TbsLog.m218e("getTbsCorePV", sb.toString());
                                    f1579c.unlock();
                                    FileUtil.m239a(a, b);
                                    return -1;
                                }
                            } else {
                                int parseInt = Integer.parseInt(property);
                                try {
                                    fileInputStream3.close();
                                } catch (IOException e3) {
                                    TbsLog.m218e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e3.toString());
                                }
                                f1579c.unlock();
                                FileUtil.m239a(a, b);
                                return parseInt;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            fileInputStream2 = fileInputStream3;
                            TbsLog.m218e("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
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
                                    TbsLog.m218e("getTbsCorePV", sb.toString());
                                    f1579c.unlock();
                                    FileUtil.m239a(a, b);
                                    return -1;
                                }
                            }
                            f1579c.unlock();
                            FileUtil.m239a(a, b);
                            return -1;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream3;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e6) {
                                    TbsLog.m218e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e6.toString());
                                }
                            }
                            f1579c.unlock();
                            FileUtil.m239a(a, b);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e7) {
                e = e7;
            }
            f1579c.unlock();
            FileUtil.m239a(a, b);
            return -1;
        }
        FileUtil.m239a(a, b);
        return -1;
    }

    @Deprecated
    public static void enablePlatformNotifications() {
        if (!C2661x.m354a().m351b()) {
            C2705i.m110a("android.webkit.WebView", "enablePlatformNotifications");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: f */
    public void m738f(Context context) {
        try {
            File tbsFolderDir = QbSdk.getTbsFolderDir(context);
            File file = new File(tbsFolderDir + File.separator + "core_private", "pv.db");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            TbsLog.m215i("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
        }
    }

    @Deprecated
    public static String findAddress(String str) {
        if (!C2661x.m354a().m351b()) {
            return android.webkit.WebView.findAddress(str);
        }
        return null;
    }

    /* renamed from: g */
    private void m737g() {
        String str;
        synchronized (WebView.class) {
            C2717q.m44b("new01");
            if (!this.f1594k && this.f1587a != 0) {
                m734j();
            }
            C2717q.m44b("new02");
        }
        if (!this.f1589e) {
            C2717q.m44b("new03");
            this.f1591g.destroy();
            C2717q.m44b("new04");
            try {
                TbsLog.m215i("sdkreport", "webview.destroyImplNow mQQMusicCrashFix is " + this.f1595m);
                if (!this.f1595m) {
                    Field declaredField = Class.forName("android.webkit.BrowserFrame").getDeclaredField("sConfigCallback");
                    declaredField.setAccessible(true);
                    ComponentCallbacks componentCallbacks = (ComponentCallbacks) declaredField.get(null);
                    C2717q.m44b("new05");
                    if (componentCallbacks != null) {
                        declaredField.set(null, null);
                        Field declaredField2 = Class.forName("android.view.ViewRoot").getDeclaredField("sConfigCallbacks");
                        declaredField2.setAccessible(true);
                        Object obj = declaredField2.get(null);
                        if (obj != null) {
                            List list = (List) obj;
                            synchronized (list) {
                                list.remove(componentCallbacks);
                            }
                        }
                    }
                    C2717q.m44b("new06");
                    return;
                }
                return;
            } catch (Exception unused) {
                str = "new07";
            }
        } else {
            C2717q.m44b("new08");
            this.f1590f.destroy();
            str = "new09";
        }
        C2717q.m44b(str);
    }

    public static String getCrashExtraMessage(Context context) {
        Map<String, Object> map;
        if (context == null) {
            return "";
        }
        String str = "tbs_core_version:" + QbSdk.getTbsVersionForCrash(context) + ";tbs_sdk_version:44085;";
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
        sb.append(C2608g.m657a(true).m651e());
        sb.append("\n");
        sb.append(str);
        if (!TbsShareManager.isThirdPartyApp(context) && (map = QbSdk.f1348o) != null && map.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) && QbSdk.f1348o.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY)) {
            sb.append("\n");
            sb.append("weapp_id:" + QbSdk.f1348o.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) + ";" + TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY + ":" + QbSdk.f1348o.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY) + ";");
        }
        return sb.length() > 8192 ? sb.substring(sb.length() - 8192) : sb.toString();
    }

    public static PackageInfo getCurrentWebViewPackage() {
        if (C2661x.m354a().m351b() || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            return (PackageInfo) C2705i.m110a("android.webkit.WebView", "getCurrentWebViewPackage");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Deprecated
    public static synchronized Object getPluginList() {
        synchronized (WebView.class) {
            if (C2661x.m354a().m351b()) {
                return null;
            }
            return C2705i.m110a("android.webkit.WebView", "getPluginList");
        }
    }

    public static int getTbsCoreVersion(Context context) {
        return QbSdk.getTbsVersion(context);
    }

    public static boolean getTbsNeedReboot() {
        m749c();
        return C2608g.m657a(true).m650f();
    }

    public static int getTbsSDKVersion(Context context) {
        return 44085;
    }

    /* renamed from: h */
    private void m736h() {
        try {
            C2717q.m44b("old01");
            if ("com.xunmeng.pinduoduo".equals(this.f1593i.getApplicationInfo().packageName)) {
                new Thread("WebviewDestroy") { // from class: com.tencent.smtt.sdk.WebView.2
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        WebView.this.m756a(false);
                    }
                }.start();
                if (this.f1589e) {
                    this.f1590f.destroy();
                } else {
                    this.f1591g.destroy();
                }
            } else {
                C2717q.m44b("old02");
                m756a(true);
            }
        } catch (Throwable unused) {
            C2717q.m44b("old30");
            m756a(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public long m735i() {
        long j;
        synchronized (QbSdk.f1341h) {
            if (QbSdk.f1338e) {
                QbSdk.f1340g += System.currentTimeMillis() - QbSdk.f1339f;
                TbsLog.m221d("sdkreport", "pv report, WebView.getWifiConnectedTime QbSdk.sWifiConnectedTime=" + QbSdk.f1340g);
            }
            j = QbSdk.f1340g / 1000;
            QbSdk.f1340g = 0L;
            QbSdk.f1339f = System.currentTimeMillis();
        }
        return j;
    }

    /* renamed from: j */
    private void m734j() {
        new Thread(new Runnable() { // from class: com.tencent.smtt.sdk.WebView.7
            @Override // java.lang.Runnable
            public void run() {
                Bundle sdkQBStatisticsInfo;
                if (!WebView.this.f1594k && WebView.this.f1587a != 0) {
                    synchronized (WebView.class) {
                        if (!WebView.this.f1594k && WebView.this.f1587a != 0) {
                            WebView.this.f1594k = true;
                            String str = "";
                            String str2 = "";
                            String str3 = "";
                            if (WebView.this.f1589e && (sdkQBStatisticsInfo = WebView.this.f1590f.getX5WebViewExtension().getSdkQBStatisticsInfo()) != null) {
                                str = sdkQBStatisticsInfo.getString("guid");
                                str2 = sdkQBStatisticsInfo.getString("qua2");
                                str3 = sdkQBStatisticsInfo.getString("lc");
                            }
                            String str4 = str2;
                            String str5 = str3;
                            String str6 = str;
                            if (TbsConfig.APP_QZONE.equals(WebView.this.f1593i.getApplicationInfo().packageName)) {
                                int e = WebView.this.m741e(WebView.this.f1593i);
                                WebView webView = WebView.this;
                                if (e == -1) {
                                    e = WebView.this.f1587a;
                                }
                                webView.f1587a = e;
                                WebView.this.m738f(WebView.this.f1593i);
                            }
                            C2642b.m444a(WebView.this.f1593i, str6, str4, str5, WebView.this.f1587a, WebView.this.f1589e, WebView.this.m735i(), WebView.this.f1590f.getX5WebViewExtension().isX5CoreSandboxMode());
                            WebView.this.f1587a = 0;
                            WebView.this.f1594k = false;
                        }
                    }
                }
            }
        }).start();
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                C2705i.m114a(Class.forName("android.webkit.WebView"), "setDataDirectorySuffix", (Class<?>[]) new Class[]{String.class}, str);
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
            if (z != f1586x) {
                f1586x = z;
                if (f1585w == null) {
                    Paint paint2 = new Paint();
                    f1585w = paint2;
                    paint2.setColor(-16777216);
                }
                if (!z) {
                    if (f1585w.getAlpha() != NIGHT_MODE_ALPHA) {
                        paint = f1585w;
                        i = NIGHT_MODE_ALPHA;
                        paint.setAlpha(i);
                    }
                    return;
                }
                i = 255;
                if (f1585w.getAlpha() != 255) {
                    paint = f1585w;
                    paint.setAlpha(i);
                }
                return;
            }
        }
    }

    public static void setWebContentsDebuggingEnabled(boolean z) {
        C2661x a = C2661x.m354a();
        if (a != null && a.m351b()) {
            a.m349c().m333a(z);
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                Method declaredMethod = Class.forName("android.webkit.WebView").getDeclaredMethod("setWebContentsDebuggingEnabled", Boolean.TYPE);
                f1583n = declaredMethod;
                if (declaredMethod != null) {
                    declaredMethod.setAccessible(true);
                    f1583n.invoke(null, Boolean.valueOf(z));
                }
            } catch (Exception e) {
                TbsLog.m218e("QbSdk", "Exception:" + e.getStackTrace());
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public android.webkit.WebView m767a() {
        if (!this.f1589e) {
            return this.f1591g;
        }
        return null;
    }

    /* renamed from: a */
    public void m766a(Context context) {
        int e;
        String str;
        if (m741e(context) != -1) {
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
            FileOutputStream fileOutputStream = new FileOutputStream(file, false);
            f1580d = fileOutputStream;
            fileOutputStream.write(str.getBytes());
            if (f1580d != null) {
                f1580d.flush();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m763a(android.webkit.WebView webView) {
    }

    /* renamed from: a */
    public void m762a(IX5WebViewBase iX5WebViewBase) {
        this.f1590f = iX5WebViewBase;
    }

    public void addJavascriptInterface(Object obj, String str) {
        if (!this.f1589e) {
            this.f1591g.addJavascriptInterface(obj, str);
        } else {
            this.f1590f.addJavascriptInterface(obj, str);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (!this.f1589e) {
            this.f1591g.addView(view);
            return;
        }
        View view2 = this.f1590f.getView();
        try {
            Method a = C2705i.m112a(view2, "addView", View.class);
            a.setAccessible(true);
            a.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public IX5WebViewBase m755b() {
        return this.f1590f;
    }

    public boolean canGoBack() {
        return !this.f1589e ? this.f1591g.canGoBack() : this.f1590f.canGoBack();
    }

    public boolean canGoBackOrForward(int i) {
        return !this.f1589e ? this.f1591g.canGoBackOrForward(i) : this.f1590f.canGoBackOrForward(i);
    }

    public boolean canGoForward() {
        return !this.f1589e ? this.f1591g.canGoForward() : this.f1590f.canGoForward();
    }

    @Deprecated
    public boolean canZoomIn() {
        Object a;
        if (this.f1589e) {
            return this.f1590f.canZoomIn();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C2705i.m113a(this.f1591g, "canZoomIn")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @Deprecated
    public boolean canZoomOut() {
        Object a;
        if (this.f1589e) {
            return this.f1590f.canZoomOut();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C2705i.m113a(this.f1591g, "canZoomOut")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @Deprecated
    public Picture capturePicture() {
        if (this.f1589e) {
            return this.f1590f.capturePicture();
        }
        Object a = C2705i.m113a(this.f1591g, "capturePicture");
        if (a == null) {
            return null;
        }
        return (Picture) a;
    }

    public void clearCache(boolean z) {
        if (!this.f1589e) {
            this.f1591g.clearCache(z);
        } else {
            this.f1590f.clearCache(z);
        }
    }

    public void clearFormData() {
        if (!this.f1589e) {
            this.f1591g.clearFormData();
        } else {
            this.f1590f.clearFormData();
        }
    }

    public void clearHistory() {
        if (!this.f1589e) {
            this.f1591g.clearHistory();
        } else {
            this.f1590f.clearHistory();
        }
    }

    @TargetApi(3)
    public void clearMatches() {
        if (!this.f1589e) {
            this.f1591g.clearMatches();
        } else {
            this.f1590f.clearMatches();
        }
    }

    public void clearSslPreferences() {
        if (!this.f1589e) {
            this.f1591g.clearSslPreferences();
        } else {
            this.f1590f.clearSslPreferences();
        }
    }

    @Deprecated
    public void clearView() {
        if (!this.f1589e) {
            C2705i.m113a(this.f1591g, "clearView");
        } else {
            this.f1590f.clearView();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        try {
            if (this.f1589e) {
                Method a = C2705i.m112a(this.f1590f.getView(), "computeHorizontalScrollExtent", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f1590f.getView(), new Object[0])).intValue();
            }
            Method a2 = C2705i.m112a(this.f1591g, "computeHorizontalScrollExtent", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f1591g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        try {
            if (this.f1589e) {
                Method a = C2705i.m112a(this.f1590f.getView(), "computeHorizontalScrollOffset", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f1590f.getView(), new Object[0])).intValue();
            }
            Method a2 = C2705i.m112a(this.f1591g, "computeHorizontalScrollOffset", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f1591g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        try {
            if (this.f1589e) {
                return ((Integer) C2705i.m111a(this.f1590f.getView(), "computeHorizontalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a = C2705i.m112a(this.f1591g, "computeHorizontalScrollRange", new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.f1591g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.f1589e) {
            this.f1591g.computeScroll();
        } else {
            this.f1590f.computeScroll();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        try {
            if (this.f1589e) {
                Method a = C2705i.m112a(this.f1590f.getView(), "computeVerticalScrollExtent", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f1590f.getView(), new Object[0])).intValue();
            }
            Method a2 = C2705i.m112a(this.f1591g, "computeVerticalScrollExtent", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f1591g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        try {
            if (this.f1589e) {
                Method a = C2705i.m112a(this.f1590f.getView(), "computeVerticalScrollOffset", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f1590f.getView(), new Object[0])).intValue();
            }
            Method a2 = C2705i.m112a(this.f1591g, "computeVerticalScrollOffset", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f1591g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        try {
            if (this.f1589e) {
                return ((Integer) C2705i.m111a(this.f1590f.getView(), "computeVerticalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a = C2705i.m112a(this.f1591g, "computeVerticalScrollRange", new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.f1591g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public WebBackForwardList copyBackForwardList() {
        return this.f1589e ? WebBackForwardList.m773a(this.f1590f.copyBackForwardList()) : WebBackForwardList.m774a(this.f1591g.copyBackForwardList());
    }

    public Object createPrintDocumentAdapter(String str) {
        if (this.f1589e) {
            try {
                return this.f1590f.createPrintDocumentAdapter(str);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        } else if (Build.VERSION.SDK_INT < 21) {
            return null;
        } else {
            return C2705i.m111a(this.f1591g, "createPrintDocumentAdapter", new Class[]{String.class}, str);
        }
    }

    public void customDiskCachePathEnabled(boolean z, String str) {
        if (this.f1589e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("enabled", z);
            bundle.putString("path", str);
            getX5WebViewExtension().invokeMiscMethod("customDiskCachePathEnabled", bundle);
        }
    }

    public void destroy() {
        boolean z = false;
        this.f1595m = false;
        try {
            if (this.f1593i.getApplicationInfo().packageName.contains("com.tencent.qqmusic") && (Build.VERSION.SDK_INT == 21 || Build.VERSION.SDK_INT == 22)) {
                this.f1595m = true;
                if (!C2717q.m38f(this.f1593i)) {
                    z = true;
                }
            }
        } catch (Throwable th) {
            TbsLog.m215i("webview", "stack is " + Log.getStackTraceString(th));
        }
        TbsLog.m215i("webview", "destroy forceDestoyOld is " + z);
        if (z) {
            m736h();
        } else {
            m737g();
        }
    }

    public void documentHasImages(Message message) {
        if (!this.f1589e) {
            this.f1591g.documentHasImages(message);
        } else {
            this.f1590f.documentHasImages(message);
        }
    }

    public void dumpViewHierarchyWithProperties(BufferedWriter bufferedWriter, int i) {
        if (!this.f1589e) {
            C2705i.m111a(this.f1591g, "dumpViewHierarchyWithProperties", new Class[]{BufferedWriter.class, Integer.TYPE}, bufferedWriter, Integer.valueOf(i));
        } else {
            this.f1590f.dumpViewHierarchyWithProperties(bufferedWriter, i);
        }
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (this.f1589e) {
            try {
                Method a = C2705i.m112a(this.f1590f.getView(), "evaluateJavascript", String.class, ValueCallback.class);
                a.setAccessible(true);
                a.invoke(this.f1590f.getView(), str, valueCallback);
            } catch (Exception e) {
                e.printStackTrace();
                loadUrl(str);
            }
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                Method declaredMethod = Class.forName("android.webkit.WebView").getDeclaredMethod("evaluateJavascript", String.class, ValueCallback.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this.f1591g, str, valueCallback);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Deprecated
    public int findAll(String str) {
        if (this.f1589e) {
            return this.f1590f.findAll(str);
        }
        Object a = C2705i.m111a(this.f1591g, "findAll", new Class[]{String.class}, str);
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    @TargetApi(16)
    public void findAllAsync(String str) {
        if (this.f1589e) {
            this.f1590f.findAllAsync(str);
        } else if (Build.VERSION.SDK_INT >= 16) {
            C2705i.m111a(this.f1591g, "findAllAsync", new Class[]{String.class}, str);
        }
    }

    public View findHierarchyView(String str, int i) {
        return !this.f1589e ? (View) C2705i.m111a(this.f1591g, "findHierarchyView", new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i)) : this.f1590f.findHierarchyView(str, i);
    }

    @TargetApi(3)
    public void findNext(boolean z) {
        if (!this.f1589e) {
            this.f1591g.findNext(z);
        } else {
            this.f1590f.findNext(z);
        }
    }

    public void flingScroll(int i, int i2) {
        if (!this.f1589e) {
            this.f1591g.flingScroll(i, i2);
        } else {
            this.f1590f.flingScroll(i, i2);
        }
    }

    @Deprecated
    public void freeMemory() {
        if (!this.f1589e) {
            C2705i.m113a(this.f1591g, "freeMemory");
        } else {
            this.f1590f.freeMemory();
        }
    }

    public SslCertificate getCertificate() {
        return !this.f1589e ? this.f1591g.getCertificate() : this.f1590f.getCertificate();
    }

    public int getContentHeight() {
        return !this.f1589e ? this.f1591g.getContentHeight() : this.f1590f.getContentHeight();
    }

    public int getContentWidth() {
        if (this.f1589e) {
            return this.f1590f.getContentWidth();
        }
        Object a = C2705i.m113a(this.f1591g, "getContentWidth");
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    public Bitmap getFavicon() {
        return !this.f1589e ? this.f1591g.getFavicon() : this.f1590f.getFavicon();
    }

    public HitTestResult getHitTestResult() {
        return !this.f1589e ? new HitTestResult(this.f1591g.getHitTestResult()) : new HitTestResult(this.f1590f.getHitTestResult());
    }

    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        return !this.f1589e ? this.f1591g.getHttpAuthUsernamePassword(str, str2) : this.f1590f.getHttpAuthUsernamePassword(str, str2);
    }

    @TargetApi(3)
    public String getOriginalUrl() {
        return !this.f1589e ? this.f1591g.getOriginalUrl() : this.f1590f.getOriginalUrl();
    }

    public int getProgress() {
        return !this.f1589e ? this.f1591g.getProgress() : this.f1590f.getProgress();
    }

    public boolean getRendererPriorityWaivedWhenNotVisible() {
        Object a;
        try {
            if (!this.f1589e && Build.VERSION.SDK_INT >= 26 && (a = C2705i.m113a(this.f1591g, "getRendererPriorityWaivedWhenNotVisible")) != null) {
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
            if (!this.f1589e && Build.VERSION.SDK_INT >= 26 && (a = C2705i.m113a(this.f1591g, "getRendererRequestedPriority")) != null) {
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
        if (this.f1589e) {
            return this.f1590f.getScale();
        }
        Object a = C2705i.m113a(this.f1591g, "getScale");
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
        WebSettings webSettings = this.f1592h;
        if (webSettings != null) {
            return webSettings;
        }
        WebSettings webSettings2 = this.f1589e ? new WebSettings(this.f1590f.getSettings()) : new WebSettings(this.f1591g.getSettings());
        this.f1592h = webSettings2;
        return webSettings2;
    }

    public IX5WebSettingsExtension getSettingsExtension() {
        if (!this.f1589e) {
            return null;
        }
        return this.f1590f.getX5WebViewExtension().getSettingsExtension();
    }

    public int getSysNightModeAlpha() {
        return NIGHT_MODE_ALPHA;
    }

    public String getTitle() {
        return !this.f1589e ? this.f1591g.getTitle() : this.f1590f.getTitle();
    }

    public String getUrl() {
        return !this.f1589e ? this.f1591g.getUrl() : this.f1590f.getUrl();
    }

    public View getView() {
        return !this.f1589e ? this.f1591g : this.f1590f.getView();
    }

    public int getVisibleTitleHeight() {
        if (this.f1589e) {
            return this.f1590f.getVisibleTitleHeight();
        }
        Object a = C2705i.m113a(this.f1591g, "getVisibleTitleHeight");
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    public WebChromeClient getWebChromeClient() {
        return this.f1597p;
    }

    public IX5WebChromeClientExtension getWebChromeClientExtension() {
        if (!this.f1589e) {
            return null;
        }
        return this.f1590f.getX5WebViewExtension().getWebChromeClientExtension();
    }

    public int getWebScrollX() {
        return this.f1589e ? this.f1590f.getView().getScrollX() : this.f1591g.getScrollX();
    }

    public int getWebScrollY() {
        return this.f1589e ? this.f1590f.getView().getScrollY() : this.f1591g.getScrollY();
    }

    public WebViewClient getWebViewClient() {
        return this.f1596o;
    }

    public IX5WebViewClientExtension getWebViewClientExtension() {
        if (!this.f1589e) {
            return null;
        }
        return this.f1590f.getX5WebViewExtension().getWebViewClientExtension();
    }

    public IX5WebViewBase.HitTestResult getX5HitTestResult() {
        if (!this.f1589e) {
            return null;
        }
        return this.f1590f.getHitTestResult();
    }

    public IX5WebViewExtension getX5WebViewExtension() {
        if (!this.f1589e) {
            return null;
        }
        return this.f1590f.getX5WebViewExtension();
    }

    @Deprecated
    public View getZoomControls() {
        return !this.f1589e ? (View) C2705i.m113a(this.f1591g, "getZoomControls") : this.f1590f.getZoomControls();
    }

    public void goBack() {
        if (!this.f1589e) {
            this.f1591g.goBack();
        } else {
            this.f1590f.goBack();
        }
    }

    public void goBackOrForward(int i) {
        if (!this.f1589e) {
            this.f1591g.goBackOrForward(i);
        } else {
            this.f1590f.goBackOrForward(i);
        }
    }

    public void goForward() {
        if (!this.f1589e) {
            this.f1591g.goForward();
        } else {
            this.f1590f.goForward();
        }
    }

    public void invokeZoomPicker() {
        if (!this.f1589e) {
            this.f1591g.invokeZoomPicker();
        } else {
            this.f1590f.invokeZoomPicker();
        }
    }

    public boolean isDayMode() {
        return f1586x;
    }

    public boolean isPrivateBrowsingEnabled() {
        Object a;
        if (this.f1589e) {
            return this.f1590f.isPrivateBrowsingEnable();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C2705i.m113a(this.f1591g, "isPrivateBrowsingEnabled")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public void loadData(String str, String str2, String str3) {
        if (!this.f1589e) {
            this.f1591g.loadData(str, str2, str3);
        } else {
            this.f1590f.loadData(str, str2, str3);
        }
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!this.f1589e) {
            this.f1591g.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            this.f1590f.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    public void loadUrl(String str) {
        if (str != null && !showDebugView(str)) {
            if (!this.f1589e) {
                this.f1591g.loadUrl(str);
            } else {
                this.f1590f.loadUrl(str);
            }
        }
    }

    @TargetApi(8)
    public void loadUrl(String str, Map<String, String> map) {
        if (str != null && !showDebugView(str)) {
            if (this.f1589e) {
                this.f1590f.loadUrl(str, map);
            } else if (Build.VERSION.SDK_INT >= 8) {
                this.f1591g.loadUrl(str, map);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (!this.f1594k && this.f1587a != 0) {
            m734j();
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        View.OnLongClickListener onLongClickListener = this.f1604z;
        if (onLongClickListener == null || !onLongClickListener.onLongClick(view)) {
            return m764a(view);
        }
        return true;
    }

    public void onPause() {
        if (!this.f1589e) {
            C2705i.m113a(this.f1591g, "onPause");
        } else {
            this.f1590f.onPause();
        }
    }

    public void onResume() {
        if (!this.f1589e) {
            C2705i.m113a(this.f1591g, "onResume");
        } else {
            this.f1590f.onResume();
        }
    }

    @Override // android.view.View
    @TargetApi(11)
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 21 && m754b(this.f1593i) && isHardwareAccelerated() && i > 0 && i2 > 0) {
            getLayerType();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        Context context = this.f1593i;
        if (context == null) {
            super.onVisibilityChanged(view, i);
            return;
        }
        if (f1584q == null) {
            f1584q = context.getApplicationInfo().packageName;
        }
        String str = f1584q;
        if (str == null || (!str.equals(TbsConfig.APP_WX) && !f1584q.equals(TbsConfig.APP_QQ))) {
            if (!(i == 0 || this.f1594k || this.f1587a == 0)) {
                m734j();
            }
            super.onVisibilityChanged(view, i);
            return;
        }
        super.onVisibilityChanged(view, i);
    }

    public boolean overlayHorizontalScrollbar() {
        return !this.f1589e ? this.f1591g.overlayHorizontalScrollbar() : this.f1590f.overlayHorizontalScrollbar();
    }

    public boolean overlayVerticalScrollbar() {
        return this.f1589e ? this.f1590f.overlayVerticalScrollbar() : this.f1591g.overlayVerticalScrollbar();
    }

    public boolean pageDown(boolean z) {
        return !this.f1589e ? this.f1591g.pageDown(z) : this.f1590f.pageDown(z, -1);
    }

    public boolean pageUp(boolean z) {
        return !this.f1589e ? this.f1591g.pageUp(z) : this.f1590f.pageUp(z, -1);
    }

    public void pauseTimers() {
        if (!this.f1589e) {
            this.f1591g.pauseTimers();
        } else {
            this.f1590f.pauseTimers();
        }
    }

    @TargetApi(5)
    public void postUrl(String str, byte[] bArr) {
        if (!this.f1589e) {
            this.f1591g.postUrl(str, bArr);
        } else {
            this.f1590f.postUrl(str, bArr);
        }
    }

    @Deprecated
    public void refreshPlugins(boolean z) {
        if (!this.f1589e) {
            C2705i.m111a(this.f1591g, "refreshPlugins", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } else {
            this.f1590f.refreshPlugins(z);
        }
    }

    public void reload() {
        if (!this.f1589e) {
            this.f1591g.reload();
        } else {
            this.f1590f.reload();
        }
    }

    @TargetApi(11)
    public void removeJavascriptInterface(String str) {
        if (this.f1589e) {
            this.f1590f.removeJavascriptInterface(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C2705i.m111a(this.f1591g, "removeJavascriptInterface", new Class[]{String.class}, str);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (!this.f1589e) {
            this.f1591g.removeView(view);
            return;
        }
        View view2 = this.f1590f.getView();
        try {
            Method a = C2705i.m112a(view2, "removeView", View.class);
            a.setAccessible(true);
            a.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    public JSONObject reportInitPerformance(long j, int i, long j2, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("IS_X5", this.f1589e);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.f1589e) {
            View view2 = this.f1590f.getView();
            if (!(view2 instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view2;
            if (view == this) {
                view = view2;
            }
            return viewGroup.requestChildRectangleOnScreen(view, rect, z);
        }
        C2587a aVar = this.f1591g;
        if (view == this) {
            view = aVar;
        }
        return aVar.requestChildRectangleOnScreen(view, rect, z);
    }

    public void requestFocusNodeHref(Message message) {
        if (!this.f1589e) {
            this.f1591g.requestFocusNodeHref(message);
        } else {
            this.f1590f.requestFocusNodeHref(message);
        }
    }

    public void requestImageRef(Message message) {
        if (!this.f1589e) {
            this.f1591g.requestImageRef(message);
        } else {
            this.f1590f.requestImageRef(message);
        }
    }

    @Deprecated
    public boolean restorePicture(Bundle bundle, File file) {
        if (this.f1589e) {
            return this.f1590f.restorePicture(bundle, file);
        }
        Object a = C2705i.m111a(this.f1591g, "restorePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public WebBackForwardList restoreState(Bundle bundle) {
        return !this.f1589e ? WebBackForwardList.m774a(this.f1591g.restoreState(bundle)) : WebBackForwardList.m773a(this.f1590f.restoreState(bundle));
    }

    public void resumeTimers() {
        if (!this.f1589e) {
            this.f1591g.resumeTimers();
        } else {
            this.f1590f.resumeTimers();
        }
    }

    @Deprecated
    public void savePassword(String str, String str2, String str3) {
        if (!this.f1589e) {
            C2705i.m111a(this.f1591g, "savePassword", new Class[]{String.class, String.class, String.class}, str, str2, str3);
        } else {
            this.f1590f.savePassword(str, str2, str3);
        }
    }

    @Deprecated
    public boolean savePicture(Bundle bundle, File file) {
        if (this.f1589e) {
            return this.f1590f.savePicture(bundle, file);
        }
        Object a = C2705i.m111a(this.f1591g, "savePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public WebBackForwardList saveState(Bundle bundle) {
        return !this.f1589e ? WebBackForwardList.m774a(this.f1591g.saveState(bundle)) : WebBackForwardList.m773a(this.f1590f.saveState(bundle));
    }

    @TargetApi(11)
    public void saveWebArchive(String str) {
        if (this.f1589e) {
            this.f1590f.saveWebArchive(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C2705i.m111a(this.f1591g, "saveWebArchive", new Class[]{String.class}, str);
        }
    }

    @TargetApi(11)
    public void saveWebArchive(String str, boolean z, ValueCallback<String> valueCallback) {
        if (this.f1589e) {
            this.f1590f.saveWebArchive(str, z, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C2705i.m111a(this.f1591g, "saveWebArchive", new Class[]{String.class, Boolean.TYPE, ValueCallback.class}, str, Boolean.valueOf(z), valueCallback);
        }
    }

    public void setARModeEnable(boolean z) {
        try {
            if (this.f1589e) {
                getSettingsExtension().setARModeEnable(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!this.f1589e) {
            this.f1591g.setBackgroundColor(i);
        } else {
            this.f1590f.setBackgroundColor(i);
        }
        super.setBackgroundColor(i);
    }

    @Deprecated
    public void setCertificate(SslCertificate sslCertificate) {
        if (!this.f1589e) {
            this.f1591g.setCertificate(sslCertificate);
        } else {
            this.f1590f.setCertificate(sslCertificate);
        }
    }

    public void setDayOrNight(boolean z) {
        try {
            if (this.f1589e) {
                getSettingsExtension().setDayOrNight(z);
            }
            setSysDayOrNight(z);
            getView().postInvalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setDownloadListener(final DownloadListener downloadListener) {
        boolean z = this.f1589e;
        if (!z) {
            this.f1591g.setDownloadListener(new DownloadListener() { // from class: com.tencent.smtt.sdk.WebView.4
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    DownloadListener downloadListener2 = downloadListener;
                    if (downloadListener2 == null) {
                        ApplicationInfo applicationInfo = WebView.this.f1593i == null ? null : WebView.this.f1593i.getApplicationInfo();
                        if (applicationInfo == null || !TbsConfig.APP_WX.equals(applicationInfo.packageName)) {
                            MttLoader.loadUrl(WebView.this.f1593i, str, null, null);
                            return;
                        }
                        return;
                    }
                    downloadListener2.onDownloadStart(str, str2, str3, str4, j);
                }
            });
        } else {
            this.f1590f.setDownloadListener(new C2600b(this, downloadListener, z));
        }
    }

    @TargetApi(16)
    public void setFindListener(final IX5WebViewBase.FindListener findListener) {
        if (this.f1589e) {
            this.f1590f.setFindListener(findListener);
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f1591g.setFindListener(new WebView.FindListener() { // from class: com.tencent.smtt.sdk.WebView.3
                @Override // android.webkit.WebView.FindListener
                public void onFindResultReceived(int i, int i2, boolean z) {
                    findListener.onFindResultReceived(i, i2, z);
                }
            });
        }
    }

    public void setHorizontalScrollbarOverlay(boolean z) {
        if (!this.f1589e) {
            this.f1591g.setHorizontalScrollbarOverlay(z);
        } else {
            this.f1590f.setHorizontalScrollbarOverlay(z);
        }
    }

    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        if (!this.f1589e) {
            this.f1591g.setHttpAuthUsernamePassword(str, str2, str3, str4);
        } else {
            this.f1590f.setHttpAuthUsernamePassword(str, str2, str3, str4);
        }
    }

    public void setInitialScale(int i) {
        if (!this.f1589e) {
            this.f1591g.setInitialScale(i);
        } else {
            this.f1590f.setInitialScale(i);
        }
    }

    @Deprecated
    public void setMapTrackballToArrowKeys(boolean z) {
        if (!this.f1589e) {
            C2705i.m111a(this.f1591g, "setMapTrackballToArrowKeys", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } else {
            this.f1590f.setMapTrackballToArrowKeys(z);
        }
    }

    public void setNetworkAvailable(boolean z) {
        if (this.f1589e) {
            this.f1590f.setNetworkAvailable(z);
        } else if (Build.VERSION.SDK_INT >= 3) {
            this.f1591g.setNetworkAvailable(z);
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        if (!this.f1589e) {
            this.f1591g.setOnLongClickListener(onLongClickListener);
            return;
        }
        View view = this.f1590f.getView();
        try {
            if (this.f1603y == null) {
                Method a = C2705i.m112a(view, "getListenerInfo", new Class[0]);
                a.setAccessible(true);
                Object invoke = a.invoke(view, null);
                Field declaredField = invoke.getClass().getDeclaredField("mOnLongClickListener");
                declaredField.setAccessible(true);
                this.f1603y = declaredField.get(invoke);
            }
            this.f1604z = onLongClickListener;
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
        if (!this.f1589e) {
            if (pictureListener == null) {
                this.f1591g.setPictureListener(null);
            } else {
                this.f1591g.setPictureListener(new WebView.PictureListener() { // from class: com.tencent.smtt.sdk.WebView.5
                    @Override // android.webkit.WebView.PictureListener
                    public void onNewPicture(android.webkit.WebView webView, Picture picture) {
                        WebView.this.m763a(webView);
                        pictureListener.onNewPicture(WebView.this, picture);
                    }
                });
            }
        } else if (pictureListener == null) {
            this.f1590f.setPictureListener(null);
        } else {
            this.f1590f.setPictureListener(new IX5WebViewBase.PictureListener() { // from class: com.tencent.smtt.sdk.WebView.6
                @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewBase.PictureListener
                public void onNewPicture(IX5WebViewBase iX5WebViewBase, Picture picture, boolean z) {
                    WebView.this.m762a(iX5WebViewBase);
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
            if (!this.f1589e && Build.VERSION.SDK_INT >= 26) {
                C2705i.m111a(this.f1591g, "setRendererPriorityPolicy", new Class[]{Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Boolean.valueOf(z));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public void setScrollBarStyle(int i) {
        if (this.f1589e) {
            this.f1590f.getView().setScrollBarStyle(i);
        } else {
            this.f1591g.setScrollBarStyle(i);
        }
    }

    public void setSysNightModeAlpha(int i) {
        NIGHT_MODE_ALPHA = i;
    }

    public void setVerticalScrollbarOverlay(boolean z) {
        if (!this.f1589e) {
            this.f1591g.setVerticalScrollbarOverlay(z);
        } else {
            this.f1590f.setVerticalScrollbarOverlay(z);
        }
    }

    public boolean setVideoFullScreen(Context context, boolean z) {
        if (!context.getApplicationInfo().processName.contains("com.tencent.android.qqdownloader") || this.f1590f == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (z) {
            bundle.putInt("DefaultVideoScreen", 2);
        } else {
            bundle.putInt("DefaultVideoScreen", 1);
        }
        this.f1590f.getX5WebViewExtension().invokeMiscMethod("setVideoParams", bundle);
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
        C2587a aVar;
        WebChromeClient webChromeClient2 = null;
        C2610i iVar = null;
        if (this.f1589e) {
            IX5WebViewBase iX5WebViewBase = this.f1590f;
            if (webChromeClient != null) {
                iVar = new C2610i(C2661x.m354a().m352a(true).m306i(), this, webChromeClient);
            }
            iX5WebViewBase.setWebChromeClient(iVar);
        } else {
            if (webChromeClient == null) {
                aVar = this.f1591g;
            } else if (m761a(webChromeClient)) {
                aVar = this.f1591g;
                webChromeClient2 = new C2606e(this, webChromeClient);
            } else {
                aVar = this.f1591g;
                webChromeClient2 = new SystemWebChromeClient(this, webChromeClient);
            }
            aVar.setWebChromeClient(webChromeClient2);
        }
        this.f1597p = webChromeClient;
    }

    public void setWebChromeClientExtension(IX5WebChromeClientExtension iX5WebChromeClientExtension) {
        if (this.f1589e) {
            this.f1590f.getX5WebViewExtension().setWebChromeClientExtension(iX5WebChromeClientExtension);
        }
    }

    public void setWebViewCallbackClient(WebViewCallbackClient webViewCallbackClient) {
        this.mWebViewCallbackClient = webViewCallbackClient;
        if (this.f1589e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("flag", true);
            getX5WebViewExtension().invokeMiscMethod("setWebViewCallbackClientFlag", bundle);
        }
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        SystemWebViewClient systemWebViewClient = null;
        C2616j jVar = null;
        if (this.f1589e) {
            IX5WebViewBase iX5WebViewBase = this.f1590f;
            if (webViewClient != null) {
                jVar = new C2616j(C2661x.m354a().m352a(true).m303j(), this, webViewClient);
            }
            iX5WebViewBase.setWebViewClient(jVar);
        } else {
            C2587a aVar = this.f1591g;
            if (webViewClient != null) {
                systemWebViewClient = new SystemWebViewClient(this, webViewClient);
            }
            aVar.setWebViewClient(systemWebViewClient);
        }
        this.f1596o = webViewClient;
    }

    public void setWebViewClientExtension(IX5WebViewClientExtension iX5WebViewClientExtension) {
        if (this.f1589e) {
            this.f1590f.getX5WebViewExtension().setWebViewClientExtension(iX5WebViewClientExtension);
        }
    }

    @SuppressLint({"NewApi"})
    public boolean showDebugView(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("https://debugtbs.qq.com")) {
            getView().setVisibility(4);
            C2681d.m159a(this.f1593i).m157a(lowerCase, this, this.f1593i, HandlerThreadC2625o.m570a().getLooper());
            return true;
        } else if (!lowerCase.startsWith("https://debugx5.qq.com") || this.f1589e) {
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
        if (!this.f1589e) {
            this.f1591g.stopLoading();
        } else {
            this.f1590f.stopLoading();
        }
    }

    public void super_computeScroll() {
        if (!this.f1589e) {
            this.f1591g.m733a();
            return;
        }
        try {
            C2705i.m113a(this.f1590f.getView(), "super_computeScroll");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.f1589e) {
            return this.f1591g.m728b(motionEvent);
        }
        try {
            Object a = C2705i.m111a(this.f1590f.getView(), "super_dispatchTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f1589e) {
            return this.f1591g.m727c(motionEvent);
        }
        try {
            Object a = C2705i.m111a(this.f1590f.getView(), "super_onInterceptTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void super_onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (!this.f1589e) {
            this.f1591g.m730a(i, i2, z, z2);
            return;
        }
        try {
            C2705i.m111a(this.f1590f.getView(), "super_onOverScrolled", new Class[]{Integer.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void super_onScrollChanged(int i, int i2, int i3, int i4) {
        if (!this.f1589e) {
            this.f1591g.m732a(i, i2, i3, i4);
            return;
        }
        try {
            C2705i.m111a(this.f1590f.getView(), "super_onScrollChanged", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_onTouchEvent(MotionEvent motionEvent) {
        if (!this.f1589e) {
            return this.f1591g.m729a(motionEvent);
        }
        try {
            Object a = C2705i.m111a(this.f1590f.getView(), "super_onTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        if (!this.f1589e) {
            return this.f1591g.m731a(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
        try {
            Object a = C2705i.m111a(this.f1590f.getView(), "super_overScrollBy", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Boolean.valueOf(z));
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
        if (z != f1586x) {
            f1586x = z;
            if (z) {
                TbsLog.m218e("QB_SDK", "deleteNightMode");
                str = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
            } else {
                TbsLog.m218e("QB_SDK", "nightMode");
                str = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
            }
            loadUrl(str);
        }
    }

    public void switchToNightMode() {
        TbsLog.m218e("QB_SDK", "switchToNightMode 01");
        if (!f1586x) {
            TbsLog.m218e("QB_SDK", "switchToNightMode");
            loadUrl("javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);");
        }
    }

    public boolean zoomIn() {
        return !this.f1589e ? this.f1591g.zoomIn() : this.f1590f.zoomIn();
    }

    public boolean zoomOut() {
        return !this.f1589e ? this.f1591g.zoomOut() : this.f1590f.zoomOut();
    }
}
