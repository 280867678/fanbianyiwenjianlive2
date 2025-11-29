package com.alipay.sdk.widget;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;
import android.view.animation.TranslateAnimation;
import android.webkit.JsPromptResult;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;
import com.alipay.sdk.util.l;
import com.alipay.sdk.util.n;
import com.alipay.sdk.widget.p.b;
import com.alipay.sdk.widget.p.c;
import java.util.Map;
import org.eclipse.jetty.http.HttpMethods;

public class j extends g implements com.alipay.sdk.widget.p.a, b, c {
    public static final String b = "alipayjsbridge://";
    public static final String c = "onBack";
    public static final String d = "setTitle";
    public static final String e = "onRefresh";
    public static final String f = "showBackButton";
    public static final String g = "onExit";
    public static final String h = "onLoadJs";
    public static final String i = "callNativeFunc";
    public static final String j = "back";
    public static final String k = "title";
    public static final String l = "refresh";
    public static final String m = "backButton";
    public static final String n = "refreshButton";
    public static final String o = "exit";
    public static final String p = "action";
    public static final String q = "pushWindow";
    public static final String r = "h5JsFuncCallback";
    private static final String s = "sdk_result_code:";
    private boolean t = true;
    private String u = HttpMethods.GET;
    private boolean v = null;
    private final com.alipay.sdk.sys.a w;
    private p x = null;
    private u y = new u();

    private abstract class a implements AnimationListener {
        final /* synthetic */ j d;

        public void onAnimationEnd(Animation animation) {
        }

        public void onAnimationRepeat(Animation animation) {
        }

        public void onAnimationStart(Animation animation) {
        }

        private a(j jVar) {
            this.d = jVar;
        }
    }

    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.v ? true : super.onInterceptTouchEvent(motionEvent);
    }

    public j(Activity activity, com.alipay.sdk.sys.a aVar) {
        super(activity);
        this.w = aVar;
        c();
    }

    private boolean c() {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r3 = this;
        r0 = new com.alipay.sdk.widget.p;	 Catch:{ Exception -> 0x0021 }
        r1 = r3.a;	 Catch:{ Exception -> 0x0021 }
        r2 = r3.w;	 Catch:{ Exception -> 0x0021 }
        r0.<init>(r1, r2);	 Catch:{ Exception -> 0x0021 }
        r3.x = r0;	 Catch:{ Exception -> 0x0021 }
        r0 = r3.x;	 Catch:{ Exception -> 0x0021 }
        r0.setChromeProxy(r3);	 Catch:{ Exception -> 0x0021 }
        r0 = r3.x;	 Catch:{ Exception -> 0x0021 }
        r0.setWebClientProxy(r3);	 Catch:{ Exception -> 0x0021 }
        r0 = r3.x;	 Catch:{ Exception -> 0x0021 }
        r0.setWebEventProxy(r3);	 Catch:{ Exception -> 0x0021 }
        r0 = r3.x;	 Catch:{ Exception -> 0x0021 }
        r3.addView(r0);	 Catch:{ Exception -> 0x0021 }
        r0 = 1;
        return r0;
    L_0x0021:
        r0 = 0;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.widget.j.c():boolean");
    }

    private void d() {
        if (this.t) {
            this.a.finish();
        } else {
            this.x.a("javascript:window.AlipayJSBridge.callListener('h5BackAction');");
        }
    }

    private void e() {
        WebView webView = this.x.getWebView();
        if (webView.canGoBack()) {
            webView.goBack();
            return;
        }
        u uVar = this.y;
        if (uVar == null || uVar.b()) {
            a(false);
        } else {
            f();
        }
    }

    public void a(String str, String str2, boolean z) {
        this.u = str2;
        this.x.getTitle().setText(str);
        this.t = z;
    }

    private void a(boolean z) {
        com.alipay.sdk.app.j.a(z);
        this.a.finish();
    }

    public void a(String str) {
        if (HttpMethods.POST.equals(this.u)) {
            this.x.a(str, null);
        } else {
            this.x.a(str);
        }
    }

    public void a() {
        this.x.a();
        this.y.c();
    }

    public boolean b() {
        if (!this.v) {
            d();
        }
        return true;
    }

    public boolean a(p pVar, String str, String str2, String str3, JsPromptResult jsPromptResult) {
        if (!(str2.startsWith("<head>") == null || str2.contains(s) == null)) {
            this.a.runOnUiThread(new k(this));
        }
        jsPromptResult.cancel();
        return true;
    }

    public void a(p pVar, String str) {
        if (!str.startsWith("http") && pVar.getUrl().endsWith(str) == null) {
            this.x.getTitle().setText(str);
        }
    }

    private boolean f() {
        if (this.y.b()) {
            this.a.finish();
        } else {
            this.v = true;
            View view = this.x;
            this.x = this.y.a();
            Animation translateAnimation = new TranslateAnimation(1, 0.0f, 1, 1.0f, 1, 0.0f, 1, 0.0f);
            translateAnimation.setDuration(400);
            translateAnimation.setFillAfter(false);
            translateAnimation.setAnimationListener(new l(this, view));
            view.setAnimation(translateAnimation);
            removeView(view);
            addView(this.x);
        }
        return true;
    }

    private boolean b(java.lang.String r13, java.lang.String r14) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.searchTryCatchDominators(ProcessTryCatchRegions.java:75)
	at jadx.core.dex.visitors.regions.ProcessTryCatchRegions.process(ProcessTryCatchRegions.java:45)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.postProcessRegions(RegionMakerVisitor.java:63)
	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:58)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:31)
	at jadx.core.dex.visitors.DepthTraversal.visit(DepthTraversal.java:17)
	at jadx.core.ProcessClass.process(ProcessClass.java:34)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
*/
        /*
        r12 = this;
        r0 = r12.x;
        r1 = 0;
        r2 = new com.alipay.sdk.widget.p;	 Catch:{ all -> 0x005e }
        r3 = r12.a;	 Catch:{ all -> 0x005e }
        r4 = r12.w;	 Catch:{ all -> 0x005e }
        r2.<init>(r3, r4);	 Catch:{ all -> 0x005e }
        r12.x = r2;	 Catch:{ all -> 0x005e }
        r2 = r12.x;	 Catch:{ all -> 0x005e }
        r2.setChromeProxy(r12);	 Catch:{ all -> 0x005e }
        r2 = r12.x;	 Catch:{ all -> 0x005e }
        r2.setWebClientProxy(r12);	 Catch:{ all -> 0x005e }
        r2 = r12.x;	 Catch:{ all -> 0x005e }
        r2.setWebEventProxy(r12);	 Catch:{ all -> 0x005e }
        r2 = android.text.TextUtils.isEmpty(r14);	 Catch:{ all -> 0x005e }
        if (r2 != 0) goto L_0x002c;	 Catch:{ all -> 0x005e }
    L_0x0023:
        r2 = r12.x;	 Catch:{ all -> 0x005e }
        r2 = r2.getTitle();	 Catch:{ all -> 0x005e }
        r2.setText(r14);	 Catch:{ all -> 0x005e }
    L_0x002c:
        r14 = 1;
        r12.v = r14;
        r2 = r12.y;
        r2.a(r0);
        r2 = new android.view.animation.TranslateAnimation;
        r4 = 1;
        r5 = 1065353216; // 0x3f800000 float:1.0 double:5.263544247E-315;
        r6 = 1;
        r7 = 0;
        r8 = 1;
        r9 = 0;
        r10 = 1;
        r11 = 0;
        r3 = r2;
        r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11);
        r3 = 400; // 0x190 float:5.6E-43 double:1.976E-321;
        r2.setDuration(r3);
        r2.setFillAfter(r1);
        r1 = new com.alipay.sdk.widget.m;
        r1.<init>(r12, r0, r13);
        r2.setAnimationListener(r1);
        r13 = r12.x;
        r13.setAnimation(r2);
        r13 = r12.x;
        r12.addView(r13);
        return r14;
    L_0x005e:
        return r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alipay.sdk.widget.j.b(java.lang.String, java.lang.String):boolean");
    }

    public boolean b(p pVar, String str) {
        if (TextUtils.isEmpty(str) != null) {
            return false;
        }
        if (str.startsWith(b) != null) {
            b(str.substring(17));
        } else if (TextUtils.equals(str, com.alipay.sdk.cons.a.o) != null) {
            a(false);
        } else {
            if (str.startsWith("http://") == null) {
                if (str.startsWith("https://") == null) {
                    try {
                        pVar = new Intent();
                        pVar.setAction("android.intent.action.VIEW");
                        pVar.setData(Uri.parse(str));
                        this.a.startActivity(pVar);
                    } catch (Throwable th) {
                        com.alipay.sdk.app.statistic.a.a(this.w, com.alipay.sdk.app.statistic.c.b, th);
                    }
                }
            }
            this.x.a(str);
        }
        return true;
    }

    public boolean c(p pVar, String str) {
        pVar.a("javascript:window.prompt('<head>'+document.getElementsByTagName('html')[0].innerHTML+'</head>');(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n;window.AlipayJSBridge.callListener('h5PageFinished');");
        pVar.getRefreshButton().setVisibility(null);
        return true;
    }

    public boolean a(p pVar, int i, String str, String str2) {
        com.alipay.sdk.sys.a aVar = this.w;
        str = new StringBuilder();
        str.append("onReceivedError:");
        str.append(str2);
        com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.c.a, com.alipay.sdk.app.statistic.c.r, str.toString());
        pVar.getRefreshButton().setVisibility(0);
        return false;
    }

    public boolean a(p pVar, SslErrorHandler sslErrorHandler, SslError sslError) {
        com.alipay.sdk.sys.a aVar = this.w;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("2-");
        stringBuilder.append(sslError);
        com.alipay.sdk.app.statistic.a.a(aVar, com.alipay.sdk.app.statistic.c.a, com.alipay.sdk.app.statistic.c.r, stringBuilder.toString());
        this.a.runOnUiThread(new n(this, sslErrorHandler));
        return true;
    }

    private void b(String str) {
        Map a = n.a(this.w, str);
        if (str.startsWith(i)) {
            a((String) a.get("func"), (String) a.get("cbId"), (String) a.get("data"));
        } else if (str.startsWith(c)) {
            e();
        } else {
            String str2;
            if (str.startsWith(d)) {
                str2 = "title";
                if (a.containsKey(str2)) {
                    this.x.getTitle().setText((CharSequence) a.get(str2));
                    return;
                }
            }
            if (str.startsWith(e)) {
                this.x.getWebView().reload();
                return;
            }
            CharSequence charSequence = "true";
            if (str.startsWith(f)) {
                str2 = "bshow";
                if (a.containsKey(str2)) {
                    this.x.getBackButton().setVisibility(TextUtils.equals(charSequence, (CharSequence) a.get(str2)) != null ? null : 4);
                    return;
                }
            }
            if (str.startsWith("onExit")) {
                com.alipay.sdk.app.j.a((String) a.get(l.c));
                a(TextUtils.equals(charSequence, (CharSequence) a.get("bsucc")));
            } else if (str.startsWith(h) != null) {
                this.x.a("javascript:(function() {\n    if (window.AlipayJSBridge) {\n        return\n    }\n\n    function alipayjsbridgeFunc(url) {\n        var iframe = document.createElement(\"iframe\");\n        iframe.style.width = \"1px\";\n        iframe.style.height = \"1px\";\n        iframe.style.display = \"none\";\n        iframe.src = url;\n        document.body.appendChild(iframe);\n        setTimeout(function() {\n            document.body.removeChild(iframe)\n        }, 100)\n    }\n    window.alipayjsbridgeSetTitle = function(title) {\n        document.title = title;\n        alipayjsbridgeFunc(\"alipayjsbridge://setTitle?title=\" + encodeURIComponent(title))\n    };\n    window.alipayjsbridgeRefresh = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onRefresh?\")\n    };\n    window.alipayjsbridgeBack = function() {\n        alipayjsbridgeFunc(\"alipayjsbridge://onBack?\")\n    };\n    window.alipayjsbridgeExit = function(bsucc) {\n        alipayjsbridgeFunc(\"alipayjsbridge://onExit?bsucc=\" + bsucc)\n    };\n    window.alipayjsbridgeShowBackButton = function(bshow) {\n        alipayjsbridgeFunc(\"alipayjsbridge://showBackButton?bshow=\" + bshow)\n    };\n    window.AlipayJSBridge = {\n        version: \"2.0\",\n        addListener: addListener,\n        hasListener: hasListener,\n        callListener: callListener,\n        callNativeFunc: callNativeFunc,\n        callBackFromNativeFunc: callBackFromNativeFunc\n    };\n    var uniqueId = 1;\n    var h5JsCallbackMap = {};\n\n    function iframeCall(paramStr) {\n        setTimeout(function() {\n        \tvar iframe = document.createElement(\"iframe\");\n        \tiframe.style.width = \"1px\";\n        \tiframe.style.height = \"1px\";\n        \tiframe.style.display = \"none\";\n        \tiframe.src = \"alipayjsbridge://callNativeFunc?\" + paramStr;\n        \tvar parent = document.body || document.documentElement;\n        \tparent.appendChild(iframe);\n        \tsetTimeout(function() {\n            \tparent.removeChild(iframe)\n        \t}, 0)\n        }, 0)\n    }\n\n    function callNativeFunc(nativeFuncName, data, h5JsCallback) {\n        var h5JsCallbackId = \"\";\n        if (h5JsCallback) {\n            h5JsCallbackId = \"cb_\" + (uniqueId++) + \"_\" + new Date().getTime();\n            h5JsCallbackMap[h5JsCallbackId] = h5JsCallback\n        }\n        var dataStr = \"\";\n        if (data) {\n            dataStr = encodeURIComponent(JSON.stringify(data))\n        }\n        var paramStr = \"func=\" + nativeFuncName + \"&cbId=\" + h5JsCallbackId + \"&data=\" + dataStr;\n        iframeCall(paramStr)\n    }\n\n    function callBackFromNativeFunc(h5JsCallbackId, data) {\n        var h5JsCallback = h5JsCallbackMap[h5JsCallbackId];\n        if (h5JsCallback) {\n            h5JsCallback(data);\n            delete h5JsCallbackMap[h5JsCallbackId]\n        }\n    }\n    var h5ListenerMap = {};\n\n    function addListener(jsFuncName, jsFunc) {\n        h5ListenerMap[jsFuncName] = jsFunc\n    }\n\n    function hasListener(jsFuncName) {\n        var jsFunc = h5ListenerMap[jsFuncName];\n        if (!jsFunc) {\n            return false\n        }\n        return true\n    }\n\n    function callListener(h5JsFuncName, data, nativeCallbackId) {\n        var responseCallback;\n        if (nativeCallbackId) {\n            responseCallback = function(responseData) {\n                var dataStr = \"\";\n                if (responseData) {\n                    dataStr = encodeURIComponent(JSON.stringify(responseData))\n                }\n                var paramStr = \"func=h5JsFuncCallback\" + \"&cbId=\" + nativeCallbackId + \"&data=\" + dataStr;\n                iframeCall(paramStr)\n            }\n        }\n        var h5JsFunc = h5ListenerMap[h5JsFuncName];\n        if (h5JsFunc) {\n            h5JsFunc(data, responseCallback)\n        } else if (h5JsFuncName == \"h5BackAction\") {\n            if (!window.alipayjsbridgeH5BackAction || !alipayjsbridgeH5BackAction()) {\n                var paramStr = \"func=back\";\n                iframeCall(paramStr)\n            }\n        } else {\n            console.log(\"AlipayJSBridge: no h5JsFunc \" + h5JsFuncName + data)\n        }\n    }\n    var event;\n    if (window.CustomEvent) {\n        event = new CustomEvent(\"alipayjsbridgeready\")\n    } else {\n        event = document.createEvent(\"Event\");\n        event.initEvent(\"alipayjsbridgeready\", true, true)\n    }\n    document.dispatchEvent(event);\n    setTimeout(excuteH5InitFuncs, 0);\n\n    function excuteH5InitFuncs() {\n        if (window.AlipayJSBridgeInitArray) {\n            var h5InitFuncs = window.AlipayJSBridgeInitArray;\n            delete window.AlipayJSBridgeInitArray;\n            for (var i = 0; i < h5InitFuncs.length; i++) {\n                try {\n                    h5InitFuncs[i](AlipayJSBridge)\n                } catch (e) {\n                    setTimeout(function() {\n                        throw e\n                    })\n                }\n            }\n        }\n    }\n})();\n");
            }
        }
    }

    private void a(String str, String str2, String str3) {
        str2 = n.c(str3);
        str3 = "title";
        String str4 = "";
        if (str3.equals(str) && str2.has(str3)) {
            this.x.getTitle().setText(str2.optString(str3, str4));
        } else if (l.equals(str)) {
            this.x.getWebView().reload();
        } else if ("back".equals(str)) {
            e();
        } else {
            int i = 0;
            if (o.equals(str)) {
                com.alipay.sdk.app.j.a(str2.optString(l.c, null));
                a(str2.optBoolean("success", false));
                return;
            }
            String str5 = "show";
            if (m.equals(str)) {
                str = str2.optBoolean(str5, true);
                str2 = this.x.getBackButton();
                if (str == null) {
                    i = 4;
                }
                str2.setVisibility(i);
            } else if (n.equals(str)) {
                str = str2.optBoolean(str5, true);
                str2 = this.x.getRefreshButton();
                if (str == null) {
                    i = 4;
                }
                str2.setVisibility(i);
            } else if (q.equals(str) != null) {
                str = "url";
                if (str2.optString(str, null) != null) {
                    b(str2.optString(str), str2.optString(str3, str4));
                }
            }
        }
    }

    public void a(p pVar) {
        d();
    }

    public void b(p pVar) {
        pVar.getWebView().reload();
        pVar.getRefreshButton().setVisibility(4);
    }
}
