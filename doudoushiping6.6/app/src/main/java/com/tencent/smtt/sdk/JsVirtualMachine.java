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

/* loaded from: classes5.dex */
public final class JsVirtualMachine {

    /* renamed from: a */
    private final Context f45815a;

    /* renamed from: b */
    private final IX5JsVirtualMachine f45816b;

    /* renamed from: c */
    private final HashSet<WeakReference<C13119a>> f45817c;

    /* renamed from: com.tencent.smtt.sdk.JsVirtualMachine$a */
    /* loaded from: classes5.dex */
    private static class C13119a implements IX5JsContext {

        /* renamed from: a */
        private WebView f45818a;

        public C13119a(Context context) {
            this.f45818a = new WebView(context);
            this.f45818a.getSettings().setJavaScriptEnabled(true);
        }

        /* renamed from: a */
        public void m27249a() {
            WebView webView = this.f45818a;
            if (webView != null) {
                webView.onPause();
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void addJavascriptInterface(Object obj, String str) {
            WebView webView = this.f45818a;
            if (webView != null) {
                webView.addJavascriptInterface(obj, str);
                this.f45818a.loadUrl("about:blank");
            }
        }

        /* renamed from: b */
        public void m27248b() {
            WebView webView = this.f45818a;
            if (webView != null) {
                webView.onResume();
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void destroy() {
            WebView webView = this.f45818a;
            if (webView != null) {
                webView.clearHistory();
                this.f45818a.clearCache(true);
                this.f45818a.loadUrl("about:blank");
                this.f45818a.freeMemory();
                this.f45818a.pauseTimers();
                this.f45818a.destroy();
                this.f45818a = null;
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void evaluateJavascript(String str, final ValueCallback<String> valueCallback, URL url) {
            WebView webView = this.f45818a;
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
            WebView webView = this.f45818a;
            if (webView == null) {
                return null;
            }
            webView.evaluateJavascript(str, null);
            return null;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void evaluateScriptAsync(String str, final ValueCallback<IX5JsValue> valueCallback, URL url) {
            WebView webView = this.f45818a;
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
            WebView webView = this.f45818a;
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
        this.f45817c = new HashSet<>();
        this.f45815a = context;
        this.f45816b = X5JsCore.m27086a(context, looper);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public IX5JsContext m27250a() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f45816b;
        if (iX5JsVirtualMachine != null) {
            return iX5JsVirtualMachine.createJsContext();
        }
        C13119a aVar = new C13119a(this.f45815a);
        this.f45817c.add(new WeakReference<>(aVar));
        return aVar;
    }

    public void destroy() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f45816b;
        if (iX5JsVirtualMachine != null) {
            iX5JsVirtualMachine.destroy();
            return;
        }
        Iterator<WeakReference<C13119a>> it2 = this.f45817c.iterator();
        while (it2.hasNext()) {
            WeakReference<C13119a> next = it2.next();
            if (next.get() != null) {
                next.get().destroy();
            }
        }
    }

    public Looper getLooper() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f45816b;
        return iX5JsVirtualMachine != null ? iX5JsVirtualMachine.getLooper() : Looper.myLooper();
    }

    public boolean isFallback() {
        return this.f45816b == null;
    }

    public void onPause() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f45816b;
        if (iX5JsVirtualMachine != null) {
            iX5JsVirtualMachine.onPause();
            return;
        }
        Iterator<WeakReference<C13119a>> it2 = this.f45817c.iterator();
        while (it2.hasNext()) {
            WeakReference<C13119a> next = it2.next();
            if (next.get() != null) {
                next.get().m27249a();
            }
        }
    }

    public void onResume() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f45816b;
        if (iX5JsVirtualMachine != null) {
            iX5JsVirtualMachine.onResume();
            return;
        }
        Iterator<WeakReference<C13119a>> it2 = this.f45817c.iterator();
        while (it2.hasNext()) {
            WeakReference<C13119a> next = it2.next();
            if (next.get() != null) {
                next.get().m27248b();
            }
        }
    }
}
