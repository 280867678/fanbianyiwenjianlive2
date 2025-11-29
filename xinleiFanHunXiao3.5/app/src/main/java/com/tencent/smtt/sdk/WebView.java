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
import com.alipay.sdk.util.C1047i;
import com.seven.movie.common.utils.IOUtils;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebChromeClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebSettingsExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.export.external.extension.proxy.X5ProxyWebViewClientExtension;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.stat.C8597b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.C8629d;
import com.tencent.smtt.utils.C8653i;
import com.tencent.smtt.utils.C8659n;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import io.agora.rtc.Constants;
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

/* loaded from: classes9.dex */
public class WebView extends FrameLayout implements View.OnLongClickListener {
    public static final int GETPVERROR = -1;
    public static final int NIGHT_MODE_COLOR = -16777216;
    public static final int NORMAL_MODE_ALPHA = 255;
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_TEL = "tel:";

    /* renamed from: a */
    int f3617a;

    /* renamed from: b */
    private final String f3618b;

    /* renamed from: e */
    private boolean f3619e;

    /* renamed from: f */
    private IX5WebViewBase f3620f;

    /* renamed from: g */
    private C8541a f3621g;

    /* renamed from: h */
    private WebSettings f3622h;

    /* renamed from: i */
    private Context f3623i;

    /* renamed from: k */
    private boolean f3624k;
    public WebViewCallbackClient mWebViewCallbackClient;

    /* renamed from: n */
    private WebViewClient f3625n;

    /* renamed from: o */
    private WebChromeClient f3626o;

    /* renamed from: q */
    private final int f3627q;

    /* renamed from: r */
    private final int f3628r;

    /* renamed from: s */
    private final int f3629s;

    /* renamed from: t */
    private final String f3630t;

    /* renamed from: u */
    private final String f3631u;

    /* renamed from: x */
    private Object f3632x;

    /* renamed from: y */
    private View.OnLongClickListener f3633y;

    /* renamed from: c */
    private static final Lock f3609c = new ReentrantLock();

    /* renamed from: d */
    private static OutputStream f3610d = null;

    /* renamed from: j */
    private static Context f3611j = null;
    public static boolean mWebViewCreated = false;

    /* renamed from: l */
    private static C8659n f3612l = null;

    /* renamed from: m */
    private static Method f3613m = null;

    /* renamed from: p */
    private static String f3614p = null;
    public static boolean mSysWebviewCreated = false;

    /* renamed from: v */
    private static Paint f3615v = null;

    /* renamed from: w */
    private static boolean f3616w = true;
    public static int NIGHT_MODE_ALPHA = Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED;

    /* loaded from: classes9.dex */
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
        private IX5WebViewBase.HitTestResult f3645a;

        /* renamed from: b */
        private WebView.HitTestResult f3646b;

        public HitTestResult() {
            this.f3646b = null;
            this.f3645a = null;
            this.f3646b = null;
        }

        public HitTestResult(WebView.HitTestResult hitTestResult) {
            this.f3646b = null;
            this.f3645a = null;
            this.f3646b = hitTestResult;
        }

        public HitTestResult(IX5WebViewBase.HitTestResult hitTestResult) {
            this.f3646b = null;
            this.f3645a = hitTestResult;
            this.f3646b = null;
        }

        public String getExtra() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f3645a;
            if (hitTestResult != null) {
                return hitTestResult.getExtra();
            }
            WebView.HitTestResult hitTestResult2 = this.f3646b;
            return hitTestResult2 != null ? hitTestResult2.getExtra() : "";
        }

        public int getType() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f3645a;
            if (hitTestResult != null) {
                return hitTestResult.getType();
            }
            WebView.HitTestResult hitTestResult2 = this.f3646b;
            if (hitTestResult2 != null) {
                return hitTestResult2.getType();
            }
            return 0;
        }
    }

    @Deprecated
    /* loaded from: classes9.dex */
    public interface PictureListener {
        @Deprecated
        void onNewPicture(WebView webView, Picture picture);
    }

    /* loaded from: classes9.dex */
    public class WebViewTransport {

        /* renamed from: b */
        private WebView f3648b;

        public WebViewTransport() {
        }

        public synchronized WebView getWebView() {
            return this.f3648b;
        }

        public synchronized void setWebView(WebView webView) {
            this.f3648b = webView;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.WebView$a */
    /* loaded from: classes9.dex */
    public class C8541a extends android.webkit.WebView {
        public C8541a(WebView webView, Context context) {
            this(context, null);
        }

        public C8541a(Context context, AttributeSet attributeSet) {
            super(WebView.this.m901d(context), attributeSet);
            if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
                CookieSyncManager.createInstance(WebView.this.f3623i).startSync();
                try {
                    Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
                    declaredMethod.setAccessible(true);
                    ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new C8562g());
                    WebView.mSysWebviewCreated = true;
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: a */
        public void m894a() {
            super.computeScroll();
        }

        /* renamed from: a */
        public void m893a(int i, int i2, int i3, int i4) {
            super.onScrollChanged(i, i2, i3, i4);
        }

        @TargetApi(9)
        /* renamed from: a */
        public void m891a(int i, int i2, boolean z, boolean z2) {
            if (Build.VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i, i2, z, z2);
            }
        }

        @TargetApi(9)
        /* renamed from: a */
        public boolean m892a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
            if (Build.VERSION.SDK_INT >= 9) {
                return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
            }
            return false;
        }

        /* renamed from: a */
        public boolean m890a(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        /* renamed from: b */
        public boolean m889b(MotionEvent motionEvent) {
            return super.dispatchTouchEvent(motionEvent);
        }

        /* renamed from: c */
        public boolean m888c(MotionEvent motionEvent) {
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
        protected void dispatchDraw(Canvas canvas) {
            try {
                super.dispatchDraw(canvas);
                if (!WebView.f3616w && WebView.f3615v != null) {
                    canvas.save();
                    canvas.drawPaint(WebView.f3615v);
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
        protected void onScrollChanged(int i, int i2, int i3, int i4) {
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
        this.f3618b = "WebView";
        this.f3619e = false;
        this.f3622h = null;
        this.f3623i = null;
        this.f3617a = 0;
        this.f3624k = false;
        this.f3625n = null;
        this.f3626o = null;
        this.f3627q = 1;
        this.f3628r = 2;
        this.f3629s = 3;
        this.f3630t = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.f3631u = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.f3632x = null;
        this.f3633y = null;
        mWebViewCreated = true;
        if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.setWriteLogJIT(true);
            } else {
                TbsLog.setWriteLogJIT(false);
            }
            TbsLog.initIfNeed(context);
            if (context != null) {
                if (f3612l == null) {
                    f3612l = C8659n.m265a(context);
                }
                if (f3612l.f4123a) {
                    TbsLog.m395e("WebView", "sys WebView: debug.conf force syswebview", true);
                    QbSdk.m1038a(context, "debug.conf force syswebview!");
                }
                m903c(context);
                this.f3623i = context;
                if (context != null) {
                    f3611j = context.getApplicationContext();
                }
                if (!this.f3619e || QbSdk.f3374a) {
                    this.f3620f = null;
                    if (TbsShareManager.isThirdPartyApp(this.f3623i)) {
                        this.f3621g = new C8541a(context, attributeSet);
                    } else {
                        this.f3621g = new C8541a(this, context);
                    }
                    TbsLog.m394i("WebView", "SystemWebView Created Success! #2");
                    CookieManager.getInstance().m1058a(context, true, false);
                    CookieManager.getInstance().m1059a();
                    this.f3621g.setFocusableInTouchMode(true);
                    addView(this.f3621g, new FrameLayout.LayoutParams(-1, -1));
                    setDownloadListener(null);
                    TbsLog.writeLogToDisk();
                    C8579o.m730a(context);
                } else {
                    this.f3620f = C8615w.m526a().m524a(true).m517a(context);
                    IX5WebViewBase iX5WebViewBase = this.f3620f;
                    if (iX5WebViewBase == null || iX5WebViewBase.getView() == null) {
                        TbsLog.m395e("WebView", "sys WebView: failed to createTBSWebview", true);
                        this.f3620f = null;
                        this.f3619e = false;
                        QbSdk.m1038a(context, "failed to createTBSWebview!");
                        m903c(context);
                        if (TbsShareManager.isThirdPartyApp(this.f3623i)) {
                            this.f3621g = new C8541a(context, attributeSet);
                        } else {
                            this.f3621g = new C8541a(this, context);
                        }
                        TbsLog.m394i("WebView", "SystemWebView Created Success! #1");
                        CookieManager.getInstance().m1058a(context, true, false);
                        CookieManager.getInstance().m1059a();
                        this.f3621g.setFocusableInTouchMode(true);
                        addView(this.f3621g, new FrameLayout.LayoutParams(-1, -1));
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
                        C8579o.m730a(context);
                        return;
                    }
                    TbsLog.m394i("WebView", "X5 WebView Created Success!!");
                    this.f3620f.getView().setFocusableInTouchMode(true);
                    m914a(attributeSet);
                    addView(this.f3620f.getView(), new FrameLayout.LayoutParams(-1, -1));
                    this.f3620f.setDownloadListener(new C8555b(this, null, this.f3619e));
                    this.f3620f.getX5WebViewExtension().setWebViewClientExtension(new X5ProxyWebViewClientExtension(C8615w.m526a().m524a(true).m473k()) { // from class: com.tencent.smtt.sdk.WebView.1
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
                if ((TbsConfig.APP_QQ.equals(this.f3623i.getApplicationInfo().packageName) || TbsConfig.APP_WX.equals(this.f3623i.getApplicationInfo().packageName)) && C8561f.m822a(true).m813h() && Build.VERSION.SDK_INT >= 11) {
                    setLayerType(1, null);
                }
                if (this.f3620f != null) {
                    TbsLog.writeLogToDisk();
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        int i2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                        if (i2 <= 0 || i2 == C8579o.m732a().m680h(context) || i2 != C8579o.m732a().m678i(context)) {
                            TbsLog.m394i("WebView", "webview construction #1 deCoupleCoreVersion is " + i2 + " getTbsCoreShareDecoupleCoreVersion is " + C8579o.m732a().m680h(context) + " getTbsCoreInstalledVerInNolock is " + C8579o.m732a().m678i(context));
                        } else {
                            C8579o.m732a().m671n(context);
                        }
                    }
                }
                QbSdk.continueLoadSo(context);
                return;
            }
            throw new IllegalArgumentException("Invalid context argument");
        }
        this.f3623i = context;
        this.f3620f = null;
        this.f3619e = false;
        QbSdk.m1038a(context, "failed to createTBSWebview!");
        this.f3621g = new C8541a(context, attributeSet);
        CookieManager.getInstance().m1058a(context, true, false);
        CookieSyncManager.createInstance(this.f3623i).startSync();
        try {
            Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
            declaredMethod.setAccessible(true);
            ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new C8562g());
            mSysWebviewCreated = true;
        } catch (Exception unused) {
        }
        CookieManager.getInstance().m1059a();
        this.f3621g.setFocusableInTouchMode(true);
        addView(this.f3621g, new FrameLayout.LayoutParams(-1, -1));
        TbsLog.m394i("WebView", "SystemWebView Created Success! #3");
        TbsLog.m395e("WebView", "sys WebView: IsSysWebViewForcedByOuter = true", true);
        TbsCoreLoadStat.getInstance().m1017a(context, 402, new Throwable());
    }

    @Deprecated
    public WebView(Context context, AttributeSet attributeSet, int i, boolean z) {
        this(context, attributeSet, i, null, z);
    }

    public WebView(Context context, boolean z) {
        super(context);
        this.f3618b = "WebView";
        this.f3619e = false;
        this.f3622h = null;
        this.f3623i = null;
        this.f3617a = 0;
        this.f3624k = false;
        this.f3625n = null;
        this.f3626o = null;
        this.f3627q = 1;
        this.f3628r = 2;
        this.f3629s = 3;
        this.f3630t = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.f3631u = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.f3632x = null;
        this.f3633y = null;
    }

    /* renamed from: a */
    private void m914a(AttributeSet attributeSet) {
        View view;
        if (attributeSet != null) {
            try {
                int attributeCount = attributeSet.getAttributeCount();
                for (int i = 0; i < attributeCount; i++) {
                    if (attributeSet.getAttributeName(i).equalsIgnoreCase("scrollbars")) {
                        int[] intArray = getResources().getIntArray(16842974);
                        int attributeIntValue = attributeSet.getAttributeIntValue(i, -1);
                        if (attributeIntValue == intArray[1]) {
                            this.f3620f.getView().setVerticalScrollBarEnabled(false);
                            view = this.f3620f.getView();
                        } else if (attributeIntValue == intArray[2]) {
                            this.f3620f.getView().setVerticalScrollBarEnabled(false);
                        } else if (attributeIntValue == intArray[3]) {
                            view = this.f3620f.getView();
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
    private boolean m913a(View view) {
        Object a;
        Context context = this.f3623i;
        if ((context == null || getTbsCoreVersion(context) <= 36200) && (a = C8653i.m297a(this.f3632x, "onLongClick", new Class[]{View.class}, view)) != null) {
            return ((Boolean) a).booleanValue();
        }
        return false;
    }

    /* renamed from: b */
    private boolean m906b(Context context) {
        try {
            return context.getPackageName().indexOf(TbsConfig.APP_QQ) >= 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    private void m903c(Context context) {
        if (QbSdk.f3382i && TbsShareManager.isThirdPartyApp(context)) {
            TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
        }
        C8615w a = C8615w.m526a();
        a.m525a(context);
        this.f3619e = a.m523b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Context m901d(Context context) {
        int i = Build.VERSION.SDK_INT;
        return (i < 21 || i > 22) ? context : context.createConfigurationContext(new Configuration());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public static void m902d() {
        try {
            new Thread(new Runnable() { // from class: com.tencent.smtt.sdk.WebView.8
                @Override // java.lang.Runnable
                public void run() {
                    if (WebView.f3611j == null) {
                        TbsLog.m398d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--mAppContext == null");
                        return;
                    }
                    C8561f a = C8561f.m822a(true);
                    if (C8561f.f3725b) {
                        TbsLog.m398d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--needReboot = true");
                        return;
                    }
                    C8577m a2 = C8577m.m754a(WebView.f3611j);
                    int c = a2.m746c();
                    TbsLog.m398d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--installStatus = " + c);
                    if (c == 2) {
                        TbsLog.m398d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--install setTbsNeedReboot true");
                        a.m823a(String.valueOf(a2.m750b()));
                        a.m819b(true);
                        return;
                    }
                    int b = a2.m747b("copy_status");
                    TbsLog.m398d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copyStatus = " + b);
                    if (b == 1) {
                        TbsLog.m398d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copy setTbsNeedReboot true");
                        a.m823a(String.valueOf(a2.m743c("copy_core_ver")));
                        a.m819b(true);
                    } else if (C8615w.m526a().m523b()) {
                    } else {
                        if (c == 3 || b == 3) {
                            TbsLog.m398d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--setTbsNeedReboot true");
                            a.m823a(String.valueOf(C8561f.m817d()));
                            a.m819b(true);
                        }
                    }
                }
            }).start();
        } catch (Throwable th) {
            TbsLog.m396e("webview", "updateRebootStatus excpetion: " + th);
        }
    }

    @Deprecated
    public static void disablePlatformNotifications() {
        if (!C8615w.m526a().m523b()) {
            C8653i.m296a("android.webkit.WebView", "disablePlatformNotifications");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    private int m899e(Context context) {
        FileLock a;
        Throwable th;
        Exception e;
        StringBuilder sb;
        FileOutputStream b = FileUtil.m413b(context, true, "tbslock.txt");
        if (b == null || (a = FileUtil.m433a(context, b)) == null) {
            return -1;
        }
        if (f3609c.tryLock()) {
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
                                    TbsLog.m396e("getTbsCorePV", sb.toString());
                                    f3609c.unlock();
                                    FileUtil.m416a(a, b);
                                    return -1;
                                }
                            } else {
                                int parseInt = Integer.parseInt(property);
                                try {
                                    fileInputStream3.close();
                                } catch (IOException e3) {
                                    TbsLog.m396e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e3.toString());
                                }
                                f3609c.unlock();
                                FileUtil.m416a(a, b);
                                return parseInt;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            fileInputStream2 = fileInputStream3;
                            TbsLog.m396e("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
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
                                    TbsLog.m396e("getTbsCorePV", sb.toString());
                                    f3609c.unlock();
                                    FileUtil.m416a(a, b);
                                    return -1;
                                }
                            }
                            f3609c.unlock();
                            FileUtil.m416a(a, b);
                            return -1;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream3;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e6) {
                                    TbsLog.m396e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e6.toString());
                                }
                            }
                            f3609c.unlock();
                            FileUtil.m416a(a, b);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e7) {
                e = e7;
            }
            f3609c.unlock();
            FileUtil.m416a(a, b);
            return -1;
        }
        FileUtil.m416a(a, b);
        return -1;
    }

    @Deprecated
    public static void enablePlatformNotifications() {
        if (!C8615w.m526a().m523b()) {
            C8653i.m296a("android.webkit.WebView", "enablePlatformNotifications");
        }
    }

    /* renamed from: f */
    private void m897f(Context context) {
        try {
            File tbsFolderDir = QbSdk.getTbsFolderDir(context);
            File file = new File(tbsFolderDir + File.separator + "core_private", "pv.db");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            TbsLog.m394i("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
        }
    }

    @Deprecated
    public static String findAddress(String str) {
        if (!C8615w.m526a().m523b()) {
            return android.webkit.WebView.findAddress(str);
        }
        return null;
    }

    public static String getCrashExtraMessage(Context context) {
        Map<String, Object> map;
        if (context == null) {
            return "";
        }
        String str = "tbs_core_version:" + QbSdk.getTbsVersionForCrash(context) + C1047i.f649b + "tbs_sdk_version:43967" + C1047i.f649b;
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
        sb.append(C8561f.m822a(true).m816e());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(str);
        if (!TbsShareManager.isThirdPartyApp(context) && (map = QbSdk.f3387n) != null && map.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) && QbSdk.f3387n.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY)) {
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            sb.append("weapp_id:" + QbSdk.f3387n.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) + C1047i.f649b + TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY + ":" + QbSdk.f3387n.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY) + C1047i.f649b);
        }
        return sb.length() > 8192 ? sb.substring(sb.length() - 8192) : sb.toString();
    }

    public static PackageInfo getCurrentWebViewPackage() {
        if (C8615w.m526a().m523b() || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            return (PackageInfo) C8653i.m296a("android.webkit.WebView", "getCurrentWebViewPackage");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Deprecated
    public static synchronized Object getPluginList() {
        synchronized (WebView.class) {
            if (C8615w.m526a().m523b()) {
                return null;
            }
            return C8653i.m296a("android.webkit.WebView", "getPluginList");
        }
    }

    public static int getTbsCoreVersion(Context context) {
        return QbSdk.getTbsVersion(context);
    }

    public static boolean getTbsNeedReboot() {
        m902d();
        return C8561f.m822a(true).m815f();
    }

    public static int getTbsSDKVersion(Context context) {
        return 43967;
    }

    /* renamed from: h */
    private long m895h() {
        long j;
        synchronized (QbSdk.f3381h) {
            if (QbSdk.f3378e) {
                QbSdk.f3380g += System.currentTimeMillis() - QbSdk.f3379f;
                TbsLog.m398d("sdkreport", "pv report, WebView.getWifiConnectedTime QbSdk.sWifiConnectedTime=" + QbSdk.f3380g);
            }
            j = QbSdk.f3380g / 1000;
            QbSdk.f3380g = 0L;
            QbSdk.f3379f = System.currentTimeMillis();
        }
        return j;
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                C8653i.m300a(Class.forName("android.webkit.WebView"), "setDataDirectorySuffix", (Class<?>[]) new Class[]{String.class}, str);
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
            if (z != f3616w) {
                f3616w = z;
                if (f3615v == null) {
                    f3615v = new Paint();
                    f3615v.setColor(-16777216);
                }
                if (!z) {
                    if (f3615v.getAlpha() != NIGHT_MODE_ALPHA) {
                        paint = f3615v;
                        i = NIGHT_MODE_ALPHA;
                        paint.setAlpha(i);
                    }
                    return;
                }
                i = 255;
                if (f3615v.getAlpha() != 255) {
                    paint = f3615v;
                    paint.setAlpha(i);
                }
                return;
            }
        }
    }

    public static void setWebContentsDebuggingEnabled(boolean z) {
        C8615w a = C8615w.m526a();
        if (a != null && a.m523b()) {
            a.m521c().m505a(z);
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                f3613m = Class.forName("android.webkit.WebView").getDeclaredMethod("setWebContentsDebuggingEnabled", Boolean.TYPE);
                if (f3613m != null) {
                    f3613m.setAccessible(true);
                    f3613m.invoke(null, Boolean.valueOf(z));
                }
            } catch (Exception e) {
                TbsLog.m396e("QbSdk", "Exception:" + e.getStackTrace());
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    protected void m916a() {
        String str;
        String str2;
        boolean z;
        Bundle sdkQBStatisticsInfo;
        if (!this.f3624k && this.f3617a != 0) {
            this.f3624k = true;
            String str3 = "";
            if (!this.f3619e || (sdkQBStatisticsInfo = this.f3620f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                str2 = str3;
                str = str2;
            } else {
                str3 = sdkQBStatisticsInfo.getString("guid");
                str2 = sdkQBStatisticsInfo.getString("qua2");
                str = sdkQBStatisticsInfo.getString("lc");
            }
            if (TbsConfig.APP_QZONE.equals(this.f3623i.getApplicationInfo().packageName)) {
                int e = m899e(this.f3623i);
                if (e == -1) {
                    e = this.f3617a;
                }
                this.f3617a = e;
                m897f(this.f3623i);
            }
            try {
                z = this.f3620f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.m389w("tbsOnDetachedFromWindow", "exception: " + th);
                z = false;
            }
            C8597b.m611a(this.f3623i, str3, str2, str, this.f3617a, this.f3619e, m895h(), z);
            this.f3617a = 0;
            this.f3624k = false;
        }
        super.onDetachedFromWindow();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m915a(Context context) {
        int e;
        String str;
        if (m899e(context) != -1) {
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
            f3610d = new FileOutputStream(file, false);
            f3610d.write(str.getBytes());
            if (f3610d != null) {
                f3610d.flush();
            }
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m912a(android.webkit.WebView webView) {
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m911a(IX5WebViewBase iX5WebViewBase) {
        this.f3620f = iX5WebViewBase;
    }

    public void addJavascriptInterface(Object obj, String str) {
        if (!this.f3619e) {
            this.f3621g.addJavascriptInterface(obj, str);
        } else {
            this.f3620f.addJavascriptInterface(obj, str);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (!this.f3619e) {
            this.f3621g.addView(view);
            return;
        }
        View view2 = this.f3620f.getView();
        try {
            Method a = C8653i.m298a(view2, "addView", View.class);
            a.setAccessible(true);
            a.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public android.webkit.WebView m907b() {
        if (!this.f3619e) {
            return this.f3621g;
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public IX5WebViewBase m904c() {
        return this.f3620f;
    }

    public boolean canGoBack() {
        return !this.f3619e ? this.f3621g.canGoBack() : this.f3620f.canGoBack();
    }

    public boolean canGoBackOrForward(int i) {
        return !this.f3619e ? this.f3621g.canGoBackOrForward(i) : this.f3620f.canGoBackOrForward(i);
    }

    public boolean canGoForward() {
        return !this.f3619e ? this.f3621g.canGoForward() : this.f3620f.canGoForward();
    }

    @Deprecated
    public boolean canZoomIn() {
        Object a;
        if (this.f3619e) {
            return this.f3620f.canZoomIn();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C8653i.m299a(this.f3621g, "canZoomIn")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @Deprecated
    public boolean canZoomOut() {
        Object a;
        if (this.f3619e) {
            return this.f3620f.canZoomOut();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C8653i.m299a(this.f3621g, "canZoomOut")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @Deprecated
    public Picture capturePicture() {
        if (this.f3619e) {
            return this.f3620f.capturePicture();
        }
        Object a = C8653i.m299a(this.f3621g, "capturePicture");
        if (a == null) {
            return null;
        }
        return (Picture) a;
    }

    public void clearCache(boolean z) {
        if (!this.f3619e) {
            this.f3621g.clearCache(z);
        } else {
            this.f3620f.clearCache(z);
        }
    }

    public void clearFormData() {
        if (!this.f3619e) {
            this.f3621g.clearFormData();
        } else {
            this.f3620f.clearFormData();
        }
    }

    public void clearHistory() {
        if (!this.f3619e) {
            this.f3621g.clearHistory();
        } else {
            this.f3620f.clearHistory();
        }
    }

    @TargetApi(3)
    public void clearMatches() {
        if (!this.f3619e) {
            this.f3621g.clearMatches();
        } else {
            this.f3620f.clearMatches();
        }
    }

    public void clearSslPreferences() {
        if (!this.f3619e) {
            this.f3621g.clearSslPreferences();
        } else {
            this.f3620f.clearSslPreferences();
        }
    }

    @Deprecated
    public void clearView() {
        if (!this.f3619e) {
            C8653i.m299a(this.f3621g, "clearView");
        } else {
            this.f3620f.clearView();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        try {
            if (this.f3619e) {
                Method a = C8653i.m298a(this.f3620f.getView(), "computeHorizontalScrollExtent", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f3620f.getView(), new Object[0])).intValue();
            }
            Method a2 = C8653i.m298a(this.f3621g, "computeHorizontalScrollExtent", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f3621g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        try {
            if (this.f3619e) {
                Method a = C8653i.m298a(this.f3620f.getView(), "computeHorizontalScrollOffset", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f3620f.getView(), new Object[0])).intValue();
            }
            Method a2 = C8653i.m298a(this.f3621g, "computeHorizontalScrollOffset", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f3621g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        try {
            if (this.f3619e) {
                return ((Integer) C8653i.m297a(this.f3620f.getView(), "computeHorizontalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a = C8653i.m298a(this.f3621g, "computeHorizontalScrollRange", new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.f3621g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.f3619e) {
            this.f3621g.computeScroll();
        } else {
            this.f3620f.computeScroll();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        try {
            if (this.f3619e) {
                Method a = C8653i.m298a(this.f3620f.getView(), "computeVerticalScrollExtent", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f3620f.getView(), new Object[0])).intValue();
            }
            Method a2 = C8653i.m298a(this.f3621g, "computeVerticalScrollExtent", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f3621g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        try {
            if (this.f3619e) {
                Method a = C8653i.m298a(this.f3620f.getView(), "computeVerticalScrollOffset", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f3620f.getView(), new Object[0])).intValue();
            }
            Method a2 = C8653i.m298a(this.f3621g, "computeVerticalScrollOffset", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f3621g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        try {
            if (this.f3619e) {
                return ((Integer) C8653i.m297a(this.f3620f.getView(), "computeVerticalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a = C8653i.m298a(this.f3621g, "computeVerticalScrollRange", new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.f3621g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public WebBackForwardList copyBackForwardList() {
        return this.f3619e ? WebBackForwardList.m922a(this.f3620f.copyBackForwardList()) : WebBackForwardList.m923a(this.f3621g.copyBackForwardList());
    }

    public Object createPrintDocumentAdapter(String str) {
        if (this.f3619e) {
            try {
                return this.f3620f.createPrintDocumentAdapter(str);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        } else if (Build.VERSION.SDK_INT < 21) {
            return null;
        } else {
            return C8653i.m297a(this.f3621g, "createPrintDocumentAdapter", new Class[]{String.class}, str);
        }
    }

    public void customDiskCachePathEnabled(boolean z, String str) {
        if (this.f3619e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("enabled", z);
            bundle.putString("path", str);
            getX5WebViewExtension().invokeMiscMethod("customDiskCachePathEnabled", bundle);
        }
    }

    public void destroy() {
        try {
            if ("com.xunmeng.pinduoduo".equals(this.f3623i.getApplicationInfo().packageName)) {
                new Thread("WebviewDestroy") { // from class: com.tencent.smtt.sdk.WebView.2
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        WebView.this.tbsWebviewDestroy(false);
                    }
                }.start();
                if (this.f3619e) {
                    this.f3620f.destroy();
                } else {
                    this.f3621g.destroy();
                }
            } else {
                tbsWebviewDestroy(true);
            }
        } catch (Throwable unused) {
            tbsWebviewDestroy(true);
        }
    }

    public void documentHasImages(Message message) {
        if (!this.f3619e) {
            this.f3621g.documentHasImages(message);
        } else {
            this.f3620f.documentHasImages(message);
        }
    }

    public void dumpViewHierarchyWithProperties(BufferedWriter bufferedWriter, int i) {
        if (!this.f3619e) {
            C8653i.m297a(this.f3621g, "dumpViewHierarchyWithProperties", new Class[]{BufferedWriter.class, Integer.TYPE}, bufferedWriter, Integer.valueOf(i));
        } else {
            this.f3620f.dumpViewHierarchyWithProperties(bufferedWriter, i);
        }
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (this.f3619e) {
            try {
                Method a = C8653i.m298a(this.f3620f.getView(), "evaluateJavascript", String.class, ValueCallback.class);
                a.setAccessible(true);
                a.invoke(this.f3620f.getView(), str, valueCallback);
            } catch (Exception e) {
                e.printStackTrace();
                loadUrl(str);
            }
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                Method declaredMethod = Class.forName("android.webkit.WebView").getDeclaredMethod("evaluateJavascript", String.class, ValueCallback.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this.f3621g, str, valueCallback);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Deprecated
    public int findAll(String str) {
        if (this.f3619e) {
            return this.f3620f.findAll(str);
        }
        Object a = C8653i.m297a(this.f3621g, "findAll", new Class[]{String.class}, str);
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    @TargetApi(16)
    public void findAllAsync(String str) {
        if (this.f3619e) {
            this.f3620f.findAllAsync(str);
        } else if (Build.VERSION.SDK_INT >= 16) {
            C8653i.m297a(this.f3621g, "findAllAsync", new Class[]{String.class}, str);
        }
    }

    public View findHierarchyView(String str, int i) {
        return !this.f3619e ? (View) C8653i.m297a(this.f3621g, "findHierarchyView", new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i)) : this.f3620f.findHierarchyView(str, i);
    }

    @TargetApi(3)
    public void findNext(boolean z) {
        if (!this.f3619e) {
            this.f3621g.findNext(z);
        } else {
            this.f3620f.findNext(z);
        }
    }

    public void flingScroll(int i, int i2) {
        if (!this.f3619e) {
            this.f3621g.flingScroll(i, i2);
        } else {
            this.f3620f.flingScroll(i, i2);
        }
    }

    @Deprecated
    public void freeMemory() {
        if (!this.f3619e) {
            C8653i.m299a(this.f3621g, "freeMemory");
        } else {
            this.f3620f.freeMemory();
        }
    }

    public SslCertificate getCertificate() {
        return !this.f3619e ? this.f3621g.getCertificate() : this.f3620f.getCertificate();
    }

    public int getContentHeight() {
        return !this.f3619e ? this.f3621g.getContentHeight() : this.f3620f.getContentHeight();
    }

    public int getContentWidth() {
        if (this.f3619e) {
            return this.f3620f.getContentWidth();
        }
        Object a = C8653i.m299a(this.f3621g, "getContentWidth");
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    public Bitmap getFavicon() {
        return !this.f3619e ? this.f3621g.getFavicon() : this.f3620f.getFavicon();
    }

    public HitTestResult getHitTestResult() {
        return !this.f3619e ? new HitTestResult(this.f3621g.getHitTestResult()) : new HitTestResult(this.f3620f.getHitTestResult());
    }

    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        return !this.f3619e ? this.f3621g.getHttpAuthUsernamePassword(str, str2) : this.f3620f.getHttpAuthUsernamePassword(str, str2);
    }

    @TargetApi(3)
    public String getOriginalUrl() {
        return !this.f3619e ? this.f3621g.getOriginalUrl() : this.f3620f.getOriginalUrl();
    }

    public int getProgress() {
        return !this.f3619e ? this.f3621g.getProgress() : this.f3620f.getProgress();
    }

    public boolean getRendererPriorityWaivedWhenNotVisible() {
        Object a;
        try {
            if (!this.f3619e && Build.VERSION.SDK_INT >= 26 && (a = C8653i.m299a(this.f3621g, "getRendererPriorityWaivedWhenNotVisible")) != null) {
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
            if (!this.f3619e && Build.VERSION.SDK_INT >= 26 && (a = C8653i.m299a(this.f3621g, "getRendererRequestedPriority")) != null) {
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
        if (this.f3619e) {
            return this.f3620f.getScale();
        }
        Object a = C8653i.m299a(this.f3621g, "getScale");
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
        WebSettings webSettings = this.f3622h;
        if (webSettings != null) {
            return webSettings;
        }
        WebSettings webSettings2 = this.f3619e ? new WebSettings(this.f3620f.getSettings()) : new WebSettings(this.f3621g.getSettings());
        this.f3622h = webSettings2;
        return webSettings2;
    }

    public IX5WebSettingsExtension getSettingsExtension() {
        if (!this.f3619e) {
            return null;
        }
        return this.f3620f.getX5WebViewExtension().getSettingsExtension();
    }

    public int getSysNightModeAlpha() {
        return NIGHT_MODE_ALPHA;
    }

    public String getTitle() {
        return !this.f3619e ? this.f3621g.getTitle() : this.f3620f.getTitle();
    }

    public String getUrl() {
        return !this.f3619e ? this.f3621g.getUrl() : this.f3620f.getUrl();
    }

    public View getView() {
        return !this.f3619e ? this.f3621g : this.f3620f.getView();
    }

    public int getVisibleTitleHeight() {
        if (this.f3619e) {
            return this.f3620f.getVisibleTitleHeight();
        }
        Object a = C8653i.m299a(this.f3621g, "getVisibleTitleHeight");
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    public WebChromeClient getWebChromeClient() {
        return this.f3626o;
    }

    public IX5WebChromeClientExtension getWebChromeClientExtension() {
        if (!this.f3619e) {
            return null;
        }
        return this.f3620f.getX5WebViewExtension().getWebChromeClientExtension();
    }

    public int getWebScrollX() {
        return this.f3619e ? this.f3620f.getView().getScrollX() : this.f3621g.getScrollX();
    }

    public int getWebScrollY() {
        return this.f3619e ? this.f3620f.getView().getScrollY() : this.f3621g.getScrollY();
    }

    public WebViewClient getWebViewClient() {
        return this.f3625n;
    }

    public IX5WebViewClientExtension getWebViewClientExtension() {
        if (!this.f3619e) {
            return null;
        }
        return this.f3620f.getX5WebViewExtension().getWebViewClientExtension();
    }

    public IX5WebViewBase.HitTestResult getX5HitTestResult() {
        if (!this.f3619e) {
            return null;
        }
        return this.f3620f.getHitTestResult();
    }

    public IX5WebViewExtension getX5WebViewExtension() {
        if (!this.f3619e) {
            return null;
        }
        return this.f3620f.getX5WebViewExtension();
    }

    @Deprecated
    public View getZoomControls() {
        return !this.f3619e ? (View) C8653i.m299a(this.f3621g, "getZoomControls") : this.f3620f.getZoomControls();
    }

    public void goBack() {
        if (!this.f3619e) {
            this.f3621g.goBack();
        } else {
            this.f3620f.goBack();
        }
    }

    public void goBackOrForward(int i) {
        if (!this.f3619e) {
            this.f3621g.goBackOrForward(i);
        } else {
            this.f3620f.goBackOrForward(i);
        }
    }

    public void goForward() {
        if (!this.f3619e) {
            this.f3621g.goForward();
        } else {
            this.f3620f.goForward();
        }
    }

    public void invokeZoomPicker() {
        if (!this.f3619e) {
            this.f3621g.invokeZoomPicker();
        } else {
            this.f3620f.invokeZoomPicker();
        }
    }

    public boolean isDayMode() {
        return f3616w;
    }

    public boolean isPrivateBrowsingEnabled() {
        Object a;
        if (this.f3619e) {
            return this.f3620f.isPrivateBrowsingEnable();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C8653i.m299a(this.f3621g, "isPrivateBrowsingEnabled")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public void loadData(String str, String str2, String str3) {
        if (!this.f3619e) {
            this.f3621g.loadData(str, str2, str3);
        } else {
            this.f3620f.loadData(str, str2, str3);
        }
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!this.f3619e) {
            this.f3621g.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            this.f3620f.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    public void loadUrl(String str) {
        if (str != null && !showDebugView(str)) {
            if (!this.f3619e) {
                this.f3621g.loadUrl(str);
            } else {
                this.f3620f.loadUrl(str);
            }
        }
    }

    @TargetApi(8)
    public void loadUrl(String str, Map<String, String> map) {
        if (str != null && !showDebugView(str)) {
            if (this.f3619e) {
                this.f3620f.loadUrl(str, map);
            } else if (Build.VERSION.SDK_INT >= 8) {
                this.f3621g.loadUrl(str, map);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        try {
            if ("com.xunmeng.pinduoduo".equals(this.f3623i.getApplicationInfo().packageName)) {
                new Thread("onDetachedFromWindow") { // from class: com.tencent.smtt.sdk.WebView.7
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            WebView.this.m916a();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }.start();
            } else {
                m916a();
            }
        } catch (Throwable unused) {
            m916a();
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        View.OnLongClickListener onLongClickListener = this.f3633y;
        if (onLongClickListener == null || !onLongClickListener.onLongClick(view)) {
            return m913a(view);
        }
        return true;
    }

    public void onPause() {
        if (!this.f3619e) {
            C8653i.m299a(this.f3621g, "onPause");
        } else {
            this.f3620f.onPause();
        }
    }

    public void onResume() {
        if (!this.f3619e) {
            C8653i.m299a(this.f3621g, "onResume");
        } else {
            this.f3620f.onResume();
        }
    }

    @Override // android.view.View
    @TargetApi(11)
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 21 && m906b(this.f3623i) && isHardwareAccelerated() && i > 0 && i2 > 0) {
            getLayerType();
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        String str;
        String str2;
        boolean z;
        Bundle sdkQBStatisticsInfo;
        Context context = this.f3623i;
        if (context == null) {
            super.onVisibilityChanged(view, i);
            return;
        }
        if (f3614p == null) {
            f3614p = context.getApplicationInfo().packageName;
        }
        String str3 = f3614p;
        if (str3 == null || (!str3.equals(TbsConfig.APP_WX) && !f3614p.equals(TbsConfig.APP_QQ))) {
            if (!(i == 0 || this.f3624k || this.f3617a == 0)) {
                this.f3624k = true;
                String str4 = "";
                if (!this.f3619e || (sdkQBStatisticsInfo = this.f3620f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                    str2 = str4;
                    str = str2;
                } else {
                    str4 = sdkQBStatisticsInfo.getString("guid");
                    str2 = sdkQBStatisticsInfo.getString("qua2");
                    str = sdkQBStatisticsInfo.getString("lc");
                }
                if (TbsConfig.APP_QZONE.equals(this.f3623i.getApplicationInfo().packageName)) {
                    int e = m899e(this.f3623i);
                    if (e == -1) {
                        e = this.f3617a;
                    }
                    this.f3617a = e;
                    m897f(this.f3623i);
                }
                try {
                    z = this.f3620f.getX5WebViewExtension().isX5CoreSandboxMode();
                } catch (Throwable th) {
                    TbsLog.m389w("onVisibilityChanged", "exception: " + th);
                    z = false;
                }
                C8597b.m611a(this.f3623i, str4, str2, str, this.f3617a, this.f3619e, m895h(), z);
                this.f3617a = 0;
                this.f3624k = false;
            }
            super.onVisibilityChanged(view, i);
            return;
        }
        super.onVisibilityChanged(view, i);
    }

    public boolean overlayHorizontalScrollbar() {
        return !this.f3619e ? this.f3621g.overlayHorizontalScrollbar() : this.f3620f.overlayHorizontalScrollbar();
    }

    public boolean overlayVerticalScrollbar() {
        return this.f3619e ? this.f3620f.overlayVerticalScrollbar() : this.f3621g.overlayVerticalScrollbar();
    }

    public boolean pageDown(boolean z) {
        return !this.f3619e ? this.f3621g.pageDown(z) : this.f3620f.pageDown(z, -1);
    }

    public boolean pageUp(boolean z) {
        return !this.f3619e ? this.f3621g.pageUp(z) : this.f3620f.pageUp(z, -1);
    }

    public void pauseTimers() {
        if (!this.f3619e) {
            this.f3621g.pauseTimers();
        } else {
            this.f3620f.pauseTimers();
        }
    }

    @TargetApi(5)
    public void postUrl(String str, byte[] bArr) {
        if (!this.f3619e) {
            this.f3621g.postUrl(str, bArr);
        } else {
            this.f3620f.postUrl(str, bArr);
        }
    }

    @Deprecated
    public void refreshPlugins(boolean z) {
        if (!this.f3619e) {
            C8653i.m297a(this.f3621g, "refreshPlugins", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } else {
            this.f3620f.refreshPlugins(z);
        }
    }

    public void reload() {
        if (!this.f3619e) {
            this.f3621g.reload();
        } else {
            this.f3620f.reload();
        }
    }

    @TargetApi(11)
    public void removeJavascriptInterface(String str) {
        if (this.f3619e) {
            this.f3620f.removeJavascriptInterface(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C8653i.m297a(this.f3621g, "removeJavascriptInterface", new Class[]{String.class}, str);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (!this.f3619e) {
            this.f3621g.removeView(view);
            return;
        }
        View view2 = this.f3620f.getView();
        try {
            Method a = C8653i.m298a(view2, "removeView", View.class);
            a.setAccessible(true);
            a.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    public JSONObject reportInitPerformance(long j, int i, long j2, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("IS_X5", this.f3619e);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.f3619e) {
            View view2 = this.f3620f.getView();
            if (!(view2 instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view2;
            if (view == this) {
                view = view2;
            }
            return viewGroup.requestChildRectangleOnScreen(view, rect, z);
        }
        C8541a aVar = this.f3621g;
        if (view == this) {
            view = aVar;
        }
        return aVar.requestChildRectangleOnScreen(view, rect, z);
    }

    public void requestFocusNodeHref(Message message) {
        if (!this.f3619e) {
            this.f3621g.requestFocusNodeHref(message);
        } else {
            this.f3620f.requestFocusNodeHref(message);
        }
    }

    public void requestImageRef(Message message) {
        if (!this.f3619e) {
            this.f3621g.requestImageRef(message);
        } else {
            this.f3620f.requestImageRef(message);
        }
    }

    @Deprecated
    public boolean restorePicture(Bundle bundle, File file) {
        if (this.f3619e) {
            return this.f3620f.restorePicture(bundle, file);
        }
        Object a = C8653i.m297a(this.f3621g, "restorePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public WebBackForwardList restoreState(Bundle bundle) {
        return !this.f3619e ? WebBackForwardList.m923a(this.f3621g.restoreState(bundle)) : WebBackForwardList.m922a(this.f3620f.restoreState(bundle));
    }

    public void resumeTimers() {
        if (!this.f3619e) {
            this.f3621g.resumeTimers();
        } else {
            this.f3620f.resumeTimers();
        }
    }

    @Deprecated
    public void savePassword(String str, String str2, String str3) {
        if (!this.f3619e) {
            C8653i.m297a(this.f3621g, "savePassword", new Class[]{String.class, String.class, String.class}, str, str2, str3);
        } else {
            this.f3620f.savePassword(str, str2, str3);
        }
    }

    @Deprecated
    public boolean savePicture(Bundle bundle, File file) {
        if (this.f3619e) {
            return this.f3620f.savePicture(bundle, file);
        }
        Object a = C8653i.m297a(this.f3621g, "savePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public WebBackForwardList saveState(Bundle bundle) {
        return !this.f3619e ? WebBackForwardList.m923a(this.f3621g.saveState(bundle)) : WebBackForwardList.m922a(this.f3620f.saveState(bundle));
    }

    @TargetApi(11)
    public void saveWebArchive(String str) {
        if (this.f3619e) {
            this.f3620f.saveWebArchive(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C8653i.m297a(this.f3621g, "saveWebArchive", new Class[]{String.class}, str);
        }
    }

    @TargetApi(11)
    public void saveWebArchive(String str, boolean z, ValueCallback<String> valueCallback) {
        if (this.f3619e) {
            this.f3620f.saveWebArchive(str, z, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C8653i.m297a(this.f3621g, "saveWebArchive", new Class[]{String.class, Boolean.TYPE, ValueCallback.class}, str, Boolean.valueOf(z), valueCallback);
        }
    }

    public void setARModeEnable(boolean z) {
        try {
            if (this.f3619e) {
                getSettingsExtension().setARModeEnable(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!this.f3619e) {
            this.f3621g.setBackgroundColor(i);
        } else {
            this.f3620f.setBackgroundColor(i);
        }
        super.setBackgroundColor(i);
    }

    @Deprecated
    public void setCertificate(SslCertificate sslCertificate) {
        if (!this.f3619e) {
            this.f3621g.setCertificate(sslCertificate);
        } else {
            this.f3620f.setCertificate(sslCertificate);
        }
    }

    public void setDayOrNight(boolean z) {
        try {
            if (this.f3619e) {
                getSettingsExtension().setDayOrNight(z);
            }
            setSysDayOrNight(z);
            getView().postInvalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setDownloadListener(final DownloadListener downloadListener) {
        boolean z = this.f3619e;
        if (!z) {
            this.f3621g.setDownloadListener(new DownloadListener() { // from class: com.tencent.smtt.sdk.WebView.4
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    DownloadListener downloadListener2 = downloadListener;
                    if (downloadListener2 == null) {
                        ApplicationInfo applicationInfo = WebView.this.f3623i == null ? null : WebView.this.f3623i.getApplicationInfo();
                        if (applicationInfo == null || !TbsConfig.APP_WX.equals(applicationInfo.packageName)) {
                            MttLoader.loadUrl(WebView.this.f3623i, str, null, null);
                            return;
                        }
                        return;
                    }
                    downloadListener2.onDownloadStart(str, str2, str3, str4, j);
                }
            });
        } else {
            this.f3620f.setDownloadListener(new C8555b(this, downloadListener, z));
        }
    }

    @TargetApi(16)
    public void setFindListener(final IX5WebViewBase.FindListener findListener) {
        if (this.f3619e) {
            this.f3620f.setFindListener(findListener);
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f3621g.setFindListener(new WebView.FindListener() { // from class: com.tencent.smtt.sdk.WebView.3
                @Override // android.webkit.WebView.FindListener
                public void onFindResultReceived(int i, int i2, boolean z) {
                    findListener.onFindResultReceived(i, i2, z);
                }
            });
        }
    }

    public void setHorizontalScrollbarOverlay(boolean z) {
        if (!this.f3619e) {
            this.f3621g.setHorizontalScrollbarOverlay(z);
        } else {
            this.f3620f.setHorizontalScrollbarOverlay(z);
        }
    }

    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        if (!this.f3619e) {
            this.f3621g.setHttpAuthUsernamePassword(str, str2, str3, str4);
        } else {
            this.f3620f.setHttpAuthUsernamePassword(str, str2, str3, str4);
        }
    }

    public void setInitialScale(int i) {
        if (!this.f3619e) {
            this.f3621g.setInitialScale(i);
        } else {
            this.f3620f.setInitialScale(i);
        }
    }

    @Deprecated
    public void setMapTrackballToArrowKeys(boolean z) {
        if (!this.f3619e) {
            C8653i.m297a(this.f3621g, "setMapTrackballToArrowKeys", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } else {
            this.f3620f.setMapTrackballToArrowKeys(z);
        }
    }

    public void setNetworkAvailable(boolean z) {
        if (this.f3619e) {
            this.f3620f.setNetworkAvailable(z);
        } else if (Build.VERSION.SDK_INT >= 3) {
            this.f3621g.setNetworkAvailable(z);
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        if (!this.f3619e) {
            this.f3621g.setOnLongClickListener(onLongClickListener);
            return;
        }
        View view = this.f3620f.getView();
        try {
            if (this.f3632x == null) {
                Method a = C8653i.m298a(view, "getListenerInfo", new Class[0]);
                a.setAccessible(true);
                Object invoke = a.invoke(view, null);
                Field declaredField = invoke.getClass().getDeclaredField("mOnLongClickListener");
                declaredField.setAccessible(true);
                this.f3632x = declaredField.get(invoke);
            }
            this.f3633y = onLongClickListener;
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
        if (!this.f3619e) {
            if (pictureListener == null) {
                this.f3621g.setPictureListener(null);
            } else {
                this.f3621g.setPictureListener(new WebView.PictureListener() { // from class: com.tencent.smtt.sdk.WebView.5
                    @Override // android.webkit.WebView.PictureListener
                    public void onNewPicture(android.webkit.WebView webView, Picture picture) {
                        WebView.this.m912a(webView);
                        pictureListener.onNewPicture(WebView.this, picture);
                    }
                });
            }
        } else if (pictureListener == null) {
            this.f3620f.setPictureListener(null);
        } else {
            this.f3620f.setPictureListener(new IX5WebViewBase.PictureListener() { // from class: com.tencent.smtt.sdk.WebView.6
                @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewBase.PictureListener
                public void onNewPicture(IX5WebViewBase iX5WebViewBase, Picture picture, boolean z) {
                    WebView.this.m911a(iX5WebViewBase);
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
            if (!this.f3619e && Build.VERSION.SDK_INT >= 26) {
                C8653i.m297a(this.f3621g, "setRendererPriorityPolicy", new Class[]{Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Boolean.valueOf(z));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public void setScrollBarStyle(int i) {
        if (this.f3619e) {
            this.f3620f.getView().setScrollBarStyle(i);
        } else {
            this.f3621g.setScrollBarStyle(i);
        }
    }

    public void setSysNightModeAlpha(int i) {
        NIGHT_MODE_ALPHA = i;
    }

    public void setVerticalScrollbarOverlay(boolean z) {
        if (!this.f3619e) {
            this.f3621g.setVerticalScrollbarOverlay(z);
        } else {
            this.f3620f.setVerticalScrollbarOverlay(z);
        }
    }

    public boolean setVideoFullScreen(Context context, boolean z) {
        if (!context.getApplicationInfo().processName.contains("com.tencent.android.qqdownloader") || this.f3620f == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (z) {
            bundle.putInt("DefaultVideoScreen", 2);
        } else {
            bundle.putInt("DefaultVideoScreen", 1);
        }
        this.f3620f.getX5WebViewExtension().invokeMiscMethod("setVideoParams", bundle);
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
        C8563h hVar = null;
        if (this.f3619e) {
            IX5WebViewBase iX5WebViewBase = this.f3620f;
            if (webChromeClient != null) {
                hVar = new C8563h(C8615w.m526a().m524a(true).m478i(), this, webChromeClient);
            }
            iX5WebViewBase.setWebChromeClient(hVar);
        } else {
            C8541a aVar = this.f3621g;
            if (webChromeClient != null) {
                systemWebChromeClient = new SystemWebChromeClient(this, webChromeClient);
            }
            aVar.setWebChromeClient(systemWebChromeClient);
        }
        this.f3626o = webChromeClient;
    }

    public void setWebChromeClientExtension(IX5WebChromeClientExtension iX5WebChromeClientExtension) {
        if (this.f3619e) {
            this.f3620f.getX5WebViewExtension().setWebChromeClientExtension(iX5WebChromeClientExtension);
        }
    }

    public void setWebViewCallbackClient(WebViewCallbackClient webViewCallbackClient) {
        this.mWebViewCallbackClient = webViewCallbackClient;
        if (this.f3619e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("flag", true);
            getX5WebViewExtension().invokeMiscMethod("setWebViewCallbackClientFlag", bundle);
        }
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        SystemWebViewClient systemWebViewClient = null;
        C8569i iVar = null;
        if (this.f3619e) {
            IX5WebViewBase iX5WebViewBase = this.f3620f;
            if (webViewClient != null) {
                iVar = new C8569i(C8615w.m526a().m524a(true).m475j(), this, webViewClient);
            }
            iX5WebViewBase.setWebViewClient(iVar);
        } else {
            C8541a aVar = this.f3621g;
            if (webViewClient != null) {
                systemWebViewClient = new SystemWebViewClient(this, webViewClient);
            }
            aVar.setWebViewClient(systemWebViewClient);
        }
        this.f3625n = webViewClient;
    }

    public void setWebViewClientExtension(IX5WebViewClientExtension iX5WebViewClientExtension) {
        if (this.f3619e) {
            this.f3620f.getX5WebViewExtension().setWebViewClientExtension(iX5WebViewClientExtension);
        }
    }

    @SuppressLint({"NewApi"})
    public boolean showDebugView(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("https://debugtbs.qq.com")) {
            getView().setVisibility(4);
            C8629d.m345a(this.f3623i).m343a(lowerCase, this, this.f3623i, HandlerThreadC8578n.m738a().getLooper());
            return true;
        } else if (!lowerCase.startsWith("https://debugx5.qq.com") || this.f3619e) {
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
        if (!this.f3619e) {
            this.f3621g.stopLoading();
        } else {
            this.f3620f.stopLoading();
        }
    }

    public void super_computeScroll() {
        if (!this.f3619e) {
            this.f3621g.m894a();
            return;
        }
        try {
            C8653i.m299a(this.f3620f.getView(), "super_computeScroll");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.f3619e) {
            return this.f3621g.m889b(motionEvent);
        }
        try {
            Object a = C8653i.m297a(this.f3620f.getView(), "super_dispatchTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f3619e) {
            return this.f3621g.m888c(motionEvent);
        }
        try {
            Object a = C8653i.m297a(this.f3620f.getView(), "super_onInterceptTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void super_onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (!this.f3619e) {
            this.f3621g.m891a(i, i2, z, z2);
            return;
        }
        try {
            C8653i.m297a(this.f3620f.getView(), "super_onOverScrolled", new Class[]{Integer.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void super_onScrollChanged(int i, int i2, int i3, int i4) {
        if (!this.f3619e) {
            this.f3621g.m893a(i, i2, i3, i4);
            return;
        }
        try {
            C8653i.m297a(this.f3620f.getView(), "super_onScrollChanged", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_onTouchEvent(MotionEvent motionEvent) {
        if (!this.f3619e) {
            return this.f3621g.m890a(motionEvent);
        }
        try {
            Object a = C8653i.m297a(this.f3620f.getView(), "super_onTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        if (!this.f3619e) {
            return this.f3621g.m892a(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
        try {
            Object a = C8653i.m297a(this.f3620f.getView(), "super_overScrollBy", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Boolean.valueOf(z));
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
        if (z != f3616w) {
            f3616w = z;
            if (f3616w) {
                TbsLog.m396e("QB_SDK", "deleteNightMode");
                str = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
            } else {
                TbsLog.m396e("QB_SDK", "nightMode");
                str = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
            }
            loadUrl(str);
        }
    }

    public void switchToNightMode() {
        TbsLog.m396e("QB_SDK", "switchToNightMode 01");
        if (!f3616w) {
            TbsLog.m396e("QB_SDK", "switchToNightMode");
            loadUrl("javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);");
        }
    }

    public void tbsWebviewDestroy(boolean z) {
        String str;
        String str2;
        String str3;
        boolean z2;
        Bundle sdkQBStatisticsInfo;
        if (!this.f3624k && this.f3617a != 0) {
            this.f3624k = true;
            if (!this.f3619e || (sdkQBStatisticsInfo = this.f3620f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                str2 = "";
                str = "";
                str3 = "";
            } else {
                str2 = sdkQBStatisticsInfo.getString("guid");
                str = sdkQBStatisticsInfo.getString("qua2");
                str3 = sdkQBStatisticsInfo.getString("lc");
            }
            if (TbsConfig.APP_QZONE.equals(this.f3623i.getApplicationInfo().packageName)) {
                int e = m899e(this.f3623i);
                if (e == -1) {
                    e = this.f3617a;
                }
                this.f3617a = e;
                m897f(this.f3623i);
            }
            try {
                z2 = this.f3620f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.m389w("tbsWebviewDestroy", "exception: " + th);
                z2 = false;
            }
            C8597b.m611a(this.f3623i, str2, str, str3, this.f3617a, this.f3619e, m895h(), z2);
            this.f3617a = 0;
            this.f3624k = false;
        }
        if (!this.f3619e) {
            try {
                Class<?> cls = Class.forName("android.webkit.WebViewClassic");
                Method method = cls.getMethod("fromWebView", android.webkit.WebView.class);
                method.setAccessible(true);
                Object invoke = method.invoke(null, this.f3621g);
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
                this.f3621g.destroy();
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
            this.f3620f.destroy();
        }
        TbsLog.m394i("WebView", "X5 GUID = " + QbSdk.m1031b());
    }

    public boolean zoomIn() {
        return !this.f3619e ? this.f3621g.zoomIn() : this.f3620f.zoomIn();
    }

    public boolean zoomOut() {
        return !this.f3619e ? this.f3621g.zoomOut() : this.f3620f.zoomOut();
    }
}
