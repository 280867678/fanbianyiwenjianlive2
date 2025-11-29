package com.tencent.smtt.sdk;

import android.content.Context;
import android.os.Looper;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsVirtualMachine;
import java.lang.ref.WeakReference;
import java.net.URL;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public final class JsVirtualMachine {

    /* renamed from: a */
    private final Context f3358a;

    /* renamed from: b */
    private final IX5JsVirtualMachine f3359b;

    /* renamed from: c */
    private final HashSet<WeakReference<C8481a>> f3360c;

    /* renamed from: com.tencent.smtt.sdk.JsVirtualMachine$a */
    /* loaded from: classes9.dex */
    private static class C8481a implements IX5JsContext {

        /* renamed from: a */
        private WebView f3361a;

        public C8481a(Context context) {
            this.f3361a = new WebView(context);
            this.f3361a.getSettings().setJavaScriptEnabled(true);
        }

        /* renamed from: a */
        public void m1048a() {
            WebView webView = this.f3361a;
            if (webView != null) {
                webView.onPause();
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void addJavascriptInterface(Object obj, String str) {
            WebView webView = this.f3361a;
            if (webView != null) {
                webView.addJavascriptInterface(obj, str);
                this.f3361a.loadUrl("about:blank");
            }
        }

        /* renamed from: b */
        public void m1047b() {
            WebView webView = this.f3361a;
            if (webView != null) {
                webView.onResume();
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void destroy() {
            WebView webView = this.f3361a;
            if (webView != null) {
                webView.clearHistory();
                this.f3361a.clearCache(true);
                this.f3361a.loadUrl("about:blank");
                this.f3361a.freeMemory();
                this.f3361a.pauseTimers();
                this.f3361a.destroy();
                this.f3361a = null;
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void evaluateJavascript(String str, final ValueCallback<String> valueCallback, URL url) {
            WebView webView = this.f3361a;
            if (webView != null) {
                webView.evaluateJavascript(str, valueCallback == null ? null : new ValueCallback<String>() { // from class: com.tencent.smtt.sdk.JsVirtualMachine.a.1
                    /* renamed from: a */
                    public void onReceiveValue(String str2) {
                        valueCallback.onReceiveValue(str2);
                    }
                });
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public IX5JsValue evaluateScript(String str, URL url) {
            WebView webView = this.f3361a;
            if (webView == null) {
                return null;
            }
            webView.evaluateJavascript(str, null);
            return null;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void evaluateScriptAsync(String str, final ValueCallback<IX5JsValue> valueCallback, URL url) {
            WebView webView = this.f3361a;
            if (webView != null) {
                webView.evaluateJavascript(str, valueCallback == null ? null : new ValueCallback<String>() { // from class: com.tencent.smtt.sdk.JsVirtualMachine.a.2
                    /* renamed from: a */
                    public void onReceiveValue(String str2) {
                        valueCallback.onReceiveValue(null);
                    }
                });
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public byte[] getNativeBuffer(int i) {
            return null;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public int getNativeBufferId() {
            return -1;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void removeJavascriptInterface(String str) {
            WebView webView = this.f3361a;
            if (webView != null) {
                webView.removeJavascriptInterface(str);
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void setExceptionHandler(ValueCallback<IX5JsError> valueCallback) {
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void setName(String str) {
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public int setNativeBuffer(int i, byte[] bArr) {
            return -1;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void setPerContextData(Object obj) {
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void stealValueFromOtherCtx(String str, IX5JsContext iX5JsContext, String str2) {
        }
    }

    public JsVirtualMachine(Context context) {
        this(context, null);
    }

    public JsVirtualMachine(Context context, Looper looper) {
        this.f3360c = new HashSet<>();
        this.f3358a = context;
        this.f3359b = X5JsCore.m885a(context, looper);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public IX5JsContext m1049a() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f3359b;
        if (iX5JsVirtualMachine != null) {
            return iX5JsVirtualMachine.createJsContext();
        }
        C8481a aVar = new C8481a(this.f3358a);
        this.f3360c.add(new WeakReference<>(aVar));
        return aVar;
    }

    public void destroy() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f3359b;
        if (iX5JsVirtualMachine != null) {
            iX5JsVirtualMachine.destroy();
            return;
        }
        Iterator<WeakReference<C8481a>> it2 = this.f3360c.iterator();
        while (it2.hasNext()) {
            WeakReference<C8481a> next = it2.next();
            if (next.get() != null) {
                next.get().destroy();
            }
        }
    }

    public Looper getLooper() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f3359b;
        return iX5JsVirtualMachine != null ? iX5JsVirtualMachine.getLooper() : Looper.myLooper();
    }

    public boolean isFallback() {
        return this.f3359b == null;
    }

    public void onPause() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f3359b;
        if (iX5JsVirtualMachine != null) {
            iX5JsVirtualMachine.onPause();
            return;
        }
        Iterator<WeakReference<C8481a>> it2 = this.f3360c.iterator();
        while (it2.hasNext()) {
            WeakReference<C8481a> next = it2.next();
            if (next.get() != null) {
                next.get().m1048a();
            }
        }
    }

    public void onResume() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f3359b;
        if (iX5JsVirtualMachine != null) {
            iX5JsVirtualMachine.onResume();
            return;
        }
        Iterator<WeakReference<C8481a>> it2 = this.f3360c.iterator();
        while (it2.hasNext()) {
            WeakReference<C8481a> next = it2.next();
            if (next.get() != null) {
                next.get().m1047b();
            }
        }
    }
}
