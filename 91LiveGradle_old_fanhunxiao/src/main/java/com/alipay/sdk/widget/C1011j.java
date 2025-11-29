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
import com.alipay.sdk.app.C0942j;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.util.C0998n;
import com.alipay.sdk.widget.C1018p;
import com.slzhibo.library.utils.ConstantUtils;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.widget.j */
public class C1011j extends AbstractC1008g implements C1018p.AbstractC1019a, C1018p.AbstractC1020b, C1018p.AbstractC1021c {

    /* renamed from: t */
    private boolean f1100t = true;

    /* renamed from: u */
    private String f1101u = "GET";

    /* renamed from: v */
    private boolean f1102v = false;

    /* renamed from: w */
    private final C0978a f1103w;

    /* renamed from: x */
    private C1018p f1104x = null;

    /* renamed from: y */
    private C1026u f1105y = new C1026u();

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f1102v) {
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    public C1011j(Activity activity, C0978a aVar) {
        super(activity);
        this.f1103w = aVar;
        m1420c();
    }

    /* renamed from: c */
    private boolean m1420c() {
        try {
            this.f1104x = new C1018p(this.f1096a, this.f1103w);
            this.f1104x.setChromeProxy(this);
            this.f1104x.setWebClientProxy(this);
            this.f1104x.setWebEventProxy(this);
            addView(this.f1104x);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* renamed from: d */
    private void m1421d() {
        if (this.f1100t) {
            this.f1096a.finish();
        } else {
            this.f1104x.mo12775a("javascript:window.AlipayJSBridge.callListener('h5BackAction');");
        }
    }

    /* renamed from: e */
    private void m1422e() {
        WebView webView = this.f1104x.getWebView();
        if (webView.canGoBack()) {
            webView.goBack();
            return;
        }
        C1026u uVar = this.f1105y;
        if (uVar == null || uVar.mo12797b()) {
            m1415a(false);
        } else {
            m1423f();
        }
    }

    /* renamed from: a */
    public void mo12758a(String str, String str2, boolean z) {
        this.f1101u = str2;
        this.f1104x.getTitle().setText(str);
        this.f1100t = z;
    }

    /* renamed from: a */
    private void m1415a(boolean z) {
        C0942j.m1095a(z);
        this.f1096a.finish();
    }

    @Override // com.alipay.sdk.widget.AbstractC1008g
    /* renamed from: a */
    public void mo12752a(String str) {
        if ("POST".equals(this.f1101u)) {
            this.f1104x.mo12776a(str, (byte[]) null);
        } else {
            this.f1104x.mo12775a(str);
        }
    }

    @Override // com.alipay.sdk.widget.AbstractC1008g
    /* renamed from: a */
    public void mo12751a() {
        this.f1104x.mo12773a();
        this.f1105y.mo12798c();
    }

    @Override // com.alipay.sdk.widget.AbstractC1008g
    /* renamed from: b */
    public boolean mo12754b() {
        if (this.f1102v) {
            return true;
        }
        m1421d();
        return true;
    }

    @Override // com.alipay.sdk.widget.C1018p.AbstractC1019a
    /* renamed from: a */
    public boolean mo12761a(C1018p pVar, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (str2.startsWith("<head>") && str2.contains("sdk_result_code:")) {
            this.f1096a.runOnUiThread(new RunnableC1013k(this));
        }
        jsPromptResult.cancel();
        return true;
    }

    @Override // com.alipay.sdk.widget.C1018p.AbstractC1019a
    /* renamed from: a */
    public void mo12757a(C1018p pVar, String str) {
        if (!str.startsWith("http") && !pVar.getUrl().endsWith(str)) {
            this.f1104x.getTitle().setText(str);
        }
    }

    /* renamed from: f */
    private boolean m1423f() {
        if (this.f1105y.mo12797b()) {
            this.f1096a.finish();
        } else {
            this.f1102v = true;
            C1018p pVar = this.f1104x;
            this.f1104x = this.f1105y.mo12795a();
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new C1014l(this, pVar));
            pVar.setAnimation(translateAnimation);
            removeView(pVar);
            addView(this.f1104x);
        }
        return true;
    }

    /* renamed from: b */
    private boolean m1419b(String str, String str2) {
        C1018p pVar = this.f1104x;
        try {
            this.f1104x = new C1018p(this.f1096a, this.f1103w);
            this.f1104x.setChromeProxy(this);
            this.f1104x.setWebClientProxy(this);
            this.f1104x.setWebEventProxy(this);
            if (!TextUtils.isEmpty(str2)) {
                this.f1104x.getTitle().setText(str2);
            }
            this.f1102v = true;
            this.f1105y.mo12796a(pVar);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new C1015m(this, pVar, str));
            this.f1104x.setAnimation(translateAnimation);
            addView(this.f1104x);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.alipay.sdk.widget.C1018p.AbstractC1020b
    /* renamed from: b */
    public boolean mo12763b(C1018p pVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.startsWith("alipayjsbridge://")) {
            m1418b(str.substring(17));
            return true;
        } else if (TextUtils.equals(str, "sdklite://h5quit")) {
            m1415a(false);
            return true;
        } else if (str.startsWith("http://") || str.startsWith("https://")) {
            this.f1104x.mo12775a(str);
            return true;
        } else {
            try {
                Intent intent = new Intent();
                intent.setAction("android.intent.action.VIEW");
                intent.setData(Uri.parse(str));
                this.f1096a.startActivity(intent);
                return true;
            } catch (Throwable th) {
                C0944a.m1110a(this.f1103w, "biz", th);
                return true;
            }
        }
    }

    @Override // com.alipay.sdk.widget.C1018p.AbstractC1020b
    /* renamed from: c */
    public boolean mo12764c(C1018p pVar, String str) {
        pVar.mo12775a("javascript:window.prompt('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
        pVar.getRefreshButton().setVisibility(0);
        return true;
    }

    @Override // com.alipay.sdk.widget.C1018p.AbstractC1020b
    /* renamed from: a */
    public boolean mo12759a(C1018p pVar, int i, String str, String str2) {
        C0978a aVar = this.f1103w;
        C0944a.m1107a(aVar, "net", "SSLError", "onReceivedError:" + str2);
        pVar.getRefreshButton().setVisibility(0);
        return false;
    }

    @Override // com.alipay.sdk.widget.C1018p.AbstractC1020b
    /* renamed from: a */
    public boolean mo12760a(C1018p pVar, SslErrorHandler sslErrorHandler, SslError sslError) {
        C0978a aVar = this.f1103w;
        C0944a.m1107a(aVar, "net", "SSLError", "2-" + sslError);
        this.f1096a.runOnUiThread(new RunnableC1016n(this, sslErrorHandler));
        return true;
    }

    /* renamed from: b */
    private void m1418b(String str) {
        Map<String, String> a = C0998n.m1367a(this.f1103w, str);
        if (str.startsWith("callNativeFunc")) {
            m1414a(a.get("func"), a.get("cbId"), a.get("data"));
        } else if (str.startsWith("onBack")) {
            m1422e();
        } else if (str.startsWith("setTitle") && a.containsKey(ConstantUtils.WEB_VIEW_TITLE)) {
            this.f1104x.getTitle().setText(a.get(ConstantUtils.WEB_VIEW_TITLE));
        } else if (str.startsWith("onRefresh")) {
            this.f1104x.getWebView().reload();
        } else if (str.startsWith("showBackButton") && a.containsKey("bshow")) {
            this.f1104x.getBackButton().setVisibility(TextUtils.equals("true", a.get("bshow")) ? 0 : 4);
        } else if (str.startsWith("onExit")) {
            C0942j.m1094a(a.get("result"));
            m1415a(TextUtils.equals("true", a.get("bsucc")));
        } else if (str.startsWith("onLoadJs")) {
            this.f1104x.mo12775a("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n");
        }
    }

    /* renamed from: a */
    private void m1414a(String str, String str2, String str3) {
        JSONObject c = C0998n.m1380c(str3);
        if (ConstantUtils.WEB_VIEW_TITLE.equals(str) && c.has(ConstantUtils.WEB_VIEW_TITLE)) {
            this.f1104x.getTitle().setText(c.optString(ConstantUtils.WEB_VIEW_TITLE, ""));
        } else if ("refresh".equals(str)) {
            this.f1104x.getWebView().reload();
        } else if ("back".equals(str)) {
            m1422e();
        } else {
            int i = 0;
            if ("exit".equals(str)) {
                C0942j.m1094a(c.optString("result", null));
                m1415a(c.optBoolean("success", false));
            } else if ("backButton".equals(str)) {
                boolean optBoolean = c.optBoolean("show", true);
                ImageView backButton = this.f1104x.getBackButton();
                if (!optBoolean) {
                    i = 4;
                }
                backButton.setVisibility(i);
            } else if ("refreshButton".equals(str)) {
                boolean optBoolean2 = c.optBoolean("show", true);
                ImageView refreshButton = this.f1104x.getRefreshButton();
                if (!optBoolean2) {
                    i = 4;
                }
                refreshButton.setVisibility(i);
            } else if ("pushWindow".equals(str) && c.optString("url", null) != null) {
                m1419b(c.optString("url"), c.optString(ConstantUtils.WEB_VIEW_TITLE, ""));
            }
        }
    }

    @Override // com.alipay.sdk.widget.C1018p.AbstractC1021c
    /* renamed from: a */
    public void mo12756a(C1018p pVar) {
        m1421d();
    }

    @Override // com.alipay.sdk.widget.C1018p.AbstractC1021c
    /* renamed from: b */
    public void mo12762b(C1018p pVar) {
        pVar.getWebView().reload();
        pVar.getRefreshButton().setVisibility(4);
    }

    /* access modifiers changed from: private */
    /* renamed from: com.alipay.sdk.widget.j$a  reason: invalid class name */
    public abstract class AbstractanimationAnimation$AnimationListenerC1012a implements Animation.AnimationListener {
        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }

        private AbstractanimationAnimation$AnimationListenerC1012a(C1011j jVar) {
        }

        /* synthetic */ AbstractanimationAnimation$AnimationListenerC1012a(C1011j jVar, RunnableC1013k kVar) {
            this(jVar);
        }
    }
}
