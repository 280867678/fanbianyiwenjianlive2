package com.tencent.smtt.sdk;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.net.URL;

/* loaded from: classes9.dex */
public final class JsContext {

    /* renamed from: a */
    private final JsVirtualMachine f3348a;

    /* renamed from: b */
    private final IX5JsContext f3349b;

    /* renamed from: c */
    private ExceptionHandler f3350c;

    /* renamed from: d */
    private String f3351d;

    /* loaded from: classes9.dex */
    public interface ExceptionHandler {
        void handleException(JsContext jsContext, JsError jsError);
    }

    public JsContext(Context context) {
        this(new JsVirtualMachine(context));
    }

    public JsContext(JsVirtualMachine jsVirtualMachine) {
        if (jsVirtualMachine != null) {
            this.f3348a = jsVirtualMachine;
            this.f3349b = this.f3348a.m1049a();
            try {
                this.f3349b.setPerContextData(this);
            } catch (AbstractMethodError unused) {
            }
        } else {
            throw new IllegalArgumentException("The virtualMachine value can not be null");
        }
    }

    public static JsContext current() {
        return (JsContext) X5JsCore.m886a();
    }

    public void addJavascriptInterface(Object obj, String str) {
        this.f3349b.addJavascriptInterface(obj, str);
    }

    public void destroy() {
        this.f3349b.destroy();
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        evaluateJavascript(str, valueCallback, null);
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback, URL url) {
        this.f3349b.evaluateJavascript(str, valueCallback, url);
    }

    public JsValue evaluateScript(String str) {
        return evaluateScript(str, null);
    }

    public JsValue evaluateScript(String str, URL url) {
        IX5JsValue evaluateScript = this.f3349b.evaluateScript(str, url);
        if (evaluateScript == null) {
            return null;
        }
        return new JsValue(this, evaluateScript);
    }

    public void evaluateScriptAsync(String str, final ValueCallback<JsValue> valueCallback, URL url) {
        this.f3349b.evaluateScriptAsync(str, valueCallback == null ? null : new ValueCallback<IX5JsValue>() { // from class: com.tencent.smtt.sdk.JsContext.1
            /* renamed from: a */
            public void onReceiveValue(IX5JsValue iX5JsValue) {
                valueCallback.onReceiveValue(iX5JsValue == null ? null : new JsValue(JsContext.this, iX5JsValue));
            }
        }, url);
    }

    public ExceptionHandler exceptionHandler() {
        return this.f3350c;
    }

    public byte[] getNativeBuffer(int i) {
        return this.f3349b.getNativeBuffer(i);
    }

    public int getNativeBufferId() {
        return this.f3349b.getNativeBufferId();
    }

    public String name() {
        return this.f3351d;
    }

    public void removeJavascriptInterface(String str) {
        this.f3349b.removeJavascriptInterface(str);
    }

    public void setExceptionHandler(ExceptionHandler exceptionHandler) {
        IX5JsContext iX5JsContext;
        ValueCallback<IX5JsError> valueCallback;
        this.f3350c = exceptionHandler;
        if (exceptionHandler == null) {
            iX5JsContext = this.f3349b;
            valueCallback = null;
        } else {
            iX5JsContext = this.f3349b;
            valueCallback = new ValueCallback<IX5JsError>() { // from class: com.tencent.smtt.sdk.JsContext.2
                /* renamed from: a */
                public void onReceiveValue(IX5JsError iX5JsError) {
                    JsContext.this.f3350c.handleException(JsContext.this, new JsError(iX5JsError));
                }
            };
        }
        iX5JsContext.setExceptionHandler(valueCallback);
    }

    public void setName(String str) {
        this.f3351d = str;
        this.f3349b.setName(str);
    }

    public int setNativeBuffer(int i, byte[] bArr) {
        return this.f3349b.setNativeBuffer(i, bArr);
    }

    public void stealValueFromOtherCtx(String str, JsContext jsContext, String str2) {
        this.f3349b.stealValueFromOtherCtx(str, jsContext.f3349b, str2);
    }

    public JsVirtualMachine virtualMachine() {
        return this.f3348a;
    }
}
