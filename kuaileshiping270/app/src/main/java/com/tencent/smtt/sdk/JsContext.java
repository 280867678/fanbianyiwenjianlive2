package com.tencent.smtt.sdk;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.net.URL;

/* loaded from: classes4.dex */
public final class JsContext {

    /* renamed from: a */
    public final JsVirtualMachine f1303a;

    /* renamed from: b */
    public final IX5JsContext f1304b;

    /* renamed from: c */
    public ExceptionHandler f1305c;

    /* renamed from: d */
    public String f1306d;

    /* loaded from: classes4.dex */
    public interface ExceptionHandler {
        void handleException(JsContext jsContext, JsError jsError);
    }

    public JsContext(Context context) {
        this(new JsVirtualMachine(context));
    }

    public JsContext(JsVirtualMachine jsVirtualMachine) {
        if (jsVirtualMachine != null) {
            this.f1303a = jsVirtualMachine;
            IX5JsContext a = jsVirtualMachine.m903a();
            this.f1304b = a;
            try {
                a.setPerContextData(this);
            } catch (AbstractMethodError unused) {
            }
        } else {
            throw new IllegalArgumentException("The virtualMachine value can not be null");
        }
    }

    public static JsContext current() {
        return (JsContext) X5JsCore.m725a();
    }

    public void addJavascriptInterface(Object obj, String str) {
        this.f1304b.addJavascriptInterface(obj, str);
    }

    public void destroy() {
        this.f1304b.destroy();
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        evaluateJavascript(str, valueCallback, null);
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback, URL url) {
        this.f1304b.evaluateJavascript(str, valueCallback, url);
    }

    public JsValue evaluateScript(String str) {
        return evaluateScript(str, null);
    }

    public JsValue evaluateScript(String str, URL url) {
        IX5JsValue evaluateScript = this.f1304b.evaluateScript(str, url);
        if (evaluateScript == null) {
            return null;
        }
        return new JsValue(this, evaluateScript);
    }

    public void evaluateScriptAsync(String str, final ValueCallback<JsValue> valueCallback, URL url) {
        this.f1304b.evaluateScriptAsync(str, valueCallback == null ? null : new ValueCallback<IX5JsValue>() { // from class: com.tencent.smtt.sdk.JsContext.1
            /* renamed from: a */
            public void onReceiveValue(IX5JsValue iX5JsValue) {
                valueCallback.onReceiveValue(iX5JsValue == null ? null : new JsValue(JsContext.this, iX5JsValue));
            }
        }, url);
    }

    public ExceptionHandler exceptionHandler() {
        return this.f1305c;
    }

    public byte[] getNativeBuffer(int i) {
        return this.f1304b.getNativeBuffer(i);
    }

    public int getNativeBufferId() {
        return this.f1304b.getNativeBufferId();
    }

    public String name() {
        return this.f1306d;
    }

    public void removeJavascriptInterface(String str) {
        this.f1304b.removeJavascriptInterface(str);
    }

    public void setExceptionHandler(ExceptionHandler exceptionHandler) {
        IX5JsContext iX5JsContext;
        ValueCallback<IX5JsError> valueCallback;
        this.f1305c = exceptionHandler;
        if (exceptionHandler == null) {
            iX5JsContext = this.f1304b;
            valueCallback = null;
        } else {
            iX5JsContext = this.f1304b;
            valueCallback = new ValueCallback<IX5JsError>() { // from class: com.tencent.smtt.sdk.JsContext.2
                /* renamed from: a */
                public void onReceiveValue(IX5JsError iX5JsError) {
                    JsContext.this.f1305c.handleException(JsContext.this, new JsError(iX5JsError));
                }
            };
        }
        iX5JsContext.setExceptionHandler(valueCallback);
    }

    public void setName(String str) {
        this.f1306d = str;
        this.f1304b.setName(str);
    }

    public int setNativeBuffer(int i, byte[] bArr) {
        return this.f1304b.setNativeBuffer(i, bArr);
    }

    public void stealValueFromOtherCtx(String str, JsContext jsContext, String str2) {
        this.f1304b.stealValueFromOtherCtx(str, jsContext.f1304b, str2);
    }

    public JsVirtualMachine virtualMachine() {
        return this.f1303a;
    }
}
