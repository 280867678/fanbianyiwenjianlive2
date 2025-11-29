package com.tencent.smtt.sdk;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.net.URL;

/* loaded from: classes2.dex */
public final class JsContext {

    /* renamed from: a */
    public final JsVirtualMachine f10753a;

    /* renamed from: b */
    public final IX5JsContext f10754b;

    /* renamed from: c */
    public ExceptionHandler f10755c;

    /* renamed from: d */
    public String f10756d;

    /* loaded from: classes2.dex */
    public interface ExceptionHandler {
        void handleException(JsContext jsContext, JsError jsError);
    }

    public JsContext(Context context) {
        this(new JsVirtualMachine(context));
    }

    public JsContext(JsVirtualMachine jsVirtualMachine) {
        if (jsVirtualMachine != null) {
            this.f10753a = jsVirtualMachine;
            this.f10754b = this.f10753a.m11989a();
            try {
                this.f10754b.setPerContextData(this);
            } catch (AbstractMethodError unused) {
            }
        } else {
            throw new IllegalArgumentException("The virtualMachine value can not be null");
        }
    }

    public static JsContext current() {
        return (JsContext) X5JsCore.m11826a();
    }

    public void addJavascriptInterface(Object obj, String str) {
        this.f10754b.addJavascriptInterface(obj, str);
    }

    public void destroy() {
        this.f10754b.destroy();
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        evaluateJavascript(str, valueCallback, null);
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback, URL url) {
        this.f10754b.evaluateJavascript(str, valueCallback, url);
    }

    public JsValue evaluateScript(String str) {
        return evaluateScript(str, null);
    }

    public JsValue evaluateScript(String str, URL url) {
        IX5JsValue evaluateScript = this.f10754b.evaluateScript(str, url);
        if (evaluateScript == null) {
            return null;
        }
        return new JsValue(this, evaluateScript);
    }

    public void evaluateScriptAsync(String str, final ValueCallback<JsValue> valueCallback, URL url) {
        this.f10754b.evaluateScriptAsync(str, valueCallback == null ? null : new ValueCallback<IX5JsValue>() { // from class: com.tencent.smtt.sdk.JsContext.1
            /* renamed from: a */
            public void onReceiveValue(IX5JsValue iX5JsValue) {
                valueCallback.onReceiveValue(iX5JsValue == null ? null : new JsValue(JsContext.this, iX5JsValue));
            }
        }, url);
    }

    public ExceptionHandler exceptionHandler() {
        return this.f10755c;
    }

    public byte[] getNativeBuffer(int i) {
        return this.f10754b.getNativeBuffer(i);
    }

    public int getNativeBufferId() {
        return this.f10754b.getNativeBufferId();
    }

    public String name() {
        return this.f10756d;
    }

    public void removeJavascriptInterface(String str) {
        this.f10754b.removeJavascriptInterface(str);
    }

    public void setExceptionHandler(ExceptionHandler exceptionHandler) {
        IX5JsContext iX5JsContext;
        ValueCallback<IX5JsError> valueCallback;
        this.f10755c = exceptionHandler;
        if (exceptionHandler == null) {
            iX5JsContext = this.f10754b;
            valueCallback = null;
        } else {
            iX5JsContext = this.f10754b;
            valueCallback = new ValueCallback<IX5JsError>() { // from class: com.tencent.smtt.sdk.JsContext.2
                /* renamed from: a */
                public void onReceiveValue(IX5JsError iX5JsError) {
                    JsContext.this.f10755c.handleException(JsContext.this, new JsError(iX5JsError));
                }
            };
        }
        iX5JsContext.setExceptionHandler(valueCallback);
    }

    public void setName(String str) {
        this.f10756d = str;
        this.f10754b.setName(str);
    }

    public int setNativeBuffer(int i, byte[] bArr) {
        return this.f10754b.setNativeBuffer(i, bArr);
    }

    public void stealValueFromOtherCtx(String str, JsContext jsContext, String str2) {
        this.f10754b.stealValueFromOtherCtx(str, jsContext.f10754b, str2);
    }

    public JsVirtualMachine virtualMachine() {
        return this.f10753a;
    }
}
