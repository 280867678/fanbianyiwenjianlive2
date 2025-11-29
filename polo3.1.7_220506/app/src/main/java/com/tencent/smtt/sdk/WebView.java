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
import com.tencent.smtt.sdk.stat.C3759b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.C3791d;
import com.tencent.smtt.utils.C3815i;
import com.tencent.smtt.utils.C3821n;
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
    public int f11022a;

    /* renamed from: b */
    public final String f11023b;

    /* renamed from: e */
    public boolean f11024e;

    /* renamed from: f */
    public IX5WebViewBase f11025f;

    /* renamed from: g */
    public C3703a f11026g;

    /* renamed from: h */
    public WebSettings f11027h;

    /* renamed from: i */
    public Context f11028i;

    /* renamed from: k */
    public boolean f11029k;
    public WebViewCallbackClient mWebViewCallbackClient;

    /* renamed from: n */
    public WebViewClient f11030n;

    /* renamed from: o */
    public WebChromeClient f11031o;

    /* renamed from: q */
    public final int f11032q;

    /* renamed from: r */
    public final int f11033r;

    /* renamed from: s */
    public final int f11034s;

    /* renamed from: t */
    public final String f11035t;

    /* renamed from: u */
    public final String f11036u;

    /* renamed from: x */
    public Object f11037x;

    /* renamed from: y */
    public View.OnLongClickListener f11038y;

    /* renamed from: c */
    public static final Lock f11014c = new ReentrantLock();

    /* renamed from: d */
    public static OutputStream f11015d = null;

    /* renamed from: j */
    public static Context f11016j = null;
    public static boolean mWebViewCreated = false;

    /* renamed from: l */
    public static C3821n f11017l = null;

    /* renamed from: m */
    public static Method f11018m = null;

    /* renamed from: p */
    public static String f11019p = null;
    public static boolean mSysWebviewCreated = false;

    /* renamed from: v */
    public static Paint f11020v = null;

    /* renamed from: w */
    public static boolean f11021w = true;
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
        public IX5WebViewBase.HitTestResult f11050a;

        /* renamed from: b */
        public WebView.HitTestResult f11051b;

        public HitTestResult() {
            this.f11051b = null;
            this.f11050a = null;
            this.f11051b = null;
        }

        public HitTestResult(WebView.HitTestResult hitTestResult) {
            this.f11051b = null;
            this.f11050a = null;
            this.f11051b = hitTestResult;
        }

        public HitTestResult(IX5WebViewBase.HitTestResult hitTestResult) {
            this.f11051b = null;
            this.f11050a = hitTestResult;
            this.f11051b = null;
        }

        public String getExtra() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f11050a;
            if (hitTestResult != null) {
                return hitTestResult.getExtra();
            }
            WebView.HitTestResult hitTestResult2 = this.f11051b;
            return hitTestResult2 != null ? hitTestResult2.getExtra() : "";
        }

        public int getType() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f11050a;
            if (hitTestResult != null) {
                return hitTestResult.getType();
            }
            WebView.HitTestResult hitTestResult2 = this.f11051b;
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

        /* renamed from: b */
        public WebView f11053b;

        public WebViewTransport() {
        }

        public synchronized WebView getWebView() {
            return this.f11053b;
        }

        public synchronized void setWebView(WebView webView) {
            this.f11053b = webView;
        }
    }

    /* renamed from: com.tencent.smtt.sdk.WebView$a */
    /* loaded from: classes2.dex */
    public class C3703a extends android.webkit.WebView {
        public C3703a(WebView webView, Context context) {
            this(context, null);
        }

        public C3703a(Context context, AttributeSet attributeSet) {
            super(WebView.this.m11841d(context), attributeSet);
            if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
                CookieSyncManager.createInstance(WebView.this.f11028i).startSync();
                try {
                    Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
                    declaredMethod.setAccessible(true);
                    ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new C3724g());
                    WebView.mSysWebviewCreated = true;
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: a */
        public void m11834a() {
            super.computeScroll();
        }

        /* renamed from: a */
        public void m11833a(int i, int i2, int i3, int i4) {
            super.onScrollChanged(i, i2, i3, i4);
        }

        @TargetApi(9)
        /* renamed from: a */
        public void m11831a(int i, int i2, boolean z, boolean z2) {
            if (Build.VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i, i2, z, z2);
            }
        }

        @TargetApi(9)
        /* renamed from: a */
        public boolean m11832a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
            if (Build.VERSION.SDK_INT >= 9) {
                return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
            }
            return false;
        }

        /* renamed from: a */
        public boolean m11830a(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        /* renamed from: b */
        public boolean m11829b(MotionEvent motionEvent) {
            return super.dispatchTouchEvent(motionEvent);
        }

        /* renamed from: c */
        public boolean m11828c(MotionEvent motionEvent) {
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
                if (!WebView.f11021w && WebView.f11020v != null) {
                    canvas.save();
                    canvas.drawPaint(WebView.f11020v);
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
        this.f11023b = "WebView";
        this.f11024e = false;
        this.f11027h = null;
        this.f11028i = null;
        this.f11022a = 0;
        this.f11029k = false;
        this.f11030n = null;
        this.f11031o = null;
        this.f11032q = 1;
        this.f11033r = 2;
        this.f11034s = 3;
        this.f11035t = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.f11036u = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.f11037x = null;
        this.f11038y = null;
        mWebViewCreated = true;
        if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.setWriteLogJIT(true);
            } else {
                TbsLog.setWriteLogJIT(false);
            }
            TbsLog.initIfNeed(context);
            if (context != null) {
                if (f11017l == null) {
                    f11017l = C3821n.m11205a(context);
                }
                if (f11017l.f11528a) {
                    TbsLog.m11335e("WebView", "sys WebView: debug.conf force syswebview", true);
                    QbSdk.m11978a(context, "debug.conf force syswebview!");
                }
                m11843c(context);
                this.f11028i = context;
                if (context != null) {
                    f11016j = context.getApplicationContext();
                }
                if (!this.f11024e || QbSdk.f10779a) {
                    this.f11025f = null;
                    if (TbsShareManager.isThirdPartyApp(this.f11028i)) {
                        this.f11026g = new C3703a(context, attributeSet);
                    } else {
                        this.f11026g = new C3703a(this, context);
                    }
                    TbsLog.m11334i("WebView", "SystemWebView Created Success! #2");
                    CookieManager.getInstance().m11998a(context, true, false);
                    CookieManager.getInstance().m11999a();
                    this.f11026g.setFocusableInTouchMode(true);
                    addView(this.f11026g, new FrameLayout.LayoutParams(-1, -1));
                    setDownloadListener(null);
                    TbsLog.writeLogToDisk();
                    C3741o.m11670a(context);
                } else {
                    this.f11025f = C3777w.m11466a().m11464a(true).m11457a(context);
                    IX5WebViewBase iX5WebViewBase = this.f11025f;
                    if (iX5WebViewBase == null || iX5WebViewBase.getView() == null) {
                        TbsLog.m11335e("WebView", "sys WebView: failed to createTBSWebview", true);
                        this.f11025f = null;
                        this.f11024e = false;
                        QbSdk.m11978a(context, "failed to createTBSWebview!");
                        m11843c(context);
                        if (TbsShareManager.isThirdPartyApp(this.f11028i)) {
                            this.f11026g = new C3703a(context, attributeSet);
                        } else {
                            this.f11026g = new C3703a(this, context);
                        }
                        TbsLog.m11334i("WebView", "SystemWebView Created Success! #1");
                        CookieManager.getInstance().m11998a(context, true, false);
                        CookieManager.getInstance().m11999a();
                        this.f11026g.setFocusableInTouchMode(true);
                        addView(this.f11026g, new FrameLayout.LayoutParams(-1, -1));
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
                        C3741o.m11670a(context);
                        return;
                    }
                    TbsLog.m11334i("WebView", "X5 WebView Created Success!!");
                    this.f11025f.getView().setFocusableInTouchMode(true);
                    m11854a(attributeSet);
                    addView(this.f11025f.getView(), new FrameLayout.LayoutParams(-1, -1));
                    this.f11025f.setDownloadListener(new C3717b(this, null, this.f11024e));
                    this.f11025f.getX5WebViewExtension().setWebViewClientExtension(new X5ProxyWebViewClientExtension(C3777w.m11466a().m11464a(true).m11413k()) { // from class: com.tencent.smtt.sdk.WebView.1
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
                if ((TbsConfig.APP_QQ.equals(this.f11028i.getApplicationInfo().packageName) || TbsConfig.APP_WX.equals(this.f11028i.getApplicationInfo().packageName)) && C3723f.m11762a(true).m11753h() && Build.VERSION.SDK_INT >= 11) {
                    setLayerType(1, null);
                }
                if (this.f11025f != null) {
                    TbsLog.writeLogToDisk();
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        int i2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                        if (i2 <= 0 || i2 == C3741o.m11672a().m11620h(context) || i2 != C3741o.m11672a().m11618i(context)) {
                            TbsLog.m11334i("WebView", "webview construction #1 deCoupleCoreVersion is " + i2 + " getTbsCoreShareDecoupleCoreVersion is " + C3741o.m11672a().m11620h(context) + " getTbsCoreInstalledVerInNolock is " + C3741o.m11672a().m11618i(context));
                        } else {
                            C3741o.m11672a().m11611n(context);
                        }
                    }
                }
                QbSdk.continueLoadSo(context);
                return;
            }
            throw new IllegalArgumentException("Invalid context argument");
        }
        this.f11028i = context;
        this.f11025f = null;
        this.f11024e = false;
        QbSdk.m11978a(context, "failed to createTBSWebview!");
        this.f11026g = new C3703a(context, attributeSet);
        CookieManager.getInstance().m11998a(context, true, false);
        CookieSyncManager.createInstance(this.f11028i).startSync();
        try {
            Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
            declaredMethod.setAccessible(true);
            ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new C3724g());
            mSysWebviewCreated = true;
        } catch (Exception unused) {
        }
        CookieManager.getInstance().m11999a();
        this.f11026g.setFocusableInTouchMode(true);
        addView(this.f11026g, new FrameLayout.LayoutParams(-1, -1));
        TbsLog.m11334i("WebView", "SystemWebView Created Success! #3");
        TbsLog.m11335e("WebView", "sys WebView: IsSysWebViewForcedByOuter = true", true);
        TbsCoreLoadStat.getInstance().m11957a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, new Throwable());
    }

    @Deprecated
    public WebView(Context context, AttributeSet attributeSet, int i, boolean z) {
        this(context, attributeSet, i, null, z);
    }

    public WebView(Context context, boolean z) {
        super(context);
        this.f11023b = "WebView";
        this.f11024e = false;
        this.f11027h = null;
        this.f11028i = null;
        this.f11022a = 0;
        this.f11029k = false;
        this.f11030n = null;
        this.f11031o = null;
        this.f11032q = 1;
        this.f11033r = 2;
        this.f11034s = 3;
        this.f11035t = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.f11036u = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.f11037x = null;
        this.f11038y = null;
    }

    /* renamed from: a */
    private void m11854a(AttributeSet attributeSet) {
        View view;
        if (attributeSet != null) {
            try {
                int attributeCount = attributeSet.getAttributeCount();
                for (int i = 0; i < attributeCount; i++) {
                    if (attributeSet.getAttributeName(i).equalsIgnoreCase("scrollbars")) {
                        int[] intArray = getResources().getIntArray(16842974);
                        int attributeIntValue = attributeSet.getAttributeIntValue(i, -1);
                        if (attributeIntValue == intArray[1]) {
                            this.f11025f.getView().setVerticalScrollBarEnabled(false);
                            view = this.f11025f.getView();
                        } else if (attributeIntValue == intArray[2]) {
                            this.f11025f.getView().setVerticalScrollBarEnabled(false);
                        } else if (attributeIntValue == intArray[3]) {
                            view = this.f11025f.getView();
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
    private boolean m11853a(View view) {
        Object a;
        Context context = this.f11028i;
        if ((context == null || getTbsCoreVersion(context) <= 36200) && (a = C3815i.m11237a(this.f11037x, "onLongClick", new Class[]{View.class}, view)) != null) {
            return ((Boolean) a).booleanValue();
        }
        return false;
    }

    /* renamed from: b */
    private boolean m11846b(Context context) {
        try {
            return context.getPackageName().indexOf(TbsConfig.APP_QQ) >= 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    private void m11843c(Context context) {
        if (QbSdk.f10787i && TbsShareManager.isThirdPartyApp(context)) {
            TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
        }
        C3777w a = C3777w.m11466a();
        a.m11465a(context);
        this.f11024e = a.m11463b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public Context m11841d(Context context) {
        int i = Build.VERSION.SDK_INT;
        return (i < 21 || i > 22) ? context : context.createConfigurationContext(new Configuration());
    }

    /* renamed from: d */
    public static void m11842d() {
        try {
            new Thread(new Runnable() { // from class: com.tencent.smtt.sdk.WebView.8
                @Override // java.lang.Runnable
                public void run() {
                    if (WebView.f11016j == null) {
                        TbsLog.m11338d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--mAppContext == null");
                        return;
                    }
                    C3723f a = C3723f.m11762a(true);
                    if (C3723f.f11130b) {
                        TbsLog.m11338d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--needReboot = true");
                        return;
                    }
                    C3739m a2 = C3739m.m11694a(WebView.f11016j);
                    int c = a2.m11686c();
                    TbsLog.m11338d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--installStatus = " + c);
                    if (c == 2) {
                        TbsLog.m11338d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--install setTbsNeedReboot true");
                        a.m11763a(String.valueOf(a2.m11690b()));
                        a.m11759b(true);
                        return;
                    }
                    int b = a2.m11687b("copy_status");
                    TbsLog.m11338d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copyStatus = " + b);
                    if (b == 1) {
                        TbsLog.m11338d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copy setTbsNeedReboot true");
                        a.m11763a(String.valueOf(a2.m11683c("copy_core_ver")));
                        a.m11759b(true);
                    } else if (C3777w.m11466a().m11463b()) {
                    } else {
                        if (c == 3 || b == 3) {
                            TbsLog.m11338d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--setTbsNeedReboot true");
                            a.m11763a(String.valueOf(C3723f.m11757d()));
                            a.m11759b(true);
                        }
                    }
                }
            }).start();
        } catch (Throwable th) {
            TbsLog.m11336e("webview", "updateRebootStatus excpetion: " + th);
        }
    }

    @Deprecated
    public static void disablePlatformNotifications() {
        if (!C3777w.m11466a().m11463b()) {
            C3815i.m11236a("android.webkit.WebView", "disablePlatformNotifications");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: e */
    private int m11839e(Context context) {
        FileLock a;
        Throwable th;
        Exception e;
        StringBuilder sb;
        FileOutputStream b = FileUtil.m11353b(context, true, "tbslock.txt");
        if (b == null || (a = FileUtil.m11373a(context, b)) == null) {
            return -1;
        }
        if (f11014c.tryLock()) {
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
                                    TbsLog.m11336e("getTbsCorePV", sb.toString());
                                    f11014c.unlock();
                                    FileUtil.m11356a(a, b);
                                    return -1;
                                }
                            } else {
                                int parseInt = Integer.parseInt(property);
                                try {
                                    fileInputStream3.close();
                                } catch (IOException e3) {
                                    TbsLog.m11336e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e3.toString());
                                }
                                f11014c.unlock();
                                FileUtil.m11356a(a, b);
                                return parseInt;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            fileInputStream2 = fileInputStream3;
                            TbsLog.m11336e("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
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
                                    TbsLog.m11336e("getTbsCorePV", sb.toString());
                                    f11014c.unlock();
                                    FileUtil.m11356a(a, b);
                                    return -1;
                                }
                            }
                            f11014c.unlock();
                            FileUtil.m11356a(a, b);
                            return -1;
                        } catch (Throwable th2) {
                            th = th2;
                            fileInputStream = fileInputStream3;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e6) {
                                    TbsLog.m11336e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e6.toString());
                                }
                            }
                            f11014c.unlock();
                            FileUtil.m11356a(a, b);
                            throw th;
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            } catch (Exception e7) {
                e = e7;
            }
            f11014c.unlock();
            FileUtil.m11356a(a, b);
            return -1;
        }
        FileUtil.m11356a(a, b);
        return -1;
    }

    @Deprecated
    public static void enablePlatformNotifications() {
        if (!C3777w.m11466a().m11463b()) {
            C3815i.m11236a("android.webkit.WebView", "enablePlatformNotifications");
        }
    }

    /* renamed from: f */
    private void m11837f(Context context) {
        try {
            File tbsFolderDir = QbSdk.getTbsFolderDir(context);
            File file = new File(tbsFolderDir + File.separator + "core_private", "pv.db");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            TbsLog.m11334i("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
        }
    }

    @Deprecated
    public static String findAddress(String str) {
        if (!C3777w.m11466a().m11463b()) {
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
        sb.append(C3723f.m11762a(true).m11756e());
        sb.append(IOUtils.LINE_SEPARATOR_UNIX);
        sb.append(str);
        if (!TbsShareManager.isThirdPartyApp(context) && (map = QbSdk.f10792n) != null && map.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) && QbSdk.f10792n.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY)) {
            sb.append(IOUtils.LINE_SEPARATOR_UNIX);
            sb.append("weapp_id:" + QbSdk.f10792n.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) + ";" + TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY + ":" + QbSdk.f10792n.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY) + ";");
        }
        return sb.length() > 8192 ? sb.substring(sb.length() - 8192) : sb.toString();
    }

    public static PackageInfo getCurrentWebViewPackage() {
        if (C3777w.m11466a().m11463b() || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            return (PackageInfo) C3815i.m11236a("android.webkit.WebView", "getCurrentWebViewPackage");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Deprecated
    public static synchronized Object getPluginList() {
        synchronized (WebView.class) {
            if (C3777w.m11466a().m11463b()) {
                return null;
            }
            return C3815i.m11236a("android.webkit.WebView", "getPluginList");
        }
    }

    public static int getTbsCoreVersion(Context context) {
        return QbSdk.getTbsVersion(context);
    }

    public static boolean getTbsNeedReboot() {
        m11842d();
        return C3723f.m11762a(true).m11755f();
    }

    public static int getTbsSDKVersion(Context context) {
        return 43967;
    }

    /* renamed from: h */
    private long m11835h() {
        long j;
        synchronized (QbSdk.f10786h) {
            if (QbSdk.f10783e) {
                QbSdk.f10785g += System.currentTimeMillis() - QbSdk.f10784f;
                TbsLog.m11338d("sdkreport", "pv report, WebView.getWifiConnectedTime QbSdk.sWifiConnectedTime=" + QbSdk.f10785g);
            }
            j = QbSdk.f10785g / 1000;
            QbSdk.f10785g = 0L;
            QbSdk.f10784f = System.currentTimeMillis();
        }
        return j;
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                C3815i.m11240a(Class.forName("android.webkit.WebView"), "setDataDirectorySuffix", (Class<?>[]) new Class[]{String.class}, str);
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
            if (z != f11021w) {
                f11021w = z;
                if (f11020v == null) {
                    f11020v = new Paint();
                    f11020v.setColor(-16777216);
                }
                if (!z) {
                    if (f11020v.getAlpha() != NIGHT_MODE_ALPHA) {
                        paint = f11020v;
                        i = NIGHT_MODE_ALPHA;
                        paint.setAlpha(i);
                    }
                    return;
                }
                i = 255;
                if (f11020v.getAlpha() != 255) {
                    paint = f11020v;
                    paint.setAlpha(i);
                }
                return;
            }
        }
    }

    public static void setWebContentsDebuggingEnabled(boolean z) {
        C3777w a = C3777w.m11466a();
        if (a != null && a.m11463b()) {
            a.m11461c().m11445a(z);
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                f11018m = Class.forName("android.webkit.WebView").getDeclaredMethod("setWebContentsDebuggingEnabled", Boolean.TYPE);
                if (f11018m != null) {
                    f11018m.setAccessible(true);
                    f11018m.invoke(null, Boolean.valueOf(z));
                }
            } catch (Exception e) {
                TbsLog.m11336e("QbSdk", "Exception:" + e.getStackTrace());
                e.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public void m11856a() {
        String str;
        String str2;
        boolean z;
        Bundle sdkQBStatisticsInfo;
        if (!this.f11029k && this.f11022a != 0) {
            this.f11029k = true;
            String str3 = "";
            if (!this.f11024e || (sdkQBStatisticsInfo = this.f11025f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                str2 = str3;
                str = str2;
            } else {
                str3 = sdkQBStatisticsInfo.getString("guid");
                str2 = sdkQBStatisticsInfo.getString("qua2");
                str = sdkQBStatisticsInfo.getString("lc");
            }
            if (TbsConfig.APP_QZONE.equals(this.f11028i.getApplicationInfo().packageName)) {
                int e = m11839e(this.f11028i);
                if (e == -1) {
                    e = this.f11022a;
                }
                this.f11022a = e;
                m11837f(this.f11028i);
            }
            try {
                z = this.f11025f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.m11329w("tbsOnDetachedFromWindow", "exception: " + th);
                z = false;
            }
            C3759b.m11551a(this.f11028i, str3, str2, str, this.f11022a, this.f11024e, m11835h(), z);
            this.f11022a = 0;
            this.f11029k = false;
        }
        super.onDetachedFromWindow();
    }

    /* renamed from: a */
    public void m11855a(Context context) {
        int e;
        String str;
        if (m11839e(context) != -1) {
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
            f11015d = new FileOutputStream(file, false);
            f11015d.write(str.getBytes());
            if (f11015d != null) {
                f11015d.flush();
            }
        } catch (Throwable unused) {
        }
    }

    /* renamed from: a */
    public void m11852a(android.webkit.WebView webView) {
    }

    /* renamed from: a */
    public void m11851a(IX5WebViewBase iX5WebViewBase) {
        this.f11025f = iX5WebViewBase;
    }

    public void addJavascriptInterface(Object obj, String str) {
        if (!this.f11024e) {
            this.f11026g.addJavascriptInterface(obj, str);
        } else {
            this.f11025f.addJavascriptInterface(obj, str);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view) {
        if (!this.f11024e) {
            this.f11026g.addView(view);
            return;
        }
        View view2 = this.f11025f.getView();
        try {
            Method a = C3815i.m11238a(view2, "addView", View.class);
            a.setAccessible(true);
            a.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    /* renamed from: b */
    public android.webkit.WebView m11847b() {
        if (!this.f11024e) {
            return this.f11026g;
        }
        return null;
    }

    /* renamed from: c */
    public IX5WebViewBase m11844c() {
        return this.f11025f;
    }

    public boolean canGoBack() {
        return !this.f11024e ? this.f11026g.canGoBack() : this.f11025f.canGoBack();
    }

    public boolean canGoBackOrForward(int i) {
        return !this.f11024e ? this.f11026g.canGoBackOrForward(i) : this.f11025f.canGoBackOrForward(i);
    }

    public boolean canGoForward() {
        return !this.f11024e ? this.f11026g.canGoForward() : this.f11025f.canGoForward();
    }

    @Deprecated
    public boolean canZoomIn() {
        Object a;
        if (this.f11024e) {
            return this.f11025f.canZoomIn();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C3815i.m11239a(this.f11026g, "canZoomIn")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @Deprecated
    public boolean canZoomOut() {
        Object a;
        if (this.f11024e) {
            return this.f11025f.canZoomOut();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C3815i.m11239a(this.f11026g, "canZoomOut")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @Deprecated
    public Picture capturePicture() {
        if (this.f11024e) {
            return this.f11025f.capturePicture();
        }
        Object a = C3815i.m11239a(this.f11026g, "capturePicture");
        if (a == null) {
            return null;
        }
        return (Picture) a;
    }

    public void clearCache(boolean z) {
        if (!this.f11024e) {
            this.f11026g.clearCache(z);
        } else {
            this.f11025f.clearCache(z);
        }
    }

    public void clearFormData() {
        if (!this.f11024e) {
            this.f11026g.clearFormData();
        } else {
            this.f11025f.clearFormData();
        }
    }

    public void clearHistory() {
        if (!this.f11024e) {
            this.f11026g.clearHistory();
        } else {
            this.f11025f.clearHistory();
        }
    }

    @TargetApi(3)
    public void clearMatches() {
        if (!this.f11024e) {
            this.f11026g.clearMatches();
        } else {
            this.f11025f.clearMatches();
        }
    }

    public void clearSslPreferences() {
        if (!this.f11024e) {
            this.f11026g.clearSslPreferences();
        } else {
            this.f11025f.clearSslPreferences();
        }
    }

    @Deprecated
    public void clearView() {
        if (!this.f11024e) {
            C3815i.m11239a(this.f11026g, "clearView");
        } else {
            this.f11025f.clearView();
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollExtent() {
        try {
            if (this.f11024e) {
                Method a = C3815i.m11238a(this.f11025f.getView(), "computeHorizontalScrollExtent", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f11025f.getView(), new Object[0])).intValue();
            }
            Method a2 = C3815i.m11238a(this.f11026g, "computeHorizontalScrollExtent", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f11026g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollOffset() {
        try {
            if (this.f11024e) {
                Method a = C3815i.m11238a(this.f11025f.getView(), "computeHorizontalScrollOffset", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f11025f.getView(), new Object[0])).intValue();
            }
            Method a2 = C3815i.m11238a(this.f11026g, "computeHorizontalScrollOffset", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f11026g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeHorizontalScrollRange() {
        try {
            if (this.f11024e) {
                return ((Integer) C3815i.m11237a(this.f11025f.getView(), "computeHorizontalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a = C3815i.m11238a(this.f11026g, "computeHorizontalScrollRange", new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.f11026g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (!this.f11024e) {
            this.f11026g.computeScroll();
        } else {
            this.f11025f.computeScroll();
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollExtent() {
        try {
            if (this.f11024e) {
                Method a = C3815i.m11238a(this.f11025f.getView(), "computeVerticalScrollExtent", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f11025f.getView(), new Object[0])).intValue();
            }
            Method a2 = C3815i.m11238a(this.f11026g, "computeVerticalScrollExtent", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f11026g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollOffset() {
        try {
            if (this.f11024e) {
                Method a = C3815i.m11238a(this.f11025f.getView(), "computeVerticalScrollOffset", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f11025f.getView(), new Object[0])).intValue();
            }
            Method a2 = C3815i.m11238a(this.f11026g, "computeVerticalScrollOffset", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f11026g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    @Override // android.view.View
    public int computeVerticalScrollRange() {
        try {
            if (this.f11024e) {
                return ((Integer) C3815i.m11237a(this.f11025f.getView(), "computeVerticalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a = C3815i.m11238a(this.f11026g, "computeVerticalScrollRange", new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.f11026g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public WebBackForwardList copyBackForwardList() {
        return this.f11024e ? WebBackForwardList.m11862a(this.f11025f.copyBackForwardList()) : WebBackForwardList.m11863a(this.f11026g.copyBackForwardList());
    }

    public Object createPrintDocumentAdapter(String str) {
        if (this.f11024e) {
            try {
                return this.f11025f.createPrintDocumentAdapter(str);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        } else if (Build.VERSION.SDK_INT < 21) {
            return null;
        } else {
            return C3815i.m11237a(this.f11026g, "createPrintDocumentAdapter", new Class[]{String.class}, str);
        }
    }

    public void customDiskCachePathEnabled(boolean z, String str) {
        if (this.f11024e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("enabled", z);
            bundle.putString("path", str);
            getX5WebViewExtension().invokeMiscMethod("customDiskCachePathEnabled", bundle);
        }
    }

    public void destroy() {
        try {
            if ("com.xunmeng.pinduoduo".equals(this.f11028i.getApplicationInfo().packageName)) {
                new Thread("WebviewDestroy") { // from class: com.tencent.smtt.sdk.WebView.2
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        WebView.this.tbsWebviewDestroy(false);
                    }
                }.start();
                if (this.f11024e) {
                    this.f11025f.destroy();
                } else {
                    this.f11026g.destroy();
                }
            } else {
                tbsWebviewDestroy(true);
            }
        } catch (Throwable unused) {
            tbsWebviewDestroy(true);
        }
    }

    public void documentHasImages(Message message) {
        if (!this.f11024e) {
            this.f11026g.documentHasImages(message);
        } else {
            this.f11025f.documentHasImages(message);
        }
    }

    public void dumpViewHierarchyWithProperties(BufferedWriter bufferedWriter, int i) {
        if (!this.f11024e) {
            C3815i.m11237a(this.f11026g, "dumpViewHierarchyWithProperties", new Class[]{BufferedWriter.class, Integer.TYPE}, bufferedWriter, Integer.valueOf(i));
        } else {
            this.f11025f.dumpViewHierarchyWithProperties(bufferedWriter, i);
        }
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (this.f11024e) {
            try {
                Method a = C3815i.m11238a(this.f11025f.getView(), "evaluateJavascript", String.class, ValueCallback.class);
                a.setAccessible(true);
                a.invoke(this.f11025f.getView(), str, valueCallback);
            } catch (Exception e) {
                e.printStackTrace();
                loadUrl(str);
            }
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                Method declaredMethod = Class.forName("android.webkit.WebView").getDeclaredMethod("evaluateJavascript", String.class, ValueCallback.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this.f11026g, str, valueCallback);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Deprecated
    public int findAll(String str) {
        if (this.f11024e) {
            return this.f11025f.findAll(str);
        }
        Object a = C3815i.m11237a(this.f11026g, "findAll", new Class[]{String.class}, str);
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    @TargetApi(16)
    public void findAllAsync(String str) {
        if (this.f11024e) {
            this.f11025f.findAllAsync(str);
        } else if (Build.VERSION.SDK_INT >= 16) {
            C3815i.m11237a(this.f11026g, "findAllAsync", new Class[]{String.class}, str);
        }
    }

    public View findHierarchyView(String str, int i) {
        return !this.f11024e ? (View) C3815i.m11237a(this.f11026g, "findHierarchyView", new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i)) : this.f11025f.findHierarchyView(str, i);
    }

    @TargetApi(3)
    public void findNext(boolean z) {
        if (!this.f11024e) {
            this.f11026g.findNext(z);
        } else {
            this.f11025f.findNext(z);
        }
    }

    public void flingScroll(int i, int i2) {
        if (!this.f11024e) {
            this.f11026g.flingScroll(i, i2);
        } else {
            this.f11025f.flingScroll(i, i2);
        }
    }

    @Deprecated
    public void freeMemory() {
        if (!this.f11024e) {
            C3815i.m11239a(this.f11026g, "freeMemory");
        } else {
            this.f11025f.freeMemory();
        }
    }

    public SslCertificate getCertificate() {
        return !this.f11024e ? this.f11026g.getCertificate() : this.f11025f.getCertificate();
    }

    public int getContentHeight() {
        return !this.f11024e ? this.f11026g.getContentHeight() : this.f11025f.getContentHeight();
    }

    public int getContentWidth() {
        if (this.f11024e) {
            return this.f11025f.getContentWidth();
        }
        Object a = C3815i.m11239a(this.f11026g, "getContentWidth");
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    public Bitmap getFavicon() {
        return !this.f11024e ? this.f11026g.getFavicon() : this.f11025f.getFavicon();
    }

    public HitTestResult getHitTestResult() {
        return !this.f11024e ? new HitTestResult(this.f11026g.getHitTestResult()) : new HitTestResult(this.f11025f.getHitTestResult());
    }

    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        return !this.f11024e ? this.f11026g.getHttpAuthUsernamePassword(str, str2) : this.f11025f.getHttpAuthUsernamePassword(str, str2);
    }

    @TargetApi(3)
    public String getOriginalUrl() {
        return !this.f11024e ? this.f11026g.getOriginalUrl() : this.f11025f.getOriginalUrl();
    }

    public int getProgress() {
        return !this.f11024e ? this.f11026g.getProgress() : this.f11025f.getProgress();
    }

    public boolean getRendererPriorityWaivedWhenNotVisible() {
        Object a;
        try {
            if (!this.f11024e && Build.VERSION.SDK_INT >= 26 && (a = C3815i.m11239a(this.f11026g, "getRendererPriorityWaivedWhenNotVisible")) != null) {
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
            if (!this.f11024e && Build.VERSION.SDK_INT >= 26 && (a = C3815i.m11239a(this.f11026g, "getRendererRequestedPriority")) != null) {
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
        if (this.f11024e) {
            return this.f11025f.getScale();
        }
        Object a = C3815i.m11239a(this.f11026g, "getScale");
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
        WebSettings webSettings = this.f11027h;
        if (webSettings != null) {
            return webSettings;
        }
        WebSettings webSettings2 = this.f11024e ? new WebSettings(this.f11025f.getSettings()) : new WebSettings(this.f11026g.getSettings());
        this.f11027h = webSettings2;
        return webSettings2;
    }

    public IX5WebSettingsExtension getSettingsExtension() {
        if (!this.f11024e) {
            return null;
        }
        return this.f11025f.getX5WebViewExtension().getSettingsExtension();
    }

    public int getSysNightModeAlpha() {
        return NIGHT_MODE_ALPHA;
    }

    public String getTitle() {
        return !this.f11024e ? this.f11026g.getTitle() : this.f11025f.getTitle();
    }

    public String getUrl() {
        return !this.f11024e ? this.f11026g.getUrl() : this.f11025f.getUrl();
    }

    public View getView() {
        return !this.f11024e ? this.f11026g : this.f11025f.getView();
    }

    public int getVisibleTitleHeight() {
        if (this.f11024e) {
            return this.f11025f.getVisibleTitleHeight();
        }
        Object a = C3815i.m11239a(this.f11026g, "getVisibleTitleHeight");
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    public WebChromeClient getWebChromeClient() {
        return this.f11031o;
    }

    public IX5WebChromeClientExtension getWebChromeClientExtension() {
        if (!this.f11024e) {
            return null;
        }
        return this.f11025f.getX5WebViewExtension().getWebChromeClientExtension();
    }

    public int getWebScrollX() {
        return this.f11024e ? this.f11025f.getView().getScrollX() : this.f11026g.getScrollX();
    }

    public int getWebScrollY() {
        return this.f11024e ? this.f11025f.getView().getScrollY() : this.f11026g.getScrollY();
    }

    public WebViewClient getWebViewClient() {
        return this.f11030n;
    }

    public IX5WebViewClientExtension getWebViewClientExtension() {
        if (!this.f11024e) {
            return null;
        }
        return this.f11025f.getX5WebViewExtension().getWebViewClientExtension();
    }

    public IX5WebViewBase.HitTestResult getX5HitTestResult() {
        if (!this.f11024e) {
            return null;
        }
        return this.f11025f.getHitTestResult();
    }

    public IX5WebViewExtension getX5WebViewExtension() {
        if (!this.f11024e) {
            return null;
        }
        return this.f11025f.getX5WebViewExtension();
    }

    @Deprecated
    public View getZoomControls() {
        return !this.f11024e ? (View) C3815i.m11239a(this.f11026g, "getZoomControls") : this.f11025f.getZoomControls();
    }

    public void goBack() {
        if (!this.f11024e) {
            this.f11026g.goBack();
        } else {
            this.f11025f.goBack();
        }
    }

    public void goBackOrForward(int i) {
        if (!this.f11024e) {
            this.f11026g.goBackOrForward(i);
        } else {
            this.f11025f.goBackOrForward(i);
        }
    }

    public void goForward() {
        if (!this.f11024e) {
            this.f11026g.goForward();
        } else {
            this.f11025f.goForward();
        }
    }

    public void invokeZoomPicker() {
        if (!this.f11024e) {
            this.f11026g.invokeZoomPicker();
        } else {
            this.f11025f.invokeZoomPicker();
        }
    }

    public boolean isDayMode() {
        return f11021w;
    }

    public boolean isPrivateBrowsingEnabled() {
        Object a;
        if (this.f11024e) {
            return this.f11025f.isPrivateBrowsingEnable();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C3815i.m11239a(this.f11026g, "isPrivateBrowsingEnabled")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public void loadData(String str, String str2, String str3) {
        if (!this.f11024e) {
            this.f11026g.loadData(str, str2, str3);
        } else {
            this.f11025f.loadData(str, str2, str3);
        }
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!this.f11024e) {
            this.f11026g.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            this.f11025f.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    public void loadUrl(String str) {
        if (str != null && !showDebugView(str)) {
            if (!this.f11024e) {
                this.f11026g.loadUrl(str);
            } else {
                this.f11025f.loadUrl(str);
            }
        }
    }

    @TargetApi(8)
    public void loadUrl(String str, Map<String, String> map) {
        if (str != null && !showDebugView(str)) {
            if (this.f11024e) {
                this.f11025f.loadUrl(str, map);
            } else if (Build.VERSION.SDK_INT >= 8) {
                this.f11026g.loadUrl(str, map);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        try {
            if ("com.xunmeng.pinduoduo".equals(this.f11028i.getApplicationInfo().packageName)) {
                new Thread("onDetachedFromWindow") { // from class: com.tencent.smtt.sdk.WebView.7
                    @Override // java.lang.Thread, java.lang.Runnable
                    public void run() {
                        try {
                            WebView.this.m11856a();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }.start();
            } else {
                m11856a();
            }
        } catch (Throwable unused) {
            m11856a();
        }
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        View.OnLongClickListener onLongClickListener = this.f11038y;
        if (onLongClickListener == null || !onLongClickListener.onLongClick(view)) {
            return m11853a(view);
        }
        return true;
    }

    public void onPause() {
        if (!this.f11024e) {
            C3815i.m11239a(this.f11026g, "onPause");
        } else {
            this.f11025f.onPause();
        }
    }

    public void onResume() {
        if (!this.f11024e) {
            C3815i.m11239a(this.f11026g, "onResume");
        } else {
            this.f11025f.onResume();
        }
    }

    @Override // android.view.View
    @TargetApi(11)
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 21 && m11846b(this.f11028i) && isHardwareAccelerated() && i > 0 && i2 > 0) {
            getLayerType();
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        String str;
        String str2;
        boolean z;
        Bundle sdkQBStatisticsInfo;
        Context context = this.f11028i;
        if (context == null) {
            super.onVisibilityChanged(view, i);
            return;
        }
        if (f11019p == null) {
            f11019p = context.getApplicationInfo().packageName;
        }
        String str3 = f11019p;
        if (str3 == null || (!str3.equals(TbsConfig.APP_WX) && !f11019p.equals(TbsConfig.APP_QQ))) {
            if (!(i == 0 || this.f11029k || this.f11022a == 0)) {
                this.f11029k = true;
                String str4 = "";
                if (!this.f11024e || (sdkQBStatisticsInfo = this.f11025f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                    str2 = str4;
                    str = str2;
                } else {
                    str4 = sdkQBStatisticsInfo.getString("guid");
                    str2 = sdkQBStatisticsInfo.getString("qua2");
                    str = sdkQBStatisticsInfo.getString("lc");
                }
                if (TbsConfig.APP_QZONE.equals(this.f11028i.getApplicationInfo().packageName)) {
                    int e = m11839e(this.f11028i);
                    if (e == -1) {
                        e = this.f11022a;
                    }
                    this.f11022a = e;
                    m11837f(this.f11028i);
                }
                try {
                    z = this.f11025f.getX5WebViewExtension().isX5CoreSandboxMode();
                } catch (Throwable th) {
                    TbsLog.m11329w("onVisibilityChanged", "exception: " + th);
                    z = false;
                }
                C3759b.m11551a(this.f11028i, str4, str2, str, this.f11022a, this.f11024e, m11835h(), z);
                this.f11022a = 0;
                this.f11029k = false;
            }
            super.onVisibilityChanged(view, i);
            return;
        }
        super.onVisibilityChanged(view, i);
    }

    public boolean overlayHorizontalScrollbar() {
        return !this.f11024e ? this.f11026g.overlayHorizontalScrollbar() : this.f11025f.overlayHorizontalScrollbar();
    }

    public boolean overlayVerticalScrollbar() {
        return this.f11024e ? this.f11025f.overlayVerticalScrollbar() : this.f11026g.overlayVerticalScrollbar();
    }

    public boolean pageDown(boolean z) {
        return !this.f11024e ? this.f11026g.pageDown(z) : this.f11025f.pageDown(z, -1);
    }

    public boolean pageUp(boolean z) {
        return !this.f11024e ? this.f11026g.pageUp(z) : this.f11025f.pageUp(z, -1);
    }

    public void pauseTimers() {
        if (!this.f11024e) {
            this.f11026g.pauseTimers();
        } else {
            this.f11025f.pauseTimers();
        }
    }

    @TargetApi(5)
    public void postUrl(String str, byte[] bArr) {
        if (!this.f11024e) {
            this.f11026g.postUrl(str, bArr);
        } else {
            this.f11025f.postUrl(str, bArr);
        }
    }

    @Deprecated
    public void refreshPlugins(boolean z) {
        if (!this.f11024e) {
            C3815i.m11237a(this.f11026g, "refreshPlugins", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } else {
            this.f11025f.refreshPlugins(z);
        }
    }

    public void reload() {
        if (!this.f11024e) {
            this.f11026g.reload();
        } else {
            this.f11025f.reload();
        }
    }

    @TargetApi(11)
    public void removeJavascriptInterface(String str) {
        if (this.f11024e) {
            this.f11025f.removeJavascriptInterface(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C3815i.m11237a(this.f11026g, "removeJavascriptInterface", new Class[]{String.class}, str);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (!this.f11024e) {
            this.f11026g.removeView(view);
            return;
        }
        View view2 = this.f11025f.getView();
        try {
            Method a = C3815i.m11238a(view2, "removeView", View.class);
            a.setAccessible(true);
            a.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    public JSONObject reportInitPerformance(long j, int i, long j2, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("IS_X5", this.f11024e);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.f11024e) {
            View view2 = this.f11025f.getView();
            if (!(view2 instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view2;
            if (view == this) {
                view = view2;
            }
            return viewGroup.requestChildRectangleOnScreen(view, rect, z);
        }
        C3703a aVar = this.f11026g;
        if (view == this) {
            view = aVar;
        }
        return aVar.requestChildRectangleOnScreen(view, rect, z);
    }

    public void requestFocusNodeHref(Message message) {
        if (!this.f11024e) {
            this.f11026g.requestFocusNodeHref(message);
        } else {
            this.f11025f.requestFocusNodeHref(message);
        }
    }

    public void requestImageRef(Message message) {
        if (!this.f11024e) {
            this.f11026g.requestImageRef(message);
        } else {
            this.f11025f.requestImageRef(message);
        }
    }

    @Deprecated
    public boolean restorePicture(Bundle bundle, File file) {
        if (this.f11024e) {
            return this.f11025f.restorePicture(bundle, file);
        }
        Object a = C3815i.m11237a(this.f11026g, "restorePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public WebBackForwardList restoreState(Bundle bundle) {
        return !this.f11024e ? WebBackForwardList.m11863a(this.f11026g.restoreState(bundle)) : WebBackForwardList.m11862a(this.f11025f.restoreState(bundle));
    }

    public void resumeTimers() {
        if (!this.f11024e) {
            this.f11026g.resumeTimers();
        } else {
            this.f11025f.resumeTimers();
        }
    }

    @Deprecated
    public void savePassword(String str, String str2, String str3) {
        if (!this.f11024e) {
            C3815i.m11237a(this.f11026g, "savePassword", new Class[]{String.class, String.class, String.class}, str, str2, str3);
        } else {
            this.f11025f.savePassword(str, str2, str3);
        }
    }

    @Deprecated
    public boolean savePicture(Bundle bundle, File file) {
        if (this.f11024e) {
            return this.f11025f.savePicture(bundle, file);
        }
        Object a = C3815i.m11237a(this.f11026g, "savePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public WebBackForwardList saveState(Bundle bundle) {
        return !this.f11024e ? WebBackForwardList.m11863a(this.f11026g.saveState(bundle)) : WebBackForwardList.m11862a(this.f11025f.saveState(bundle));
    }

    @TargetApi(11)
    public void saveWebArchive(String str) {
        if (this.f11024e) {
            this.f11025f.saveWebArchive(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C3815i.m11237a(this.f11026g, "saveWebArchive", new Class[]{String.class}, str);
        }
    }

    @TargetApi(11)
    public void saveWebArchive(String str, boolean z, ValueCallback<String> valueCallback) {
        if (this.f11024e) {
            this.f11025f.saveWebArchive(str, z, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C3815i.m11237a(this.f11026g, "saveWebArchive", new Class[]{String.class, Boolean.TYPE, ValueCallback.class}, str, Boolean.valueOf(z), valueCallback);
        }
    }

    public void setARModeEnable(boolean z) {
        try {
            if (this.f11024e) {
                getSettingsExtension().setARModeEnable(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        if (!this.f11024e) {
            this.f11026g.setBackgroundColor(i);
        } else {
            this.f11025f.setBackgroundColor(i);
        }
        super.setBackgroundColor(i);
    }

    @Deprecated
    public void setCertificate(SslCertificate sslCertificate) {
        if (!this.f11024e) {
            this.f11026g.setCertificate(sslCertificate);
        } else {
            this.f11025f.setCertificate(sslCertificate);
        }
    }

    public void setDayOrNight(boolean z) {
        try {
            if (this.f11024e) {
                getSettingsExtension().setDayOrNight(z);
            }
            setSysDayOrNight(z);
            getView().postInvalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setDownloadListener(final DownloadListener downloadListener) {
        boolean z = this.f11024e;
        if (!z) {
            this.f11026g.setDownloadListener(new DownloadListener() { // from class: com.tencent.smtt.sdk.WebView.4
                @Override // android.webkit.DownloadListener
                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    DownloadListener downloadListener2 = downloadListener;
                    if (downloadListener2 == null) {
                        ApplicationInfo applicationInfo = WebView.this.f11028i == null ? null : WebView.this.f11028i.getApplicationInfo();
                        if (applicationInfo == null || !TbsConfig.APP_WX.equals(applicationInfo.packageName)) {
                            MttLoader.loadUrl(WebView.this.f11028i, str, null, null);
                            return;
                        }
                        return;
                    }
                    downloadListener2.onDownloadStart(str, str2, str3, str4, j);
                }
            });
        } else {
            this.f11025f.setDownloadListener(new C3717b(this, downloadListener, z));
        }
    }

    @TargetApi(16)
    public void setFindListener(final IX5WebViewBase.FindListener findListener) {
        if (this.f11024e) {
            this.f11025f.setFindListener(findListener);
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f11026g.setFindListener(new WebView.FindListener() { // from class: com.tencent.smtt.sdk.WebView.3
                @Override // android.webkit.WebView.FindListener
                public void onFindResultReceived(int i, int i2, boolean z) {
                    findListener.onFindResultReceived(i, i2, z);
                }
            });
        }
    }

    public void setHorizontalScrollbarOverlay(boolean z) {
        if (!this.f11024e) {
            this.f11026g.setHorizontalScrollbarOverlay(z);
        } else {
            this.f11025f.setHorizontalScrollbarOverlay(z);
        }
    }

    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        if (!this.f11024e) {
            this.f11026g.setHttpAuthUsernamePassword(str, str2, str3, str4);
        } else {
            this.f11025f.setHttpAuthUsernamePassword(str, str2, str3, str4);
        }
    }

    public void setInitialScale(int i) {
        if (!this.f11024e) {
            this.f11026g.setInitialScale(i);
        } else {
            this.f11025f.setInitialScale(i);
        }
    }

    @Deprecated
    public void setMapTrackballToArrowKeys(boolean z) {
        if (!this.f11024e) {
            C3815i.m11237a(this.f11026g, "setMapTrackballToArrowKeys", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
        } else {
            this.f11025f.setMapTrackballToArrowKeys(z);
        }
    }

    public void setNetworkAvailable(boolean z) {
        if (this.f11024e) {
            this.f11025f.setNetworkAvailable(z);
        } else if (Build.VERSION.SDK_INT >= 3) {
            this.f11026g.setNetworkAvailable(z);
        }
    }

    @Override // android.view.View
    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        if (!this.f11024e) {
            this.f11026g.setOnLongClickListener(onLongClickListener);
            return;
        }
        View view = this.f11025f.getView();
        try {
            if (this.f11037x == null) {
                Method a = C3815i.m11238a(view, "getListenerInfo", new Class[0]);
                a.setAccessible(true);
                Object invoke = a.invoke(view, null);
                Field declaredField = invoke.getClass().getDeclaredField("mOnLongClickListener");
                declaredField.setAccessible(true);
                this.f11037x = declaredField.get(invoke);
            }
            this.f11038y = onLongClickListener;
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
        if (!this.f11024e) {
            if (pictureListener == null) {
                this.f11026g.setPictureListener(null);
            } else {
                this.f11026g.setPictureListener(new WebView.PictureListener() { // from class: com.tencent.smtt.sdk.WebView.5
                    @Override // android.webkit.WebView.PictureListener
                    public void onNewPicture(android.webkit.WebView webView, Picture picture) {
                        WebView.this.m11852a(webView);
                        pictureListener.onNewPicture(WebView.this, picture);
                    }
                });
            }
        } else if (pictureListener == null) {
            this.f11025f.setPictureListener(null);
        } else {
            this.f11025f.setPictureListener(new IX5WebViewBase.PictureListener() { // from class: com.tencent.smtt.sdk.WebView.6
                @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewBase.PictureListener
                public void onNewPicture(IX5WebViewBase iX5WebViewBase, Picture picture, boolean z) {
                    WebView.this.m11851a(iX5WebViewBase);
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
            if (!this.f11024e && Build.VERSION.SDK_INT >= 26) {
                C3815i.m11237a(this.f11026g, "setRendererPriorityPolicy", new Class[]{Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Boolean.valueOf(z));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    public void setScrollBarStyle(int i) {
        if (this.f11024e) {
            this.f11025f.getView().setScrollBarStyle(i);
        } else {
            this.f11026g.setScrollBarStyle(i);
        }
    }

    public void setSysNightModeAlpha(int i) {
        NIGHT_MODE_ALPHA = i;
    }

    public void setVerticalScrollbarOverlay(boolean z) {
        if (!this.f11024e) {
            this.f11026g.setVerticalScrollbarOverlay(z);
        } else {
            this.f11025f.setVerticalScrollbarOverlay(z);
        }
    }

    public boolean setVideoFullScreen(Context context, boolean z) {
        if (!context.getApplicationInfo().processName.contains("com.tencent.android.qqdownloader") || this.f11025f == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (z) {
            bundle.putInt("DefaultVideoScreen", 2);
        } else {
            bundle.putInt("DefaultVideoScreen", 1);
        }
        this.f11025f.getX5WebViewExtension().invokeMiscMethod("setVideoParams", bundle);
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
        C3725h hVar = null;
        if (this.f11024e) {
            IX5WebViewBase iX5WebViewBase = this.f11025f;
            if (webChromeClient != null) {
                hVar = new C3725h(C3777w.m11466a().m11464a(true).m11418i(), this, webChromeClient);
            }
            iX5WebViewBase.setWebChromeClient(hVar);
        } else {
            C3703a aVar = this.f11026g;
            if (webChromeClient != null) {
                systemWebChromeClient = new SystemWebChromeClient(this, webChromeClient);
            }
            aVar.setWebChromeClient(systemWebChromeClient);
        }
        this.f11031o = webChromeClient;
    }

    public void setWebChromeClientExtension(IX5WebChromeClientExtension iX5WebChromeClientExtension) {
        if (this.f11024e) {
            this.f11025f.getX5WebViewExtension().setWebChromeClientExtension(iX5WebChromeClientExtension);
        }
    }

    public void setWebViewCallbackClient(WebViewCallbackClient webViewCallbackClient) {
        this.mWebViewCallbackClient = webViewCallbackClient;
        if (this.f11024e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("flag", true);
            getX5WebViewExtension().invokeMiscMethod("setWebViewCallbackClientFlag", bundle);
        }
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        SystemWebViewClient systemWebViewClient = null;
        C3731i iVar = null;
        if (this.f11024e) {
            IX5WebViewBase iX5WebViewBase = this.f11025f;
            if (webViewClient != null) {
                iVar = new C3731i(C3777w.m11466a().m11464a(true).m11415j(), this, webViewClient);
            }
            iX5WebViewBase.setWebViewClient(iVar);
        } else {
            C3703a aVar = this.f11026g;
            if (webViewClient != null) {
                systemWebViewClient = new SystemWebViewClient(this, webViewClient);
            }
            aVar.setWebViewClient(systemWebViewClient);
        }
        this.f11030n = webViewClient;
    }

    public void setWebViewClientExtension(IX5WebViewClientExtension iX5WebViewClientExtension) {
        if (this.f11024e) {
            this.f11025f.getX5WebViewExtension().setWebViewClientExtension(iX5WebViewClientExtension);
        }
    }

    @SuppressLint({"NewApi"})
    public boolean showDebugView(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("https://debugtbs.qq.com")) {
            getView().setVisibility(4);
            C3791d.m11285a(this.f11028i).m11283a(lowerCase, this, this.f11028i, HandlerThreadC3740n.m11678a().getLooper());
            return true;
        } else if (!lowerCase.startsWith("https://debugx5.qq.com") || this.f11024e) {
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
        if (!this.f11024e) {
            this.f11026g.stopLoading();
        } else {
            this.f11025f.stopLoading();
        }
    }

    public void super_computeScroll() {
        if (!this.f11024e) {
            this.f11026g.m11834a();
            return;
        }
        try {
            C3815i.m11239a(this.f11025f.getView(), "super_computeScroll");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.f11024e) {
            return this.f11026g.m11829b(motionEvent);
        }
        try {
            Object a = C3815i.m11237a(this.f11025f.getView(), "super_dispatchTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f11024e) {
            return this.f11026g.m11828c(motionEvent);
        }
        try {
            Object a = C3815i.m11237a(this.f11025f.getView(), "super_onInterceptTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void super_onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (!this.f11024e) {
            this.f11026g.m11831a(i, i2, z, z2);
            return;
        }
        try {
            C3815i.m11237a(this.f11025f.getView(), "super_onOverScrolled", new Class[]{Integer.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void super_onScrollChanged(int i, int i2, int i3, int i4) {
        if (!this.f11024e) {
            this.f11026g.m11833a(i, i2, i3, i4);
            return;
        }
        try {
            C3815i.m11237a(this.f11025f.getView(), "super_onScrollChanged", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_onTouchEvent(MotionEvent motionEvent) {
        if (!this.f11024e) {
            return this.f11026g.m11830a(motionEvent);
        }
        try {
            Object a = C3815i.m11237a(this.f11025f.getView(), "super_onTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        if (!this.f11024e) {
            return this.f11026g.m11832a(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
        try {
            Object a = C3815i.m11237a(this.f11025f.getView(), "super_overScrollBy", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Boolean.valueOf(z));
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
        if (z != f11021w) {
            f11021w = z;
            if (f11021w) {
                TbsLog.m11336e("QB_SDK", "deleteNightMode");
                str = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
            } else {
                TbsLog.m11336e("QB_SDK", "nightMode");
                str = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
            }
            loadUrl(str);
        }
    }

    public void switchToNightMode() {
        TbsLog.m11336e("QB_SDK", "switchToNightMode 01");
        if (!f11021w) {
            TbsLog.m11336e("QB_SDK", "switchToNightMode");
            loadUrl("javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);");
        }
    }

    public void tbsWebviewDestroy(boolean z) {
        String str;
        String str2;
        String str3;
        boolean z2;
        Bundle sdkQBStatisticsInfo;
        if (!this.f11029k && this.f11022a != 0) {
            this.f11029k = true;
            if (!this.f11024e || (sdkQBStatisticsInfo = this.f11025f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                str2 = "";
                str = "";
                str3 = "";
            } else {
                str2 = sdkQBStatisticsInfo.getString("guid");
                str = sdkQBStatisticsInfo.getString("qua2");
                str3 = sdkQBStatisticsInfo.getString("lc");
            }
            if (TbsConfig.APP_QZONE.equals(this.f11028i.getApplicationInfo().packageName)) {
                int e = m11839e(this.f11028i);
                if (e == -1) {
                    e = this.f11022a;
                }
                this.f11022a = e;
                m11837f(this.f11028i);
            }
            try {
                z2 = this.f11025f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.m11329w("tbsWebviewDestroy", "exception: " + th);
                z2 = false;
            }
            C3759b.m11551a(this.f11028i, str2, str, str3, this.f11022a, this.f11024e, m11835h(), z2);
            this.f11022a = 0;
            this.f11029k = false;
        }
        if (!this.f11024e) {
            try {
                Class<?> cls = Class.forName("android.webkit.WebViewClassic");
                Method method = cls.getMethod("fromWebView", android.webkit.WebView.class);
                method.setAccessible(true);
                Object invoke = method.invoke(null, this.f11026g);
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
                this.f11026g.destroy();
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
            this.f11025f.destroy();
        }
        TbsLog.m11334i("WebView", "X5 GUID = " + QbSdk.m11971b());
    }

    public boolean zoomIn() {
        return !this.f11024e ? this.f11026g.zoomIn() : this.f11025f.zoomIn();
    }

    public boolean zoomOut() {
        return !this.f11024e ? this.f11026g.zoomOut() : this.f11025f.zoomOut();
    }
}
