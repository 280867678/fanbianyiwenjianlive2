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
import com.alipay.sdk.app.C2566b;
import com.alipay.sdk.app.EnumC2567c;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.util.C2625k;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.alipay.sdk.widget.d */
/* loaded from: classes.dex */
public class C2636d extends AbstractC2635c implements C2643e.AbstractC2650b, C2643e.AbstractC2651c, C2643e.AbstractC2652d {

    /* renamed from: f */
    public final C2605a f8994f;

    /* renamed from: g */
    public boolean f8995g;

    /* renamed from: c */
    public boolean f8991c = true;

    /* renamed from: d */
    public String f8992d = "GET";

    /* renamed from: e */
    public boolean f8993e = false;

    /* renamed from: h */
    public C2643e f8996h = null;

    /* renamed from: i */
    public C2653f f8997i = new C2653f();

    /* renamed from: com.alipay.sdk.widget.d$a  reason: invalid class name */
    /* loaded from: classes.dex */
    private abstract class AbstractanimationAnimation$AnimationListenerC2642a implements Animation.AnimationListener {
        public AbstractanimationAnimation$AnimationListenerC2642a() {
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
    }

    public C2636d(Activity activity, C2605a aVar, String str) {
        super(activity, str);
        this.f8994f = aVar;
        m35357e();
    }

    @Override // com.alipay.sdk.widget.C2643e.AbstractC2650b
    /* renamed from: c */
    public synchronized void mo35334c(C2643e eVar, String str) {
        if (!str.startsWith("http") && !eVar.getUrl().endsWith(str)) {
            this.f8996h.getTitle().setText(str);
        }
    }

    @Override // com.alipay.sdk.widget.C2643e.AbstractC2651c
    /* renamed from: d */
    public synchronized boolean mo35329d(C2643e eVar, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Activity activity = this.f8989a;
        if (activity == null) {
            return true;
        }
        if (C2625k.m35415a(this.f8994f, str, activity)) {
            return true;
        }
        if (str.startsWith("alipayjsbridge://")) {
            m35360b(str.substring(17));
        } else if (TextUtils.equals(str, "sdklite://h5quit")) {
            m35363a(false);
        } else if (str.startsWith("http://") || str.startsWith("https://")) {
            this.f8996h.m35348a(str);
        } else {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            activity.startActivity(intent);
        }
        return true;
    }

    /* renamed from: e */
    public final synchronized boolean m35357e() {
        try {
            this.f8996h = new C2643e(this.f8989a, this.f8994f, new C2643e.C2649a(!m35370c(), !m35370c()));
            this.f8996h.setChromeProxy(this);
            this.f8996h.setWebClientProxy(this);
            this.f8996h.setWebEventProxy(this);
            addView(this.f8996h);
        } catch (Exception unused) {
            return false;
        }
        return true;
    }

    /* renamed from: f */
    public final synchronized void m35356f() {
        Activity activity = this.f8989a;
        C2643e eVar = this.f8996h;
        if (!(activity == null || eVar == null)) {
            if (this.f8991c) {
                activity.finish();
            } else {
                eVar.m35348a("javascript:window.AlipayJSBridge.callListener('h5BackAction');");
            }
        }
    }

    /* renamed from: g */
    public final synchronized void m35355g() {
        WebView webView = this.f8996h.getWebView();
        if (webView.canGoBack()) {
            webView.goBack();
        } else if (this.f8997i == null || this.f8997i.m35324b()) {
            m35363a(false);
        } else {
            m35354h();
        }
    }

    /* renamed from: h */
    public final synchronized boolean m35354h() {
        if (this.f8997i.m35324b()) {
            this.f8989a.finish();
        } else {
            this.f8993e = true;
            final C2643e eVar = this.f8996h;
            this.f8996h = this.f8997i.m35326a();
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new AbstractanimationAnimation$AnimationListenerC2642a() { // from class: com.alipay.sdk.widget.d.2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.alipay.sdk.widget.C2636d.AbstractanimationAnimation$AnimationListenerC2642a, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    eVar.m35353a();
                    C2636d.this.f8993e = false;
                }
            });
            eVar.setAnimation(translateAnimation);
            removeView(eVar);
            addView(this.f8996h);
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public synchronized boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f8993e ? true : super.onInterceptTouchEvent(motionEvent);
    }

    @Override // com.alipay.sdk.widget.AbstractC2635c
    /* renamed from: b */
    public synchronized boolean mo35362b() {
        Activity activity = this.f8989a;
        if (activity == null) {
            return true;
        }
        if (m35370c()) {
            C2643e eVar = this.f8996h;
            if (!(eVar == null || eVar.getWebView() == null)) {
                if (!eVar.getWebView().canGoBack()) {
                    C2566b.m35676a(C2566b.m35673c());
                    activity.finish();
                } else if (m35358d()) {
                    EnumC2567c a = EnumC2567c.m35670a(EnumC2567c.NETWORK_ERROR.m35669c());
                    C2566b.m35676a(C2566b.m35677a(a.m35669c(), a.m35668d(), ""));
                    activity.finish();
                }
                return true;
            }
            activity.finish();
            return true;
        }
        if (!this.f8993e) {
            m35356f();
        }
        return true;
    }

    /* renamed from: a */
    public synchronized void m35364a(String str, String str2, boolean z) {
        this.f8992d = str2;
        this.f8996h.getTitle().setText(str);
        this.f8991c = z;
    }

    /* renamed from: a */
    public final synchronized void m35363a(boolean z) {
        C2566b.m35675a(z);
        this.f8989a.finish();
    }

    /* renamed from: a */
    public synchronized void m35366a(String str) {
        if ("POST".equals(this.f8992d)) {
            this.f8996h.m35347a(str, (byte[]) null);
        } else {
            this.f8996h.m35348a(str);
        }
        AbstractC2635c.m35372a(this.f8996h.getWebView());
    }

    @Override // com.alipay.sdk.widget.AbstractC2635c
    /* renamed from: a */
    public synchronized void mo35369a() {
        this.f8996h.m35353a();
        this.f8997i.m35323c();
    }

    @Override // com.alipay.sdk.widget.C2643e.AbstractC2650b
    /* renamed from: a */
    public synchronized boolean mo35335a(C2643e eVar, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (str2.startsWith("<head>") && str2.contains("sdk_result_code:")) {
            this.f8989a.runOnUiThread(new Runnable() { // from class: com.alipay.sdk.widget.d.1
                @Override // java.lang.Runnable
                public void run() {
                    C2636d.this.f8989a.finish();
                }
            });
        }
        jsPromptResult.cancel();
        return true;
    }

    /* renamed from: d */
    public boolean m35358d() {
        return this.f8995g;
    }

    /* renamed from: b */
    public final synchronized boolean m35359b(final String str, String str2) {
        final C2643e eVar = this.f8996h;
        try {
            this.f8996h = new C2643e(this.f8989a, this.f8994f, new C2643e.C2649a(!m35370c(), !m35370c()));
            this.f8996h.setChromeProxy(this);
            this.f8996h.setWebClientProxy(this);
            this.f8996h.setWebEventProxy(this);
            if (!TextUtils.isEmpty(str2)) {
                this.f8996h.getTitle().setText(str2);
            }
            this.f8993e = true;
            this.f8997i.m35325a(eVar);
            TranslateAnimation translateAnimation = new TranslateAnimation(1, 1.0f, 1, 0.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400L);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new AbstractanimationAnimation$AnimationListenerC2642a() { // from class: com.alipay.sdk.widget.d.3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super();
                }

                @Override // com.alipay.sdk.widget.C2636d.AbstractanimationAnimation$AnimationListenerC2642a, android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    C2636d.this.removeView(eVar);
                    C2636d.this.f8996h.m35348a(str);
                    C2636d.this.f8993e = false;
                }
            });
            this.f8996h.setAnimation(translateAnimation);
            addView(this.f8996h);
        } catch (Throwable unused) {
            return false;
        }
        return true;
    }

    @Override // com.alipay.sdk.widget.C2643e.AbstractC2651c
    /* renamed from: a */
    public synchronized boolean mo35331a(C2643e eVar, String str) {
        C2605a aVar = this.f8994f;
        C2568a.m35660b(aVar, "biz", "h5ld", SystemClock.elapsedRealtime() + "|" + C2625k.m35394e(str));
        return false;
    }

    @Override // com.alipay.sdk.widget.C2643e.AbstractC2651c
    /* renamed from: a */
    public synchronized boolean mo35333a(C2643e eVar, int i, String str, String str2) {
        this.f8995g = true;
        C2605a aVar = this.f8994f;
        C2568a.m35665a(aVar, "net", "SSLError", "onReceivedError:" + str2);
        eVar.getRefreshButton().setVisibility(0);
        return false;
    }

    @Override // com.alipay.sdk.widget.C2643e.AbstractC2651c
    /* renamed from: a */
    public synchronized boolean mo35332a(C2643e eVar, final SslErrorHandler sslErrorHandler, SslError sslError) {
        final Activity activity = this.f8989a;
        if (activity == null) {
            return true;
        }
        C2605a aVar = this.f8994f;
        C2568a.m35665a(aVar, "net", "SSLError", "2-" + sslError);
        activity.runOnUiThread(new Runnable() { // from class: com.alipay.sdk.widget.d.4
            @Override // java.lang.Runnable
            public void run() {
                C2633b.m35373a(activity, "安全警告", "安全连接证书校验无效，将无法保证访问数据的安全性，请安装支付宝后重试。", "确定", new DialogInterface.OnClickListener() { // from class: com.alipay.sdk.widget.d.4.1
                    @Override // android.content.DialogInterface.OnClickListener
                    public void onClick(DialogInterface dialogInterface, int i) {
                        sslErrorHandler.cancel();
                        C2568a.m35665a(C2636d.this.f8994f, "net", "SSLDenied", "2");
                        C2566b.m35676a(C2566b.m35673c());
                        activity.finish();
                    }
                }, null, null);
            }
        });
        return true;
    }

    /* renamed from: a */
    public final synchronized void m35365a(String str, String str2, String str3) {
        C2643e eVar = this.f8996h;
        if (eVar != null) {
            JSONObject c = C2625k.m35400c(str3);
            if (NiDongDeListActivity.TITLE.equals(str) && c.has(NiDongDeListActivity.TITLE)) {
                eVar.getTitle().setText(c.optString(NiDongDeListActivity.TITLE, ""));
            } else if ("refresh".equals(str)) {
                eVar.getWebView().reload();
            } else if ("back".equals(str)) {
                m35355g();
            } else {
                int i = 0;
                if ("exit".equals(str)) {
                    C2566b.m35676a(c.optString("result", null));
                    m35363a(c.optBoolean("success", false));
                } else if ("backButton".equals(str)) {
                    boolean optBoolean = c.optBoolean("show", true);
                    ImageView backButton = eVar.getBackButton();
                    if (!optBoolean) {
                        i = 4;
                    }
                    backButton.setVisibility(i);
                } else if ("refreshButton".equals(str)) {
                    boolean optBoolean2 = c.optBoolean("show", true);
                    ImageView refreshButton = eVar.getRefreshButton();
                    if (!optBoolean2) {
                        i = 4;
                    }
                    refreshButton.setVisibility(i);
                } else if ("pushWindow".equals(str) && c.optString("url", null) != null) {
                    m35359b(c.optString("url"), c.optString(NiDongDeListActivity.TITLE, ""));
                } else if ("sdkInfo".equals(str)) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("sdk_version", "15.7.6");
                    jSONObject.put("app_name", this.f8994f.m35516b());
                    jSONObject.put("app_version", this.f8994f.m35513c());
                    eVar.m35348a(String.format("window.AlipayJSBridge.callBackFromNativeFunc('%s','%s');", str2, jSONObject.toString().replace("'", "")));
                }
            }
        }
    }

    @Override // com.alipay.sdk.widget.C2643e.AbstractC2651c
    /* renamed from: b */
    public synchronized boolean mo35330b(C2643e eVar, String str) {
        C2605a aVar = this.f8994f;
        C2568a.m35660b(aVar, "biz", "h5ldd", SystemClock.elapsedRealtime() + "|" + C2625k.m35394e(str));
        eVar.m35348a("javascript:window.prompt('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
        eVar.getRefreshButton().setVisibility(0);
        return true;
    }

    /* renamed from: b */
    public final synchronized void m35360b(String str) {
        Map<String, String> a = C2625k.m35416a(this.f8994f, str);
        if (str.startsWith("callNativeFunc")) {
            m35365a(a.get("func"), a.get("cbId"), a.get("data"));
        } else if (str.startsWith("onBack")) {
            m35355g();
        } else if (str.startsWith("setTitle") && a.containsKey(NiDongDeListActivity.TITLE)) {
            this.f8996h.getTitle().setText(a.get(NiDongDeListActivity.TITLE));
        } else if (str.startsWith("onRefresh")) {
            this.f8996h.getWebView().reload();
        } else if (str.startsWith("showBackButton") && a.containsKey("bshow")) {
            this.f8996h.getBackButton().setVisibility(TextUtils.equals("true", a.get("bshow")) ? 0 : 4);
        } else if (str.startsWith("onExit")) {
            C2566b.m35676a(a.get("result"));
            m35363a(TextUtils.equals("true", a.get("bsucc")));
        } else if (str.startsWith("onLoadJs")) {
            this.f8996h.m35348a("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n");
        }
    }

    @Override // com.alipay.sdk.widget.C2643e.AbstractC2652d
    /* renamed from: b */
    public synchronized void mo35327b(C2643e eVar) {
        eVar.getWebView().reload();
        eVar.getRefreshButton().setVisibility(4);
    }

    @Override // com.alipay.sdk.widget.C2643e.AbstractC2652d
    /* renamed from: a */
    public synchronized void mo35328a(C2643e eVar) {
        m35356f();
    }
}
