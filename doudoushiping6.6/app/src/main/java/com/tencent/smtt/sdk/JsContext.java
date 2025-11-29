package com.tencent.smtt.sdk;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.net.URL;

/* loaded from: classes5.dex */
public final class JsContext {

    /* renamed from: a */
    private final JsVirtualMachine f45805a;

    /* renamed from: b */
    private final IX5JsContext f45806b;

    /* renamed from: c */
    private ExceptionHandler f45807c;

    /* renamed from: d */
    private String f45808d;

    /* loaded from: classes5.dex */
    public interface ExceptionHandler {
        void handleException(JsContext jsContext, JsError jsError);
    }

    public JsContext(Context context) {
        this(new JsVirtualMachine(context));
    }

    public JsContext(JsVirtualMachine jsVirtualMachine) {
        if (jsVirtualMachine != null) {
            this.f45805a = jsVirtualMachine;
            this.f45806b = this.f45805a.m27250a();
            try {
                this.f45806b.setPerContextData(this);
            } catch (AbstractMethodError unused) {
            }
        } else {
            throw new IllegalArgumentException("The virtualMachine value can not be null");
        }
    }

    public static JsContext current() {
        return (JsContext) X5JsCore.m27087a();
    }

    public void addJavascriptInterface(Object obj, String str) {
        this.f45806b.addJavascriptInterface(obj, str);
    }

    public void destroy() {
        this.f45806b.destroy();
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        evaluateJavascript(str, valueCallback, null);
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback, URL url) {
        this.f45806b.evaluateJavascript(str, valueCallback, url);
    }

    public JsValue evaluateScript(String str) {
        return evaluateScript(str, null);
    }

    public JsValue evaluateScript(String str, URL url) {
        IX5JsValue evaluateScript = this.f45806b.evaluateScript(str, url);
        if (evaluateScript == null) {
            return null;
        }
        return new JsValue(this, evaluateScript);
    }

    public void evaluateScriptAsync(String str, final ValueCallback<JsValue> valueCallback, URL url) {
        this.f45806b.evaluateScriptAsync(str, valueCallback == null ? null : new ValueCallback<IX5JsValue>() { // from class: com.tencent.smtt.sdk.JsContext.1
            /* renamed from: a */
            public void onReceiveValue(IX5JsValue iX5JsValue) {
                valueCallback.onReceiveValue(iX5JsValue == null ? null : new JsValue(JsContext.this, iX5JsValue));
            }
        }, url);
    }

    public ExceptionHandler exceptionHandler() {
        return this.f45807c;
    }

    public byte[] getNativeBuffer(int i) {
        return this.f45806b.getNativeBuffer(i);
    }

    public int getNativeBufferId() {
        return this.f45806b.getNativeBufferId();
    }

    public String name() {
        return this.f45808d;
    }

    public void removeJavascriptInterface(String str) {
        this.f45806b.removeJavascriptInterface(str);
    }

    public void setExceptionHandler(ExceptionHandler exceptionHandler) {
        IX5JsContext iX5JsContext;
        ValueCallback<IX5JsError> valueCallback;
        this.f45807c = exceptionHandler;
        if (exceptionHandler == null) {
            iX5JsContext = this.f45806b;
            valueCallback = null;
        } else {
            iX5JsContext = this.f45806b;
            valueCallback = new ValueCallback<IX5JsError>() { // from class: com.tencent.smtt.sdk.JsContext.2
                /* renamed from: a */
                public void onReceiveValue(IX5JsError iX5JsError) {
                    JsContext.this.f45807c.handleException(JsContext.this, new JsError(iX5JsError));
                }
            };
        }
        iX5JsContext.setExceptionHandler(valueCallback);
    }

    public void setName(String str) {
        this.f45808d = str;
        this.f45806b.setName(str);
    }

    public int setNativeBuffer(int i, byte[] bArr) {
        return this.f45806b.setNativeBuffer(i, bArr);
    }

    public void stealValueFromOtherCtx(String str, JsContext jsContext, String str2) {
        this.f45806b.stealValueFromOtherCtx(str, jsContext.f45806b, str2);
    }

    public JsVirtualMachine virtualMachine() {
        return this.f45805a;
    }
}
