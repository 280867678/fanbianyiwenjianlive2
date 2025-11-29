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
import com.alipay.sdk.app.C2743j;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p078a.C2719a;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2799o;
import com.alipay.sdk.widget.C2819p;
import com.umeng.socialize.net.dplus.C16398a;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.widget.j */
/* loaded from: classes2.dex */
public class C2812j extends AbstractC2809g implements C2819p.AbstractC2820a, C2819p.AbstractC2821b, C2819p.AbstractC2822c {

    /* renamed from: b */
    public static final String f5808b = "alipayjsbridge://";

    /* renamed from: c */
    public static final String f5809c = "onBack";

    /* renamed from: d */
    public static final String f5810d = "setTitle";

    /* renamed from: e */
    public static final String f5811e = "onRefresh";

    /* renamed from: f */
    public static final String f5812f = "showBackButton";

    /* renamed from: g */
    public static final String f5813g = "onExit";

    /* renamed from: h */
    public static final String f5814h = "onLoadJs";

    /* renamed from: i */
    public static final String f5815i = "callNativeFunc";

    /* renamed from: j */
    public static final String f5816j = "back";

    /* renamed from: k */
    public static final String f5817k = "title";

    /* renamed from: l */
    public static final String f5818l = "refresh";

    /* renamed from: m */
    public static final String f5819m = "backButton";

    /* renamed from: n */
    public static final String f5820n = "refreshButton";

    /* renamed from: o */
    public static final String f5821o = "exit";

    /* renamed from: p */
    public static final String f5822p = "action";

    /* renamed from: q */
    public static final String f5823q = "pushWindow";

    /* renamed from: r */
    public static final String f5824r = "h5JsFuncCallback";

    /* renamed from: s */
    private static final String f5825s = "sdk_result_code:";

    /* renamed from: w */
    private final C2773a f5829w;

    /* renamed from: t */
    private boolean f5826t = true;

    /* renamed from: u */
    private String f5827u = "GET";

    /* renamed from: v */
    private boolean f5828v = false;

    /* renamed from: x */
    private C2819p f5830x = null;

    /* renamed from: y */
    private C2827u f5831y = new C2827u();

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f5828v) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public C2812j(Activity activity, C2773a aVar) {
        super(activity);
        this.f5829w = aVar;
        m66472c();
    }

    /* renamed from: c */
    private boolean m66472c() {
        try {
            this.f5830x = new C2819p(this.f5804a, this.f5829w);
            this.f5830x.setChromeProxy(this);
            this.f5830x.setWebClientProxy(this);
            this.f5830x.setWebEventProxy(this);
            addView(this.f5830x);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    private void m66471d() {
        if (this.f5826t) {
            this.f5804a.finish();
        } else {
            this.f5830x.m66463a("javascript:window.AlipayJSBridge.callListener('h5BackAction');");
        }
    }

    /* renamed from: e */
    private void m66470e() {
        WebView webView = this.f5830x.getWebView();
        if (webView.canGoBack()) {
            webView.goBack();
            return;
        }
        C2827u uVar = this.f5831y;
        if (uVar == null || uVar.m66443b()) {
            m66477a(false);
        } else {
            m66469f();
        }
    }

    /* renamed from: a */
    public void m66478a(String str, String str2, boolean z) {
        this.f5827u = str2;
        this.f5830x.getTitle().setText(str);
        this.f5826t = z;
    }

    /* renamed from: a */
    private void m66477a(boolean z) {
        C2743j.m66789a(z);
        this.f5804a.finish();
    }

    @Override // com.alipay.sdk.widget.AbstractC2809g
    /* renamed from: a */
    public void mo66480a(String str) {
        if ("POST".equals(this.f5827u)) {
            this.f5830x.m66462a(str, (byte[]) null);
        } else {
            this.f5830x.m66463a(str);
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC2809g
    /* renamed from: a */
    public void mo66483a() {
        this.f5830x.m66468a();
        this.f5831y.m66442c();
    }

    @Override // com.alipay.sdk.widget.AbstractC2809g
    /* renamed from: b */
    public boolean mo66476b() {
        if (this.f5828v) {
            return true;
        }
        m66471d();
        return true;
    }

    @Override // com.alipay.sdk.widget.C2819p.AbstractC2820a
    /* renamed from: a */
    public boolean mo66452a(C2819p pVar, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (str2.startsWith("<head>") && str2.contains(f5825s)) {
            this.f5804a.runOnUiThread(new RunnableC2814k(this));
        }
        jsPromptResult.cancel();
        return true;
    }

    @Override // com.alipay.sdk.widget.C2819p.AbstractC2820a
    /* renamed from: a */
    public void mo66453a(C2819p pVar, String str) {
        if (!str.startsWith("http") && !pVar.getUrl().endsWith(str)) {
            this.f5830x.getTitle().setText(str);
        }
    }

    /* renamed from: f */
    private boolean m66469f() {
        if (this.f5831y.m66443b()) {
            this.f5804a.finish();
        } else {
            this.f5828v = true;
            C2819p pVar = this.f5830x;
            this.f5830x = this.f5831y.m66445a();
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new C2815l(this, pVar));
            pVar.setAnimation(translateAnimation);
            removeView(pVar);
            addView(this.f5830x);
        }
        return true;
    }

    /* renamed from: b */
    private boolean m66473b(String str, String str2) {
        C2819p pVar = this.f5830x;
        try {
            this.f5830x = new C2819p(this.f5804a, this.f5829w);
            this.f5830x.setChromeProxy(this);
            this.f5830x.setWebClientProxy(this);
            this.f5830x.setWebEventProxy(this);
            if (!TextUtils.isEmpty(str2)) {
                this.f5830x.getTitle().setText(str2);
            }
            this.f5828v = true;
            this.f5831y.m66444a(pVar);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new C2816m(this, pVar, str));
            this.f5830x.setAnimation(translateAnimation);
            addView(this.f5830x);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.alipay.sdk.widget.C2819p.AbstractC2821b
    /* renamed from: b */
    public boolean mo66449b(C2819p pVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.startsWith(f5808b)) {
            m66474b(str.substring(17));
            return true;
        } else if (TextUtils.equals(str, C2719a.f5350o)) {
            m66477a(false);
            return true;
        } else if (str.startsWith("http://") || str.startsWith("https://")) {
            this.f5830x.m66463a(str);
            return true;
        } else {
            try {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                this.f5804a.startActivity(intent);
                return true;
            } catch (Throwable th) {
                C2728a.m66833a(this.f5829w, C2734c.f5493b, th);
                return true;
            }
        }
    }

    @Override // com.alipay.sdk.widget.C2819p.AbstractC2821b
    /* renamed from: c */
    public boolean mo66448c(C2819p pVar, String str) {
        pVar.m66463a("javascript:window.prompt('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
        pVar.getRefreshButton().setVisibility(0);
        return true;
    }

    @Override // com.alipay.sdk.widget.C2819p.AbstractC2821b
    /* renamed from: a */
    public boolean mo66451a(C2819p pVar, int i, String str, String str2) {
        C2773a aVar = this.f5829w;
        C2728a.m66836a(aVar, C2734c.f5474a, C2734c.f5509r, "onReceivedError:" + str2);
        pVar.getRefreshButton().setVisibility(0);
        return false;
    }

    @Override // com.alipay.sdk.widget.C2819p.AbstractC2821b
    /* renamed from: a */
    public boolean mo66450a(C2819p pVar, SslErrorHandler sslErrorHandler, SslError sslError) {
        C2773a aVar = this.f5829w;
        C2728a.m66836a(aVar, C2734c.f5474a, C2734c.f5509r, "2-" + sslError);
        this.f5804a.runOnUiThread(new RunnableC2817n(this, sslErrorHandler));
        return true;
    }

    /* renamed from: b */
    private void m66474b(String str) {
        Map<String, String> a = C2799o.m66527a(this.f5829w, str);
        if (str.startsWith(f5815i)) {
            m66479a(a.get("func"), a.get("cbId"), a.get("data"));
        } else if (str.startsWith(f5809c)) {
            m66470e();
        } else if (str.startsWith(f5810d) && a.containsKey("title")) {
            this.f5830x.getTitle().setText(a.get("title"));
        } else if (str.startsWith(f5811e)) {
            this.f5830x.getWebView().reload();
        } else if (str.startsWith(f5812f) && a.containsKey("bshow")) {
            this.f5830x.getBackButton().setVisibility(TextUtils.equals("true", a.get("bshow")) ? 0 : 4);
        } else if (str.startsWith("onExit")) {
            C2743j.m66790a(a.get("result"));
            m66477a(TextUtils.equals("true", a.get("bsucc")));
        } else if (str.startsWith(f5814h)) {
            this.f5830x.m66463a("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n");
        }
    }

    /* renamed from: a */
    private void m66479a(String str, String str2, String str3) {
        JSONObject c = C2799o.m66514c(str3);
        if ("title".equals(str) && c.has("title")) {
            this.f5830x.getTitle().setText(c.optString("title", ""));
        } else if (f5818l.equals(str)) {
            this.f5830x.getWebView().reload();
        } else if (f5816j.equals(str)) {
            m66470e();
        } else {
            int i = 0;
            if (f5821o.equals(str)) {
                C2743j.m66790a(c.optString("result", null));
                m66477a(c.optBoolean(C16398a.f51290X, false));
            } else if (f5819m.equals(str)) {
                boolean optBoolean = c.optBoolean("show", true);
                ImageView backButton = this.f5830x.getBackButton();
                if (!optBoolean) {
                    i = 4;
                }
                backButton.setVisibility(i);
            } else if (f5820n.equals(str)) {
                boolean optBoolean2 = c.optBoolean("show", true);
                ImageView refreshButton = this.f5830x.getRefreshButton();
                if (!optBoolean2) {
                    i = 4;
                }
                refreshButton.setVisibility(i);
            } else if (f5823q.equals(str) && c.optString("url", null) != null) {
                m66473b(c.optString("url"), c.optString("title", ""));
            }
        }
    }

    @Override // com.alipay.sdk.widget.C2819p.AbstractC2822c
    /* renamed from: a */
    public void mo66447a(C2819p pVar) {
        m66471d();
    }

    @Override // com.alipay.sdk.widget.C2819p.AbstractC2822c
    /* renamed from: b */
    public void mo66446b(C2819p pVar) {
        pVar.getWebView().reload();
        pVar.getRefreshButton().setVisibility(4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.widget.j$a  reason: invalid class name */
    /* loaded from: classes2.dex */
    public abstract class AbstractanimationAnimation$AnimationListenerC2813a implements Animation.AnimationListener {
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }

        private AbstractanimationAnimation$AnimationListenerC2813a() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public /* synthetic */ AbstractanimationAnimation$AnimationListenerC2813a(C2812j jVar, RunnableC2814k kVar) {
            this();
        }
    }
}
