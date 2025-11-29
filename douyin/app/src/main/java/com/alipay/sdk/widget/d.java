package com.alipay.sdk.widget;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.ImageView;
import com.alipay.sdk.util.j;
import com.alipay.sdk.util.l;
import com.alipay.sdk.widget.e;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class d extends com.alipay.sdk.widget.c implements e.f, e.g, e.h {
    public static final String A0 = "alipayjsbridge://";
    public static final String B0 = "onBack";
    public static final String C0 = "setTitle";
    public static final String D0 = "onRefresh";
    public static final String E0 = "showBackButton";
    public static final String F0 = "onExit";
    public static final String G0 = "onLoadJs";
    public static final String H0 = "callNativeFunc";
    public static final String I0 = "back";
    public static final String J0 = "title";
    public static final String K0 = "refresh";
    public static final String L0 = "backButton";
    public static final String M0 = "refreshButton";
    public static final String N0 = "exit";
    public static final String O0 = "action";
    public static final String P0 = "pushWindow";
    public static final String Q0 = "h5JsFuncCallback";
    public static final String R0 = "sdkInfo";
    private static final String z0 = "sdk_result_code:";
    private final c.a.b.i.a v0;
    private boolean w0;
    private boolean s0 = true;
    private String t0 = "GET";
    private boolean u0 = false;
    private com.alipay.sdk.widget.e x0 = null;
    private f y0 = new f();

    /* loaded from: classes.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.o0.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class b extends e {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.alipay.sdk.widget.e f3216b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.alipay.sdk.widget.e eVar) {
            super(d.this, null);
            this.f3216b = eVar;
        }

        @Override // com.alipay.sdk.widget.d.e, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.f3216b.a();
            d.this.u0 = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public class c extends e {

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ com.alipay.sdk.widget.e f3218b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ String f3219c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.alipay.sdk.widget.e eVar, String str) {
            super(d.this, null);
            this.f3218b = eVar;
            this.f3219c = str;
        }

        @Override // com.alipay.sdk.widget.d.e, android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            d.this.removeView(this.f3218b);
            d.this.x0.a(this.f3219c);
            d.this.u0 = false;
        }
    }

    /* renamed from: com.alipay.sdk.widget.d$d  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    class RunnableC0119d implements Runnable {
        final /* synthetic */ Activity o0;
        final /* synthetic */ SslErrorHandler p0;

        /* renamed from: com.alipay.sdk.widget.d$d$a */
        /* loaded from: classes.dex */
        class a implements DialogInterface.OnClickListener {
            a() {
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                RunnableC0119d.this.p0.cancel();
                com.alipay.sdk.app.c.a.a(d.this.v0, com.alipay.sdk.app.c.b.k, com.alipay.sdk.app.c.b.E, "2");
                com.alipay.sdk.app.b.a(com.alipay.sdk.app.b.c());
                RunnableC0119d.this.o0.finish();
            }
        }

        RunnableC0119d(Activity activity, SslErrorHandler sslErrorHandler) {
            this.o0 = activity;
            this.p0 = sslErrorHandler;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.alipay.sdk.widget.b.a(this.o0, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，请安装支付宝后重试。", "确定", new a(), null, null);
        }
    }

    /* loaded from: classes.dex */
    private abstract class e implements Animation.AnimationListener {
        private e() {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        /* synthetic */ e(d dVar, a aVar) {
            this();
        }
    }

    public d(Activity activity, c.a.b.i.a aVar, String str) {
        super(activity, str);
        this.v0 = aVar;
        e();
    }

    private synchronized boolean e() {
        try {
            this.x0 = new com.alipay.sdk.widget.e(this.o0, this.v0, new e.C0121e(!c(), !c()));
            this.x0.setChromeProxy(this);
            this.x0.setWebClientProxy(this);
            this.x0.setWebEventProxy(this);
            addView(this.x0);
        } catch (Exception unused) {
            return false;
        }
        return true;
    }

    private synchronized void f() {
        Activity activity = this.o0;
        com.alipay.sdk.widget.e eVar = this.x0;
        if (!(activity == null || eVar == null)) {
            if (this.s0) {
                activity.finish();
            } else {
                eVar.a("javascript:window.AlipayJSBridge.callListener('h5BackAction');");
            }
        }
    }

    private synchronized void g() {
        WebView webView = this.x0.getWebView();
        if (webView.canGoBack()) {
            webView.goBack();
        } else if (this.y0 == null || this.y0.b()) {
            a(false);
        } else {
            h();
        }
    }

    private synchronized boolean h() {
        if (this.y0.b()) {
            this.o0.finish();
        } else {
            this.u0 = true;
            com.alipay.sdk.widget.e eVar = this.x0;
            this.x0 = this.y0.a();
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new b(eVar));
            eVar.setAnimation(translateAnimation);
            removeView(eVar);
            addView(this.x0);
        }
        return true;
    }

    @Override // com.alipay.sdk.widget.e.f
    public synchronized void c(com.alipay.sdk.widget.e eVar, String str) {
        if (!str.startsWith("http") && !eVar.getUrl().endsWith(str)) {
            this.x0.getTitle().setText(str);
        }
    }

    @Override // com.alipay.sdk.widget.e.g
    public synchronized boolean d(com.alipay.sdk.widget.e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Activity activity = this.o0;
        if (activity == null) {
            return true;
        }
        if (l.a(this.v0, str, activity)) {
            return true;
        }
        if (str.startsWith(A0)) {
            b(str.substring(17));
        } else if (TextUtils.equals(str, c.a.b.c.a.o)) {
            a(false);
        } else if (str.startsWith("http://") || str.startsWith("https://")) {
            this.x0.a(str);
        } else {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            activity.startActivity(intent);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public synchronized boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.u0 ? true : super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.alipay.sdk.widget.c
    public synchronized boolean b() {
        Activity activity = this.o0;
        if (activity == null) {
            return true;
        }
        if (c()) {
            com.alipay.sdk.widget.e eVar = this.x0;
            if (!(eVar == null || eVar.getWebView() == null)) {
                if (!eVar.getWebView().canGoBack()) {
                    com.alipay.sdk.app.b.a(com.alipay.sdk.app.b.c());
                    activity.finish();
                } else if (d()) {
                    com.alipay.sdk.app.c b2 = com.alipay.sdk.app.c.b(com.alipay.sdk.app.c.NETWORK_ERROR.a());
                    com.alipay.sdk.app.b.a(com.alipay.sdk.app.b.a(b2.a(), b2.b(), ""));
                    activity.finish();
                }
                return true;
            }
            activity.finish();
            return true;
        }
        if (!this.u0) {
            f();
        }
        return true;
    }

    public synchronized void a(String str, String str2, boolean z) {
        this.t0 = str2;
        this.x0.getTitle().setText(str);
        this.s0 = z;
    }

    private synchronized void a(boolean z) {
        com.alipay.sdk.app.b.a(z);
        this.o0.finish();
    }

    @Override // com.alipay.sdk.widget.c
    public synchronized void a(String str) {
        if ("POST".equals(this.t0)) {
            this.x0.a(str, (byte[]) null);
        } else {
            this.x0.a(str);
        }
        com.alipay.sdk.widget.c.a(this.x0.getWebView());
    }

    @Override // com.alipay.sdk.widget.c
    public synchronized void a() {
        this.x0.a();
        this.y0.c();
    }

    @Override // com.alipay.sdk.widget.e.f
    public synchronized boolean a(com.alipay.sdk.widget.e eVar, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (str2.startsWith("<head>") && str2.contains(z0)) {
            this.o0.runOnUiThread(new a());
        }
        jsPromptResult.cancel();
        return true;
    }

    public boolean d() {
        return this.w0;
    }

    private synchronized boolean b(String str, String str2) {
        com.alipay.sdk.widget.e eVar = this.x0;
        try {
            this.x0 = new com.alipay.sdk.widget.e(this.o0, this.v0, new e.C0121e(!c(), !c()));
            this.x0.setChromeProxy(this);
            this.x0.setWebClientProxy(this);
            this.x0.setWebEventProxy(this);
            if (!TextUtils.isEmpty(str2)) {
                this.x0.getTitle().setText(str2);
            }
            this.u0 = true;
            this.y0.a(eVar);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new c(eVar, str));
            this.x0.setAnimation(translateAnimation);
            addView(this.x0);
        } catch (Throwable unused) {
            return false;
        }
        return true;
    }

    @Override // com.alipay.sdk.widget.e.g
    public synchronized boolean a(com.alipay.sdk.widget.e eVar, String str) {
        c.a.b.i.a aVar = this.v0;
        com.alipay.sdk.app.c.a.b(aVar, com.alipay.sdk.app.c.b.l, "h5ld", SystemClock.elapsedRealtime() + "|" + l.e(str));
        return false;
    }

    @Override // com.alipay.sdk.widget.e.g
    public synchronized boolean a(com.alipay.sdk.widget.e eVar, int i, String str, String str2) {
        this.w0 = true;
        c.a.b.i.a aVar = this.v0;
        com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.k, com.alipay.sdk.app.c.b.C, "onReceivedError:" + str2);
        eVar.getRefreshButton().setVisibility(0);
        return false;
    }

    @Override // com.alipay.sdk.widget.e.g
    public synchronized boolean a(com.alipay.sdk.widget.e eVar, SslErrorHandler sslErrorHandler, SslError sslError) {
        Activity activity = this.o0;
        if (activity == null) {
            return true;
        }
        c.a.b.i.a aVar = this.v0;
        com.alipay.sdk.app.c.a.a(aVar, com.alipay.sdk.app.c.b.k, com.alipay.sdk.app.c.b.C, "2-" + sslError);
        activity.runOnUiThread(new RunnableC0119d(activity, sslErrorHandler));
        return true;
    }

    private synchronized void a(String str, String str2, String str3) {
        com.alipay.sdk.widget.e eVar = this.x0;
        if (eVar != null) {
            JSONObject c2 = l.c(str3);
            if ("title".equals(str) && c2.has("title")) {
                eVar.getTitle().setText(c2.optString("title", ""));
            } else if (K0.equals(str)) {
                eVar.getWebView().reload();
            } else if (I0.equals(str)) {
                g();
            } else {
                int i = 0;
                if (N0.equals(str)) {
                    com.alipay.sdk.app.b.a(c2.optString(j.f3202c, null));
                    a(c2.optBoolean(FirebaseAnalytics.b.F, false));
                } else if (L0.equals(str)) {
                    boolean optBoolean = c2.optBoolean("show", true);
                    ImageView backButton = eVar.getBackButton();
                    if (!optBoolean) {
                        i = 4;
                    }
                    backButton.setVisibility(i);
                } else if (M0.equals(str)) {
                    boolean optBoolean2 = c2.optBoolean("show", true);
                    ImageView refreshButton = eVar.getRefreshButton();
                    if (!optBoolean2) {
                        i = 4;
                    }
                    refreshButton.setVisibility(i);
                } else if (P0.equals(str) && c2.optString("url", null) != null) {
                    b(c2.optString("url"), c2.optString("title", ""));
                } else if (R0.equals(str)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sdk_version", "15.7.7");
                    jSONObject.put("app_name", this.v0.a());
                    jSONObject.put("app_version", this.v0.b());
                    eVar.a(String.format("window.AlipayJSBridge.callBackFromNativeFunc('%s','%s');", str2, jSONObject.toString().replace("'", "")));
                }
            }
        }
    }

    @Override // com.alipay.sdk.widget.e.g
    public synchronized boolean b(com.alipay.sdk.widget.e eVar, String str) {
        c.a.b.i.a aVar = this.v0;
        com.alipay.sdk.app.c.a.b(aVar, com.alipay.sdk.app.c.b.l, "h5ldd", SystemClock.elapsedRealtime() + "|" + l.e(str));
        eVar.a("javascript:window.prompt('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
        eVar.getRefreshButton().setVisibility(0);
        return true;
    }

    private synchronized void b(String str) {
        Map<String, String> a2 = l.a(this.v0, str);
        if (str.startsWith(H0)) {
            a(a2.get("func"), a2.get("cbId"), a2.get("data"));
        } else if (str.startsWith(B0)) {
            g();
        } else if (str.startsWith(C0) && a2.containsKey("title")) {
            this.x0.getTitle().setText(a2.get("title"));
        } else if (str.startsWith(D0)) {
            this.x0.getWebView().reload();
        } else if (str.startsWith(E0) && a2.containsKey("bshow")) {
            this.x0.getBackButton().setVisibility(TextUtils.equals("true", a2.get("bshow")) ? 0 : 4);
        } else if (str.startsWith(F0)) {
            com.alipay.sdk.app.b.a(a2.get(j.f3202c));
            a(TextUtils.equals("true", a2.get("bsucc")));
        } else if (str.startsWith(G0)) {
            this.x0.a("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n");
        }
    }

    @Override // com.alipay.sdk.widget.e.h
    public synchronized void b(com.alipay.sdk.widget.e eVar) {
        eVar.getWebView().reload();
        eVar.getRefreshButton().setVisibility(4);
    }

    @Override // com.alipay.sdk.widget.e.h
    public synchronized void a(com.alipay.sdk.widget.e eVar) {
        f();
    }
}
