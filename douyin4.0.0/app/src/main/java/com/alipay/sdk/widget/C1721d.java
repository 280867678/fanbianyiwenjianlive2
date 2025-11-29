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
import com.alipay.sdk.app.C1655b;
import com.alipay.sdk.app.EnumC1656c;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p113a.C1634a;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.util.C1708j;
import com.alipay.sdk.util.C1710l;
import com.alipay.sdk.widget.C1728e;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.widget.d */
/* loaded from: classes.dex */
public class C1721d extends AbstractC1720c implements C1728e.AbstractC1735b, C1728e.AbstractC1736c, C1728e.AbstractC1737d {

    /* renamed from: d */
    public static final String f11580d = "alipayjsbridge://";

    /* renamed from: e */
    public static final String f11581e = "onBack";

    /* renamed from: f */
    public static final String f11582f = "setTitle";

    /* renamed from: g */
    public static final String f11583g = "onRefresh";

    /* renamed from: h */
    public static final String f11584h = "showBackButton";

    /* renamed from: i */
    public static final String f11585i = "onExit";

    /* renamed from: j */
    public static final String f11586j = "onLoadJs";

    /* renamed from: k */
    public static final String f11587k = "callNativeFunc";

    /* renamed from: l */
    public static final String f11588l = "back";

    /* renamed from: m */
    public static final String f11589m = "title";

    /* renamed from: n */
    public static final String f11590n = "refresh";

    /* renamed from: o */
    public static final String f11591o = "backButton";

    /* renamed from: p */
    public static final String f11592p = "refreshButton";

    /* renamed from: q */
    public static final String f11593q = "exit";

    /* renamed from: r */
    public static final String f11594r = "action";

    /* renamed from: s */
    public static final String f11595s = "pushWindow";

    /* renamed from: t */
    public static final String f11596t = "h5JsFuncCallback";

    /* renamed from: u */
    public static final String f11597u = "sdkInfo";

    /* renamed from: v */
    private static final String f11598v = "sdk_result_code:";

    /* renamed from: A */
    private boolean f11599A;

    /* renamed from: z */
    private final C1685a f11605z;

    /* renamed from: w */
    private boolean f11602w = true;

    /* renamed from: x */
    private String f11603x = "GET";

    /* renamed from: y */
    private boolean f11604y = false;

    /* renamed from: B */
    private C1728e f11600B = null;

    /* renamed from: C */
    private C1738f f11601C = new C1738f();

    @Override // android.view.ViewGroup
    public synchronized boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f11604y ? true : super.onInterceptTouchEvent(motionEvent);
    }

    public C1721d(Activity activity, C1685a aVar, String str) {
        super(activity, str);
        this.f11605z = aVar;
        m32418e();
    }

    /* renamed from: e */
    private synchronized boolean m32418e() {
        try {
            this.f11600B = new C1728e(this.f11578a, this.f11605z, new C1728e.C1734a(!m32431c(), !m32431c()));
            this.f11600B.setChromeProxy(this);
            this.f11600B.setWebClientProxy(this);
            this.f11600B.setWebEventProxy(this);
            addView(this.f11600B);
        } catch (Exception unused) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    private synchronized void m32417f() {
        Activity activity = this.f11578a;
        C1728e eVar = this.f11600B;
        if (!(activity == null || eVar == null)) {
            if (this.f11602w) {
                activity.finish();
            } else {
                eVar.m32409a("javascript:window.AlipayJSBridge.callListener('h5BackAction');");
            }
        }
    }

    /* renamed from: g */
    private synchronized void m32416g() {
        WebView webView = this.f11600B.getWebView();
        if (webView.canGoBack()) {
            webView.goBack();
        } else if (this.f11601C == null || this.f11601C.m32385b()) {
            m32424a(false);
        } else {
            m32415h();
        }
    }

    /* renamed from: a */
    public synchronized void m32425a(String str, String str2, boolean z) {
        this.f11603x = str2;
        this.f11600B.getTitle().setText(str);
        this.f11602w = z;
    }

    /* renamed from: a */
    private synchronized void m32424a(boolean z) {
        C1655b.m32744a(z);
        this.f11578a.finish();
    }

    @Override // com.alipay.sdk.widget.AbstractC1720c
    /* renamed from: a */
    public synchronized void mo32427a(String str) {
        if ("POST".equals(this.f11603x)) {
            this.f11600B.m32408a(str, (byte[]) null);
        } else {
            this.f11600B.m32409a(str);
        }
        m32433a(this.f11600B.getWebView());
    }

    @Override // com.alipay.sdk.widget.AbstractC1720c
    /* renamed from: a */
    public synchronized void mo32430a() {
        this.f11600B.m32414a();
        this.f11601C.m32384c();
    }

    @Override // com.alipay.sdk.widget.AbstractC1720c
    /* renamed from: b */
    public synchronized boolean mo32423b() {
        Activity activity = this.f11578a;
        if (activity == null) {
            return true;
        }
        if (m32431c()) {
            C1728e eVar = this.f11600B;
            if (!(eVar == null || eVar.getWebView() == null)) {
                if (!eVar.getWebView().canGoBack()) {
                    C1655b.m32745a(C1655b.m32742c());
                    activity.finish();
                } else if (m32419d()) {
                    EnumC1656c b = EnumC1656c.m32735b(EnumC1656c.NETWORK_ERROR.m32739a());
                    C1655b.m32745a(C1655b.m32746a(b.m32739a(), b.m32736b(), ""));
                    activity.finish();
                }
                return true;
            }
            activity.finish();
            return true;
        }
        if (!this.f11604y) {
            m32417f();
        }
        return true;
    }

    @Override // com.alipay.sdk.widget.C1728e.AbstractC1735b
    /* renamed from: a */
    public synchronized boolean mo32395a(C1728e eVar, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (str2.startsWith("<head>") && str2.contains(f11598v)) {
            this.f11578a.runOnUiThread(new Runnable() { // from class: com.alipay.sdk.widget.d.1
                @Override // java.lang.Runnable
                public void run() {
                    C1721d.this.f11578a.finish();
                }
            });
        }
        jsPromptResult.cancel();
        return true;
    }

    @Override // com.alipay.sdk.widget.C1728e.AbstractC1735b
    /* renamed from: a */
    public synchronized void mo32396a(C1728e eVar, String str) {
        if (!str.startsWith("http") && !eVar.getUrl().endsWith(str)) {
            this.f11600B.getTitle().setText(str);
        }
    }

    /* renamed from: h */
    private synchronized boolean m32415h() {
        if (this.f11601C.m32385b()) {
            this.f11578a.finish();
        } else {
            this.f11604y = true;
            final C1728e eVar = this.f11600B;
            this.f11600B = this.f11601C.m32387a();
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new AbstractanimationAnimation$AnimationListenerC1727a() { // from class: com.alipay.sdk.widget.d.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.alipay.sdk.widget.C1721d.AbstractanimationAnimation$AnimationListenerC1727a, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    eVar.m32414a();
                    C1721d.this.f11604y = false;
                }
            });
            eVar.setAnimation(translateAnimation);
            removeView(eVar);
            addView(this.f11600B);
        }
        return true;
    }

    /* renamed from: b */
    private synchronized boolean m32420b(final String str, String str2) {
        final C1728e eVar = this.f11600B;
        try {
            this.f11600B = new C1728e(this.f11578a, this.f11605z, new C1728e.C1734a(!m32431c(), !m32431c()));
            this.f11600B.setChromeProxy(this);
            this.f11600B.setWebClientProxy(this);
            this.f11600B.setWebEventProxy(this);
            if (!TextUtils.isEmpty(str2)) {
                this.f11600B.getTitle().setText(str2);
            }
            this.f11604y = true;
            this.f11601C.m32386a(eVar);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new AbstractanimationAnimation$AnimationListenerC1727a() { // from class: com.alipay.sdk.widget.d.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.alipay.sdk.widget.C1721d.AbstractanimationAnimation$AnimationListenerC1727a, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    C1721d.this.removeView(eVar);
                    C1721d.this.f11600B.m32409a(str);
                    C1721d.this.f11604y = false;
                }
            });
            this.f11600B.setAnimation(translateAnimation);
            addView(this.f11600B);
        } catch (Throwable unused) {
            return false;
        }
        return true;
    }

    @Override // com.alipay.sdk.widget.C1728e.AbstractC1736c
    /* renamed from: b */
    public synchronized boolean mo32392b(C1728e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Activity activity = this.f11578a;
        if (activity == null) {
            return true;
        }
        if (C1710l.m32480a(this.f11605z, str, activity)) {
            return true;
        }
        if (str.startsWith(f11580d)) {
            m32421b(str.substring(17));
        } else if (TextUtils.equals(str, C1634a.f11108o)) {
            m32424a(false);
        } else if (str.startsWith("http://") || str.startsWith("https://")) {
            this.f11600B.m32409a(str);
        } else {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            activity.startActivity(intent);
        }
        return true;
    }

    @Override // com.alipay.sdk.widget.C1728e.AbstractC1736c
    /* renamed from: c */
    public synchronized boolean mo32391c(C1728e eVar, String str) {
        C1685a aVar = this.f11605z;
        C1648a.m32781b(aVar, C1654b.f11265b, "h5ld", SystemClock.elapsedRealtime() + "|" + C1710l.m32459e(str));
        return false;
    }

    @Override // com.alipay.sdk.widget.C1728e.AbstractC1736c
    /* renamed from: d */
    public synchronized boolean mo32390d(C1728e eVar, String str) {
        C1685a aVar = this.f11605z;
        C1648a.m32781b(aVar, C1654b.f11265b, "h5ldd", SystemClock.elapsedRealtime() + "|" + C1710l.m32459e(str));
        eVar.m32409a("javascript:window.prompt('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
        eVar.getRefreshButton().setVisibility(0);
        return true;
    }

    @Override // com.alipay.sdk.widget.C1728e.AbstractC1736c
    /* renamed from: a */
    public synchronized boolean mo32394a(C1728e eVar, int i, String str, String str2) {
        this.f11599A = true;
        C1685a aVar = this.f11605z;
        C1648a.m32786a(aVar, C1654b.f11244a, C1654b.f11282s, "onReceivedError:" + str2);
        eVar.getRefreshButton().setVisibility(0);
        return false;
    }

    @Override // com.alipay.sdk.widget.C1728e.AbstractC1736c
    /* renamed from: a */
    public synchronized boolean mo32393a(C1728e eVar, final SslErrorHandler sslErrorHandler, SslError sslError) {
        final Activity activity = this.f11578a;
        if (activity == null) {
            return true;
        }
        C1685a aVar = this.f11605z;
        C1648a.m32786a(aVar, C1654b.f11244a, C1654b.f11282s, "2-" + sslError);
        activity.runOnUiThread(new Runnable() { // from class: com.alipay.sdk.widget.d.4
            @Override // java.lang.Runnable
            public void run() {
                C1718b.m32434a(activity, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，请安装支付宝后重试。", "确定", new DialogInterface.OnClickListener() { // from class: com.alipay.sdk.widget.d.4.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        sslErrorHandler.cancel();
                        C1648a.m32786a(C1721d.this.f11605z, C1654b.f11244a, C1654b.f11284u, "2");
                        C1655b.m32745a(C1655b.m32742c());
                        activity.finish();
                    }
                }, null, null);
            }
        });
        return true;
    }

    /* renamed from: d */
    public boolean m32419d() {
        return this.f11599A;
    }

    /* renamed from: b */
    private synchronized void m32421b(String str) {
        Map<String, String> a = C1710l.m32481a(this.f11605z, str);
        if (str.startsWith(f11587k)) {
            m32426a(a.get("func"), a.get("cbId"), a.get("data"));
        } else if (str.startsWith(f11581e)) {
            m32416g();
        } else if (str.startsWith(f11582f) && a.containsKey("title")) {
            this.f11600B.getTitle().setText(a.get("title"));
        } else if (str.startsWith(f11583g)) {
            this.f11600B.getWebView().reload();
        } else if (str.startsWith(f11584h) && a.containsKey("bshow")) {
            this.f11600B.getBackButton().setVisibility(TextUtils.equals("true", a.get("bshow")) ? 0 : 4);
        } else if (str.startsWith(f11585i)) {
            C1655b.m32745a(a.get(C1708j.f11548c));
            m32424a(TextUtils.equals("true", a.get("bsucc")));
        } else if (str.startsWith(f11586j)) {
            this.f11600B.m32409a("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n");
        }
    }

    /* renamed from: a */
    private synchronized void m32426a(String str, String str2, String str3) {
        C1728e eVar = this.f11600B;
        if (eVar != null) {
            JSONObject c = C1710l.m32465c(str3);
            if ("title".equals(str) && c.has("title")) {
                eVar.getTitle().setText(c.optString("title", ""));
            } else if (f11590n.equals(str)) {
                eVar.getWebView().reload();
            } else if (f11588l.equals(str)) {
                m32416g();
            } else {
                int i = 0;
                if (f11593q.equals(str)) {
                    C1655b.m32745a(c.optString(C1708j.f11548c, null));
                    m32424a(c.optBoolean(FirebaseAnalytics.C4375b.f24918F, false));
                } else if (f11591o.equals(str)) {
                    boolean optBoolean = c.optBoolean("show", true);
                    ImageView backButton = eVar.getBackButton();
                    if (!optBoolean) {
                        i = 4;
                    }
                    backButton.setVisibility(i);
                } else if (f11592p.equals(str)) {
                    boolean optBoolean2 = c.optBoolean("show", true);
                    ImageView refreshButton = eVar.getRefreshButton();
                    if (!optBoolean2) {
                        i = 4;
                    }
                    refreshButton.setVisibility(i);
                } else if (f11595s.equals(str) && c.optString("url", null) != null) {
                    m32420b(c.optString("url"), c.optString("title", ""));
                } else if (f11597u.equals(str)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sdk_version", "15.7.7");
                    jSONObject.put("app_name", this.f11605z.m32625b());
                    jSONObject.put("app_version", this.f11605z.m32622c());
                    eVar.m32409a(String.format("window.AlipayJSBridge.callBackFromNativeFunc('%s','%s');", str2, jSONObject.toString().replace("'", "")));
                }
            }
        }
    }

    @Override // com.alipay.sdk.widget.C1728e.AbstractC1737d
    /* renamed from: a */
    public synchronized void mo32389a(C1728e eVar) {
        m32417f();
    }

    @Override // com.alipay.sdk.widget.C1728e.AbstractC1737d
    /* renamed from: b */
    public synchronized void mo32388b(C1728e eVar) {
        eVar.getWebView().reload();
        eVar.getRefreshButton().setVisibility(4);
    }

    /* renamed from: com.alipay.sdk.widget.d$a  reason: invalid class name */
    /* loaded from: classes.dex */
    private abstract class AbstractanimationAnimation$AnimationListenerC1727a implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        private AbstractanimationAnimation$AnimationListenerC1727a() {
        }
    }
}
