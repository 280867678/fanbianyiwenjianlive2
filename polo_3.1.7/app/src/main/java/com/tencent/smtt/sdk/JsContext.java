package com.tencent.smtt.sdk;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.net.URL;

/* loaded from: classes2.dex */
public final class JsContext {

    /* renamed from: a  reason: collision with root package name */
    public final JsVirtualMachine f6735a;

    /* renamed from: b  reason: collision with root package name */
    public final IX5JsContext f6736b;

    /* renamed from: c  reason: collision with root package name */
    public ExceptionHandler f6737c;

    /* renamed from: d  reason: collision with root package name */
    public String f6738d;

    /* loaded from: classes2.dex */
    public interface ExceptionHandler {
        void handleException(JsContext jsContext, JsError jsError);
    }

    public JsContext(Context context) {
        this(new JsVirtualMachine(context));
    }

    public JsContext(JsVirtualMachine jsVirtualMachine) {
        if (jsVirtualMachine != null) {
            this.f6735a = jsVirtualMachine;
            this.f6736b = this.f6735a.a();
            try {
                this.f6736b.setPerContextData(this);
            } catch (AbstractMethodError unused) {
            }
        } else {
            throw new IllegalArgumentException("The virtualMachine value can not be null");
        }
    }

    public static JsContext current() {
        return (JsContext) X5JsCore.a();
    }

    public void addJavascriptInterface(Object obj, String str) {
        this.f6736b.addJavascriptInterface(obj, str);
    }

    public void destroy() {
        this.f6736b.destroy();
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        evaluateJavascript(str, valueCallback, null);
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback, URL url) {
        this.f6736b.evaluateJavascript(str, valueCallback, url);
    }

    public JsValue evaluateScript(String str) {
        return evaluateScript(str, null);
    }

    public JsValue evaluateScript(String str, URL url) {
        IX5JsValue evaluateScript = this.f6736b.evaluateScript(str, url);
        if (evaluateScript == null) {
            return null;
        }
        return new JsValue(this, evaluateScript);
    }

    public void evaluateScriptAsync(String str, final ValueCallback<JsValue> valueCallback, URL url) {
        this.f6736b.evaluateScriptAsync(str, valueCallback == null ? null : new ValueCallback<IX5JsValue>() { // from class: com.tencent.smtt.sdk.JsContext.1
            /* renamed from: a */
            public void onReceiveValue(IX5JsValue iX5JsValue) {
                valueCallback.onReceiveValue(iX5JsValue == null ? null : new JsValue(JsContext.this, iX5JsValue));
            }
        }, url);
    }

    public ExceptionHandler exceptionHandler() {
        return this.f6737c;
    }

    public byte[] getNativeBuffer(int i2) {
        return this.f6736b.getNativeBuffer(i2);
    }

    public int getNativeBufferId() {
        return this.f6736b.getNativeBufferId();
    }

    public String name() {
        return this.f6738d;
    }

    public void removeJavascriptInterface(String str) {
        this.f6736b.removeJavascriptInterface(str);
    }

    public void setExceptionHandler(ExceptionHandler exceptionHandler) {
        IX5JsContext iX5JsContext;
        ValueCallback<IX5JsError> valueCallback;
        this.f6737c = exceptionHandler;
        if (exceptionHandler == null) {
            iX5JsContext = this.f6736b;
            valueCallback = null;
        } else {
            iX5JsContext = this.f6736b;
            valueCallback = new ValueCallback<IX5JsError>() { // from class: com.tencent.smtt.sdk.JsContext.2
                /* renamed from: a */
                public void onReceiveValue(IX5JsError iX5JsError) {
                    JsContext.this.f6737c.handleException(JsContext.this, new JsError(iX5JsError));
                }
            };
        }
        iX5JsContext.setExceptionHandler(valueCallback);
    }

    public void setName(String str) {
        this.f6738d = str;
        this.f6736b.setName(str);
    }

    public int setNativeBuffer(int i2, byte[] bArr) {
        return this.f6736b.setNativeBuffer(i2, bArr);
    }

    public void stealValueFromOtherCtx(String str, JsContext jsContext, String str2) {
        this.f6736b.stealValueFromOtherCtx(str, jsContext.f6736b, str2);
    }

    public JsVirtualMachine virtualMachine() {
        return this.f6735a;
    }
}
