package com.tencent.smtt.sdk;

import android.annotation.SuppressLint;
import android.annotation.TargetApi;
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
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnLongClickListener;
import android.view.View.OnTouchListener;
import android.view.ViewGroup;
import android.webkit.DownloadListener;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue.Application;
import com.slzhibo.library.http.utils.EncryptUtil;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebChromeClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebSettingsExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewClientExtension;
import com.tencent.smtt.export.external.extension.interfaces.IX5WebViewExtension;
import com.tencent.smtt.export.external.interfaces.IX5WebChromeClient;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase;
import com.tencent.smtt.export.external.interfaces.IX5WebViewBase.FindListener;
import com.tencent.smtt.export.external.interfaces.IX5WebViewClient;
import com.tencent.smtt.sdk.stat.MttLoader;
import com.tencent.smtt.sdk.stat.b;
import com.tencent.smtt.utils.FileUtil;
import com.tencent.smtt.utils.TbsLog;
import com.tencent.smtt.utils.d;
import com.tencent.smtt.utils.i;
import com.tencent.smtt.utils.n;
import io.agora.rtc.Constants;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

public class WebView extends FrameLayout implements OnLongClickListener {
    public static final int GETPVERROR = -1;
    public static int NIGHT_MODE_ALPHA = Constants.ERR_PUBLISH_STREAM_NOT_AUTHORIZED;
    public static final int NIGHT_MODE_COLOR = -16777216;
    public static final int NORMAL_MODE_ALPHA = 255;
    public static final String SCHEME_GEO = "geo:0,0?q=";
    public static final String SCHEME_MAILTO = "mailto:";
    public static final String SCHEME_TEL = "tel:";
    private static final Lock c = new ReentrantLock();
    private static OutputStream d = null;
    private static Context j = null;
    private static n l = null;
    private static Method m = null;
    public static boolean mSysWebviewCreated = false;
    public static boolean mWebViewCreated = false;
    private static String p = null;
    private static Paint v = null;
    private static boolean w = true;
    int a;
    private final String b;
    private boolean e;
    private IX5WebViewBase f;
    private a g;
    private WebSettings h;
    private Context i;
    private boolean k;
    public WebViewCallbackClient mWebViewCallbackClient;
    private WebViewClient n;
    private WebChromeClient o;
    private final int q;
    private final int r;
    private final int s;
    private final String t;
    private final String u;
    private Object x;
    private OnLongClickListener y;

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
        private com.tencent.smtt.export.external.interfaces.IX5WebViewBase.HitTestResult a;
        private android.webkit.WebView.HitTestResult b;

        public HitTestResult() {
            this.b = null;
            this.a = null;
            this.b = null;
        }

        public HitTestResult(android.webkit.WebView.HitTestResult hitTestResult) {
            this.b = null;
            this.a = null;
            this.b = hitTestResult;
        }

        public HitTestResult(com.tencent.smtt.export.external.interfaces.IX5WebViewBase.HitTestResult hitTestResult) {
            this.b = null;
            this.a = hitTestResult;
            this.b = null;
        }

        public String getExtra() {
            com.tencent.smtt.export.external.interfaces.IX5WebViewBase.HitTestResult hitTestResult = this.a;
            if (hitTestResult != null) {
                return hitTestResult.getExtra();
            }
            android.webkit.WebView.HitTestResult hitTestResult2 = this.b;
            return hitTestResult2 != null ? hitTestResult2.getExtra() : "";
        }

        public int getType() {
            com.tencent.smtt.export.external.interfaces.IX5WebViewBase.HitTestResult hitTestResult = this.a;
            if (hitTestResult != null) {
                return hitTestResult.getType();
            }
            android.webkit.WebView.HitTestResult hitTestResult2 = this.b;
            return hitTestResult2 != null ? hitTestResult2.getType() : 0;
        }
    }

    @Deprecated
    public interface PictureListener {
        @Deprecated
        void onNewPicture(WebView webView, Picture picture);
    }

    public class WebViewTransport {
        final /* synthetic */ WebView a;
        private WebView b;

        public WebViewTransport(WebView webView) {
            this.a = webView;
        }

        public synchronized WebView getWebView() {
            return this.b;
        }

        public synchronized void setWebView(WebView webView) {
            this.b = webView;
        }
    }

    private class a extends android.webkit.WebView {
        final /* synthetic */ WebView a;

        public a(WebView webView, Context context) {
            this(webView, context, null);
        }

        public a(com.tencent.smtt.sdk.WebView r2, android.content.Context r3, android.util.AttributeSet r4) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r1 = this;
            r1.a = r2;
            r0 = r2.d(r3);
            r1.<init>(r0, r4);
            r4 = com.tencent.smtt.sdk.QbSdk.getIsSysWebViewForcedByOuter();
            if (r4 == 0) goto L_0x0016;
        L_0x000f:
            r3 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r3);
            if (r3 == 0) goto L_0x0016;
        L_0x0015:
            goto L_0x004f;
        L_0x0016:
            r2 = r2.i;
            r2 = com.tencent.smtt.sdk.CookieSyncManager.createInstance(r2);
            r2.startSync();
            r2 = "android.webkit.WebViewWorker";	 Catch:{ Exception -> 0x004f }
            r2 = java.lang.Class.forName(r2);	 Catch:{ Exception -> 0x004f }
            r3 = "getHandler";	 Catch:{ Exception -> 0x004f }
            r4 = 0;	 Catch:{ Exception -> 0x004f }
            r0 = new java.lang.Class[r4];	 Catch:{ Exception -> 0x004f }
            r2 = r2.getDeclaredMethod(r3, r0);	 Catch:{ Exception -> 0x004f }
            r3 = 1;	 Catch:{ Exception -> 0x004f }
            r2.setAccessible(r3);	 Catch:{ Exception -> 0x004f }
            r0 = 0;	 Catch:{ Exception -> 0x004f }
            r4 = new java.lang.Object[r4];	 Catch:{ Exception -> 0x004f }
            r2 = r2.invoke(r0, r4);	 Catch:{ Exception -> 0x004f }
            r2 = (android.os.Handler) r2;	 Catch:{ Exception -> 0x004f }
            r2 = r2.getLooper();	 Catch:{ Exception -> 0x004f }
            r2 = r2.getThread();	 Catch:{ Exception -> 0x004f }
            r4 = new com.tencent.smtt.sdk.g;	 Catch:{ Exception -> 0x004f }
            r4.<init>();	 Catch:{ Exception -> 0x004f }
            r2.setUncaughtExceptionHandler(r4);	 Catch:{ Exception -> 0x004f }
            com.tencent.smtt.sdk.WebView.mSysWebviewCreated = r3;	 Catch:{ Exception -> 0x004f }
        L_0x004f:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.a.<init>(com.tencent.smtt.sdk.WebView, android.content.Context, android.util.AttributeSet):void");
        }

        public void a() {
            super.computeScroll();
        }

        public void a(int i, int i2, int i3, int i4) {
            super.onScrollChanged(i, i2, i3, i4);
        }

        @TargetApi(9)
        public void a(int i, int i2, boolean z, boolean z2) {
            if (VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i, i2, z, z2);
            }
        }

        @TargetApi(9)
        public boolean a(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, boolean z) {
            return VERSION.SDK_INT >= 9 ? super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z) : false;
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

        public void computeScroll() {
            WebViewCallbackClient webViewCallbackClient = this.a.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.computeScroll(this);
            } else {
                super.computeScroll();
            }
        }

        protected void dispatchDraw(Canvas canvas) {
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

        public boolean dispatchTouchEvent(MotionEvent motionEvent) {
            WebViewCallbackClient webViewCallbackClient = this.a.mWebViewCallbackClient;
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
            WebViewCallbackClient webViewCallbackClient = this.a.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.invalidate();
            }
        }

        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            WebViewCallbackClient webViewCallbackClient = this.a.mWebViewCallbackClient;
            return webViewCallbackClient != null ? webViewCallbackClient.onInterceptTouchEvent(motionEvent, this) : super.onInterceptTouchEvent(motionEvent);
        }

        @TargetApi(9)
        public void onOverScrolled(int i, int i2, boolean z, boolean z2) {
            WebViewCallbackClient webViewCallbackClient = this.a.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.onOverScrolled(i, i2, z, z2, this);
            } else if (VERSION.SDK_INT >= 9) {
                super.onOverScrolled(i, i2, z, z2);
            }
        }

        protected void onScrollChanged(int i, int i2, int i3, int i4) {
            WebViewCallbackClient webViewCallbackClient = this.a.mWebViewCallbackClient;
            if (webViewCallbackClient != null) {
                webViewCallbackClient.onScrollChanged(i, i2, i3, i4, this);
                return;
            }
            super.onScrollChanged(i, i2, i3, i4);
            this.a.onScrollChanged(i, i2, i3, i4);
        }

        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (!hasFocus()) {
                requestFocus();
            }
            WebViewCallbackClient webViewCallbackClient = this.a.mWebViewCallbackClient;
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
            WebViewCallbackClient webViewCallbackClient = this.a.mWebViewCallbackClient;
            return webViewCallbackClient != null ? webViewCallbackClient.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z, this) : VERSION.SDK_INT >= 9 ? super.overScrollBy(i, i2, i3, i4, i5, i6, i7, i8, z) : false;
        }

        public void setOverScrollMode(int r1) {
            /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
            /*
            r0 = this;
            super.setOverScrollMode(r1);	 Catch:{ Exception -> 0x0003 }
        L_0x0003:
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.a.setOverScrollMode(int):void");
        }
    }

    public WebView(Context context) {
        this(context, null);
    }

    public WebView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public WebView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, false);
    }

    @android.annotation.TargetApi(11)
    public WebView(android.content.Context r9, android.util.AttributeSet r10, int r11, java.util.Map<java.lang.String, java.lang.Object> r12, boolean r13) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r8 = this;
        r8.<init>(r9, r10, r11);
        r11 = "WebView";
        r8.b = r11;
        r12 = 0;
        r8.e = r12;
        r13 = 0;
        r8.h = r13;
        r8.i = r13;
        r8.a = r12;
        r8.k = r12;
        r8.n = r13;
        r8.o = r13;
        r0 = 1;
        r8.q = r0;
        r1 = 2;
        r8.r = r1;
        r1 = 3;
        r8.s = r1;
        r1 = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
        r8.t = r1;
        r1 = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
        r8.u = r1;
        r8.x = r13;
        r8.y = r13;
        mWebViewCreated = r0;
        r1 = com.tencent.smtt.sdk.QbSdk.getIsSysWebViewForcedByOuter();
        r2 = "failed to createTBSWebview!";
        r3 = -1;
        if (r1 == 0) goto L_0x00b7;
    L_0x0037:
        r1 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r9);
        if (r1 == 0) goto L_0x00b7;
    L_0x003d:
        r8.i = r9;
        r8.f = r13;
        r8.e = r12;
        com.tencent.smtt.sdk.QbSdk.a(r9, r2);
        r1 = new com.tencent.smtt.sdk.WebView$a;
        r1.<init>(r8, r9, r10);
        r8.g = r1;
        r10 = com.tencent.smtt.sdk.CookieManager.getInstance();
        r10.a(r9, r0, r12);
        r10 = r8.i;
        r10 = com.tencent.smtt.sdk.CookieSyncManager.createInstance(r10);
        r10.startSync();
        r10 = "android.webkit.WebViewWorker";	 Catch:{ Exception -> 0x0088 }
        r10 = java.lang.Class.forName(r10);	 Catch:{ Exception -> 0x0088 }
        r1 = "getHandler";	 Catch:{ Exception -> 0x0088 }
        r2 = new java.lang.Class[r12];	 Catch:{ Exception -> 0x0088 }
        r10 = r10.getDeclaredMethod(r1, r2);	 Catch:{ Exception -> 0x0088 }
        r10.setAccessible(r0);	 Catch:{ Exception -> 0x0088 }
        r12 = new java.lang.Object[r12];	 Catch:{ Exception -> 0x0088 }
        r10 = r10.invoke(r13, r12);	 Catch:{ Exception -> 0x0088 }
        r10 = (android.os.Handler) r10;	 Catch:{ Exception -> 0x0088 }
        r10 = r10.getLooper();	 Catch:{ Exception -> 0x0088 }
        r10 = r10.getThread();	 Catch:{ Exception -> 0x0088 }
        r12 = new com.tencent.smtt.sdk.g;	 Catch:{ Exception -> 0x0088 }
        r12.<init>();	 Catch:{ Exception -> 0x0088 }
        r10.setUncaughtExceptionHandler(r12);	 Catch:{ Exception -> 0x0088 }
        mSysWebviewCreated = r0;	 Catch:{ Exception -> 0x0088 }
    L_0x0088:
        r10 = com.tencent.smtt.sdk.CookieManager.getInstance();
        r10.a();
        r10 = r8.g;
        r10.setFocusableInTouchMode(r0);
        r10 = r8.g;
        r12 = new android.widget.FrameLayout$LayoutParams;
        r12.<init>(r3, r3);
        r8.addView(r10, r12);
        r10 = "SystemWebView Created Success! #3";
        com.tencent.smtt.utils.TbsLog.i(r11, r10);
        r10 = "sys WebView: IsSysWebViewForcedByOuter = true";
        com.tencent.smtt.utils.TbsLog.e(r11, r10, r0);
        r10 = com.tencent.smtt.sdk.TbsCoreLoadStat.getInstance();
        r11 = 402; // 0x192 float:5.63E-43 double:1.986E-321;
        r12 = new java.lang.Throwable;
        r12.<init>();
        r10.a(r9, r11, r12);
        return;
    L_0x00b7:
        r1 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r9);
        if (r1 == 0) goto L_0x00c1;
    L_0x00bd:
        com.tencent.smtt.utils.TbsLog.setWriteLogJIT(r0);
        goto L_0x00c4;
    L_0x00c1:
        com.tencent.smtt.utils.TbsLog.setWriteLogJIT(r12);
    L_0x00c4:
        com.tencent.smtt.utils.TbsLog.initIfNeed(r9);
        if (r9 == 0) goto L_0x02b7;
    L_0x00c9:
        r1 = l;
        if (r1 != 0) goto L_0x00d3;
    L_0x00cd:
        r1 = com.tencent.smtt.utils.n.a(r9);
        l = r1;
    L_0x00d3:
        r1 = l;
        r1 = r1.a;
        if (r1 == 0) goto L_0x00e3;
    L_0x00d9:
        r1 = "sys WebView: debug.conf force syswebview";
        com.tencent.smtt.utils.TbsLog.e(r11, r1, r0);
        r1 = "debug.conf force syswebview!";
        com.tencent.smtt.sdk.QbSdk.a(r9, r1);
    L_0x00e3:
        r8.c(r9);
        r8.i = r9;
        if (r9 == 0) goto L_0x00f0;
    L_0x00ea:
        r1 = r9.getApplicationContext();
        j = r1;
    L_0x00f0:
        r1 = r8.e;
        r4 = "accessibilityTraversal";
        r5 = "accessibility";
        r6 = "searchBoxJavaBridge_";
        r7 = 11;
        if (r1 == 0) goto L_0x01c1;
    L_0x00fc:
        r1 = com.tencent.smtt.sdk.QbSdk.a;
        if (r1 != 0) goto L_0x01c1;
    L_0x0100:
        r1 = com.tencent.smtt.sdk.w.a();
        r1 = r1.a(r0);
        r1 = r1.a(r9);
        r8.f = r1;
        r1 = r8.f;
        if (r1 == 0) goto L_0x0160;
    L_0x0112:
        r1 = r1.getView();
        if (r1 != 0) goto L_0x0119;
    L_0x0118:
        goto L_0x0160;
    L_0x0119:
        r1 = "X5 WebView Created Success!!";
        com.tencent.smtt.utils.TbsLog.i(r11, r1);
        r1 = r8.f;
        r1 = r1.getView();
        r1.setFocusableInTouchMode(r0);
        r8.a(r10);
        r10 = r8.f;
        r10 = r10.getView();
        r1 = new android.widget.FrameLayout$LayoutParams;
        r1.<init>(r3, r3);
        r8.addView(r10, r1);
        r10 = r8.f;
        r1 = new com.tencent.smtt.sdk.b;
        r2 = r8.e;
        r1.<init>(r8, r13, r2);
        r10.setDownloadListener(r1);
        r10 = r8.f;
        r10 = r10.getX5WebViewExtension();
        r1 = new com.tencent.smtt.sdk.WebView$1;
        r2 = com.tencent.smtt.sdk.w.a();
        r2 = r2.a(r0);
        r2 = r2.k();
        r1.<init>(r8, r2);
        r10.setWebViewClientExtension(r1);
        goto L_0x0205;
    L_0x0160:
        r1 = "sys WebView: failed to createTBSWebview";
        com.tencent.smtt.utils.TbsLog.e(r11, r1, r0);
        r8.f = r13;
        r8.e = r12;
        com.tencent.smtt.sdk.QbSdk.a(r9, r2);
        r8.c(r9);
        r13 = r8.i;
        r13 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r13);
        if (r13 == 0) goto L_0x017f;
    L_0x0177:
        r13 = new com.tencent.smtt.sdk.WebView$a;
        r13.<init>(r8, r9, r10);
        r8.g = r13;
        goto L_0x0186;
    L_0x017f:
        r10 = new com.tencent.smtt.sdk.WebView$a;
        r10.<init>(r8, r9);
        r8.g = r10;
    L_0x0186:
        r10 = "SystemWebView Created Success! #1";
        com.tencent.smtt.utils.TbsLog.i(r11, r10);
        r10 = com.tencent.smtt.sdk.CookieManager.getInstance();
        r10.a(r9, r0, r12);
        r10 = com.tencent.smtt.sdk.CookieManager.getInstance();
        r10.a();
        r10 = r8.g;
        r10.setFocusableInTouchMode(r0);
        r10 = r8.g;
        r11 = new android.widget.FrameLayout$LayoutParams;
        r11.<init>(r3, r3);
        r8.addView(r10, r11);
        r10 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x01b6 }
        if (r10 < r7) goto L_0x01ba;	 Catch:{ all -> 0x01b6 }
    L_0x01ac:
        r8.removeJavascriptInterface(r6);	 Catch:{ all -> 0x01b6 }
        r8.removeJavascriptInterface(r5);	 Catch:{ all -> 0x01b6 }
        r8.removeJavascriptInterface(r4);	 Catch:{ all -> 0x01b6 }
        goto L_0x01ba;
    L_0x01b6:
        r10 = move-exception;
        r10.printStackTrace();
    L_0x01ba:
        com.tencent.smtt.utils.TbsLog.writeLogToDisk();
        com.tencent.smtt.sdk.o.a(r9);
        return;
    L_0x01c1:
        r8.f = r13;
        r1 = r8.i;
        r1 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r1);
        if (r1 == 0) goto L_0x01d3;
    L_0x01cb:
        r1 = new com.tencent.smtt.sdk.WebView$a;
        r1.<init>(r8, r9, r10);
        r8.g = r1;
        goto L_0x01da;
    L_0x01d3:
        r10 = new com.tencent.smtt.sdk.WebView$a;
        r10.<init>(r8, r9);
        r8.g = r10;
    L_0x01da:
        r10 = "SystemWebView Created Success! #2";
        com.tencent.smtt.utils.TbsLog.i(r11, r10);
        r10 = com.tencent.smtt.sdk.CookieManager.getInstance();
        r10.a(r9, r0, r12);
        r10 = com.tencent.smtt.sdk.CookieManager.getInstance();
        r10.a();
        r10 = r8.g;
        r10.setFocusableInTouchMode(r0);
        r10 = r8.g;
        r1 = new android.widget.FrameLayout$LayoutParams;
        r1.<init>(r3, r3);
        r8.addView(r10, r1);
        r8.setDownloadListener(r13);
        com.tencent.smtt.utils.TbsLog.writeLogToDisk();
        com.tencent.smtt.sdk.o.a(r9);
    L_0x0205:
        r10 = android.os.Build.VERSION.SDK_INT;	 Catch:{ all -> 0x0213 }
        if (r10 < r7) goto L_0x0217;	 Catch:{ all -> 0x0213 }
    L_0x0209:
        r8.removeJavascriptInterface(r6);	 Catch:{ all -> 0x0213 }
        r8.removeJavascriptInterface(r5);	 Catch:{ all -> 0x0213 }
        r8.removeJavascriptInterface(r4);	 Catch:{ all -> 0x0213 }
        goto L_0x0217;
    L_0x0213:
        r10 = move-exception;
        r10.printStackTrace();
    L_0x0217:
        r10 = r8.i;
        r10 = r10.getApplicationInfo();
        r10 = r10.packageName;
        r1 = "com.tencent.mobileqq";
        r10 = r1.equals(r10);
        if (r10 != 0) goto L_0x0237;
    L_0x0227:
        r10 = r8.i;
        r10 = r10.getApplicationInfo();
        r10 = r10.packageName;
        r1 = "com.tencent.mm";
        r10 = r1.equals(r10);
        if (r10 == 0) goto L_0x0248;
    L_0x0237:
        r10 = com.tencent.smtt.sdk.f.a(r0);
        r10 = r10.h();
        if (r10 == 0) goto L_0x0248;
    L_0x0241:
        r10 = android.os.Build.VERSION.SDK_INT;
        if (r10 < r7) goto L_0x0248;
    L_0x0245:
        r8.setLayerType(r0, r13);
    L_0x0248:
        r10 = r8.f;
        if (r10 == 0) goto L_0x02b3;
    L_0x024c:
        com.tencent.smtt.utils.TbsLog.writeLogToDisk();
        r10 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r9);
        if (r10 != 0) goto L_0x02b3;
    L_0x0255:
        r10 = com.tencent.smtt.sdk.TbsDownloadConfig.getInstance(r9);
        r10 = r10.mPreferences;
        r13 = "tbs_decouplecoreversion";
        r10 = r10.getInt(r13, r12);
        if (r10 <= 0) goto L_0x027f;
    L_0x0263:
        r12 = com.tencent.smtt.sdk.o.a();
        r12 = r12.h(r9);
        if (r10 == r12) goto L_0x027f;
    L_0x026d:
        r12 = com.tencent.smtt.sdk.o.a();
        r12 = r12.i(r9);
        if (r10 != r12) goto L_0x027f;
    L_0x0277:
        r10 = com.tencent.smtt.sdk.o.a();
        r10.n(r9);
        goto L_0x02b3;
    L_0x027f:
        r12 = new java.lang.StringBuilder;
        r12.<init>();
        r13 = "webview construction #1 deCoupleCoreVersion is ";
        r12.append(r13);
        r12.append(r10);
        r10 = " getTbsCoreShareDecoupleCoreVersion is ";
        r12.append(r10);
        r10 = com.tencent.smtt.sdk.o.a();
        r10 = r10.h(r9);
        r12.append(r10);
        r10 = " getTbsCoreInstalledVerInNolock is ";
        r12.append(r10);
        r10 = com.tencent.smtt.sdk.o.a();
        r10 = r10.i(r9);
        r12.append(r10);
        r10 = r12.toString();
        com.tencent.smtt.utils.TbsLog.i(r11, r10);
    L_0x02b3:
        com.tencent.smtt.sdk.QbSdk.continueLoadSo(r9);
        return;
    L_0x02b7:
        r9 = new java.lang.IllegalArgumentException;
        r10 = "Invalid context argument";
        r9.<init>(r10);
        throw r9;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.<init>(android.content.Context, android.util.AttributeSet, int, java.util.Map, boolean):void");
    }

    @Deprecated
    public WebView(Context context, AttributeSet attributeSet, int i, boolean z) {
        this(context, attributeSet, i, null, z);
    }

    public WebView(Context context, boolean z) {
        super(context);
        this.b = "WebView";
        this.e = false;
        this.h = null;
        this.i = null;
        this.a = 0;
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
        if (attributeSet != null) {
            try {
                int attributeCount = attributeSet.getAttributeCount();
                for (int i = 0; i < attributeCount; i++) {
                    if (attributeSet.getAttributeName(i).equalsIgnoreCase("scrollbars")) {
                        View view;
                        int[] intArray = getResources().getIntArray(16842974);
                        int attributeIntValue = attributeSet.getAttributeIntValue(i, -1);
                        if (attributeIntValue == intArray[1]) {
                            this.f.getView().setVerticalScrollBarEnabled(false);
                            view = this.f.getView();
                        } else if (attributeIntValue == intArray[2]) {
                            this.f.getView().setVerticalScrollBarEnabled(false);
                        } else if (attributeIntValue == intArray[3]) {
                            view = this.f.getView();
                        }
                        view.setHorizontalScrollBarEnabled(false);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private boolean a(View view) {
        Context context = this.i;
        if (context != null && getTbsCoreVersion(context) > 36200) {
            return false;
        }
        Object a = i.a(this.x, "onLongClick", new Class[]{View.class}, view);
        return a != null ? ((Boolean) a).booleanValue() : false;
    }

    private boolean b(Context context) {
        try {
            if (context.getPackageName().indexOf(TbsConfig.APP_QQ) >= 0) {
                return true;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return false;
    }

    private void c(Context context) {
        if (QbSdk.i && TbsShareManager.isThirdPartyApp(context)) {
            TbsExtensionFunctionManager.getInstance().initTbsBuglyIfNeed(context);
        }
        w a = w.a();
        a.a(context);
        this.e = a.b();
    }

    private Context d(Context context) {
        int i = VERSION.SDK_INT;
        return (i < 21 || i > 22) ? context : context.createConfigurationContext(new Configuration());
    }

    static void d() {
        try {
            new Thread(new Runnable() {
                public void run() {
                    String str = "TbsNeedReboot";
                    if (WebView.j == null) {
                        TbsLog.d(str, "WebView.updateNeeeRebootStatus--mAppContext == null");
                        return;
                    }
                    f a = f.a(true);
                    if (f.b) {
                        TbsLog.d(str, "WebView.updateNeeeRebootStatus--needReboot = true");
                        return;
                    }
                    m a2 = m.a(WebView.j);
                    int c = a2.c();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("WebView.updateNeeeRebootStatus--installStatus = ");
                    stringBuilder.append(c);
                    TbsLog.d(str, stringBuilder.toString());
                    if (c == 2) {
                        TbsLog.d(str, "WebView.updateNeeeRebootStatus--install setTbsNeedReboot true");
                        a.a(String.valueOf(a2.b()));
                        a.b(true);
                        return;
                    }
                    int b = a2.b("copy_status");
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("WebView.updateNeeeRebootStatus--copyStatus = ");
                    stringBuilder2.append(b);
                    TbsLog.d(str, stringBuilder2.toString());
                    if (b == 1) {
                        TbsLog.d(str, "WebView.updateNeeeRebootStatus--copy setTbsNeedReboot true");
                        a.a(String.valueOf(a2.c("copy_core_ver")));
                        a.b(true);
                        return;
                    }
                    if (!w.a().b() && (c == 3 || b == 3)) {
                        TbsLog.d(str, "WebView.updateNeeeRebootStatus--setTbsNeedReboot true");
                        a.a(String.valueOf(f.d()));
                        a.b(true);
                    }
                }
            }).start();
        } catch (Throwable th) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("updateRebootStatus excpetion: ");
            stringBuilder.append(th);
            TbsLog.e("webview", stringBuilder.toString());
        }
    }

    @Deprecated
    public static void disablePlatformNotifications() {
        if (!w.a().b()) {
            i.a("android.webkit.WebView", "disablePlatformNotifications");
        }
    }

    private int e(Context context) {
        IOException e;
        StringBuilder stringBuilder;
        Exception e2;
        StringBuilder stringBuilder2;
        Throwable th;
        String str = "TbsInstaller--getTbsCorePV IOException=";
        String str2 = "getTbsCorePV";
        FileOutputStream b = FileUtil.b(context, true, "tbslock.txt");
        if (b != null) {
            FileLock a = FileUtil.a(context, b);
            if (a == null) {
                return -1;
            }
            if (c.tryLock()) {
                FileInputStream fileInputStream = null;
                try {
                    File tbsFolderDir = QbSdk.getTbsFolderDir(context);
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(tbsFolderDir);
                    stringBuilder3.append(File.separator);
                    stringBuilder3.append("core_private");
                    File file = new File(stringBuilder3.toString(), "pv.db");
                    if (file.exists()) {
                        Properties properties = new Properties();
                        InputStream fileInputStream2 = new FileInputStream(file);
                        try {
                            properties.load(fileInputStream2);
                            fileInputStream2.close();
                            String property = properties.getProperty("PV");
                            if (property == null) {
                                try {
                                    fileInputStream2.close();
                                } catch (IOException e3) {
                                    e = e3;
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append(str);
                                    stringBuilder.append(e.toString());
                                    TbsLog.e(str2, stringBuilder.toString());
                                    c.unlock();
                                    FileUtil.a(a, b);
                                    return -1;
                                }
                            }
                            int parseInt = Integer.parseInt(property);
                            try {
                                fileInputStream2.close();
                            } catch (IOException e4) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append(str);
                                stringBuilder.append(e4.toString());
                                TbsLog.e(str2, stringBuilder.toString());
                            }
                            c.unlock();
                            FileUtil.a(a, b);
                            return parseInt;
                        } catch (Exception e5) {
                            e2 = e5;
                            fileInputStream = fileInputStream2;
                            try {
                                stringBuilder2 = new StringBuilder();
                                stringBuilder2.append("TbsInstaller--getTbsCorePV Exception=");
                                stringBuilder2.append(e2.toString());
                                TbsLog.e(str2, stringBuilder2.toString());
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e6) {
                                        e = e6;
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append(str);
                                        stringBuilder.append(e.toString());
                                        TbsLog.e(str2, stringBuilder.toString());
                                        c.unlock();
                                        FileUtil.a(a, b);
                                        return -1;
                                    }
                                }
                                c.unlock();
                                FileUtil.a(a, b);
                                return -1;
                            } catch (Throwable th2) {
                                th = th2;
                                if (fileInputStream != null) {
                                    try {
                                        fileInputStream.close();
                                    } catch (IOException e42) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append(str);
                                        stringBuilder.append(e42.toString());
                                        TbsLog.e(str2, stringBuilder.toString());
                                    }
                                }
                                c.unlock();
                                FileUtil.a(a, b);
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            fileInputStream = fileInputStream2;
                            if (fileInputStream != null) {
                                fileInputStream.close();
                            }
                            c.unlock();
                            FileUtil.a(a, b);
                            throw th;
                        }
                    }
                } catch (Exception e7) {
                    e2 = e7;
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("TbsInstaller--getTbsCorePV Exception=");
                    stringBuilder2.append(e2.toString());
                    TbsLog.e(str2, stringBuilder2.toString());
                    if (fileInputStream != null) {
                        fileInputStream.close();
                    }
                    c.unlock();
                    FileUtil.a(a, b);
                    return -1;
                }
                c.unlock();
                FileUtil.a(a, b);
                return -1;
            }
            FileUtil.a(a, b);
        }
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
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(tbsFolderDir);
            stringBuilder.append(File.separator);
            stringBuilder.append("core_private");
            File file = new File(stringBuilder.toString(), "pv.db");
            if (file.exists()) {
                file.delete();
            }
        } catch (Exception e) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("TbsInstaller--getTbsCorePV Exception=");
            stringBuilder2.append(e.toString());
            TbsLog.i("getTbsCorePV", stringBuilder2.toString());
        }
    }

    @Deprecated
    public static String findAddress(String str) {
        return !w.a().b() ? android.webkit.WebView.findAddress(str) : null;
    }

    public static java.lang.String getCrashExtraMessage(android.content.Context r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.WebView.getCrashExtraMessage(android.content.Context):java.lang.String
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        if (r6 != 0) goto L_0x0005;
        r6 = "";
        return r6;
        r0 = new java.lang.StringBuilder;
        r0.<init>();
        r1 = "tbs_core_version:";
        r0.append(r1);
        r1 = com.tencent.smtt.sdk.QbSdk.getTbsVersionForCrash(r6);
        r0.append(r1);
        r1 = ";";
        r0.append(r1);
        r2 = "tbs_sdk_version:";
        r0.append(r2);
        r2 = 43967; // 0xabbf float:6.1611E-41 double:2.17226E-319;
        r0.append(r2);
        r0.append(r1);
        r0 = r0.toString();
        r2 = r6.getApplicationInfo();
        r2 = r2.packageName;
        r3 = "com.tencent.mm";
        r2 = r3.equals(r2);
        r3 = 1;
        r4 = 0;
        if (r2 == 0) goto L_0x004a;
        r2 = "de.robv.android.xposed.XposedBridge";
        java.lang.Class.forName(r2);
        r4 = 1;
        goto L_0x004a;
        r2 = move-exception;
        r2.printStackTrace();
        goto L_0x004a;
        if (r4 == 0) goto L_0x005e;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r6.append(r0);
        r0 = "isXposed=true;";
        r6.append(r0);
        r6 = r6.toString();
        return r6;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r3 = com.tencent.smtt.sdk.f.a(r3);
        r3 = r3.e();
        r2.append(r3);
        r3 = "\n";
        r2.append(r3);
        r2.append(r0);
        r6 = com.tencent.smtt.sdk.TbsShareManager.isThirdPartyApp(r6);
        if (r6 != 0) goto L_0x00c6;
        r6 = com.tencent.smtt.sdk.QbSdk.n;
        if (r6 == 0) goto L_0x00c6;
        r0 = "weapp_id";
        r6 = r6.containsKey(r0);
        if (r6 == 0) goto L_0x00c6;
        r6 = com.tencent.smtt.sdk.QbSdk.n;
        r4 = "weapp_name";
        r6 = r6.containsKey(r4);
        if (r6 == 0) goto L_0x00c6;
        r6 = new java.lang.StringBuilder;
        r6.<init>();
        r5 = "weapp_id:";
        r6.append(r5);
        r5 = com.tencent.smtt.sdk.QbSdk.n;
        r0 = r5.get(r0);
        r6.append(r0);
        r6.append(r1);
        r6.append(r4);
        r0 = ":";
        r6.append(r0);
        r0 = com.tencent.smtt.sdk.QbSdk.n;
        r0 = r0.get(r4);
        r6.append(r0);
        r6.append(r1);
        r6 = r6.toString();
        r2.append(r3);
        r2.append(r6);
        r6 = r2.length();
        r0 = 8192; // 0x2000 float:1.14794E-41 double:4.0474E-320;
        if (r6 <= r0) goto L_0x00d8;
        r6 = r2.length();
        r6 = r6 - r0;
        r6 = r2.substring(r6);
        return r6;
        r6 = r2.toString();
        return r6;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.getCrashExtraMessage(android.content.Context):java.lang.String");
    }

    public static PackageInfo getCurrentWebViewPackage() {
        if (w.a().b() || VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            return (PackageInfo) i.a("android.webkit.WebView", "getCurrentWebViewPackage");
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @Deprecated
    public static synchronized Object getPluginList() {
        synchronized (WebView.class) {
            if (w.a().b()) {
                return null;
            }
            Object a = i.a("android.webkit.WebView", "getPluginList");
            return a;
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
        long j;
        synchronized (QbSdk.h) {
            if (QbSdk.e) {
                QbSdk.g += System.currentTimeMillis() - QbSdk.f;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("pv report, WebView.getWifiConnectedTime QbSdk.sWifiConnectedTime=");
                stringBuilder.append(QbSdk.g);
                TbsLog.d("sdkreport", stringBuilder.toString());
            }
            j = QbSdk.g / 1000;
            QbSdk.g = 0;
            QbSdk.f = System.currentTimeMillis();
        }
        return j;
    }

    public static void setDataDirectorySuffix(String str) {
        if (VERSION.SDK_INT >= 28) {
            try {
                i.a(Class.forName("android.webkit.WebView"), "setDataDirectorySuffix", new Class[]{String.class}, str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        Map hashMap = new HashMap();
        hashMap.put("data_directory_suffix", str);
        QbSdk.initTbsSettings(hashMap);
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void setSysDayOrNight(boolean r3) {
        /*
        r0 = com.tencent.smtt.sdk.WebView.class;
        monitor-enter(r0);
        r1 = w;	 Catch:{ all -> 0x0040 }
        if (r3 != r1) goto L_0x0009;
    L_0x0007:
        monitor-exit(r0);
        return;
    L_0x0009:
        w = r3;	 Catch:{ all -> 0x0040 }
        r1 = v;	 Catch:{ all -> 0x0040 }
        if (r1 != 0) goto L_0x001d;
    L_0x000f:
        r1 = new android.graphics.Paint;	 Catch:{ all -> 0x0040 }
        r1.<init>();	 Catch:{ all -> 0x0040 }
        v = r1;	 Catch:{ all -> 0x0040 }
        r1 = v;	 Catch:{ all -> 0x0040 }
        r2 = -16777216; // 0xffffffffff000000 float:-1.7014118E38 double:NaN;
        r1.setColor(r2);	 Catch:{ all -> 0x0040 }
    L_0x001d:
        if (r3 != 0) goto L_0x0031;
    L_0x001f:
        r3 = v;	 Catch:{ all -> 0x0040 }
        r3 = r3.getAlpha();	 Catch:{ all -> 0x0040 }
        r1 = NIGHT_MODE_ALPHA;	 Catch:{ all -> 0x0040 }
        if (r3 == r1) goto L_0x003e;
    L_0x0029:
        r3 = v;	 Catch:{ all -> 0x0040 }
        r1 = NIGHT_MODE_ALPHA;	 Catch:{ all -> 0x0040 }
    L_0x002d:
        r3.setAlpha(r1);	 Catch:{ all -> 0x0040 }
        goto L_0x003e;
    L_0x0031:
        r3 = v;	 Catch:{ all -> 0x0040 }
        r3 = r3.getAlpha();	 Catch:{ all -> 0x0040 }
        r1 = 255; // 0xff float:3.57E-43 double:1.26E-321;
        if (r3 == r1) goto L_0x003e;
    L_0x003b:
        r3 = v;	 Catch:{ all -> 0x0040 }
        goto L_0x002d;
    L_0x003e:
        monitor-exit(r0);
        return;
    L_0x0040:
        r3 = move-exception;
        monitor-exit(r0);
        goto L_0x0044;
    L_0x0043:
        throw r3;
    L_0x0044:
        goto L_0x0043;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.setSysDayOrNight(boolean):void");
    }

    public static void setWebContentsDebuggingEnabled(boolean z) {
        w a = w.a();
        if (a != null && a.b()) {
            a.c().a(z);
        } else if (VERSION.SDK_INT >= 19) {
            try {
                m = Class.forName("android.webkit.WebView").getDeclaredMethod("setWebContentsDebuggingEnabled", new Class[]{Boolean.TYPE});
                if (m != null) {
                    m.setAccessible(true);
                    m.invoke(null, new Object[]{Boolean.valueOf(z)});
                }
            } catch (Exception e) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Exception:");
                stringBuilder.append(e.getStackTrace());
                TbsLog.e("QbSdk", stringBuilder.toString());
                e.printStackTrace();
            }
        }
    }

    protected void a() {
        if (!(this.k || this.a == 0)) {
            String string;
            String str;
            String str2;
            int e;
            boolean isX5CoreSandboxMode;
            this.k = true;
            String str3 = "";
            if (this.e) {
                Bundle sdkQBStatisticsInfo = this.f.getX5WebViewExtension().getSdkQBStatisticsInfo();
                if (sdkQBStatisticsInfo != null) {
                    str3 = sdkQBStatisticsInfo.getString("guid");
                    String string2 = sdkQBStatisticsInfo.getString("qua2");
                    string = sdkQBStatisticsInfo.getString("lc");
                    str = str3;
                    str2 = string2;
                    if (TbsConfig.APP_QZONE.equals(this.i.getApplicationInfo().packageName)) {
                        e = e(this.i);
                        if (e == -1) {
                            e = this.a;
                        }
                        this.a = e;
                        f(this.i);
                    }
                    isX5CoreSandboxMode = this.f.getX5WebViewExtension().isX5CoreSandboxMode();
                    b.a(this.i, str, str2, string, this.a, this.e, h(), isX5CoreSandboxMode);
                    this.a = 0;
                    this.k = false;
                }
            }
            str = str3;
            str2 = str;
            string = str2;
            if (TbsConfig.APP_QZONE.equals(this.i.getApplicationInfo().packageName)) {
                e = e(this.i);
                if (e == -1) {
                    e = this.a;
                }
                this.a = e;
                f(this.i);
            }
            try {
                isX5CoreSandboxMode = this.f.getX5WebViewExtension().isX5CoreSandboxMode();
            } catch (Throwable th) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("exception: ");
                stringBuilder.append(th);
                TbsLog.w("tbsOnDetachedFromWindow", stringBuilder.toString());
                isX5CoreSandboxMode = false;
            }
            b.a(this.i, str, str2, string, this.a, this.e, h(), isX5CoreSandboxMode);
            this.a = 0;
            this.k = false;
        }
        super.onDetachedFromWindow();
    }

    void a(android.content.Context r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = r3.e(r4);
        r1 = -1;
        if (r0 == r1) goto L_0x001f;
    L_0x0007:
        r0 = r0 + 1;
        r1 = new java.lang.StringBuilder;
        r1.<init>();
        r2 = "PV=";
        r1.append(r2);
        r0 = java.lang.String.valueOf(r0);
        r1.append(r0);
        r0 = r1.toString();
        goto L_0x0021;
    L_0x001f:
        r0 = "PV=1";
    L_0x0021:
        r4 = com.tencent.smtt.sdk.QbSdk.getTbsFolderDir(r4);
        r1 = new java.io.File;
        r2 = new java.lang.StringBuilder;
        r2.<init>();
        r2.append(r4);
        r4 = java.io.File.separator;
        r2.append(r4);
        r4 = "core_private";
        r2.append(r4);
        r4 = r2.toString();
        r2 = "pv.db";
        r1.<init>(r4, r2);
        r4 = r1.getParentFile();	 Catch:{ all -> 0x0073 }
        r4.mkdirs();	 Catch:{ all -> 0x0073 }
        r4 = r1.isFile();	 Catch:{ all -> 0x0073 }
        if (r4 == 0) goto L_0x0055;	 Catch:{ all -> 0x0073 }
    L_0x004f:
        r4 = r1.exists();	 Catch:{ all -> 0x0073 }
        if (r4 != 0) goto L_0x0058;	 Catch:{ all -> 0x0073 }
    L_0x0055:
        r1.createNewFile();	 Catch:{ all -> 0x0073 }
    L_0x0058:
        r4 = new java.io.FileOutputStream;	 Catch:{ all -> 0x0073 }
        r2 = 0;	 Catch:{ all -> 0x0073 }
        r4.<init>(r1, r2);	 Catch:{ all -> 0x0073 }
        d = r4;	 Catch:{ all -> 0x0073 }
        r4 = d;	 Catch:{ all -> 0x0073 }
        r0 = r0.getBytes();	 Catch:{ all -> 0x0073 }
        r4.write(r0);	 Catch:{ all -> 0x0073 }
        r4 = d;	 Catch:{ all -> 0x007e }
        if (r4 == 0) goto L_0x007e;	 Catch:{ all -> 0x007e }
    L_0x006d:
        r4 = d;	 Catch:{ all -> 0x007e }
        r4.flush();	 Catch:{ all -> 0x007e }
        goto L_0x007e;	 Catch:{ all -> 0x007e }
    L_0x0073:
        r4 = move-exception;	 Catch:{ all -> 0x007e }
        r0 = d;	 Catch:{ all -> 0x007e }
        if (r0 == 0) goto L_0x007d;	 Catch:{ all -> 0x007e }
    L_0x0078:
        r0 = d;	 Catch:{ all -> 0x007e }
        r0.flush();	 Catch:{ all -> 0x007e }
    L_0x007d:
        throw r4;	 Catch:{ all -> 0x007e }
    L_0x007e:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.a(android.content.Context):void");
    }

    void a(android.webkit.WebView webView) {
    }

    void a(IX5WebViewBase iX5WebViewBase) {
        this.f = iX5WebViewBase;
    }

    public void addJavascriptInterface(Object obj, String str) {
        if (this.e) {
            this.f.addJavascriptInterface(obj, str);
        } else {
            this.g.addJavascriptInterface(obj, str);
        }
    }

    public void addView(android.view.View r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r6.e;
        if (r0 != 0) goto L_0x000a;
    L_0x0004:
        r0 = r6.g;
        r0.addView(r7);
        goto L_0x0028;
    L_0x000a:
        r0 = r6.f;
        r0 = r0.getView();
        r1 = "addView";	 Catch:{ all -> 0x0028 }
        r2 = 1;	 Catch:{ all -> 0x0028 }
        r3 = new java.lang.Class[r2];	 Catch:{ all -> 0x0028 }
        r4 = android.view.View.class;	 Catch:{ all -> 0x0028 }
        r5 = 0;	 Catch:{ all -> 0x0028 }
        r3[r5] = r4;	 Catch:{ all -> 0x0028 }
        r1 = com.tencent.smtt.utils.i.a(r0, r1, r3);	 Catch:{ all -> 0x0028 }
        r1.setAccessible(r2);	 Catch:{ all -> 0x0028 }
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x0028 }
        r2[r5] = r7;	 Catch:{ all -> 0x0028 }
        r1.invoke(r0, r2);	 Catch:{ all -> 0x0028 }
    L_0x0028:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.addView(android.view.View):void");
    }

    android.webkit.WebView b() {
        return !this.e ? this.g : null;
    }

    IX5WebViewBase c() {
        return this.f;
    }

    public boolean canGoBack() {
        return !this.e ? this.g.canGoBack() : this.f.canGoBack();
    }

    public boolean canGoBackOrForward(int i) {
        return !this.e ? this.g.canGoBackOrForward(i) : this.f.canGoBackOrForward(i);
    }

    public boolean canGoForward() {
        return !this.e ? this.g.canGoForward() : this.f.canGoForward();
    }

    @Deprecated
    public boolean canZoomIn() {
        if (this.e) {
            return this.f.canZoomIn();
        }
        boolean z = false;
        if (VERSION.SDK_INT >= 11) {
            Object a = i.a(this.g, "canZoomIn");
            if (a != null) {
                z = ((Boolean) a).booleanValue();
            }
        }
        return z;
    }

    @Deprecated
    public boolean canZoomOut() {
        if (this.e) {
            return this.f.canZoomOut();
        }
        boolean z = false;
        if (VERSION.SDK_INT >= 11) {
            Object a = i.a(this.g, "canZoomOut");
            if (a != null) {
                z = ((Boolean) a).booleanValue();
            }
        }
        return z;
    }

    @Deprecated
    public Picture capturePicture() {
        if (this.e) {
            return this.f.capturePicture();
        }
        Object a = i.a(this.g, "capturePicture");
        return a == null ? null : (Picture) a;
    }

    public void clearCache(boolean z) {
        if (this.e) {
            this.f.clearCache(z);
        } else {
            this.g.clearCache(z);
        }
    }

    public void clearFormData() {
        if (this.e) {
            this.f.clearFormData();
        } else {
            this.g.clearFormData();
        }
    }

    public void clearHistory() {
        if (this.e) {
            this.f.clearHistory();
        } else {
            this.g.clearHistory();
        }
    }

    @TargetApi(3)
    public void clearMatches() {
        if (this.e) {
            this.f.clearMatches();
        } else {
            this.g.clearMatches();
        }
    }

    public void clearSslPreferences() {
        if (this.e) {
            this.f.clearSslPreferences();
        } else {
            this.g.clearSslPreferences();
        }
    }

    @Deprecated
    public void clearView() {
        if (this.e) {
            this.f.clearView();
        } else {
            i.a(this.g, "clearView");
        }
    }

    public int computeHorizontalScrollExtent() {
        try {
            String str = "computeHorizontalScrollExtent";
            Method a;
            if (this.e) {
                a = i.a(this.f.getView(), str, new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f.getView(), new Object[0])).intValue();
            }
            a = i.a(this.g, str, new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int computeHorizontalScrollOffset() {
        try {
            String str = "computeHorizontalScrollOffset";
            Method a;
            if (this.e) {
                a = i.a(this.f.getView(), str, new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f.getView(), new Object[0])).intValue();
            }
            a = i.a(this.g, str, new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int computeHorizontalScrollRange() {
        try {
            String str = "computeHorizontalScrollRange";
            if (this.e) {
                return ((Integer) i.a(this.f.getView(), str, new Class[0], new Object[0])).intValue();
            }
            Method a = i.a(this.g, str, new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public void computeScroll() {
        if (this.e) {
            this.f.computeScroll();
        } else {
            this.g.computeScroll();
        }
    }

    public int computeVerticalScrollExtent() {
        try {
            String str = "computeVerticalScrollExtent";
            Method a;
            if (this.e) {
                a = i.a(this.f.getView(), str, new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f.getView(), new Object[0])).intValue();
            }
            a = i.a(this.g, str, new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int computeVerticalScrollOffset() {
        try {
            String str = "computeVerticalScrollOffset";
            Method a;
            if (this.e) {
                a = i.a(this.f.getView(), str, new Class[0]);
                a.setAccessible(true);
                return ((Integer) a.invoke(this.f.getView(), new Object[0])).intValue();
            }
            a = i.a(this.g, str, new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public int computeVerticalScrollRange() {
        try {
            String str = "computeVerticalScrollRange";
            if (this.e) {
                return ((Integer) i.a(this.f.getView(), str, new Class[0], new Object[0])).intValue();
            }
            Method a = i.a(this.g, str, new Class[0]);
            a.setAccessible(true);
            return ((Integer) a.invoke(this.g, new Object[0])).intValue();
        } catch (Exception e) {
            e.printStackTrace();
            return -1;
        }
    }

    public WebBackForwardList copyBackForwardList() {
        return this.e ? WebBackForwardList.a(this.f.copyBackForwardList()) : WebBackForwardList.a(this.g.copyBackForwardList());
    }

    public Object createPrintDocumentAdapter(String str) {
        if (this.e) {
            try {
                return this.f.createPrintDocumentAdapter(str);
            } catch (Throwable th) {
                th.printStackTrace();
                return null;
            }
        } else if (VERSION.SDK_INT < 21) {
            return null;
        } else {
            return i.a(this.g, "createPrintDocumentAdapter", new Class[]{String.class}, str);
        }
    }

    public void customDiskCachePathEnabled(boolean z, String str) {
        if (this.e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean(Application.enabled, z);
            bundle.putString("path", str);
            getX5WebViewExtension().invokeMiscMethod("customDiskCachePathEnabled", bundle);
        }
    }

    public void destroy() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r3 = this;
        r0 = 1;
        r1 = "com.xunmeng.pinduoduo";	 Catch:{ all -> 0x002f }
        r2 = r3.i;	 Catch:{ all -> 0x002f }
        r2 = r2.getApplicationInfo();	 Catch:{ all -> 0x002f }
        r2 = r2.packageName;	 Catch:{ all -> 0x002f }
        r1 = r1.equals(r2);	 Catch:{ all -> 0x002f }
        if (r1 == 0) goto L_0x002b;	 Catch:{ all -> 0x002f }
    L_0x0011:
        r1 = new com.tencent.smtt.sdk.WebView$2;	 Catch:{ all -> 0x002f }
        r2 = "WebviewDestroy";	 Catch:{ all -> 0x002f }
        r1.<init>(r3, r2);	 Catch:{ all -> 0x002f }
        r1.start();	 Catch:{ all -> 0x002f }
        r1 = r3.e;	 Catch:{ all -> 0x002f }
        if (r1 == 0) goto L_0x0025;	 Catch:{ all -> 0x002f }
    L_0x001f:
        r1 = r3.f;	 Catch:{ all -> 0x002f }
        r1.destroy();	 Catch:{ all -> 0x002f }
        goto L_0x0032;	 Catch:{ all -> 0x002f }
    L_0x0025:
        r1 = r3.g;	 Catch:{ all -> 0x002f }
        r1.destroy();	 Catch:{ all -> 0x002f }
        goto L_0x0032;	 Catch:{ all -> 0x002f }
    L_0x002b:
        r3.tbsWebviewDestroy(r0);	 Catch:{ all -> 0x002f }
        goto L_0x0032;
    L_0x002f:
        r3.tbsWebviewDestroy(r0);
    L_0x0032:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.destroy():void");
    }

    public void documentHasImages(Message message) {
        if (this.e) {
            this.f.documentHasImages(message);
        } else {
            this.g.documentHasImages(message);
        }
    }

    public void dumpViewHierarchyWithProperties(BufferedWriter bufferedWriter, int i) {
        if (this.e) {
            this.f.dumpViewHierarchyWithProperties(bufferedWriter, i);
            return;
        }
        i.a(this.g, "dumpViewHierarchyWithProperties", new Class[]{BufferedWriter.class, Integer.TYPE}, bufferedWriter, Integer.valueOf(i));
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        String str2 = "evaluateJavascript";
        Method a;
        if (this.e) {
            try {
                a = i.a(this.f.getView(), str2, String.class, ValueCallback.class);
                a.setAccessible(true);
                a.invoke(this.f.getView(), new Object[]{str, valueCallback});
            } catch (Exception e) {
                e.printStackTrace();
                loadUrl(str);
            }
        } else if (VERSION.SDK_INT >= 19) {
            try {
                a = Class.forName("android.webkit.WebView").getDeclaredMethod(str2, new Class[]{String.class, ValueCallback.class});
                a.setAccessible(true);
                a.invoke(this.g, new Object[]{str, valueCallback});
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @Deprecated
    public int findAll(String str) {
        if (this.e) {
            return this.f.findAll(str);
        }
        Object obj = this.g;
        Class[] clsArr = new Class[1];
        int i = 0;
        clsArr[0] = String.class;
        Object a = i.a(obj, "findAll", clsArr, str);
        if (a != null) {
            i = ((Integer) a).intValue();
        }
        return i;
    }

    @TargetApi(16)
    public void findAllAsync(String str) {
        if (this.e) {
            this.f.findAllAsync(str);
        } else if (VERSION.SDK_INT >= 16) {
            i.a(this.g, "findAllAsync", new Class[]{String.class}, str);
        }
    }

    public View findHierarchyView(String str, int i) {
        if (this.e) {
            return this.f.findHierarchyView(str, i);
        }
        return (View) i.a(this.g, "findHierarchyView", new Class[]{String.class, Integer.TYPE}, str, Integer.valueOf(i));
    }

    @TargetApi(3)
    public void findNext(boolean z) {
        if (this.e) {
            this.f.findNext(z);
        } else {
            this.g.findNext(z);
        }
    }

    public void flingScroll(int i, int i2) {
        if (this.e) {
            this.f.flingScroll(i, i2);
        } else {
            this.g.flingScroll(i, i2);
        }
    }

    @Deprecated
    public void freeMemory() {
        if (this.e) {
            this.f.freeMemory();
        } else {
            i.a(this.g, "freeMemory");
        }
    }

    public SslCertificate getCertificate() {
        return !this.e ? this.g.getCertificate() : this.f.getCertificate();
    }

    public int getContentHeight() {
        return !this.e ? this.g.getContentHeight() : this.f.getContentHeight();
    }

    public int getContentWidth() {
        if (this.e) {
            return this.f.getContentWidth();
        }
        Object a = i.a(this.g, "getContentWidth");
        return a == null ? 0 : ((Integer) a).intValue();
    }

    public Bitmap getFavicon() {
        return !this.e ? this.g.getFavicon() : this.f.getFavicon();
    }

    public HitTestResult getHitTestResult() {
        return !this.e ? new HitTestResult(this.g.getHitTestResult()) : new HitTestResult(this.f.getHitTestResult());
    }

    public String[] getHttpAuthUsernamePassword(String str, String str2) {
        return !this.e ? this.g.getHttpAuthUsernamePassword(str, str2) : this.f.getHttpAuthUsernamePassword(str, str2);
    }

    @TargetApi(3)
    public String getOriginalUrl() {
        return !this.e ? this.g.getOriginalUrl() : this.f.getOriginalUrl();
    }

    public int getProgress() {
        return !this.e ? this.g.getProgress() : this.f.getProgress();
    }

    public boolean getRendererPriorityWaivedWhenNotVisible() {
        boolean z = false;
        try {
            if (!this.e) {
                if (VERSION.SDK_INT < 26) {
                    return false;
                }
                Object a = i.a(this.g, "getRendererPriorityWaivedWhenNotVisible");
                if (a != null) {
                    z = ((Boolean) a).booleanValue();
                }
            }
            return z;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getRendererRequestedPriority() {
        int i = 0;
        try {
            if (!this.e) {
                if (VERSION.SDK_INT < 26) {
                    return 0;
                }
                Object a = i.a(this.g, "getRendererRequestedPriority");
                if (a != null) {
                    i = ((Integer) a).intValue();
                }
            }
            return i;
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Deprecated
    public float getScale() {
        if (this.e) {
            return this.f.getScale();
        }
        Object a = i.a(this.g, "getScale");
        return a == null ? 0.0f : ((Float) a).floatValue();
    }

    public int getScrollBarDefaultDelayBeforeFade() {
        return getView() == null ? 0 : getView().getScrollBarDefaultDelayBeforeFade();
    }

    public int getScrollBarFadeDuration() {
        return getView() == null ? 0 : getView().getScrollBarFadeDuration();
    }

    public int getScrollBarSize() {
        return getView() == null ? 0 : getView().getScrollBarSize();
    }

    public int getScrollBarStyle() {
        return getView() == null ? 0 : getView().getScrollBarStyle();
    }

    public WebSettings getSettings() {
        WebSettings webSettings = this.h;
        if (webSettings != null) {
            return webSettings;
        }
        webSettings = this.e ? new WebSettings(this.f.getSettings()) : new WebSettings(this.g.getSettings());
        this.h = webSettings;
        return webSettings;
    }

    public IX5WebSettingsExtension getSettingsExtension() {
        return !this.e ? null : this.f.getX5WebViewExtension().getSettingsExtension();
    }

    public int getSysNightModeAlpha() {
        return NIGHT_MODE_ALPHA;
    }

    public String getTitle() {
        return !this.e ? this.g.getTitle() : this.f.getTitle();
    }

    public String getUrl() {
        return !this.e ? this.g.getUrl() : this.f.getUrl();
    }

    public View getView() {
        return !this.e ? this.g : this.f.getView();
    }

    public int getVisibleTitleHeight() {
        if (this.e) {
            return this.f.getVisibleTitleHeight();
        }
        Object a = i.a(this.g, "getVisibleTitleHeight");
        return a == null ? 0 : ((Integer) a).intValue();
    }

    public WebChromeClient getWebChromeClient() {
        return this.o;
    }

    public IX5WebChromeClientExtension getWebChromeClientExtension() {
        return !this.e ? null : this.f.getX5WebViewExtension().getWebChromeClientExtension();
    }

    public int getWebScrollX() {
        return this.e ? this.f.getView().getScrollX() : this.g.getScrollX();
    }

    public int getWebScrollY() {
        return this.e ? this.f.getView().getScrollY() : this.g.getScrollY();
    }

    public WebViewClient getWebViewClient() {
        return this.n;
    }

    public IX5WebViewClientExtension getWebViewClientExtension() {
        return !this.e ? null : this.f.getX5WebViewExtension().getWebViewClientExtension();
    }

    public com.tencent.smtt.export.external.interfaces.IX5WebViewBase.HitTestResult getX5HitTestResult() {
        return !this.e ? null : this.f.getHitTestResult();
    }

    public IX5WebViewExtension getX5WebViewExtension() {
        return !this.e ? null : this.f.getX5WebViewExtension();
    }

    @Deprecated
    public View getZoomControls() {
        return !this.e ? (View) i.a(this.g, "getZoomControls") : this.f.getZoomControls();
    }

    public void goBack() {
        if (this.e) {
            this.f.goBack();
        } else {
            this.g.goBack();
        }
    }

    public void goBackOrForward(int i) {
        if (this.e) {
            this.f.goBackOrForward(i);
        } else {
            this.g.goBackOrForward(i);
        }
    }

    public void goForward() {
        if (this.e) {
            this.f.goForward();
        } else {
            this.g.goForward();
        }
    }

    public void invokeZoomPicker() {
        if (this.e) {
            this.f.invokeZoomPicker();
        } else {
            this.g.invokeZoomPicker();
        }
    }

    public boolean isDayMode() {
        return w;
    }

    public boolean isPrivateBrowsingEnabled() {
        if (this.e) {
            return this.f.isPrivateBrowsingEnable();
        }
        boolean z = false;
        if (VERSION.SDK_INT >= 11) {
            Object a = i.a(this.g, "isPrivateBrowsingEnabled");
            if (a != null) {
                z = ((Boolean) a).booleanValue();
            }
        }
        return z;
    }

    public void loadData(String str, String str2, String str3) {
        if (this.e) {
            this.f.loadData(str, str2, str3);
        } else {
            this.g.loadData(str, str2, str3);
        }
    }

    public void loadDataWithBaseURL(String str, String str2, String str3, String str4, String str5) {
        if (this.e) {
            this.f.loadDataWithBaseURL(str, str2, str3, str4, str5);
        } else {
            this.g.loadDataWithBaseURL(str, str2, str3, str4, str5);
        }
    }

    public void loadUrl(String str) {
        if (str == null) {
            return;
        }
        if (!showDebugView(str)) {
            if (this.e) {
                this.f.loadUrl(str);
            } else {
                this.g.loadUrl(str);
            }
        }
    }

    @TargetApi(8)
    public void loadUrl(String str, Map<String, String> map) {
        if (str == null) {
            return;
        }
        if (!showDebugView(str)) {
            if (this.e) {
                this.f.loadUrl(str, map);
            } else if (VERSION.SDK_INT >= 8) {
                this.g.loadUrl(str, map);
            }
        }
    }

    protected void onDetachedFromWindow() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = "com.xunmeng.pinduoduo";	 Catch:{ all -> 0x001f }
        r1 = r2.i;	 Catch:{ all -> 0x001f }
        r1 = r1.getApplicationInfo();	 Catch:{ all -> 0x001f }
        r1 = r1.packageName;	 Catch:{ all -> 0x001f }
        r0 = r0.equals(r1);	 Catch:{ all -> 0x001f }
        if (r0 == 0) goto L_0x001b;	 Catch:{ all -> 0x001f }
    L_0x0010:
        r0 = new com.tencent.smtt.sdk.WebView$7;	 Catch:{ all -> 0x001f }
        r1 = "onDetachedFromWindow";	 Catch:{ all -> 0x001f }
        r0.<init>(r2, r1);	 Catch:{ all -> 0x001f }
        r0.start();	 Catch:{ all -> 0x001f }
        goto L_0x0022;	 Catch:{ all -> 0x001f }
    L_0x001b:
        r2.a();	 Catch:{ all -> 0x001f }
        goto L_0x0022;
    L_0x001f:
        r2.a();
    L_0x0022:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.onDetachedFromWindow():void");
    }

    public boolean onLongClick(View view) {
        OnLongClickListener onLongClickListener = this.y;
        return onLongClickListener != null ? !onLongClickListener.onLongClick(view) ? a(view) : true : a(view);
    }

    public void onPause() {
        if (this.e) {
            this.f.onPause();
        } else {
            i.a(this.g, "onPause");
        }
    }

    public void onResume() {
        if (this.e) {
            this.f.onResume();
        } else {
            i.a(this.g, "onResume");
        }
    }

    @TargetApi(11)
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (VERSION.SDK_INT >= 21 && b(this.i) && isHardwareAccelerated() && i > 0 && i2 > 0) {
            getLayerType();
        }
    }

    protected void onVisibilityChanged(View view, int i) {
        Context context = this.i;
        if (context == null) {
            super.onVisibilityChanged(view, i);
            return;
        }
        if (p == null) {
            p = context.getApplicationInfo().packageName;
        }
        String str = p;
        if (str == null || !(str.equals(TbsConfig.APP_WX) || p.equals(TbsConfig.APP_QQ))) {
            if (!(i == 0 || this.k || this.a == 0)) {
                String string;
                String str2;
                String str3;
                int e;
                boolean isX5CoreSandboxMode;
                this.k = true;
                String str4 = "";
                if (this.e) {
                    Bundle sdkQBStatisticsInfo = this.f.getX5WebViewExtension().getSdkQBStatisticsInfo();
                    if (sdkQBStatisticsInfo != null) {
                        str4 = sdkQBStatisticsInfo.getString("guid");
                        String string2 = sdkQBStatisticsInfo.getString("qua2");
                        string = sdkQBStatisticsInfo.getString("lc");
                        str2 = str4;
                        str3 = string2;
                        if (TbsConfig.APP_QZONE.equals(this.i.getApplicationInfo().packageName)) {
                            e = e(this.i);
                            if (e == -1) {
                                e = this.a;
                            }
                            this.a = e;
                            f(this.i);
                        }
                        isX5CoreSandboxMode = this.f.getX5WebViewExtension().isX5CoreSandboxMode();
                        b.a(this.i, str2, str3, string, this.a, this.e, h(), isX5CoreSandboxMode);
                        this.a = 0;
                        this.k = false;
                    }
                }
                str2 = str4;
                str3 = str2;
                string = str3;
                if (TbsConfig.APP_QZONE.equals(this.i.getApplicationInfo().packageName)) {
                    e = e(this.i);
                    if (e == -1) {
                        e = this.a;
                    }
                    this.a = e;
                    f(this.i);
                }
                try {
                    isX5CoreSandboxMode = this.f.getX5WebViewExtension().isX5CoreSandboxMode();
                } catch (Throwable th) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("exception: ");
                    stringBuilder.append(th);
                    TbsLog.w("onVisibilityChanged", stringBuilder.toString());
                    isX5CoreSandboxMode = false;
                }
                b.a(this.i, str2, str3, string, this.a, this.e, h(), isX5CoreSandboxMode);
                this.a = 0;
                this.k = false;
            }
            super.onVisibilityChanged(view, i);
            return;
        }
        super.onVisibilityChanged(view, i);
    }

    public boolean overlayHorizontalScrollbar() {
        return !this.e ? this.g.overlayHorizontalScrollbar() : this.f.overlayHorizontalScrollbar();
    }

    public boolean overlayVerticalScrollbar() {
        return this.e ? this.f.overlayVerticalScrollbar() : this.g.overlayVerticalScrollbar();
    }

    public boolean pageDown(boolean z) {
        return !this.e ? this.g.pageDown(z) : this.f.pageDown(z, -1);
    }

    public boolean pageUp(boolean z) {
        return !this.e ? this.g.pageUp(z) : this.f.pageUp(z, -1);
    }

    public void pauseTimers() {
        if (this.e) {
            this.f.pauseTimers();
        } else {
            this.g.pauseTimers();
        }
    }

    @TargetApi(5)
    public void postUrl(String str, byte[] bArr) {
        if (this.e) {
            this.f.postUrl(str, bArr);
        } else {
            this.g.postUrl(str, bArr);
        }
    }

    @Deprecated
    public void refreshPlugins(boolean z) {
        if (this.e) {
            this.f.refreshPlugins(z);
            return;
        }
        i.a(this.g, "refreshPlugins", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
    }

    public void reload() {
        if (this.e) {
            this.f.reload();
        } else {
            this.g.reload();
        }
    }

    @TargetApi(11)
    public void removeJavascriptInterface(String str) {
        if (this.e) {
            this.f.removeJavascriptInterface(str);
        } else if (VERSION.SDK_INT >= 11) {
            i.a(this.g, "removeJavascriptInterface", new Class[]{String.class}, str);
        }
    }

    public void removeView(android.view.View r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r6.e;
        if (r0 != 0) goto L_0x000a;
    L_0x0004:
        r0 = r6.g;
        r0.removeView(r7);
        goto L_0x0028;
    L_0x000a:
        r0 = r6.f;
        r0 = r0.getView();
        r1 = "removeView";	 Catch:{ all -> 0x0028 }
        r2 = 1;	 Catch:{ all -> 0x0028 }
        r3 = new java.lang.Class[r2];	 Catch:{ all -> 0x0028 }
        r4 = android.view.View.class;	 Catch:{ all -> 0x0028 }
        r5 = 0;	 Catch:{ all -> 0x0028 }
        r3[r5] = r4;	 Catch:{ all -> 0x0028 }
        r1 = com.tencent.smtt.utils.i.a(r0, r1, r3);	 Catch:{ all -> 0x0028 }
        r1.setAccessible(r2);	 Catch:{ all -> 0x0028 }
        r2 = new java.lang.Object[r2];	 Catch:{ all -> 0x0028 }
        r2[r5] = r7;	 Catch:{ all -> 0x0028 }
        r1.invoke(r0, r2);	 Catch:{ all -> 0x0028 }
    L_0x0028:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.removeView(android.view.View):void");
    }

    public JSONObject reportInitPerformance(long j, int i, long j2, long j3) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("IS_X5", this.e);
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject;
    }

    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z) {
        View view2;
        if (this.e) {
            view2 = this.f.getView();
            if (!(view2 instanceof ViewGroup)) {
                return false;
            }
            ViewGroup viewGroup = (ViewGroup) view2;
            if (view == this) {
                view = view2;
            }
            return viewGroup.requestChildRectangleOnScreen(view, rect, z);
        }
        view2 = this.g;
        if (view == this) {
            view = view2;
        }
        return view2.requestChildRectangleOnScreen(view, rect, z);
    }

    public void requestFocusNodeHref(Message message) {
        if (this.e) {
            this.f.requestFocusNodeHref(message);
        } else {
            this.g.requestFocusNodeHref(message);
        }
    }

    public void requestImageRef(Message message) {
        if (this.e) {
            this.f.requestImageRef(message);
        } else {
            this.g.requestImageRef(message);
        }
    }

    @Deprecated
    public boolean restorePicture(Bundle bundle, File file) {
        if (this.e) {
            return this.f.restorePicture(bundle, file);
        }
        Object obj = this.g;
        r2 = new Class[2];
        boolean z = false;
        r2[0] = Bundle.class;
        r2[1] = File.class;
        Object a = i.a(obj, "restorePicture", r2, bundle, file);
        if (a != null) {
            z = ((Boolean) a).booleanValue();
        }
        return z;
    }

    public WebBackForwardList restoreState(Bundle bundle) {
        return !this.e ? WebBackForwardList.a(this.g.restoreState(bundle)) : WebBackForwardList.a(this.f.restoreState(bundle));
    }

    public void resumeTimers() {
        if (this.e) {
            this.f.resumeTimers();
        } else {
            this.g.resumeTimers();
        }
    }

    @Deprecated
    public void savePassword(String str, String str2, String str3) {
        if (this.e) {
            this.f.savePassword(str, str2, str3);
            return;
        }
        i.a(this.g, "savePassword", new Class[]{String.class, String.class, String.class}, str, str2, str3);
    }

    @Deprecated
    public boolean savePicture(Bundle bundle, File file) {
        if (this.e) {
            return this.f.savePicture(bundle, file);
        }
        Object obj = this.g;
        r2 = new Class[2];
        boolean z = false;
        r2[0] = Bundle.class;
        r2[1] = File.class;
        Object a = i.a(obj, "savePicture", r2, bundle, file);
        if (a != null) {
            z = ((Boolean) a).booleanValue();
        }
        return z;
    }

    public WebBackForwardList saveState(Bundle bundle) {
        return !this.e ? WebBackForwardList.a(this.g.saveState(bundle)) : WebBackForwardList.a(this.f.saveState(bundle));
    }

    @TargetApi(11)
    public void saveWebArchive(String str) {
        if (this.e) {
            this.f.saveWebArchive(str);
        } else if (VERSION.SDK_INT >= 11) {
            i.a(this.g, "saveWebArchive", new Class[]{String.class}, str);
        }
    }

    @TargetApi(11)
    public void saveWebArchive(String str, boolean z, ValueCallback<String> valueCallback) {
        if (this.e) {
            this.f.saveWebArchive(str, z, valueCallback);
        } else if (VERSION.SDK_INT >= 11) {
            i.a(this.g, "saveWebArchive", new Class[]{String.class, Boolean.TYPE, ValueCallback.class}, str, Boolean.valueOf(z), valueCallback);
        }
    }

    public void setARModeEnable(boolean z) {
        try {
            if (this.e) {
                getSettingsExtension().setARModeEnable(z);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setBackgroundColor(int i) {
        if (this.e) {
            this.f.setBackgroundColor(i);
        } else {
            this.g.setBackgroundColor(i);
        }
        super.setBackgroundColor(i);
    }

    @Deprecated
    public void setCertificate(SslCertificate sslCertificate) {
        if (this.e) {
            this.f.setCertificate(sslCertificate);
        } else {
            this.g.setCertificate(sslCertificate);
        }
    }

    public void setDayOrNight(boolean z) {
        try {
            if (this.e) {
                getSettingsExtension().setDayOrNight(z);
            }
            setSysDayOrNight(z);
            getView().postInvalidate();
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public void setDownloadListener(final DownloadListener downloadListener) {
        boolean z = this.e;
        if (z) {
            this.f.setDownloadListener(new b(this, downloadListener, z));
        } else {
            this.g.setDownloadListener(new DownloadListener(this) {
                final /* synthetic */ WebView b;

                public void onDownloadStart(String str, String str2, String str3, String str4, long j) {
                    DownloadListener downloadListener = downloadListener;
                    if (downloadListener == null) {
                        ApplicationInfo applicationInfo = this.b.i == null ? null : this.b.i.getApplicationInfo();
                        if (applicationInfo != null) {
                            if (TbsConfig.APP_WX.equals(applicationInfo.packageName)) {
                                return;
                            }
                        }
                        MttLoader.loadUrl(this.b.i, str, null, null);
                        return;
                    }
                    downloadListener.onDownloadStart(str, str2, str3, str4, j);
                }
            });
        }
    }

    @TargetApi(16)
    public void setFindListener(final FindListener findListener) {
        if (this.e) {
            this.f.setFindListener(findListener);
        } else if (VERSION.SDK_INT >= 16) {
            this.g.setFindListener(new android.webkit.WebView.FindListener(this) {
                final /* synthetic */ WebView b;

                public void onFindResultReceived(int i, int i2, boolean z) {
                    findListener.onFindResultReceived(i, i2, z);
                }
            });
        }
    }

    public void setHorizontalScrollbarOverlay(boolean z) {
        if (this.e) {
            this.f.setHorizontalScrollbarOverlay(z);
        } else {
            this.g.setHorizontalScrollbarOverlay(z);
        }
    }

    public void setHttpAuthUsernamePassword(String str, String str2, String str3, String str4) {
        if (this.e) {
            this.f.setHttpAuthUsernamePassword(str, str2, str3, str4);
        } else {
            this.g.setHttpAuthUsernamePassword(str, str2, str3, str4);
        }
    }

    public void setInitialScale(int i) {
        if (this.e) {
            this.f.setInitialScale(i);
        } else {
            this.g.setInitialScale(i);
        }
    }

    @Deprecated
    public void setMapTrackballToArrowKeys(boolean z) {
        if (this.e) {
            this.f.setMapTrackballToArrowKeys(z);
            return;
        }
        i.a(this.g, "setMapTrackballToArrowKeys", new Class[]{Boolean.TYPE}, Boolean.valueOf(z));
    }

    public void setNetworkAvailable(boolean z) {
        if (this.e) {
            this.f.setNetworkAvailable(z);
        } else if (VERSION.SDK_INT >= 3) {
            this.g.setNetworkAvailable(z);
        }
    }

    public void setOnLongClickListener(android.view.View.OnLongClickListener r5) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r4 = this;
        r0 = r4.e;
        if (r0 != 0) goto L_0x000a;
    L_0x0004:
        r0 = r4.g;
        r0.setOnLongClickListener(r5);
        goto L_0x0042;
    L_0x000a:
        r0 = r4.f;
        r0 = r0.getView();
        r1 = r4.x;	 Catch:{ all -> 0x0042 }
        if (r1 != 0) goto L_0x0039;	 Catch:{ all -> 0x0042 }
    L_0x0014:
        r1 = "getListenerInfo";	 Catch:{ all -> 0x0042 }
        r2 = 0;	 Catch:{ all -> 0x0042 }
        r2 = new java.lang.Class[r2];	 Catch:{ all -> 0x0042 }
        r1 = com.tencent.smtt.utils.i.a(r0, r1, r2);	 Catch:{ all -> 0x0042 }
        r2 = 1;	 Catch:{ all -> 0x0042 }
        r1.setAccessible(r2);	 Catch:{ all -> 0x0042 }
        r3 = 0;	 Catch:{ all -> 0x0042 }
        r0 = r1.invoke(r0, r3);	 Catch:{ all -> 0x0042 }
        r1 = r0.getClass();	 Catch:{ all -> 0x0042 }
        r3 = "mOnLongClickListener";	 Catch:{ all -> 0x0042 }
        r1 = r1.getDeclaredField(r3);	 Catch:{ all -> 0x0042 }
        r1.setAccessible(r2);	 Catch:{ all -> 0x0042 }
        r0 = r1.get(r0);	 Catch:{ all -> 0x0042 }
        r4.x = r0;	 Catch:{ all -> 0x0042 }
    L_0x0039:
        r4.y = r5;
        r5 = r4.getView();
        r5.setOnLongClickListener(r4);
    L_0x0042:
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.setOnLongClickListener(android.view.View$OnLongClickListener):void");
    }

    public void setOnTouchListener(OnTouchListener onTouchListener) {
        getView().setOnTouchListener(onTouchListener);
    }

    @Deprecated
    public void setPictureListener(final PictureListener pictureListener) {
        if (this.e) {
            if (pictureListener == null) {
                this.f.setPictureListener(null);
            } else {
                this.f.setPictureListener(new com.tencent.smtt.export.external.interfaces.IX5WebViewBase.PictureListener(this) {
                    final /* synthetic */ WebView b;

                    public void onNewPicture(IX5WebViewBase iX5WebViewBase, Picture picture, boolean z) {
                        this.b.a(iX5WebViewBase);
                        pictureListener.onNewPicture(this.b, picture);
                    }

                    public void onNewPictureIfHaveContent(IX5WebViewBase iX5WebViewBase, Picture picture) {
                    }
                });
            }
        } else if (pictureListener == null) {
            this.g.setPictureListener(null);
        } else {
            this.g.setPictureListener(new android.webkit.WebView.PictureListener(this) {
                final /* synthetic */ WebView b;

                public void onNewPicture(android.webkit.WebView webView, Picture picture) {
                    this.b.a(webView);
                    pictureListener.onNewPicture(this.b, picture);
                }
            });
        }
    }

    public void setRendererPriorityPolicy(int i, boolean z) {
        try {
            if (!this.e && VERSION.SDK_INT >= 26) {
                i.a(this.g, "setRendererPriorityPolicy", new Class[]{Integer.TYPE, Boolean.TYPE}, Integer.valueOf(i), Boolean.valueOf(z));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setScrollBarStyle(int i) {
        if (this.e) {
            this.f.getView().setScrollBarStyle(i);
        } else {
            this.g.setScrollBarStyle(i);
        }
    }

    public void setSysNightModeAlpha(int i) {
        NIGHT_MODE_ALPHA = i;
    }

    public void setVerticalScrollbarOverlay(boolean z) {
        if (this.e) {
            this.f.setVerticalScrollbarOverlay(z);
        } else {
            this.g.setVerticalScrollbarOverlay(z);
        }
    }

    public boolean setVideoFullScreen(Context context, boolean z) {
        if (!context.getApplicationInfo().processName.contains("com.tencent.android.qqdownloader") || this.f == null) {
            return false;
        }
        Bundle bundle = new Bundle();
        String str = "DefaultVideoScreen";
        if (z) {
            bundle.putInt(str, 2);
        } else {
            bundle.putInt(str, 1);
        }
        this.f.getX5WebViewExtension().invokeMiscMethod("setVideoParams", bundle);
        return true;
    }

    public void setVisibility(int i) {
        super.setVisibility(i);
        if (getView() != null) {
            getView().setVisibility(i);
        }
    }

    public void setWebChromeClient(WebChromeClient webChromeClient) {
        WebChromeClient webChromeClient2 = null;
        if (this.e) {
            IX5WebChromeClient hVar;
            IX5WebViewBase iX5WebViewBase = this.f;
            if (webChromeClient != null) {
                hVar = new h(w.a().a(true).i(), this, webChromeClient);
            }
            iX5WebViewBase.setWebChromeClient(hVar);
        } else {
            android.webkit.WebView webView = this.g;
            if (webChromeClient != null) {
                webChromeClient2 = new SystemWebChromeClient(this, webChromeClient);
            }
            webView.setWebChromeClient(webChromeClient2);
        }
        this.o = webChromeClient;
    }

    public void setWebChromeClientExtension(IX5WebChromeClientExtension iX5WebChromeClientExtension) {
        if (this.e) {
            this.f.getX5WebViewExtension().setWebChromeClientExtension(iX5WebChromeClientExtension);
        }
    }

    public void setWebViewCallbackClient(WebViewCallbackClient webViewCallbackClient) {
        this.mWebViewCallbackClient = webViewCallbackClient;
        if (this.e && getX5WebViewExtension() != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("flag", true);
            getX5WebViewExtension().invokeMiscMethod("setWebViewCallbackClientFlag", bundle);
        }
    }

    public void setWebViewClient(WebViewClient webViewClient) {
        WebViewClient webViewClient2 = null;
        if (this.e) {
            IX5WebViewClient iVar;
            IX5WebViewBase iX5WebViewBase = this.f;
            if (webViewClient != null) {
                iVar = new i(w.a().a(true).j(), this, webViewClient);
            }
            iX5WebViewBase.setWebViewClient(iVar);
        } else {
            android.webkit.WebView webView = this.g;
            if (webViewClient != null) {
                webViewClient2 = new SystemWebViewClient(this, webViewClient);
            }
            webView.setWebViewClient(webViewClient2);
        }
        this.n = webViewClient;
    }

    public void setWebViewClientExtension(IX5WebViewClientExtension iX5WebViewClientExtension) {
        if (this.e) {
            this.f.getX5WebViewExtension().setWebViewClientExtension(iX5WebViewClientExtension);
        }
    }

    @SuppressLint({"NewApi"})
    public boolean showDebugView(String str) {
        str = str.toLowerCase();
        if (str.startsWith("https://debugtbs.qq.com")) {
            getView().setVisibility(4);
            d.a(this.i).a(str, this, this.i, n.a().getLooper());
            return true;
        } else if (!str.startsWith("https://debugx5.qq.com") || this.e) {
            return false;
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("<!DOCTYPE html><html><body>");
            stringBuilder.append("<head>");
            stringBuilder.append("<title>无法打开debugx5</title>");
            stringBuilder.append("<meta name=\"viewport\" content=\"width=device-width, user-scalable=no\" />");
            stringBuilder.append("</head>");
            stringBuilder.append("<br/><br /><h2>debugx5页面仅在使用了X5内核时有效，由于当前没有使用X5内核，无法打开debugx5！</h2><br />");
            stringBuilder.append("尝试<a href=\"https://debugtbs.qq.com?10000\">进入DebugTbs安装或打开X5内核</a>");
            stringBuilder.append("</body></html>");
            loadDataWithBaseURL(null, stringBuilder.toString(), "text/html", EncryptUtil.CHARSET, null);
            return true;
        }
    }

    public boolean showFindDialog(String str, boolean z) {
        return false;
    }

    public void stopLoading() {
        if (this.e) {
            this.f.stopLoading();
        } else {
            this.g.stopLoading();
        }
    }

    public void super_computeScroll() {
        if (this.e) {
            try {
                i.a(this.f.getView(), "super_computeScroll");
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        this.g.a();
    }

    public boolean super_dispatchTouchEvent(android.view.MotionEvent r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r6.e;
        if (r0 != 0) goto L_0x000b;
    L_0x0004:
        r0 = r6.g;
        r7 = r0.b(r7);
        return r7;
    L_0x000b:
        r0 = r6.f;
        r0 = r0.getView();
        r1 = 0;
        r2 = "super_dispatchTouchEvent";	 Catch:{ all -> 0x002c }
        r3 = 1;	 Catch:{ all -> 0x002c }
        r4 = new java.lang.Class[r3];	 Catch:{ all -> 0x002c }
        r5 = android.view.MotionEvent.class;	 Catch:{ all -> 0x002c }
        r4[r1] = r5;	 Catch:{ all -> 0x002c }
        r3 = new java.lang.Object[r3];	 Catch:{ all -> 0x002c }
        r3[r1] = r7;	 Catch:{ all -> 0x002c }
        r7 = com.tencent.smtt.utils.i.a(r0, r2, r4, r3);	 Catch:{ all -> 0x002c }
        if (r7 != 0) goto L_0x0026;	 Catch:{ all -> 0x002c }
    L_0x0025:
        goto L_0x002c;	 Catch:{ all -> 0x002c }
    L_0x0026:
        r7 = (java.lang.Boolean) r7;	 Catch:{ all -> 0x002c }
        r1 = r7.booleanValue();	 Catch:{ all -> 0x002c }
    L_0x002c:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.super_dispatchTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean super_onInterceptTouchEvent(android.view.MotionEvent r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r6.e;
        if (r0 != 0) goto L_0x000b;
    L_0x0004:
        r0 = r6.g;
        r7 = r0.c(r7);
        return r7;
    L_0x000b:
        r0 = r6.f;
        r0 = r0.getView();
        r1 = 0;
        r2 = "super_onInterceptTouchEvent";	 Catch:{ all -> 0x002c }
        r3 = 1;	 Catch:{ all -> 0x002c }
        r4 = new java.lang.Class[r3];	 Catch:{ all -> 0x002c }
        r5 = android.view.MotionEvent.class;	 Catch:{ all -> 0x002c }
        r4[r1] = r5;	 Catch:{ all -> 0x002c }
        r3 = new java.lang.Object[r3];	 Catch:{ all -> 0x002c }
        r3[r1] = r7;	 Catch:{ all -> 0x002c }
        r7 = com.tencent.smtt.utils.i.a(r0, r2, r4, r3);	 Catch:{ all -> 0x002c }
        if (r7 != 0) goto L_0x0026;	 Catch:{ all -> 0x002c }
    L_0x0025:
        goto L_0x002c;	 Catch:{ all -> 0x002c }
    L_0x0026:
        r7 = (java.lang.Boolean) r7;	 Catch:{ all -> 0x002c }
        r1 = r7.booleanValue();	 Catch:{ all -> 0x002c }
    L_0x002c:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.super_onInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public void super_onOverScrolled(int i, int i2, boolean z, boolean z2) {
        if (this.e) {
            try {
                i.a(this.f.getView(), "super_onOverScrolled", new Class[]{Integer.TYPE, Integer.TYPE, Boolean.TYPE, Boolean.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Boolean.valueOf(z), Boolean.valueOf(z2));
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        this.g.a(i, i2, z, z2);
    }

    public void super_onScrollChanged(int i, int i2, int i3, int i4) {
        if (this.e) {
            try {
                i.a(this.f.getView(), "super_onScrollChanged", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE}, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), Integer.valueOf(i4));
                return;
            } catch (Throwable th) {
                th.printStackTrace();
                return;
            }
        }
        this.g.a(i, i2, i3, i4);
    }

    public boolean super_onTouchEvent(android.view.MotionEvent r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r6.e;
        if (r0 != 0) goto L_0x000b;
    L_0x0004:
        r0 = r6.g;
        r7 = r0.a(r7);
        return r7;
    L_0x000b:
        r0 = r6.f;
        r0 = r0.getView();
        r1 = 0;
        r2 = "super_onTouchEvent";	 Catch:{ all -> 0x002c }
        r3 = 1;	 Catch:{ all -> 0x002c }
        r4 = new java.lang.Class[r3];	 Catch:{ all -> 0x002c }
        r5 = android.view.MotionEvent.class;	 Catch:{ all -> 0x002c }
        r4[r1] = r5;	 Catch:{ all -> 0x002c }
        r3 = new java.lang.Object[r3];	 Catch:{ all -> 0x002c }
        r3[r1] = r7;	 Catch:{ all -> 0x002c }
        r7 = com.tencent.smtt.utils.i.a(r0, r2, r4, r3);	 Catch:{ all -> 0x002c }
        if (r7 != 0) goto L_0x0026;	 Catch:{ all -> 0x002c }
    L_0x0025:
        goto L_0x002c;	 Catch:{ all -> 0x002c }
    L_0x0026:
        r7 = (java.lang.Boolean) r7;	 Catch:{ all -> 0x002c }
        r1 = r7.booleanValue();	 Catch:{ all -> 0x002c }
    L_0x002c:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.super_onTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean super_overScrollBy(int r16, int r17, int r18, int r19, int r20, int r21, int r22, int r23, boolean r24) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r15 = this;
        r0 = r15;
        r1 = r0.e;
        if (r1 != 0) goto L_0x001e;
    L_0x0005:
        r2 = r0.g;
        r3 = r16;
        r4 = r17;
        r5 = r18;
        r6 = r19;
        r7 = r20;
        r8 = r21;
        r9 = r22;
        r10 = r23;
        r11 = r24;
        r1 = r2.a(r3, r4, r5, r6, r7, r8, r9, r10, r11);
        return r1;
    L_0x001e:
        r1 = r0.f;
        r1 = r1.getView();
        r2 = 0;
        r3 = "super_overScrollBy";	 Catch:{ all -> 0x009d }
        r4 = 9;	 Catch:{ all -> 0x009d }
        r5 = new java.lang.Class[r4];	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.TYPE;	 Catch:{ all -> 0x009d }
        r5[r2] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.TYPE;	 Catch:{ all -> 0x009d }
        r7 = 1;	 Catch:{ all -> 0x009d }
        r5[r7] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.TYPE;	 Catch:{ all -> 0x009d }
        r8 = 2;	 Catch:{ all -> 0x009d }
        r5[r8] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.TYPE;	 Catch:{ all -> 0x009d }
        r9 = 3;	 Catch:{ all -> 0x009d }
        r5[r9] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.TYPE;	 Catch:{ all -> 0x009d }
        r10 = 4;	 Catch:{ all -> 0x009d }
        r5[r10] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.TYPE;	 Catch:{ all -> 0x009d }
        r11 = 5;	 Catch:{ all -> 0x009d }
        r5[r11] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.TYPE;	 Catch:{ all -> 0x009d }
        r12 = 6;	 Catch:{ all -> 0x009d }
        r5[r12] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.TYPE;	 Catch:{ all -> 0x009d }
        r13 = 7;	 Catch:{ all -> 0x009d }
        r5[r13] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Boolean.TYPE;	 Catch:{ all -> 0x009d }
        r14 = 8;	 Catch:{ all -> 0x009d }
        r5[r14] = r6;	 Catch:{ all -> 0x009d }
        r4 = new java.lang.Object[r4];	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.valueOf(r16);	 Catch:{ all -> 0x009d }
        r4[r2] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.valueOf(r17);	 Catch:{ all -> 0x009d }
        r4[r7] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.valueOf(r18);	 Catch:{ all -> 0x009d }
        r4[r8] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.valueOf(r19);	 Catch:{ all -> 0x009d }
        r4[r9] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.valueOf(r20);	 Catch:{ all -> 0x009d }
        r4[r10] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.valueOf(r21);	 Catch:{ all -> 0x009d }
        r4[r11] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.valueOf(r22);	 Catch:{ all -> 0x009d }
        r4[r12] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Integer.valueOf(r23);	 Catch:{ all -> 0x009d }
        r4[r13] = r6;	 Catch:{ all -> 0x009d }
        r6 = java.lang.Boolean.valueOf(r24);	 Catch:{ all -> 0x009d }
        r4[r14] = r6;	 Catch:{ all -> 0x009d }
        r1 = com.tencent.smtt.utils.i.a(r1, r3, r5, r4);	 Catch:{ all -> 0x009d }
        if (r1 != 0) goto L_0x0097;	 Catch:{ all -> 0x009d }
    L_0x0096:
        goto L_0x009d;	 Catch:{ all -> 0x009d }
    L_0x0097:
        r1 = (java.lang.Boolean) r1;	 Catch:{ all -> 0x009d }
        r2 = r1.booleanValue();	 Catch:{ all -> 0x009d }
    L_0x009d:
        return r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.super_overScrollBy(int, int, int, int, int, int, int, int, boolean):boolean");
    }

    public void switchNightMode(boolean z) {
        if (z != w) {
            String str;
            w = z;
            String str2 = "QB_SDK";
            if (w) {
                TbsLog.e(str2, "deleteNightMode");
                str = "javascript:document.getElementsByTagName('HEAD').item(0).removeChild(document.getElementById('QQBrowserSDKNightMode'));";
            } else {
                TbsLog.e(str2, "nightMode");
                str = "javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);";
            }
            loadUrl(str);
        }
    }

    public void switchToNightMode() {
        String str = "QB_SDK";
        TbsLog.e(str, "switchToNightMode 01");
        if (!w) {
            TbsLog.e(str, "switchToNightMode");
            loadUrl("javascript:var style = document.createElement('style');style.type='text/css';style.id='QQBrowserSDKNightMode';style.innerHTML='html,body{background:none !important;background-color: #1d1e2a !important;}html *{background-color: #1d1e2a !important; color:#888888 !important;border-color:#3e4f61 !important;text-shadow:none !important;box-shadow:none !important;}a,a *{border-color:#4c5b99 !important; color:#2d69b3 !important;text-decoration:none !important;}a:visited,a:visited *{color:#a600a6 !important;}a:active,a:active *{color:#5588AA !important;}input,select,textarea,option,button{background-image:none !important;color:#AAAAAA !important;border-color:#4c5b99 !important;}form,div,button,span{background-color:#1d1e2a !important; border-color:#4c5b99 !important;}img{opacity:0.5}';document.getElementsByTagName('HEAD').item(0).appendChild(style);");
        }
    }

    public void tbsWebviewDestroy(boolean r1) {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: com.tencent.smtt.sdk.WebView.tbsWebviewDestroy(boolean):void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.core.ProcessClass.processDependencies(ProcessClass.java:56)
	at jadx.core.ProcessClass.process(ProcessClass.java:39)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = r14.k;
        r1 = 0;
        r2 = 1;
        if (r0 != 0) goto L_0x008f;
        r0 = r14.a;
        if (r0 == 0) goto L_0x008f;
        r14.k = r2;
        r0 = r14.e;
        if (r0 == 0) goto L_0x002f;
        r0 = r14.f;
        r0 = r0.getX5WebViewExtension();
        r0 = r0.getSdkQBStatisticsInfo();
        if (r0 == 0) goto L_0x002f;
        r3 = "guid";
        r3 = r0.getString(r3);
        r4 = "qua2";
        r4 = r0.getString(r4);
        r5 = "lc";
        r0 = r0.getString(r5);
        goto L_0x0035;
        r3 = "";
        r4 = "";
        r0 = "";
        r8 = r0;
        r6 = r3;
        r7 = r4;
        r0 = r14.i;
        r0 = r0.getApplicationInfo();
        r0 = r0.packageName;
        r3 = "com.qzone";
        r0 = r3.equals(r0);
        if (r0 == 0) goto L_0x005a;
        r0 = r14.i;
        r0 = r14.e(r0);
        r3 = -1;
        if (r0 != r3) goto L_0x0053;
        r0 = r14.a;
        r14.a = r0;
        r0 = r14.i;
        r14.f(r0);
        r0 = r14.f;
        r0 = r0.getX5WebViewExtension();
        r0 = r0.isX5CoreSandboxMode();
        r13 = r0;
        goto L_0x007e;
    L_0x0066:
        r0 = move-exception;
        r3 = new java.lang.StringBuilder;
        r3.<init>();
        r4 = "exception: ";
        r3.append(r4);
        r3.append(r0);
        r0 = r3.toString();
        r3 = "tbsWebviewDestroy";
        com.tencent.smtt.utils.TbsLog.w(r3, r0);
        r13 = 0;
        r5 = r14.i;
        r9 = r14.a;
        r10 = r14.e;
        r11 = r14.h();
        com.tencent.smtt.sdk.stat.b.a(r5, r6, r7, r8, r9, r10, r11, r13);
        r14.a = r1;
        r14.k = r1;
        r0 = r14.e;
        if (r0 != 0) goto L_0x0137;
        r0 = 0;
        r3 = "android.webkit.WebViewClassic";
        r3 = java.lang.Class.forName(r3);
        r4 = "fromWebView";
        r5 = new java.lang.Class[r2];
        r6 = android.webkit.WebView.class;
        r5[r1] = r6;
        r4 = r3.getMethod(r4, r5);
        r4.setAccessible(r2);
        r5 = new java.lang.Object[r2];
        r6 = r14.g;
        r5[r1] = r6;
        r1 = r4.invoke(r0, r5);
        if (r1 == 0) goto L_0x00f6;
        r4 = "mListBoxDialog";
        r3 = r3.getDeclaredField(r4);
        r3.setAccessible(r2);
        r1 = r3.get(r1);
        if (r1 == 0) goto L_0x00f6;
        r1 = (android.app.Dialog) r1;
        r1.setOnCancelListener(r0);
        r3 = "android.app.Dialog";
        r3 = java.lang.Class.forName(r3);
        r4 = "CANCEL";
        r4 = r3.getDeclaredField(r4);
        r4.setAccessible(r2);
        r4 = r4.get(r1);
        r4 = (java.lang.Integer) r4;
        r4 = r4.intValue();
        r5 = "mListenersHandler";
        r3 = r3.getDeclaredField(r5);
        r3.setAccessible(r2);
        r1 = r3.get(r1);
        r1 = (android.os.Handler) r1;
        r1.removeMessages(r4);
        goto L_0x00f6;
        if (r15 == 0) goto L_0x00fd;
        r15 = r14.g;
        r15.destroy();
        r15 = "android.webkit.BrowserFrame";
        r15 = java.lang.Class.forName(r15);
        r1 = "sConfigCallback";
        r15 = r15.getDeclaredField(r1);
        r15.setAccessible(r2);
        r1 = r15.get(r0);
        r1 = (android.content.ComponentCallbacks) r1;
        if (r1 == 0) goto L_0x013e;
        r15.set(r0, r0);
        r15 = "android.view.ViewRoot";
        r15 = java.lang.Class.forName(r15);
        r3 = "sConfigCallbacks";
        r15 = r15.getDeclaredField(r3);
        r15.setAccessible(r2);
        r15 = r15.get(r0);
        if (r15 == 0) goto L_0x013e;
        r15 = (java.util.List) r15;
        monitor-enter(r15);
        r15.remove(r1);
        monitor-exit(r15);
        goto L_0x013e;
        r0 = move-exception;
        monitor-exit(r15);
        throw r0;
        if (r15 == 0) goto L_0x013e;
        r15 = r14.f;
        r15.destroy();
        r15 = new java.lang.StringBuilder;
        r15.<init>();
        r0 = "X5 GUID = ";
        r15.append(r0);
        r0 = com.tencent.smtt.sdk.QbSdk.b();
        r15.append(r0);
        r15 = r15.toString();
        r0 = "WebView";
        com.tencent.smtt.utils.TbsLog.i(r0, r15);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.WebView.tbsWebviewDestroy(boolean):void");
    }

    public boolean zoomIn() {
        return !this.e ? this.g.zoomIn() : this.f.zoomIn();
    }

    public boolean zoomOut() {
        return !this.e ? this.g.zoomOut() : this.f.zoomOut();
    }
}
