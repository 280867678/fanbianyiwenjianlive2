package com.alipay.sdk.widget;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import android.widget.ImageView;
import com.alipay.sdk.app.C0992j;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.cons.C1001a;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1050l;
import com.alipay.sdk.util.C1052n;
import com.alipay.sdk.widget.C1072p;
import java.util.Map;
import org.eclipse.jetty.http.HttpMethods;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.widget.j */
/* loaded from: classes.dex */
public class C1065j extends AbstractC1062g implements C1072p.AbstractC1073a, C1072p.AbstractC1074b, C1072p.AbstractC1075c {

    /* renamed from: b */
    public static final String f693b = "alipayjsbridge://";

    /* renamed from: c */
    public static final String f694c = "onBack";

    /* renamed from: d */
    public static final String f695d = "setTitle";

    /* renamed from: e */
    public static final String f696e = "onRefresh";

    /* renamed from: f */
    public static final String f697f = "showBackButton";

    /* renamed from: g */
    public static final String f698g = "onExit";

    /* renamed from: h */
    public static final String f699h = "onLoadJs";

    /* renamed from: i */
    public static final String f700i = "callNativeFunc";

    /* renamed from: j */
    public static final String f701j = "back";

    /* renamed from: k */
    public static final String f702k = "title";

    /* renamed from: l */
    public static final String f703l = "refresh";

    /* renamed from: m */
    public static final String f704m = "backButton";

    /* renamed from: n */
    public static final String f705n = "refreshButton";

    /* renamed from: o */
    public static final String f706o = "exit";

    /* renamed from: p */
    public static final String f707p = "action";

    /* renamed from: q */
    public static final String f708q = "pushWindow";

    /* renamed from: r */
    public static final String f709r = "h5JsFuncCallback";

    /* renamed from: s */
    private static final String f710s = "sdk_result_code:";

    /* renamed from: w */
    private final C1031a f714w;

    /* renamed from: t */
    private boolean f711t = true;

    /* renamed from: u */
    private String f712u = HttpMethods.GET;

    /* renamed from: v */
    private boolean f713v = false;

    /* renamed from: x */
    private C1072p f715x = null;

    /* renamed from: y */
    private C1080u f716y = new C1080u();

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f713v) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public C1065j(Activity activity, C1031a aVar) {
        super(activity);
        this.f714w = aVar;
        m1923c();
    }

    /* renamed from: c */
    private boolean m1923c() {
        try {
            this.f715x = new C1072p(this.f689a, this.f714w);
            this.f715x.setChromeProxy(this);
            this.f715x.setWebClientProxy(this);
            this.f715x.setWebEventProxy(this);
            addView(this.f715x);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    private void m1922d() {
        if (this.f711t) {
            this.f689a.finish();
        } else {
            this.f715x.m1914a("javascript:window.AlipayJSBridge.callListener('h5BackAction');");
        }
    }

    /* renamed from: e */
    private void m1921e() {
        WebView webView = this.f715x.getWebView();
        if (webView.canGoBack()) {
            webView.goBack();
            return;
        }
        C1080u uVar = this.f716y;
        if (uVar == null || uVar.m1894b()) {
            m1928a(false);
        } else {
            m1920f();
        }
    }

    /* renamed from: a */
    public void m1929a(String str, String str2, boolean z) {
        this.f712u = str2;
        this.f715x.getTitle().setText(str);
        this.f711t = z;
    }

    /* renamed from: a */
    private void m1928a(boolean z) {
        C0992j.m2260a(z);
        this.f689a.finish();
    }

    @Override // com.alipay.sdk.widget.AbstractC1062g
    /* renamed from: a */
    public void mo1931a(String str) {
        if (HttpMethods.POST.equals(this.f712u)) {
            this.f715x.m1913a(str, (byte[]) null);
        } else {
            this.f715x.m1914a(str);
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC1062g
    /* renamed from: a */
    public void mo1934a() {
        this.f715x.m1919a();
        this.f716y.m1893c();
    }

    @Override // com.alipay.sdk.widget.AbstractC1062g
    /* renamed from: b */
    public boolean mo1927b() {
        if (this.f713v) {
            return true;
        }
        m1922d();
        return true;
    }

    @Override // com.alipay.sdk.widget.C1072p.AbstractC1073a
    /* renamed from: a */
    public boolean mo1903a(C1072p pVar, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (str2.startsWith("<head>") && str2.contains(f710s)) {
            this.f689a.runOnUiThread(new RunnableC1067k(this));
        }
        jsPromptResult.cancel();
        return true;
    }

    @Override // com.alipay.sdk.widget.C1072p.AbstractC1073a
    /* renamed from: a */
    public void mo1904a(C1072p pVar, String str) {
        if (!str.startsWith("http") && !pVar.getUrl().endsWith(str)) {
            this.f715x.getTitle().setText(str);
        }
    }

    /* renamed from: f */
    private boolean m1920f() {
        if (this.f716y.m1894b()) {
            this.f689a.finish();
        } else {
            this.f713v = true;
            C1072p pVar = this.f715x;
            this.f715x = this.f716y.m1896a();
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new C1068l(this, pVar));
            pVar.setAnimation(translateAnimation);
            removeView(pVar);
            addView(this.f715x);
        }
        return true;
    }

    /* renamed from: b */
    private boolean m1924b(String str, String str2) {
        C1072p pVar = this.f715x;
        try {
            this.f715x = new C1072p(this.f689a, this.f714w);
            this.f715x.setChromeProxy(this);
            this.f715x.setWebClientProxy(this);
            this.f715x.setWebEventProxy(this);
            if (!TextUtils.isEmpty(str2)) {
                this.f715x.getTitle().setText(str2);
            }
            this.f713v = true;
            this.f716y.m1895a(pVar);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new C1069m(this, pVar, str));
            this.f715x.setAnimation(translateAnimation);
            addView(this.f715x);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.alipay.sdk.widget.C1072p.AbstractC1074b
    /* renamed from: b */
    public boolean mo1900b(C1072p pVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.startsWith(f693b)) {
            m1925b(str.substring(17));
            return true;
        } else if (TextUtils.equals(str, C1001a.f422o)) {
            m1928a(false);
            return true;
        } else if (str.startsWith("http://") || str.startsWith("https://")) {
            this.f715x.m1914a(str);
            return true;
        } else {
            try {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                this.f689a.startActivity(intent);
                return true;
            } catch (Throwable th) {
                C0994a.m2244a(this.f714w, C1000c.f373b, th);
                return true;
            }
        }
    }

    @Override // com.alipay.sdk.widget.C1072p.AbstractC1074b
    /* renamed from: c */
    public boolean mo1899c(C1072p pVar, String str) {
        pVar.m1914a("javascript:window.prompt('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
        pVar.getRefreshButton().setVisibility(0);
        return true;
    }

    @Override // com.alipay.sdk.widget.C1072p.AbstractC1074b
    /* renamed from: a */
    public boolean mo1902a(C1072p pVar, int i, String str, String str2) {
        C1031a aVar = this.f714w;
        C0994a.m2247a(aVar, C1000c.f354a, C1000c.f389r, "onReceivedError:" + str2);
        pVar.getRefreshButton().setVisibility(0);
        return false;
    }

    @Override // com.alipay.sdk.widget.C1072p.AbstractC1074b
    /* renamed from: a */
    public boolean mo1901a(C1072p pVar, SslErrorHandler sslErrorHandler, SslError sslError) {
        C1031a aVar = this.f714w;
        C0994a.m2247a(aVar, C1000c.f354a, C1000c.f389r, "2-" + sslError);
        this.f689a.runOnUiThread(new RunnableC1070n(this, sslErrorHandler));
        return true;
    }

    /* renamed from: b */
    private void m1925b(String str) {
        Map<String, String> a = C1052n.m1978a(this.f714w, str);
        if (str.startsWith(f700i)) {
            m1930a(a.get("func"), a.get("cbId"), a.get("data"));
        } else if (str.startsWith(f694c)) {
            m1921e();
        } else if (str.startsWith(f695d) && a.containsKey("title")) {
            this.f715x.getTitle().setText(a.get("title"));
        } else if (str.startsWith(f696e)) {
            this.f715x.getWebView().reload();
        } else if (str.startsWith(f697f) && a.containsKey("bshow")) {
            this.f715x.getBackButton().setVisibility(TextUtils.equals("true", a.get("bshow")) ? 0 : 4);
        } else if (str.startsWith("onExit")) {
            C0992j.m2261a(a.get(C1050l.f661c));
            m1928a(TextUtils.equals("true", a.get("bsucc")));
        } else if (str.startsWith(f699h)) {
            this.f715x.m1914a("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n");
        }
    }

    /* renamed from: a */
    private void m1930a(String str, String str2, String str3) {
        JSONObject c = C1052n.m1965c(str3);
        if ("title".equals(str) && c.has("title")) {
            this.f715x.getTitle().setText(c.optString("title", ""));
        } else if (f703l.equals(str)) {
            this.f715x.getWebView().reload();
        } else if ("back".equals(str)) {
            m1921e();
        } else {
            int i = 0;
            if (f706o.equals(str)) {
                C0992j.m2261a(c.optString(C1050l.f661c, null));
                m1928a(c.optBoolean("success", false));
            } else if (f704m.equals(str)) {
                boolean optBoolean = c.optBoolean("show", true);
                ImageView backButton = this.f715x.getBackButton();
                if (!optBoolean) {
                    i = 4;
                }
                backButton.setVisibility(i);
            } else if (f705n.equals(str)) {
                boolean optBoolean2 = c.optBoolean("show", true);
                ImageView refreshButton = this.f715x.getRefreshButton();
                if (!optBoolean2) {
                    i = 4;
                }
                refreshButton.setVisibility(i);
            } else if (f708q.equals(str) && c.optString("url", null) != null) {
                m1924b(c.optString("url"), c.optString("title", ""));
            }
        }
    }

    @Override // com.alipay.sdk.widget.C1072p.AbstractC1075c
    /* renamed from: a */
    public void mo1898a(C1072p pVar) {
        m1922d();
    }

    @Override // com.alipay.sdk.widget.C1072p.AbstractC1075c
    /* renamed from: b */
    public void mo1897b(C1072p pVar) {
        pVar.getWebView().reload();
        pVar.getRefreshButton().setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.widget.j$a  reason: invalid class name */
    /* loaded from: classes.dex */
    public abstract class AbstractanimationAnimation$AnimationListenerC1066a implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        private AbstractanimationAnimation$AnimationListenerC1066a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public /* synthetic */ AbstractanimationAnimation$AnimationListenerC1066a(C1065j jVar, RunnableC1067k kVar) {
            this();
        }
    }
}
