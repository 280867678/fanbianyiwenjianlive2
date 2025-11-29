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

public final class JsVirtualMachine {

    /* renamed from: a */
    private final Context f2108a;

    /* renamed from: b */
    private final IX5JsVirtualMachine f2109b;

    /* renamed from: c */
    private final HashSet<WeakReference<C4580a>> f2110c;

    /* access modifiers changed from: private */
    /* renamed from: com.tencent.smtt.sdk.JsVirtualMachine$a */
    public static class C4580a implements IX5JsContext {

        /* renamed from: a */
        private WebView f2111a;

        public C4580a(Context context) {
            this.f2111a = new WebView(context);
            this.f2111a.getSettings().setJavaScriptEnabled(true);
        }

        /* renamed from: a */
        public void mo51650a() {
            WebView webView = this.f2111a;
            if (webView != null) {
                webView.onPause();
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void addJavascriptInterface(Object obj, String str) {
            WebView webView = this.f2111a;
            if (webView != null) {
                webView.addJavascriptInterface(obj, str);
                this.f2111a.loadUrl("about:blank");
            }
        }

        /* renamed from: b */
        public void mo51651b() {
            WebView webView = this.f2111a;
            if (webView != null) {
                webView.onResume();
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void destroy() {
            WebView webView = this.f2111a;
            if (webView != null) {
                webView.clearHistory();
                this.f2111a.clearCache(true);
                this.f2111a.loadUrl("about:blank");
                this.f2111a.freeMemory();
                this.f2111a.pauseTimers();
                this.f2111a.destroy();
                this.f2111a = null;
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void evaluateJavascript(String str, final ValueCallback<String> valueCallback, URL url) {
            WebView webView = this.f2111a;
            if (webView != null) {
                webView.evaluateJavascript(str, valueCallback == null ? null : new ValueCallback<String>() {
                    /* class com.tencent.smtt.sdk.JsVirtualMachine.C4580a.C45811 */

                    /* renamed from: a */
                    public void onReceiveValue(String str) {
                        valueCallback.onReceiveValue(str);
                    }
                });
            }
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public IX5JsValue evaluateScript(String str, URL url) {
            WebView webView = this.f2111a;
            if (webView == null) {
                return null;
            }
            webView.evaluateJavascript(str, null);
            return null;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext
        public void evaluateScriptAsync(String str, final ValueCallback<IX5JsValue> valueCallback, URL url) {
            WebView webView = this.f2111a;
            if (webView != null) {
                webView.evaluateJavascript(str, valueCallback == null ? null : new ValueCallback<String>() {
                    /* class com.tencent.smtt.sdk.JsVirtualMachine.C4580a.C45822 */

                    /* renamed from: a */
                    public void onReceiveValue(String str) {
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
            WebView webView = this.f2111a;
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
        this.f2110c = new HashSet<>();
        this.f2108a = context;
        this.f2109b = X5JsCore.m2478a(context, looper);
    }

    /* access modifiers changed from: protected */
    /* renamed from: a */
    public IX5JsContext mo51644a() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f2109b;
        if (iX5JsVirtualMachine != null) {
            return iX5JsVirtualMachine.createJsContext();
        }
        C4580a aVar = new C4580a(this.f2108a);
        this.f2110c.add(new WeakReference<>(aVar));
        return aVar;
    }

    public void destroy() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f2109b;
        if (iX5JsVirtualMachine != null) {
            iX5JsVirtualMachine.destroy();
            return;
        }
        Iterator<WeakReference<C4580a>> it = this.f2110c.iterator();
        while (it.hasNext()) {
            WeakReference<C4580a> next = it.next();
            if (next.get() != null) {
                next.get().destroy();
            }
        }
    }

    public Looper getLooper() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f2109b;
        return iX5JsVirtualMachine != null ? iX5JsVirtualMachine.getLooper() : Looper.myLooper();
    }

    public boolean isFallback() {
        return this.f2109b == null;
    }

    public void onPause() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f2109b;
        if (iX5JsVirtualMachine != null) {
            iX5JsVirtualMachine.onPause();
            return;
        }
        Iterator<WeakReference<C4580a>> it = this.f2110c.iterator();
        while (it.hasNext()) {
            WeakReference<C4580a> next = it.next();
            if (next.get() != null) {
                next.get().mo51650a();
            }
        }
    }

    public void onResume() {
        IX5JsVirtualMachine iX5JsVirtualMachine = this.f2109b;
        if (iX5JsVirtualMachine != null) {
            iX5JsVirtualMachine.onResume();
            return;
        }
        Iterator<WeakReference<C4580a>> it = this.f2110c.iterator();
        while (it.hasNext()) {
            WeakReference<C4580a> next = it.next();
            if (next.get() != null) {
                next.get().mo51651b();
            }
        }
    }
}
