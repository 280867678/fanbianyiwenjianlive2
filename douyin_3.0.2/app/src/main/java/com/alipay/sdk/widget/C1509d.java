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
import com.alipay.sdk.app.C1443b;
import com.alipay.sdk.app.EnumC1444c;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p106a.C1422a;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.util.C1496j;
import com.alipay.sdk.util.C1498l;
import com.alipay.sdk.widget.C1516e;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.widget.d */
/* loaded from: classes.dex */
public class C1509d extends AbstractC1508c implements C1516e.AbstractC1523b, C1516e.AbstractC1524c, C1516e.AbstractC1525d {

    /* renamed from: d */
    public static final String f10050d = "alipayjsbridge://";

    /* renamed from: e */
    public static final String f10051e = "onBack";

    /* renamed from: f */
    public static final String f10052f = "setTitle";

    /* renamed from: g */
    public static final String f10053g = "onRefresh";

    /* renamed from: h */
    public static final String f10054h = "showBackButton";

    /* renamed from: i */
    public static final String f10055i = "onExit";

    /* renamed from: j */
    public static final String f10056j = "onLoadJs";

    /* renamed from: k */
    public static final String f10057k = "callNativeFunc";

    /* renamed from: l */
    public static final String f10058l = "back";

    /* renamed from: m */
    public static final String f10059m = "title";

    /* renamed from: n */
    public static final String f10060n = "refresh";

    /* renamed from: o */
    public static final String f10061o = "backButton";

    /* renamed from: p */
    public static final String f10062p = "refreshButton";

    /* renamed from: q */
    public static final String f10063q = "exit";

    /* renamed from: r */
    public static final String f10064r = "action";

    /* renamed from: s */
    public static final String f10065s = "pushWindow";

    /* renamed from: t */
    public static final String f10066t = "h5JsFuncCallback";

    /* renamed from: u */
    public static final String f10067u = "sdkInfo";

    /* renamed from: v */
    private static final String f10068v = "sdk_result_code:";

    /* renamed from: A */
    private boolean f10069A;

    /* renamed from: z */
    private final C1473a f10075z;

    /* renamed from: w */
    private boolean f10072w = true;

    /* renamed from: x */
    private String f10073x = "GET";

    /* renamed from: y */
    private boolean f10074y = false;

    /* renamed from: B */
    private C1516e f10070B = null;

    /* renamed from: C */
    private C1526f f10071C = new C1526f();

    @Override // android.view.ViewGroup
    public synchronized boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f10074y ? true : super.onInterceptTouchEvent(motionEvent);
    }

    public C1509d(Activity activity, C1473a aVar, String str) {
        super(activity, str);
        this.f10075z = aVar;
        m28574e();
    }

    /* renamed from: e */
    private synchronized boolean m28574e() {
        try {
            this.f10070B = new C1516e(this.f10048a, this.f10075z, new C1516e.C1522a(!m28587c(), !m28587c()));
            this.f10070B.setChromeProxy(this);
            this.f10070B.setWebClientProxy(this);
            this.f10070B.setWebEventProxy(this);
            addView(this.f10070B);
        } catch (Exception unused) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    private synchronized void m28573f() {
        Activity activity = this.f10048a;
        C1516e eVar = this.f10070B;
        if (!(activity == null || eVar == null)) {
            if (this.f10072w) {
                activity.finish();
            } else {
                eVar.m28565a("javascript:window.AlipayJSBridge.callListener('h5BackAction');");
            }
        }
    }

    /* renamed from: g */
    private synchronized void m28572g() {
        WebView webView = this.f10070B.getWebView();
        if (webView.canGoBack()) {
            webView.goBack();
        } else if (this.f10071C == null || this.f10071C.m28541b()) {
            m28580a(false);
        } else {
            m28571h();
        }
    }

    /* renamed from: a */
    public synchronized void m28581a(String str, String str2, boolean z) {
        this.f10073x = str2;
        this.f10070B.getTitle().setText(str);
        this.f10072w = z;
    }

    /* renamed from: a */
    private synchronized void m28580a(boolean z) {
        C1443b.m28900a(z);
        this.f10048a.finish();
    }

    @Override // com.alipay.sdk.widget.AbstractC1508c
    /* renamed from: a */
    public synchronized void mo28583a(String str) {
        if ("POST".equals(this.f10073x)) {
            this.f10070B.m28564a(str, (byte[]) null);
        } else {
            this.f10070B.m28565a(str);
        }
        m28589a(this.f10070B.getWebView());
    }

    @Override // com.alipay.sdk.widget.AbstractC1508c
    /* renamed from: a */
    public synchronized void mo28586a() {
        this.f10070B.m28570a();
        this.f10071C.m28540c();
    }

    @Override // com.alipay.sdk.widget.AbstractC1508c
    /* renamed from: b */
    public synchronized boolean mo28579b() {
        Activity activity = this.f10048a;
        if (activity == null) {
            return true;
        }
        if (m28587c()) {
            C1516e eVar = this.f10070B;
            if (!(eVar == null || eVar.getWebView() == null)) {
                if (!eVar.getWebView().canGoBack()) {
                    C1443b.m28901a(C1443b.m28898c());
                    activity.finish();
                } else if (m28575d()) {
                    EnumC1444c b = EnumC1444c.m28891b(EnumC1444c.NETWORK_ERROR.m28895a());
                    C1443b.m28901a(C1443b.m28902a(b.m28895a(), b.m28892b(), ""));
                    activity.finish();
                }
                return true;
            }
            activity.finish();
            return true;
        }
        if (!this.f10074y) {
            m28573f();
        }
        return true;
    }

    @Override // com.alipay.sdk.widget.C1516e.AbstractC1523b
    /* renamed from: a */
    public synchronized boolean mo28551a(C1516e eVar, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (str2.startsWith("<head>") && str2.contains(f10068v)) {
            this.f10048a.runOnUiThread(new Runnable() { // from class: com.alipay.sdk.widget.d.1
                @Override // java.lang.Runnable
                public void run() {
                    C1509d.this.f10048a.finish();
                }
            });
        }
        jsPromptResult.cancel();
        return true;
    }

    @Override // com.alipay.sdk.widget.C1516e.AbstractC1523b
    /* renamed from: a */
    public synchronized void mo28552a(C1516e eVar, String str) {
        if (!str.startsWith("http") && !eVar.getUrl().endsWith(str)) {
            this.f10070B.getTitle().setText(str);
        }
    }

    /* renamed from: h */
    private synchronized boolean m28571h() {
        if (this.f10071C.m28541b()) {
            this.f10048a.finish();
        } else {
            this.f10074y = true;
            final C1516e eVar = this.f10070B;
            this.f10070B = this.f10071C.m28543a();
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new AbstractanimationAnimation$AnimationListenerC1515a() { // from class: com.alipay.sdk.widget.d.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.alipay.sdk.widget.C1509d.AbstractanimationAnimation$AnimationListenerC1515a, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    eVar.m28570a();
                    C1509d.this.f10074y = false;
                }
            });
            eVar.setAnimation(translateAnimation);
            removeView(eVar);
            addView(this.f10070B);
        }
        return true;
    }

    /* renamed from: b */
    private synchronized boolean m28576b(final String str, String str2) {
        final C1516e eVar = this.f10070B;
        try {
            this.f10070B = new C1516e(this.f10048a, this.f10075z, new C1516e.C1522a(!m28587c(), !m28587c()));
            this.f10070B.setChromeProxy(this);
            this.f10070B.setWebClientProxy(this);
            this.f10070B.setWebEventProxy(this);
            if (!TextUtils.isEmpty(str2)) {
                this.f10070B.getTitle().setText(str2);
            }
            this.f10074y = true;
            this.f10071C.m28542a(eVar);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new AbstractanimationAnimation$AnimationListenerC1515a() { // from class: com.alipay.sdk.widget.d.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.alipay.sdk.widget.C1509d.AbstractanimationAnimation$AnimationListenerC1515a, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    C1509d.this.removeView(eVar);
                    C1509d.this.f10070B.m28565a(str);
                    C1509d.this.f10074y = false;
                }
            });
            this.f10070B.setAnimation(translateAnimation);
            addView(this.f10070B);
        } catch (Throwable unused) {
            return false;
        }
        return true;
    }

    @Override // com.alipay.sdk.widget.C1516e.AbstractC1524c
    /* renamed from: b */
    public synchronized boolean mo28548b(C1516e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Activity activity = this.f10048a;
        if (activity == null) {
            return true;
        }
        if (C1498l.m28636a(this.f10075z, str, activity)) {
            return true;
        }
        if (str.startsWith(f10050d)) {
            m28577b(str.substring(17));
        } else if (TextUtils.equals(str, C1422a.f9578o)) {
            m28580a(false);
        } else if (str.startsWith("http://") || str.startsWith("https://")) {
            this.f10070B.m28565a(str);
        } else {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            activity.startActivity(intent);
        }
        return true;
    }

    @Override // com.alipay.sdk.widget.C1516e.AbstractC1524c
    /* renamed from: c */
    public synchronized boolean mo28547c(C1516e eVar, String str) {
        C1473a aVar = this.f10075z;
        C1436a.m28937b(aVar, C1442b.f9735b, "h5ld", SystemClock.elapsedRealtime() + "|" + C1498l.m28615e(str));
        return false;
    }

    @Override // com.alipay.sdk.widget.C1516e.AbstractC1524c
    /* renamed from: d */
    public synchronized boolean mo28546d(C1516e eVar, String str) {
        C1473a aVar = this.f10075z;
        C1436a.m28937b(aVar, C1442b.f9735b, "h5ldd", SystemClock.elapsedRealtime() + "|" + C1498l.m28615e(str));
        eVar.m28565a("javascript:window.prompt('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
        eVar.getRefreshButton().setVisibility(0);
        return true;
    }

    @Override // com.alipay.sdk.widget.C1516e.AbstractC1524c
    /* renamed from: a */
    public synchronized boolean mo28550a(C1516e eVar, int i, String str, String str2) {
        this.f10069A = true;
        C1473a aVar = this.f10075z;
        C1436a.m28942a(aVar, C1442b.f9714a, C1442b.f9752s, "onReceivedError:" + str2);
        eVar.getRefreshButton().setVisibility(0);
        return false;
    }

    @Override // com.alipay.sdk.widget.C1516e.AbstractC1524c
    /* renamed from: a */
    public synchronized boolean mo28549a(C1516e eVar, final SslErrorHandler sslErrorHandler, SslError sslError) {
        final Activity activity = this.f10048a;
        if (activity == null) {
            return true;
        }
        C1473a aVar = this.f10075z;
        C1436a.m28942a(aVar, C1442b.f9714a, C1442b.f9752s, "2-" + sslError);
        activity.runOnUiThread(new Runnable() { // from class: com.alipay.sdk.widget.d.4
            @Override // java.lang.Runnable
            public void run() {
                C1506b.m28590a(activity, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，请安装支付宝后重试。", "确定", new DialogInterface.OnClickListener() { // from class: com.alipay.sdk.widget.d.4.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        sslErrorHandler.cancel();
                        C1436a.m28942a(C1509d.this.f10075z, C1442b.f9714a, C1442b.f9754u, "2");
                        C1443b.m28901a(C1443b.m28898c());
                        activity.finish();
                    }
                }, null, null);
            }
        });
        return true;
    }

    /* renamed from: d */
    public boolean m28575d() {
        return this.f10069A;
    }

    /* renamed from: b */
    private synchronized void m28577b(String str) {
        Map<String, String> a = C1498l.m28637a(this.f10075z, str);
        if (str.startsWith(f10057k)) {
            m28582a(a.get("func"), a.get("cbId"), a.get("data"));
        } else if (str.startsWith(f10051e)) {
            m28572g();
        } else if (str.startsWith(f10052f) && a.containsKey("title")) {
            this.f10070B.getTitle().setText(a.get("title"));
        } else if (str.startsWith(f10053g)) {
            this.f10070B.getWebView().reload();
        } else if (str.startsWith(f10054h) && a.containsKey("bshow")) {
            this.f10070B.getBackButton().setVisibility(TextUtils.equals("true", a.get("bshow")) ? 0 : 4);
        } else if (str.startsWith(f10055i)) {
            C1443b.m28901a(a.get(C1496j.f10018c));
            m28580a(TextUtils.equals("true", a.get("bsucc")));
        } else if (str.startsWith(f10056j)) {
            this.f10070B.m28565a("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n");
        }
    }

    /* renamed from: a */
    private synchronized void m28582a(String str, String str2, String str3) {
        C1516e eVar = this.f10070B;
        if (eVar != null) {
            JSONObject c = C1498l.m28621c(str3);
            if ("title".equals(str) && c.has("title")) {
                eVar.getTitle().setText(c.optString("title", ""));
            } else if (f10060n.equals(str)) {
                eVar.getWebView().reload();
            } else if (f10058l.equals(str)) {
                m28572g();
            } else {
                int i = 0;
                if (f10063q.equals(str)) {
                    C1443b.m28901a(c.optString(C1496j.f10018c, null));
                    m28580a(c.optBoolean(FirebaseAnalytics.C4012b.f22892F, false));
                } else if (f10061o.equals(str)) {
                    boolean optBoolean = c.optBoolean("show", true);
                    ImageView backButton = eVar.getBackButton();
                    if (!optBoolean) {
                        i = 4;
                    }
                    backButton.setVisibility(i);
                } else if (f10062p.equals(str)) {
                    boolean optBoolean2 = c.optBoolean("show", true);
                    ImageView refreshButton = eVar.getRefreshButton();
                    if (!optBoolean2) {
                        i = 4;
                    }
                    refreshButton.setVisibility(i);
                } else if (f10065s.equals(str) && c.optString("url", null) != null) {
                    m28576b(c.optString("url"), c.optString("title", ""));
                } else if (f10067u.equals(str)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sdk_version", "15.7.7");
                    jSONObject.put("app_name", this.f10075z.m28781b());
                    jSONObject.put("app_version", this.f10075z.m28778c());
                    eVar.m28565a(String.format("window.AlipayJSBridge.callBackFromNativeFunc('%s','%s');", str2, jSONObject.toString().replace("'", "")));
                }
            }
        }
    }

    @Override // com.alipay.sdk.widget.C1516e.AbstractC1525d
    /* renamed from: a */
    public synchronized void mo28545a(C1516e eVar) {
        m28573f();
    }

    @Override // com.alipay.sdk.widget.C1516e.AbstractC1525d
    /* renamed from: b */
    public synchronized void mo28544b(C1516e eVar) {
        eVar.getWebView().reload();
        eVar.getRefreshButton().setVisibility(4);
    }

    /* renamed from: com.alipay.sdk.widget.d$a  reason: invalid class name */
    /* loaded from: classes.dex */
    private abstract class AbstractanimationAnimation$AnimationListenerC1515a implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        private AbstractanimationAnimation$AnimationListenerC1515a() {
        }
    }
}
