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
import com.tencent.smtt.export.external.TbsCoreSettings;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebChromeClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebSettingsExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.export.external.extension.proxy.X5ProxyWebViewClientExtension;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.stat.C4696b;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.utils.C4728d;
import com.tencent.smtt.utils.C4752i;
import com.tencent.smtt.utils.C4758n;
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
import p114io.agora.rtc.Constants;

public class WebView extends FrameLayout implements View.OnLongClickListener {
    public static final int GETPVERROR = -1;
    public static int NIGHT_MODE_ALPHA = Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED;
    public static final int NIGHT_MODE_COLOR = -16777216;
    public static final int NORMAL_MODE_ALPHA = 255;
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_TEL = "tel:";

    /* renamed from: c */
    private static final Lock f2359c = new ReentrantLock();

    /* renamed from: d */
    private static OutputStream f2360d = null;

    /* renamed from: j */
    private static Context f2361j = null;

    /* renamed from: l */
    private static C4758n f2362l = null;

    /* renamed from: m */
    private static Method f2363m = null;
    public static boolean mSysWebviewCreated = false;
    public static boolean mWebViewCreated = false;

    /* renamed from: p */
    private static String f2364p = null;

    /* renamed from: v */
    private static Paint f2365v = null;

    /* renamed from: w */
    private static boolean f2366w = true;

    /* renamed from: a */
    int f2367a;

    /* renamed from: b */
    private final String f2368b;

    /* renamed from: e */
    private boolean f2369e;

    /* renamed from: f */
    private IX5WebViewBase f2370f;

    /* renamed from: g */
    private C4640a f2371g;

    /* renamed from: h */
    private WebSettings f2372h;

    /* renamed from: i */
    private Context f2373i;

    /* renamed from: k */
    private boolean f2374k;
    public WebViewCallbackClient mWebViewCallbackClient;

    /* renamed from: n */
    private WebViewClient f2375n;

    /* renamed from: o */
    private WebChromeClient f2376o;

    /* renamed from: q */
    private final int f2377q;

    /* renamed from: r */
    private final int f2378r;

    /* renamed from: s */
    private final int f2379s;

    /* renamed from: t */
    private final String f2380t;

    /* renamed from: u */
    private final String f2381u;

    /* renamed from: x */
    private Object f2382x;

    /* renamed from: y */
    private View.OnLongClickListener f2383y;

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
        private IX5WebViewBase.HitTestResult f2395a;

        /* renamed from: b */
        private WebView.HitTestResult f2396b;

        public HitTestResult() {
            this.f2396b = null;
            this.f2395a = null;
            this.f2396b = null;
        }

        public HitTestResult(WebView.HitTestResult hitTestResult) {
            this.f2396b = null;
            this.f2395a = null;
            this.f2396b = hitTestResult;
        }

        public HitTestResult(IX5WebViewBase.HitTestResult hitTestResult) {
            this.f2396b = null;
            this.f2395a = hitTestResult;
            this.f2396b = null;
        }

        public String getExtra() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f2395a;
            if (hitTestResult != null) {
                return hitTestResult.getExtra();
            }
            WebView.HitTestResult hitTestResult2 = this.f2396b;
            return hitTestResult2 != null ? hitTestResult2.getExtra() : "";
        }

        public int getType() {
            IX5WebViewBase.HitTestResult hitTestResult = this.f2395a;
            if (hitTestResult != null) {
                return hitTestResult.getType();
            }
            WebView.HitTestResult hitTestResult2 = this.f2396b;
            if (hitTestResult2 != null) {
                return hitTestResult2.getType();
            }
            return 0;
        }
    }

    @Deprecated
    public interface PictureListener {
        @Deprecated
        void onNewPicture(WebView webView, Picture picture);
    }

    public class WebViewTransport {

        /* renamed from: b */
        private WebView f2398b;

        public WebViewTransport() {
        }

        public synchronized WebView getWebView() {
            return this.f2398b;
        }

        public synchronized void setWebView(WebView webView) {
            this.f2398b = webView;
        }
    }

    /* access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.WebView$a */
    public class C4640a extends android.webkit.WebView {
        public C4640a(WebView webView, Context context) {
            this(context, null);
        }

        public C4640a(Context context, AttributeSet attributeSet) {
            super(WebView.this.m2456d(context), attributeSet);
            if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
                CookieSyncManager.createInstance(WebView.this.f2373i).startSync();
                try {
                    Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
                    declaredMethod.setAccessible(true);
                    ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new C4661g());
                    WebView.mSysWebviewCreated = true;
                } catch (Exception unused) {
                }
            }
        }

        /* renamed from: a */
        public void mo52207a() {
            super.computeScroll();
        }

        /* renamed from: a */
        public void mo52208a(int i, int i2, int i3, int i4) {
            super.onScrollChanged(i, i2, i3, i4);
        }

        @TargetApi(9)
        /* renamed from: a */
        public void mo52209a(int i, int i2, boolean z, boolean z2) {
            if (Build.VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i, i2, z, z2);
            }
        }

        @TargetApi(9)
        /* renamed from: a */
        public boolean mo52210a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
            if (Build.VERSION.SDK_INT >= 9) {
                return super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z);
            }
            return false;
        }

        /* renamed from: a */
        public boolean mo52211a(MotionEvent motionEvent) {
            return super.onTouchEvent(motionEvent);
        }

        /* renamed from: b */
        public boolean mo52212b(MotionEvent motionEvent) {
            return super.dispatchTouchEvent(motionEvent);
        }

        /* renamed from: c */
        public boolean mo52213c(MotionEvent motionEvent) {
            return super.onInterceptTouchEvent(motionEvent);
        }

        public void computeScroll() {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.computeScroll(this);
            } else {
                super.computeScroll();
            }
        }

        /* access modifiers changed from: protected */
        public void dispatchDraw(Canvas canvas) {
            try {
                super.dispatchDraw(canvas);
                if (!WebView.f2366w && WebView.f2365v != null) {
                    canvas.save();
                    canvas.drawPaint(WebView.f2365v);
                    canvas.restore();
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            return webViewCallbackClient != null ? webViewCallbackClient.dispatchTouchEvent(motionEvent, this) : super.dispatchTouchEvent(motionEvent);
        }

        public WebSettings getSettings() {
            try {
                return super.getSettings();
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }

        public void invalidate() {
            super.invalidate();
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.invalidate();
            }
        }

        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            return webViewCallbackClient != null ? webViewCallbackClient.onInterceptTouchEvent(motionEvent, this) : super.onInterceptTouchEvent(motionEvent);
        }

        @TargetApi(9)
        public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.onOverScrolled(i, i2, z, z2, this);
            } else if (Build.VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i, i2, z, z2);
            }
        }

        /* access modifiers changed from: protected */
        public void onScrollChanged(int i, int i2, int i3, int i4) {
            WebViewCallbackClient webViewCallbackClient = WebView.this.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.onScrollChanged(i, i2, i3, i4, this);
                return;
            }
            super.onScrollChanged(i, i2, i3, i4);
            WebView.this.onScrollChanged(i, i2, i3, i4);
        }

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
        this.f2368b = "WebView";
        this.f2369e = false;
        this.f2372h = null;
        this.f2373i = null;
        this.f2367a = 0;
        this.f2374k = false;
        this.f2375n = null;
        this.f2376o = null;
        this.f2377q = 1;
        this.f2378r = 2;
        this.f2379s = 3;
        this.f2380t = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.f2381u = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.f2382x = null;
        this.f2383y = null;
        mWebViewCreated = true;
        if (!QbSdk.getIsSysWebViewForcedByOuter() || !TbsShareManager.isThirdPartyApp(context)) {
            if (TbsShareManager.isThirdPartyApp(context)) {
                TbsLog.setWriteLogJIT(true);
            } else {
                TbsLog.setWriteLogJIT(false);
            }
            TbsLog.initIfNeed(context);
            if (context != null) {
                if (f2362l == null) {
                    f2362l = C4758n.m3115a(context);
                }
                if (f2362l.f2873a) {
                    TbsLog.m2974e("WebView", "sys WebView: debug.conf force syswebview", true);
                    QbSdk.m2321a(context, "debug.conf force syswebview!");
                }
                m2455c(context);
                this.f2373i = context;
                if (context != null) {
                    f2361j = context.getApplicationContext();
                }
                if (!this.f2369e || QbSdk.f2124a) {
                    this.f2370f = null;
                    if (TbsShareManager.isThirdPartyApp(this.f2373i)) {
                        this.f2371g = new C4640a(context, attributeSet);
                    } else {
                        this.f2371g = new C4640a(this, context);
                    }
                    TbsLog.m2975i("WebView", "SystemWebView Created Success! #2");
                    CookieManager.getInstance().mo51567a(context, true, false);
                    CookieManager.getInstance().mo51566a();
                    this.f2371g.setFocusableInTouchMode(true);
                    addView(this.f2371g, new FrameLayout.LayoutParams(-1, -1));
                    setDownloadListener(null);
                    TbsLog.writeLogToDisk();
                    C4678o.m2635a(context);
                } else {
                    this.f2370f = C4714w.m2839a().mo52497a(true).mo52504a(context);
                    IX5WebViewBase iX5WebViewBase = this.f2370f;
                    if (iX5WebViewBase == null || iX5WebViewBase.getView() == null) {
                        TbsLog.m2974e("WebView", "sys WebView: failed to createTBSWebview", true);
                        this.f2370f = null;
                        this.f2369e = false;
                        QbSdk.m2321a(context, "failed to createTBSWebview!");
                        m2455c(context);
                        if (TbsShareManager.isThirdPartyApp(this.f2373i)) {
                            this.f2371g = new C4640a(context, attributeSet);
                        } else {
                            this.f2371g = new C4640a(this, context);
                        }
                        TbsLog.m2975i("WebView", "SystemWebView Created Success! #1");
                        CookieManager.getInstance().mo51567a(context, true, false);
                        CookieManager.getInstance().mo51566a();
                        this.f2371g.setFocusableInTouchMode(true);
                        addView(this.f2371g, new FrameLayout.LayoutParams(-1, -1));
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
                        C4678o.m2635a(context);
                        return;
                    }
                    TbsLog.m2975i("WebView", "X5 WebView Created Success!!");
                    this.f2370f.getView().setFocusableInTouchMode(true);
                    m2450a(attributeSet);
                    addView(this.f2370f.getView(), new FrameLayout.LayoutParams(-1, -1));
                    this.f2370f.setDownloadListener(new C4654b(this, null, this.f2369e));
                    this.f2370f.getX5WebViewExtension().setWebViewClientExtension(new X5ProxyWebViewClientExtension(C4714w.m2839a().mo52497a(true).mo52549k()) {
                        /* class com.tencent.smtt.sdk.WebView.C46321 */

                        @Override // com.tencent.smtt.export.external.extension.proxy.ProxyWebViewClientExtension, com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension
                        public void invalidate() {
                        }

                        @Override // com.tencent.smtt.export.external.extension.proxy.ProxyWebViewClientExtension, com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension
                        public void onScrollChanged(int i, int i2, int i3, int i4) {
                            super.onScrollChanged(i, i2, i3, i4);
                            WebView.this.onScrollChanged(i3, i4, i, i2);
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
                if ((TbsConfig.APP_QQ.equals(this.f2373i.getApplicationInfo().packageName) || TbsConfig.APP_WX.equals(this.f2373i.getApplicationInfo().packageName)) && C4660f.m2539a(true).mo52311h() && Build.VERSION.SDK_INT >= 11) {
                    setLayerType(1, null);
                }
                if (this.f2370f != null) {
                    TbsLog.writeLogToDisk();
                    if (!TbsShareManager.isThirdPartyApp(context)) {
                        int i2 = TbsDownloadConfig.getInstance(context).mPreferences.getInt(TbsDownloadConfig.TbsConfigKey.KEY_DECOUPLECOREVERSION, 0);
                        if (i2 <= 0 || i2 == C4678o.m2633a().mo52384h(context) || i2 != C4678o.m2633a().mo52385i(context)) {
                            TbsLog.m2975i("WebView", "webview construction #1 deCoupleCoreVersion is " + i2 + " getTbsCoreShareDecoupleCoreVersion is " + C4678o.m2633a().mo52384h(context) + " getTbsCoreInstalledVerInNolock is " + C4678o.m2633a().mo52385i(context));
                        } else {
                            C4678o.m2633a().mo52390n(context);
                        }
                    }
                }
                QbSdk.continueLoadSo(context);
                return;
            }
            throw new IllegalArgumentException("Invalid context argument");
        }
        this.f2373i = context;
        this.f2370f = null;
        this.f2369e = false;
        QbSdk.m2321a(context, "failed to createTBSWebview!");
        this.f2371g = new C4640a(context, attributeSet);
        CookieManager.getInstance().mo51567a(context, true, false);
        CookieSyncManager.createInstance(this.f2373i).startSync();
        try {
            Method declaredMethod = Class.forName("android.webkit.WebViewWorker").getDeclaredMethod("getHandler", new Class[0]);
            declaredMethod.setAccessible(true);
            ((Handler) declaredMethod.invoke(null, new Object[0])).getLooper().getThread().setUncaughtExceptionHandler(new C4661g());
            mSysWebviewCreated = true;
        } catch (Exception unused) {
        }
        CookieManager.getInstance().mo51566a();
        this.f2371g.setFocusableInTouchMode(true);
        addView(this.f2371g, new FrameLayout.LayoutParams(-1, -1));
        TbsLog.m2975i("WebView", "SystemWebView Created Success! #3");
        TbsLog.m2974e("WebView", "sys WebView: IsSysWebViewForcedByOuter = true", true);
        TbsCoreLoadStat.getInstance().mo51751a(context, TbsListener.ErrorCode.INFO_FORCE_SYSTEM_WEBVIEW_OUTER, new Throwable());
    }

    @Deprecated
    public WebView(Context context, AttributeSet attributeSet, int i, boolean z) {
        this(context, attributeSet, i, null, z);
    }

    public WebView(Context context, boolean z) {
        super(context);
        this.f2368b = "WebView";
        this.f2369e = false;
        this.f2372h = null;
        this.f2373i = null;
        this.f2367a = 0;
        this.f2374k = false;
        this.f2375n = null;
        this.f2376o = null;
        this.f2377q = 1;
        this.f2378r = 2;
        this.f2379s = 3;
        this.f2380t = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        this.f2381u = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        this.f2382x = null;
        this.f2383y = null;
    }

    /* renamed from: a */
    private void m2450a(AttributeSet attributeSet) {
        View view;
        if (attributeSet != null) {
            try {
                int attributeCount = attributeSet.getAttributeCount();
                for (int i = 0; i < attributeCount; i++) {
                    if (attributeSet.getAttributeName(i).equalsIgnoreCase("scrollbars")) {
                        int[] intArray = getResources().getIntArray(16842974);
                        int attributeIntValue = attributeSet.getAttributeIntValue(i, -1);
                        if (attributeIntValue == intArray[1]) {
                            this.f2370f.getView().setVerticalScrollBarEnabled(false);
                            view = this.f2370f.getView();
                        } else if (attributeIntValue == intArray[2]) {
                            this.f2370f.getView().setVerticalScrollBarEnabled(false);
                        } else if (attributeIntValue == intArray[3]) {
                            view = this.f2370f.getView();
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
    private boolean m2452a(View view) {
        Object a;
        Context context = this.f2373i;
        if ((context == null || getTbsCoreVersion(context) <= 36200) && (a = C4752i.m3082a(this.f2382x, "onLongClick", new Class[]{View.class}, view)) != null) {
            return ((Boolean) a).booleanValue();
        }
        return false;
    }

    /* renamed from: b */
    private boolean m2454b(Context context) {
        try {
            return context.getPackageName().indexOf(TbsConfig.APP_QQ) >= 0;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    /* renamed from: c */
    private void m2455c(Context context) {
        if (QbSdk.f2132i && TbsShareManager.isThirdPartyApp(context)) {
            TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
        }
        C4714w a = C4714w.m2839a();
        a.mo52498a(context);
        this.f2369e = a.mo52500b();
    }

    /* access modifiers changed from: private */
    /* access modifiers changed from: public */
    /* renamed from: d */
    private Context m2456d(Context context) {
        int i = Build.VERSION.SDK_INT;
        return (i < 21 || i > 22) ? context : context.createConfigurationContext(new Configuration());
    }

    /* renamed from: d */
    static void m2457d() {
        try {
            new Thread(new Runnable() {
                /* class com.tencent.smtt.sdk.WebView.RunnableC46398 */

                public void run() {
                    if (WebView.f2361j == null) {
                        TbsLog.m2971d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--mAppContext == null");
                        return;
                    }
                    C4660f a = C4660f.m2539a(true);
                    if (C4660f.f2475b) {
                        TbsLog.m2971d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--needReboot = true");
                        return;
                    }
                    C4676m a2 = C4676m.m2608a(WebView.f2361j);
                    int c = a2.mo52345c();
                    TbsLog.m2971d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--installStatus = " + c);
                    if (c == 2) {
                        TbsLog.m2971d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--install setTbsNeedReboot true");
                        a.mo52304a(String.valueOf(a2.mo52341b()));
                        a.mo52306b(true);
                        return;
                    }
                    int b = a2.mo52342b("copy_status");
                    TbsLog.m2971d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copyStatus = " + b);
                    if (b == 1) {
                        TbsLog.m2971d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--copy setTbsNeedReboot true");
                        a.mo52304a(String.valueOf(a2.mo52346c("copy_core_ver")));
                        a.mo52306b(true);
                    } else if (C4714w.m2839a().mo52500b()) {
                    } else {
                        if (c == 3 || b == 3) {
                            TbsLog.m2971d("TbsNeedReboot", "WebView.updateNeeeRebootStatus--setTbsNeedReboot true");
                            a.mo52304a(String.valueOf(C4660f.m2542d()));
                            a.mo52306b(true);
                        }
                    }
                }
            }).start();
        } catch (Throwable th) {
            TbsLog.m2973e("webview", "updateRebootStatus excpetion: " + th);
        }
    }

    @Deprecated
    public static void disablePlatformNotifications() {
        if (!C4714w.m2839a().mo52500b()) {
            C4752i.m3083a("android.webkit.WebView", "disablePlatformNotifications");
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:38:0x00d4 A[SYNTHETIC, Splitter:B:38:0x00d4] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00e2 A[SYNTHETIC, Splitter:B:43:0x00e2] */
    /* renamed from: e */
    private int m2458e(Context context) {
        FileLock a;
        Throwable th;
        Exception e;
        StringBuilder sb;
        FileOutputStream b = FileUtil.m2952b(context, true, "tbslock.txt");
        if (b == null || (a = FileUtil.m2937a(context, b)) == null) {
            return -1;
        }
        if (f2359c.tryLock()) {
            FileInputStream fileInputStream = null;
            try {
                File tbsFolderDir = QbSdk.getTbsFolderDir(context);
                File file = new File(tbsFolderDir + File.separator + "core_private", "pv.db");
                if (file.exists()) {
                    Properties properties = new Properties();
                    FileInputStream fileInputStream2 = new FileInputStream(file);
                    try {
                        properties.load(fileInputStream2);
                        fileInputStream2.close();
                        String property = properties.getProperty("PV");
                        if (property == null) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException e2) {
                                e = e2;
                                sb = new StringBuilder();
                            }
                        } else {
                            int parseInt = Integer.parseInt(property);
                            try {
                                fileInputStream2.close();
                            } catch (IOException e3) {
                                TbsLog.m2973e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e3.toString());
                            }
                            f2359c.unlock();
                            FileUtil.m2941a(a, b);
                            return parseInt;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        fileInputStream = fileInputStream2;
                        try {
                            TbsLog.m2973e("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e5) {
                                    e = e5;
                                    sb = new StringBuilder();
                                }
                            }
                            f2359c.unlock();
                            FileUtil.m2941a(a, b);
                            return -1;
                        } catch (Throwable th2) {
                            th = th2;
                            if (fileInputStream != null) {
                                try {
                                    fileInputStream.close();
                                } catch (IOException e6) {
                                    TbsLog.m2973e("getTbsCorePV", "TbsInstaller--getTbsCorePV IOException=" + e6.toString());
                                }
                            }
                            f2359c.unlock();
                            FileUtil.m2941a(a, b);
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        fileInputStream = fileInputStream2;
                        if (fileInputStream != null) {
                        }
                        f2359c.unlock();
                        FileUtil.m2941a(a, b);
                        throw th;
                    }
                }
            } catch (Exception e7) {
                e = e7;
                TbsLog.m2973e("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
                if (fileInputStream != null) {
                }
                f2359c.unlock();
                FileUtil.m2941a(a, b);
                return -1;
            }
            f2359c.unlock();
            FileUtil.m2941a(a, b);
            return -1;
        }
        FileUtil.m2941a(a, b);
        return -1;
        sb.append("TbsInstaller--getTbsCorePV IOException=");
        sb.append(e.toString());
        TbsLog.m2973e("getTbsCorePV", sb.toString());
        f2359c.unlock();
        FileUtil.m2941a(a, b);
        return -1;
    }

    @Deprecated
    public static void enablePlatformNotifications() {
        if (!C4714w.m2839a().mo52500b()) {
            C4752i.m3083a("android.webkit.WebView", "enablePlatformNotifications");
        }
    }

    /* renamed from: f */
    private void m2461f(Context context) {
        try {
            File tbsFolderDir = QbSdk.getTbsFolderDir(context);
            File file = new File(tbsFolderDir + File.separator + "core_private", "pv.db");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            TbsLog.m2975i("getTbsCorePV", "TbsInstaller--getTbsCorePV Exception=" + e.toString());
        }
    }

    @Deprecated
    public static String findAddress(String str) {
        if (!C4714w.m2839a().mo52500b()) {
            return android.webkit.WebView.findAddress(str);
        }
        return null;
    }

    public static String getCrashExtraMessage(Context context) {
        Map<String, Object> map;
        if (context == null) {
            return "";
        }
        String str = "tbs_core_version:" + QbSdk.getTbsVersionForCrash(context) + ";" + "tbs_sdk_version:" + 43967 + ";";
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
        sb.append(C4660f.m2539a(true).mo52308e());
        sb.append("\n");
        sb.append(str);
        if (!TbsShareManager.isThirdPartyApp(context) && (map = QbSdk.f2137n) != null && map.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) && QbSdk.f2137n.containsKey(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY)) {
            sb.append("\n");
            sb.append("weapp_id:" + QbSdk.f2137n.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_ID_KEY) + ";" + TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY + ":" + QbSdk.f2137n.get(TbsCoreSettings.TBS_SETTINGS_WEAPP_NAME_KEY) + ";");
        }
        return sb.length() > 8192 ? sb.substring(sb.length() - 8192) : sb.toString();
    }

    public static PackageInfo getCurrentWebViewPackage() {
        if (C4714w.m2839a().mo52500b() || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            return (PackageInfo) C4752i.m3083a("android.webkit.WebView", "getCurrentWebViewPackage");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Deprecated
    public static synchronized Object getPluginList() {
        synchronized (WebView.class) {
            if (C4714w.m2839a().mo52500b()) {
                return null;
            }
            return C4752i.m3083a("android.webkit.WebView", "getPluginList");
        }
    }

    public static int getTbsCoreVersion(Context context) {
        return QbSdk.getTbsVersion(context);
    }

    public static boolean getTbsNeedReboot() {
        m2457d();
        return C4660f.m2539a(true).mo52309f();
    }

    public static int getTbsSDKVersion(Context context) {
        return 43967;
    }

    /* renamed from: h */
    private long m2463h() {
        long j;
        synchronized (QbSdk.f2131h) {
            if (QbSdk.f2128e) {
                QbSdk.f2130g += System.currentTimeMillis() - QbSdk.f2129f;
                TbsLog.m2971d("sdkreport", "pv report, WebView.getWifiConnectedTime QbSdk.sWifiConnectedTime=" + QbSdk.f2130g);
            }
            j = QbSdk.f2130g / 1000;
            QbSdk.f2130g = 0;
            QbSdk.f2129f = System.currentTimeMillis();
        }
        return j;
    }

    public static void setDataDirectorySuffix(String str) {
        if (Build.VERSION.SDK_INT >= 28) {
            try {
                C4752i.m3080a(Class.forName("android.webkit.WebView"), "setDataDirectorySuffix", (Class<?>[]) new Class[]{String.class}, str);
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
            if (z != f2366w) {
                f2366w = z;
                if (f2365v == null) {
                    f2365v = new Paint();
                    f2365v.setColor(-16777216);
                }
                if (!z) {
                    if (f2365v.getAlpha() != NIGHT_MODE_ALPHA) {
                        paint = f2365v;
                        i = NIGHT_MODE_ALPHA;
                    }
                }
                i = 255;
                if (f2365v.getAlpha() != 255) {
                    paint = f2365v;
                }
                paint.setAlpha(i);
            }
        }
    }

    public static void setWebContentsDebuggingEnabled(boolean z) {
        C4714w a = C4714w.m2839a();
        if (a != null && a.mo52500b()) {
            a.mo52501c().mo52513a(z);
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                f2363m = Class.forName("android.webkit.WebView").getDeclaredMethod("setWebContentsDebuggingEnabled", Boolean.TYPE);
                if (f2363m != null) {
                    f2363m.setAccessible(true);
                    f2363m.invoke(null, Boolean.valueOf(z));
                }
            } catch (Exception e) {
                TbsLog.m2973e("QbSdk", "Exception:" + e.getStackTrace());
                e.printStackTrace();
            }
        }
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public void mo52048a() {
        String str;
        String str2;
        String str3;
        boolean z;
        Bundle sdkQBStatisticsInfo;
        if (!this.f2374k && this.f2367a != 0) {
            this.f2374k = true;
            if (!this.f2369e || (sdkQBStatisticsInfo = this.f2370f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                str3 = "";
                str2 = str3;
                str = str2;
            } else {
                String string = sdkQBStatisticsInfo.getString("guid");
                String string2 = sdkQBStatisticsInfo.getString("qua2");
                str = sdkQBStatisticsInfo.getString("lc");
                str3 = string;
                str2 = string2;
            }
            if (TbsConfig.APP_QZONE.equals(this.f2373i.getApplicationInfo().packageName)) {
                int e = m2458e(this.f2373i);
                if (e == -1) {
                    e = this.f2367a;
                }
                this.f2367a = e;
                m2461f(this.f2373i);
            }
            try {
                z = this.f2370f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.m2980w("tbsOnDetachedFromWindow", "exception: " + th);
                z = false;
            }
            C4696b.m2755a(this.f2373i, str3, str2, str, this.f2367a, this.f2369e, m2463h(), z);
            this.f2367a = 0;
            this.f2374k = false;
        }
        super.onDetachedFromWindow();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52049a(Context context) {
        String str;
        int e = m2458e(context);
        if (e != -1) {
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
            f2360d = new FileOutputStream(file, false);
            f2360d.write(str.getBytes());
            if (f2360d != null) {
                f2360d.flush();
            }
        } catch (Throwable unused) {
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52050a(android.webkit.WebView webView) {
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo52051a(IX5WebViewBase iX5WebViewBase) {
        this.f2370f = iX5WebViewBase;
    }

    public void addJavascriptInterface(Object obj, String str) {
        if (!this.f2369e) {
            this.f2371g.addJavascriptInterface(obj, str);
        } else {
            this.f2370f.addJavascriptInterface(obj, str);
        }
    }

    public void addView(View view) {
        if (!this.f2369e) {
            this.f2371g.addView(view);
            return;
        }
        View view2 = this.f2370f.getView();
        try {
            Method a = C4752i.m3084a(view2, "addView", View.class);
            a.setAccessible(true);
            a.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public android.webkit.WebView mo52054b() {
        if (!this.f2369e) {
            return this.f2371g;
        }
        return null;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public IX5WebViewBase mo52055c() {
        return this.f2370f;
    }

    public boolean canGoBack() {
        return !this.f2369e ? this.f2371g.canGoBack() : this.f2370f.canGoBack();
    }

    public boolean canGoBackOrForward(int i) {
        return !this.f2369e ? this.f2371g.canGoBackOrForward(i) : this.f2370f.canGoBackOrForward(i);
    }

    public boolean canGoForward() {
        return !this.f2369e ? this.f2371g.canGoForward() : this.f2370f.canGoForward();
    }

    @Deprecated
    public boolean canZoomIn() {
        Object a;
        if (this.f2369e) {
            return this.f2370f.canZoomIn();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C4752i.m3081a(this.f2371g, "canZoomIn")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @Deprecated
    public boolean canZoomOut() {
        Object a;
        if (this.f2369e) {
            return this.f2370f.canZoomOut();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C4752i.m3081a(this.f2371g, "canZoomOut")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    @Deprecated
    public Picture capturePicture() {
        if (this.f2369e) {
            return this.f2370f.capturePicture();
        }
        Object a = C4752i.m3081a(this.f2371g, "capturePicture");
        if (a == null) {
            return null;
        }
        return (Picture) a;
    }

    public void clearCache(boolean z) {
        if (!this.f2369e) {
            this.f2371g.clearCache(z);
        } else {
            this.f2370f.clearCache(z);
        }
    }

    public void clearFormData() {
        if (!this.f2369e) {
            this.f2371g.clearFormData();
        } else {
            this.f2370f.clearFormData();
        }
    }

    public void clearHistory() {
        if (!this.f2369e) {
            this.f2371g.clearHistory();
        } else {
            this.f2370f.clearHistory();
        }
    }

    @TargetApi(3)
    public void clearMatches() {
        if (!this.f2369e) {
            this.f2371g.clearMatches();
        } else {
            this.f2370f.clearMatches();
        }
    }

    public void clearSslPreferences() {
        if (!this.f2369e) {
            this.f2371g.clearSslPreferences();
        } else {
            this.f2370f.clearSslPreferences();
        }
    }

    @Deprecated
    public void clearView() {
        if (!this.f2369e) {
            C4752i.m3081a(this.f2371g, "clearView");
        } else {
            this.f2370f.clearView();
        }
    }

    public int computeHorizontalScrollExtent() {
        try {
            if (this.f2369e) {
                Method a = C4752i.m3084a(this.f2370f.getView(), "computeHorizontalScrollExtent", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f2370f.getView(), new Object[0])).intValue();
            }
            Method a2 = C4752i.m3084a(this.f2371g, "computeHorizontalScrollExtent", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f2371g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int computeHorizontalScrollOffset() {
        try {
            if (this.f2369e) {
                Method a = C4752i.m3084a(this.f2370f.getView(), "computeHorizontalScrollOffset", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f2370f.getView(), new Object[0])).intValue();
            }
            Method a2 = C4752i.m3084a(this.f2371g, "computeHorizontalScrollOffset", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f2371g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int computeHorizontalScrollRange() {
        try {
            if (this.f2369e) {
                return ((Integer) C4752i.m3082a(this.f2370f.getView(), "computeHorizontalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a = C4752i.m3084a(this.f2371g, "computeHorizontalScrollRange", new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.f2371g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public void computeScroll() {
        if (!this.f2369e) {
            this.f2371g.computeScroll();
        } else {
            this.f2370f.computeScroll();
        }
    }

    public int computeVerticalScrollExtent() {
        try {
            if (this.f2369e) {
                Method a = C4752i.m3084a(this.f2370f.getView(), "computeVerticalScrollExtent", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f2370f.getView(), new Object[0])).intValue();
            }
            Method a2 = C4752i.m3084a(this.f2371g, "computeVerticalScrollExtent", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f2371g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int computeVerticalScrollOffset() {
        try {
            if (this.f2369e) {
                Method a = C4752i.m3084a(this.f2370f.getView(), "computeVerticalScrollOffset", new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f2370f.getView(), new Object[0])).intValue();
            }
            Method a2 = C4752i.m3084a(this.f2371g, "computeVerticalScrollOffset", new Class[0]);
            a2.setAccessible(true);
            return ((Integer) a2.invoke(this.f2371g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int computeVerticalScrollRange() {
        try {
            if (this.f2369e) {
                return ((Integer) C4752i.m3082a(this.f2370f.getView(), "computeVerticalScrollRange", new Class[0], new Object[0])).intValue();
            }
            Method a = C4752i.m3084a(this.f2371g, "computeVerticalScrollRange", new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.f2371g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public WebBackForwardList copyBackForwardList() {
        return this.f2369e ? WebBackForwardList.m2442a(this.f2370f.copyBackForwardList()) : WebBackForwardList.m2441a(this.f2371g.copyBackForwardList());
    }

    public Object createPrintDocumentAdapter(String str) {
        if (this.f2369e) {
            try {
                return this.f2370f.createPrintDocumentAdapter(str);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        } else if (Build.VERSION.SDK_INT < 21) {
            return null;
        } else {
            return C4752i.m3082a(this.f2371g, "createPrintDocumentAdapter", new Class[]{String.class}, str);
        }
    }

    public void customDiskCachePathEnabled(boolean z, String str) {
        if (this.f2369e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("enabled", z);
            bundle.putString("path", str);
            getX5WebViewExtension().invokeMiscMethod("customDiskCachePathEnabled", bundle);
        }
    }

    public void destroy() {
        try {
            if ("com.xunmeng.pinduoduo".equals(this.f2373i.getApplicationInfo().packageName)) {
                new Thread("WebviewDestroy") {
                    /* class com.tencent.smtt.sdk.WebView.C46332 */

                    public void run() {
                        WebView.this.tbsWebviewDestroy(false);
                    }
                }.start();
                if (this.f2369e) {
                    this.f2370f.destroy();
                } else {
                    this.f2371g.destroy();
                }
            } else {
                tbsWebviewDestroy(true);
            }
        } catch (Throwable unused) {
            tbsWebviewDestroy(true);
        }
    }

    public void documentHasImages(Message message) {
        if (!this.f2369e) {
            this.f2371g.documentHasImages(message);
        } else {
            this.f2370f.documentHasImages(message);
        }
    }

    public void dumpViewHierarchyWithProperties(BufferedWriter bufferedWriter, int i) {
        if (!this.f2369e) {
            C4752i.m3082a(this.f2371g, "dumpViewHierarchyWithProperties", new Class[]{BufferedWriter.class, Integer.TYPE}, bufferedWriter, Integer.valueOf(i));
            return;
        }
        this.f2370f.dumpViewHierarchyWithProperties(bufferedWriter, i);
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        if (this.f2369e) {
            try {
                Method a = C4752i.m3084a(this.f2370f.getView(), "evaluateJavascript", String.class, ValueCallback.class);
                a.setAccessible(true);
                a.invoke(this.f2370f.getView(), str, valueCallback);
            } catch (Exception e) {
                e.printStackTrace();
                loadUrl(str);
            }
        } else if (Build.VERSION.SDK_INT >= 19) {
            try {
                Method declaredMethod = Class.forName("android.webkit.WebView").getDeclaredMethod("evaluateJavascript", String.class, ValueCallback.class);
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(this.f2371g, str, valueCallback);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Deprecated
    public int findAll(String str) {
        if (this.f2369e) {
            return this.f2370f.findAll(str);
        }
        Object a = C4752i.m3082a(this.f2371g, "findAll", new Class[]{String.class}, str);
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    @TargetApi(16)
    public void findAllAsync(String str) {
        if (this.f2369e) {
            this.f2370f.findAllAsync(str);
        } else if (Build.VERSION.SDK_INT >= 16) {
            C4752i.m3082a(this.f2371g, "findAllAsync", new Class[]{String.class}, str);
        }
    }

    public View findHierarchyView(String str, int i) {
        if (this.f2369e) {
            return this.f2370f.findHierarchyView(str, i);
        }
        return (View) C4752i.m3082a(this.f2371g, "findHierarchyView", new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i));
    }

    @TargetApi(3)
    public void findNext(boolean z) {
        if (!this.f2369e) {
            this.f2371g.findNext(z);
        } else {
            this.f2370f.findNext(z);
        }
    }

    public void flingScroll(int i, int i2) {
        if (!this.f2369e) {
            this.f2371g.flingScroll(i, i2);
        } else {
            this.f2370f.flingScroll(i, i2);
        }
    }

    @Deprecated
    public void freeMemory() {
        if (!this.f2369e) {
            C4752i.m3081a(this.f2371g, "freeMemory");
        } else {
            this.f2370f.freeMemory();
        }
    }

    public SslCertificate getCertificate() {
        return !this.f2369e ? this.f2371g.getCertificate() : this.f2370f.getCertificate();
    }

    public int getContentHeight() {
        return !this.f2369e ? this.f2371g.getContentHeight() : this.f2370f.getContentHeight();
    }

    public int getContentWidth() {
        if (this.f2369e) {
            return this.f2370f.getContentWidth();
        }
        Object a = C4752i.m3081a(this.f2371g, "getContentWidth");
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    public Bitmap getFavicon() {
        return !this.f2369e ? this.f2371g.getFavicon() : this.f2370f.getFavicon();
    }

    public HitTestResult getHitTestResult() {
        return !this.f2369e ? new HitTestResult(this.f2371g.getHitTestResult()) : new HitTestResult(this.f2370f.getHitTestResult());
    }

    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        return !this.f2369e ? this.f2371g.getHttpAuthUsernamePassword(str, str2) : this.f2370f.getHttpAuthUsernamePassword(str, str2);
    }

    @TargetApi(3)
    public String getOriginalUrl() {
        return !this.f2369e ? this.f2371g.getOriginalUrl() : this.f2370f.getOriginalUrl();
    }

    public int getProgress() {
        return !this.f2369e ? this.f2371g.getProgress() : this.f2370f.getProgress();
    }

    public boolean getRendererPriorityWaivedWhenNotVisible() {
        try {
            if (this.f2369e || Build.VERSION.SDK_INT < 26) {
                return false;
            }
            Object a = C4752i.m3081a(this.f2371g, "getRendererPriorityWaivedWhenNotVisible");
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getRendererRequestedPriority() {
        try {
            if (this.f2369e || Build.VERSION.SDK_INT < 26) {
                return 0;
            }
            Object a = C4752i.m3081a(this.f2371g, "getRendererRequestedPriority");
            if (a == null) {
                return 0;
            }
            return ((Integer) a).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Deprecated
    public float getScale() {
        if (this.f2369e) {
            return this.f2370f.getScale();
        }
        Object a = C4752i.m3081a(this.f2371g, "getScale");
        if (a == null) {
            return 0.0f;
        }
        return ((Float) a).floatValue();
    }

    public int getScrollBarDefaultDelayBeforeFade() {
        if (getView() == null) {
            return 0;
        }
        return getView().getScrollBarDefaultDelayBeforeFade();
    }

    public int getScrollBarFadeDuration() {
        if (getView() == null) {
            return 0;
        }
        return getView().getScrollBarFadeDuration();
    }

    public int getScrollBarSize() {
        if (getView() == null) {
            return 0;
        }
        return getView().getScrollBarSize();
    }

    public int getScrollBarStyle() {
        if (getView() == null) {
            return 0;
        }
        return getView().getScrollBarStyle();
    }

    public WebSettings getSettings() {
        WebSettings webSettings = this.f2372h;
        if (webSettings != null) {
            return webSettings;
        }
        WebSettings webSettings2 = this.f2369e ? new WebSettings(this.f2370f.getSettings()) : new WebSettings(this.f2371g.getSettings());
        this.f2372h = webSettings2;
        return webSettings2;
    }

    public IX5WebSettingsExtension getSettingsExtension() {
        if (!this.f2369e) {
            return null;
        }
        return this.f2370f.getX5WebViewExtension().getSettingsExtension();
    }

    public int getSysNightModeAlpha() {
        return NIGHT_MODE_ALPHA;
    }

    public String getTitle() {
        return !this.f2369e ? this.f2371g.getTitle() : this.f2370f.getTitle();
    }

    public String getUrl() {
        return !this.f2369e ? this.f2371g.getUrl() : this.f2370f.getUrl();
    }

    public View getView() {
        return !this.f2369e ? this.f2371g : this.f2370f.getView();
    }

    public int getVisibleTitleHeight() {
        if (this.f2369e) {
            return this.f2370f.getVisibleTitleHeight();
        }
        Object a = C4752i.m3081a(this.f2371g, "getVisibleTitleHeight");
        if (a == null) {
            return 0;
        }
        return ((Integer) a).intValue();
    }

    public WebChromeClient getWebChromeClient() {
        return this.f2376o;
    }

    public IX5WebChromeClientExtension getWebChromeClientExtension() {
        if (!this.f2369e) {
            return null;
        }
        return this.f2370f.getX5WebViewExtension().getWebChromeClientExtension();
    }

    public int getWebScrollX() {
        return this.f2369e ? this.f2370f.getView().getScrollX() : this.f2371g.getScrollX();
    }

    public int getWebScrollY() {
        return this.f2369e ? this.f2370f.getView().getScrollY() : this.f2371g.getScrollY();
    }

    public WebViewClient getWebViewClient() {
        return this.f2375n;
    }

    public IX5WebViewClientExtension getWebViewClientExtension() {
        if (!this.f2369e) {
            return null;
        }
        return this.f2370f.getX5WebViewExtension().getWebViewClientExtension();
    }

    public IX5WebViewBase.HitTestResult getX5HitTestResult() {
        if (!this.f2369e) {
            return null;
        }
        return this.f2370f.getHitTestResult();
    }

    public IX5WebViewExtension getX5WebViewExtension() {
        if (!this.f2369e) {
            return null;
        }
        return this.f2370f.getX5WebViewExtension();
    }

    @Deprecated
    public View getZoomControls() {
        return !this.f2369e ? (View) C4752i.m3081a(this.f2371g, "getZoomControls") : this.f2370f.getZoomControls();
    }

    public void goBack() {
        if (!this.f2369e) {
            this.f2371g.goBack();
        } else {
            this.f2370f.goBack();
        }
    }

    public void goBackOrForward(int i) {
        if (!this.f2369e) {
            this.f2371g.goBackOrForward(i);
        } else {
            this.f2370f.goBackOrForward(i);
        }
    }

    public void goForward() {
        if (!this.f2369e) {
            this.f2371g.goForward();
        } else {
            this.f2370f.goForward();
        }
    }

    public void invokeZoomPicker() {
        if (!this.f2369e) {
            this.f2371g.invokeZoomPicker();
        } else {
            this.f2370f.invokeZoomPicker();
        }
    }

    public boolean isDayMode() {
        return f2366w;
    }

    public boolean isPrivateBrowsingEnabled() {
        Object a;
        if (this.f2369e) {
            return this.f2370f.isPrivateBrowsingEnable();
        }
        if (Build.VERSION.SDK_INT < 11 || (a = C4752i.m3081a(this.f2371g, "isPrivateBrowsingEnabled")) == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public void loadData(String str, String str2, String str3) {
        if (!this.f2369e) {
            this.f2371g.loadData(str, str2, str3);
        } else {
            this.f2370f.loadData(str, str2, str3);
        }
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (!this.f2369e) {
            this.f2371g.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            this.f2370f.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    public void loadUrl(String str) {
        if (str != null && !showDebugView(str)) {
            if (!this.f2369e) {
                this.f2371g.loadUrl(str);
            } else {
                this.f2370f.loadUrl(str);
            }
        }
    }

    @TargetApi(8)
    public void loadUrl(String str, Map<String, String> map) {
        if (str != null && !showDebugView(str)) {
            if (this.f2369e) {
                this.f2370f.loadUrl(str, map);
            } else if (Build.VERSION.SDK_INT >= 8) {
                this.f2371g.loadUrl(str, map);
            }
        }
    }

    /* access modifiers changed from: protected */
    public void onDetachedFromWindow() {
        try {
            if ("com.xunmeng.pinduoduo".equals(this.f2373i.getApplicationInfo().packageName)) {
                new Thread("onDetachedFromWindow") {
                    /* class com.tencent.smtt.sdk.WebView.C46387 */

                    public void run() {
                        try {
                            WebView.this.mo52048a();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }.start();
            } else {
                mo52048a();
            }
        } catch (Throwable unused) {
            mo52048a();
        }
    }

    public boolean onLongClick(View view) {
        View.OnLongClickListener onLongClickListener = this.f2383y;
        if (onLongClickListener == null) {
            return m2452a(view);
        }
        if (!onLongClickListener.onLongClick(view)) {
            return m2452a(view);
        }
        return true;
    }

    public void onPause() {
        if (!this.f2369e) {
            C4752i.m3081a(this.f2371g, "onPause");
        } else {
            this.f2370f.onPause();
        }
    }

    public void onResume() {
        if (!this.f2369e) {
            C4752i.m3081a(this.f2371g, "onResume");
        } else {
            this.f2370f.onResume();
        }
    }

    /* access modifiers changed from: protected */
    @TargetApi(11)
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (Build.VERSION.SDK_INT >= 21 && m2454b(this.f2373i) && isHardwareAccelerated() && i > 0 && i2 > 0) {
            getLayerType();
        }
    }

    /* access modifiers changed from: protected */
    public void onVisibilityChanged(View view, int i) {
        String str;
        String str2;
        String str3;
        boolean z;
        Bundle sdkQBStatisticsInfo;
        Context context = this.f2373i;
        if (context == null) {
            super.onVisibilityChanged(view, i);
            return;
        }
        if (f2364p == null) {
            f2364p = context.getApplicationInfo().packageName;
        }
        String str4 = f2364p;
        if (str4 == null || (!str4.equals(TbsConfig.APP_WX) && !f2364p.equals(TbsConfig.APP_QQ))) {
            if (!(i == 0 || this.f2374k || this.f2367a == 0)) {
                this.f2374k = true;
                if (!this.f2369e || (sdkQBStatisticsInfo = this.f2370f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                    str3 = "";
                    str2 = str3;
                    str = str2;
                } else {
                    String string = sdkQBStatisticsInfo.getString("guid");
                    String string2 = sdkQBStatisticsInfo.getString("qua2");
                    str = sdkQBStatisticsInfo.getString("lc");
                    str3 = string;
                    str2 = string2;
                }
                if (TbsConfig.APP_QZONE.equals(this.f2373i.getApplicationInfo().packageName)) {
                    int e = m2458e(this.f2373i);
                    if (e == -1) {
                        e = this.f2367a;
                    }
                    this.f2367a = e;
                    m2461f(this.f2373i);
                }
                try {
                    z = this.f2370f.getX5WebViewExtension().isX5CoreSandboxMode();
                } catch (Throwable th) {
                    TbsLog.m2980w("onVisibilityChanged", "exception: " + th);
                    z = false;
                }
                C4696b.m2755a(this.f2373i, str3, str2, str, this.f2367a, this.f2369e, m2463h(), z);
                this.f2367a = 0;
                this.f2374k = false;
            }
            super.onVisibilityChanged(view, i);
            return;
        }
        super.onVisibilityChanged(view, i);
    }

    public boolean overlayHorizontalScrollbar() {
        return !this.f2369e ? this.f2371g.overlayHorizontalScrollbar() : this.f2370f.overlayHorizontalScrollbar();
    }

    public boolean overlayVerticalScrollbar() {
        return this.f2369e ? this.f2370f.overlayVerticalScrollbar() : this.f2371g.overlayVerticalScrollbar();
    }

    public boolean pageDown(boolean z) {
        return !this.f2369e ? this.f2371g.pageDown(z) : this.f2370f.pageDown(z, -1);
    }

    public boolean pageUp(boolean z) {
        return !this.f2369e ? this.f2371g.pageUp(z) : this.f2370f.pageUp(z, -1);
    }

    public void pauseTimers() {
        if (!this.f2369e) {
            this.f2371g.pauseTimers();
        } else {
            this.f2370f.pauseTimers();
        }
    }

    @TargetApi(5)
    public void postUrl(String str, byte[] bArr) {
        if (!this.f2369e) {
            this.f2371g.postUrl(str, bArr);
        } else {
            this.f2370f.postUrl(str, bArr);
        }
    }

    @Deprecated
    public void refreshPlugins(boolean z) {
        if (!this.f2369e) {
            C4752i.m3082a(this.f2371g, "refreshPlugins", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            return;
        }
        this.f2370f.refreshPlugins(z);
    }

    public void reload() {
        if (!this.f2369e) {
            this.f2371g.reload();
        } else {
            this.f2370f.reload();
        }
    }

    @TargetApi(11)
    public void removeJavascriptInterface(String str) {
        if (this.f2369e) {
            this.f2370f.removeJavascriptInterface(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C4752i.m3082a(this.f2371g, "removeJavascriptInterface", new Class[]{String.class}, str);
        }
    }

    public void removeView(View view) {
        if (!this.f2369e) {
            this.f2371g.removeView(view);
            return;
        }
        View view2 = this.f2370f.getView();
        try {
            Method a = C4752i.m3084a(view2, "removeView", View.class);
            a.setAccessible(true);
            a.invoke(view2, view);
        } catch (Throwable unused) {
        }
    }

    public JSONObject reportInitPerformance(long j, int i, long j2, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("IS_X5", this.f2369e);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        if (this.f2369e) {
            View view2 = this.f2370f.getView();
            if (!(view2 instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view2;
            if (view == this) {
                view = view2;
            }
            return viewGroup.requestChildRectangleOnScreen(view, rect, z);
        }
        C4640a aVar = this.f2371g;
        if (view == this) {
            view = aVar;
        }
        return aVar.requestChildRectangleOnScreen(view, rect, z);
    }

    public void requestFocusNodeHref(Message message) {
        if (!this.f2369e) {
            this.f2371g.requestFocusNodeHref(message);
        } else {
            this.f2370f.requestFocusNodeHref(message);
        }
    }

    public void requestImageRef(Message message) {
        if (!this.f2369e) {
            this.f2371g.requestImageRef(message);
        } else {
            this.f2370f.requestImageRef(message);
        }
    }

    @Deprecated
    public boolean restorePicture(Bundle bundle, File file) {
        if (this.f2369e) {
            return this.f2370f.restorePicture(bundle, file);
        }
        Object a = C4752i.m3082a(this.f2371g, "restorePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public WebBackForwardList restoreState(Bundle bundle) {
        return !this.f2369e ? WebBackForwardList.m2441a(this.f2371g.restoreState(bundle)) : WebBackForwardList.m2442a(this.f2370f.restoreState(bundle));
    }

    public void resumeTimers() {
        if (!this.f2369e) {
            this.f2371g.resumeTimers();
        } else {
            this.f2370f.resumeTimers();
        }
    }

    @Deprecated
    public void savePassword(String str, String str2, String str3) {
        if (!this.f2369e) {
            C4752i.m3082a(this.f2371g, "savePassword", new Class[]{String.class, String.class, String.class}, str, str2, str3);
            return;
        }
        this.f2370f.savePassword(str, str2, str3);
    }

    @Deprecated
    public boolean savePicture(Bundle bundle, File file) {
        if (this.f2369e) {
            return this.f2370f.savePicture(bundle, file);
        }
        Object a = C4752i.m3082a(this.f2371g, "savePicture", new Class[]{Bundle.class, File.class}, bundle, file);
        if (a == null) {
            return false;
        }
        return ((Boolean) a).booleanValue();
    }

    public WebBackForwardList saveState(Bundle bundle) {
        return !this.f2369e ? WebBackForwardList.m2441a(this.f2371g.saveState(bundle)) : WebBackForwardList.m2442a(this.f2370f.saveState(bundle));
    }

    @TargetApi(11)
    public void saveWebArchive(String str) {
        if (this.f2369e) {
            this.f2370f.saveWebArchive(str);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C4752i.m3082a(this.f2371g, "saveWebArchive", new Class[]{String.class}, str);
        }
    }

    @TargetApi(11)
    public void saveWebArchive(String str, boolean z, ValueCallback<String> valueCallback) {
        if (this.f2369e) {
            this.f2370f.saveWebArchive(str, z, valueCallback);
        } else if (Build.VERSION.SDK_INT >= 11) {
            C4752i.m3082a(this.f2371g, "saveWebArchive", new Class[]{String.class, Boolean.TYPE, ValueCallback.class}, str, Boolean.valueOf(z), valueCallback);
        }
    }

    public void setARModeEnable(boolean z) {
        try {
            if (this.f2369e) {
                getSettingsExtension().setARModeEnable(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setBackgroundColor(int i) {
        if (!this.f2369e) {
            this.f2371g.setBackgroundColor(i);
        } else {
            this.f2370f.setBackgroundColor(i);
        }
        super.setBackgroundColor(i);
    }

    @Deprecated
    public void setCertificate(SslCertificate sslCertificate) {
        if (!this.f2369e) {
            this.f2371g.setCertificate(sslCertificate);
        } else {
            this.f2370f.setCertificate(sslCertificate);
        }
    }

    public void setDayOrNight(boolean z) {
        try {
            if (this.f2369e) {
                getSettingsExtension().setDayOrNight(z);
            }
            setSysDayOrNight(z);
            getView().postInvalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setDownloadListener(final DownloadListener downloadListener) {
        boolean z = this.f2369e;
        if (!z) {
            this.f2371g.setDownloadListener(new DownloadListener() {
                /* class com.tencent.smtt.sdk.WebView.C46354 */

                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    DownloadListener downloadListener = downloadListener;
                    if (downloadListener == null) {
                        ApplicationInfo applicationInfo = WebView.this.f2373i == null ? null : WebView.this.f2373i.getApplicationInfo();
                        if (applicationInfo == null || !TbsConfig.APP_WX.equals(applicationInfo.packageName)) {
                            MttLoader.loadUrl(WebView.this.f2373i, str, null, null);
                            return;
                        }
                        return;
                    }
                    downloadListener.onDownloadStart(str, str2, str3, str4, j);
                }
            });
        } else {
            this.f2370f.setDownloadListener(new C4654b(this, downloadListener, z));
        }
    }

    @TargetApi(16)
    public void setFindListener(final IX5WebViewBase.FindListener findListener) {
        if (this.f2369e) {
            this.f2370f.setFindListener(findListener);
        } else if (Build.VERSION.SDK_INT >= 16) {
            this.f2371g.setFindListener(new WebView.FindListener() {
                /* class com.tencent.smtt.sdk.WebView.C46343 */

                public void onFindResultReceived(int i, int i2, boolean z) {
                    findListener.onFindResultReceived(i, i2, z);
                }
            });
        }
    }

    public void setHorizontalScrollbarOverlay(boolean z) {
        if (!this.f2369e) {
            this.f2371g.setHorizontalScrollbarOverlay(z);
        } else {
            this.f2370f.setHorizontalScrollbarOverlay(z);
        }
    }

    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        if (!this.f2369e) {
            this.f2371g.setHttpAuthUsernamePassword(str, str2, str3, str4);
        } else {
            this.f2370f.setHttpAuthUsernamePassword(str, str2, str3, str4);
        }
    }

    public void setInitialScale(int i) {
        if (!this.f2369e) {
            this.f2371g.setInitialScale(i);
        } else {
            this.f2370f.setInitialScale(i);
        }
    }

    @Deprecated
    public void setMapTrackballToArrowKeys(boolean z) {
        if (!this.f2369e) {
            C4752i.m3082a(this.f2371g, "setMapTrackballToArrowKeys", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
            return;
        }
        this.f2370f.setMapTrackballToArrowKeys(z);
    }

    public void setNetworkAvailable(boolean z) {
        if (this.f2369e) {
            this.f2370f.setNetworkAvailable(z);
        } else if (Build.VERSION.SDK_INT >= 3) {
            this.f2371g.setNetworkAvailable(z);
        }
    }

    public void setOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        if (!this.f2369e) {
            this.f2371g.setOnLongClickListener(onLongClickListener);
            return;
        }
        View view = this.f2370f.getView();
        try {
            if (this.f2382x == null) {
                Method a = C4752i.m3084a(view, "getListenerInfo", new Class[0]);
                a.setAccessible(true);
                Object invoke = a.invoke(view, null);
                Field declaredField = invoke.getClass().getDeclaredField("mOnLongClickListener");
                declaredField.setAccessible(true);
                this.f2382x = declaredField.get(invoke);
            }
            this.f2383y = onLongClickListener;
            getView().setOnLongClickListener(this);
        } catch (Throwable unused) {
        }
    }

    public void setOnTouchListener(View.OnTouchListener onTouchListener) {
        getView().setOnTouchListener(onTouchListener);
    }

    @Deprecated
    public void setPictureListener(final PictureListener pictureListener) {
        if (!this.f2369e) {
            if (pictureListener == null) {
                this.f2371g.setPictureListener(null);
            } else {
                this.f2371g.setPictureListener(new WebView.PictureListener() {
                    /* class com.tencent.smtt.sdk.WebView.C46365 */

                    public void onNewPicture(android.webkit.WebView webView, Picture picture) {
                        WebView.this.mo52050a(webView);
                        pictureListener.onNewPicture(WebView.this, picture);
                    }
                });
            }
        } else if (pictureListener == null) {
            this.f2370f.setPictureListener(null);
        } else {
            this.f2370f.setPictureListener(new IX5WebViewBase.PictureListener() {
                /* class com.tencent.smtt.sdk.WebView.C46376 */

                @Override // com.tencent.smtt.export.external.interfaces.IX5WebViewBase.PictureListener
                public void onNewPicture(IX5WebViewBase iX5WebViewBase, Picture picture, boolean z) {
                    WebView.this.mo52051a(iX5WebViewBase);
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
            if (!this.f2369e && Build.VERSION.SDK_INT >= 26) {
                C4752i.m3082a(this.f2371g, "setRendererPriorityPolicy", new Class[]{Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Boolean.valueOf(z));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setScrollBarStyle(int i) {
        if (this.f2369e) {
            this.f2370f.getView().setScrollBarStyle(i);
        } else {
            this.f2371g.setScrollBarStyle(i);
        }
    }

    public void setSysNightModeAlpha(int i) {
        NIGHT_MODE_ALPHA = i;
    }

    public void setVerticalScrollbarOverlay(boolean z) {
        if (!this.f2369e) {
            this.f2371g.setVerticalScrollbarOverlay(z);
        } else {
            this.f2370f.setVerticalScrollbarOverlay(z);
        }
    }

    public boolean setVideoFullScreen(Context context, boolean z) {
        if (!context.getApplicationInfo().processName.contains("com.tencent.android.qqdownloader") || this.f2370f == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        if (z) {
            bundle.putInt("DefaultVideoScreen", 2);
        } else {
            bundle.putInt("DefaultVideoScreen", 1);
        }
        this.f2370f.getX5WebViewExtension().invokeMiscMethod("setVideoParams", bundle);
        return true;
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        if (getView() != null) {
            getView().setVisibility(i);
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        SystemWebChromeClient systemWebChromeClient = null;
        C4662h hVar = null;
        if (this.f2369e) {
            IX5WebViewBase iX5WebViewBase = this.f2370f;
            if (webChromeClient != null) {
                hVar = new C4662h(C4714w.m2839a().mo52497a(true).mo52544i(), this, webChromeClient);
            }
            iX5WebViewBase.setWebChromeClient(hVar);
        } else {
            C4640a aVar = this.f2371g;
            if (webChromeClient != null) {
                systemWebChromeClient = new SystemWebChromeClient(this, webChromeClient);
            }
            aVar.setWebChromeClient(systemWebChromeClient);
        }
        this.f2376o = webChromeClient;
    }

    public void setWebChromeClientExtension(IX5WebChromeClientExtension iX5WebChromeClientExtension) {
        if (this.f2369e) {
            this.f2370f.getX5WebViewExtension().setWebChromeClientExtension(iX5WebChromeClientExtension);
        }
    }

    public void setWebViewCallbackClient(WebViewCallbackClient webViewCallbackClient) {
        this.mWebViewCallbackClient = webViewCallbackClient;
        if (this.f2369e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("flag", true);
            getX5WebViewExtension().invokeMiscMethod("setWebViewCallbackClientFlag", bundle);
        }
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        SystemWebViewClient systemWebViewClient = null;
        C4668i iVar = null;
        if (this.f2369e) {
            IX5WebViewBase iX5WebViewBase = this.f2370f;
            if (webViewClient != null) {
                iVar = new C4668i(C4714w.m2839a().mo52497a(true).mo52547j(), this, webViewClient);
            }
            iX5WebViewBase.setWebViewClient(iVar);
        } else {
            C4640a aVar = this.f2371g;
            if (webViewClient != null) {
                systemWebViewClient = new SystemWebViewClient(this, webViewClient);
            }
            aVar.setWebViewClient(systemWebViewClient);
        }
        this.f2375n = webViewClient;
    }

    public void setWebViewClientExtension(IX5WebViewClientExtension iX5WebViewClientExtension) {
        if (this.f2369e) {
            this.f2370f.getX5WebViewExtension().setWebViewClientExtension(iX5WebViewClientExtension);
        }
    }

    @SuppressLint({"NewApi"})
    public boolean showDebugView(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("https://debugtbs.qq.com")) {
            getView().setVisibility(4);
            C4728d.m3024a(this.f2373i).mo52604a(lowerCase, this, this.f2373i, HandlerThreadC4677n.m2627a().getLooper());
            return true;
        } else if (!lowerCase.startsWith("https://debugx5.qq.com") || this.f2369e) {
            return false;
        } else {
            loadDataWithBaseURL(null, "<!DOCTYPE html><html><body>" + "<head>" + "<title>无法打开debugx5</title>" + "<meta name=\"viewport\" content=\"width=device-width, user-scalable=no\" />" + "</head>" + "<br/><br /><h2>debugx5页面仅在使用了X5内核时有效，由于当前没有使用X5内核，无法打开debugx5！</h2><br />" + "尝试<a href=\"https://debugtbs.qq.com?10000\">进入DebugTbs安装或打开X5内核</a>" + "</body></html>", "text/html", EncryptUtil.CHARSET, null);
            return true;
        }
    }

    public boolean showFindDialog(String str, boolean z) {
        return false;
    }

    public void stopLoading() {
        if (!this.f2369e) {
            this.f2371g.stopLoading();
        } else {
            this.f2370f.stopLoading();
        }
    }

    public void super_computeScroll() {
        if (!this.f2369e) {
            this.f2371g.mo52207a();
            return;
        }
        try {
            C4752i.m3081a(this.f2370f.getView(), "super_computeScroll");
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_dispatchTouchEvent(MotionEvent motionEvent) {
        if (!this.f2369e) {
            return this.f2371g.mo52212b(motionEvent);
        }
        try {
            Object a = C4752i.m3082a(this.f2370f.getView(), "super_dispatchTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f2369e) {
            return this.f2371g.mo52213c(motionEvent);
        }
        try {
            Object a = C4752i.m3082a(this.f2370f.getView(), "super_onInterceptTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public void super_onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (!this.f2369e) {
            this.f2371g.mo52209a(i, i2, z, z2);
            return;
        }
        View view = this.f2370f.getView();
        try {
            C4752i.m3082a(view, "super_onOverScrolled", new Class[]{Integer.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void super_onScrollChanged(int i, int i2, int i3, int i4) {
        if (!this.f2369e) {
            this.f2371g.mo52208a(i, i2, i3, i4);
            return;
        }
        View view = this.f2370f.getView();
        try {
            C4752i.m3082a(view, "super_onScrollChanged", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public boolean super_onTouchEvent(MotionEvent motionEvent) {
        if (!this.f2369e) {
            return this.f2371g.mo52211a(motionEvent);
        }
        try {
            Object a = C4752i.m3082a(this.f2370f.getView(), "super_onTouchEvent", new Class[]{MotionEvent.class}, motionEvent);
            if (a == null) {
                return false;
            }
            return ((Boolean) a).booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean super_overScrollBy(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
        if (!this.f2369e) {
            return this.f2371g.mo52210a(i, i2, i3, i4, i5, i6, i7, i8, z);
        }
        View view = this.f2370f.getView();
        try {
            Object a = C4752i.m3082a(view, "super_overScrollBy", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Boolean.valueOf(z));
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
        if (z != f2366w) {
            f2366w = z;
            if (f2366w) {
                TbsLog.m2973e("QB_SDK", "deleteNightMode");
                str = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
            } else {
                TbsLog.m2973e("QB_SDK", "nightMode");
                str = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
            }
            loadUrl(str);
        }
    }

    public void switchToNightMode() {
        TbsLog.m2973e("QB_SDK", "switchToNightMode 01");
        if (!f2366w) {
            TbsLog.m2973e("QB_SDK", "switchToNightMode");
            loadUrl("javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);");
        }
    }

    public void tbsWebviewDestroy(boolean z) {
        String str;
        String str2;
        String str3;
        boolean z2;
        Bundle sdkQBStatisticsInfo;
        if (!this.f2374k && this.f2367a != 0) {
            this.f2374k = true;
            if (!this.f2369e || (sdkQBStatisticsInfo = this.f2370f.getX5WebViewExtension().getSdkQBStatisticsInfo()) == null) {
                str2 = "";
                str = "";
                str3 = "";
            } else {
                str2 = sdkQBStatisticsInfo.getString("guid");
                str = sdkQBStatisticsInfo.getString("qua2");
                str3 = sdkQBStatisticsInfo.getString("lc");
            }
            if (TbsConfig.APP_QZONE.equals(this.f2373i.getApplicationInfo().packageName)) {
                int e = m2458e(this.f2373i);
                if (e == -1) {
                    e = this.f2367a;
                }
                this.f2367a = e;
                m2461f(this.f2373i);
            }
            try {
                z2 = this.f2370f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                TbsLog.m2980w("tbsWebviewDestroy", "exception: " + th);
                z2 = false;
            }
            C4696b.m2755a(this.f2373i, str2, str, str3, this.f2367a, this.f2369e, m2463h(), z2);
            this.f2367a = 0;
            this.f2374k = false;
        }
        if (!this.f2369e) {
            try {
                Class<?> cls = Class.forName("android.webkit.WebViewClassic");
                Method method = cls.getMethod("fromWebView", android.webkit.WebView.class);
                method.setAccessible(true);
                Object invoke = method.invoke(null, this.f2371g);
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
                this.f2371g.destroy();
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
            this.f2370f.destroy();
        }
        TbsLog.m2975i("WebView", "X5 GUID = " + QbSdk.m2329b());
    }

    public boolean zoomIn() {
        return !this.f2369e ? this.f2371g.zoomIn() : this.f2370f.zoomIn();
    }

    public boolean zoomOut() {
        return !this.f2369e ? this.f2371g.zoomOut() : this.f2370f.zoomOut();
    }
}
