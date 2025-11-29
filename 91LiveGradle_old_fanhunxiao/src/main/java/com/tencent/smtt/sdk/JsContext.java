package com.tencent.smtt.sdk;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.net.URL;

public final class JsContext {

    /* renamed from: a */
    private final JsVirtualMachine f2098a;

    /* renamed from: b */
    private final IX5JsContext f2099b;

    /* renamed from: c */
    private ExceptionHandler f2100c;

    /* renamed from: d */
    private String f2101d;

    public interface ExceptionHandler {
        void handleException(JsContext jsContext, JsError jsError);
    }

    public JsContext(Context context) {
        this(new JsVirtualMachine(context));
    }

    public JsContext(JsVirtualMachine jsVirtualMachine) {
        if (jsVirtualMachine != null) {
            this.f2098a = jsVirtualMachine;
            this.f2099b = this.f2098a.mo51644a();
            try {
                this.f2099b.setPerContextData(this);
            } catch (AbstractMethodError unused) {
            }
        } else {
            throw new IllegalArgumentException("The virtualMachine value can not be null");
        }
    }

    public static JsContext current() {
        return (JsContext) X5JsCore.m2479a();
    }

    public void addJavascriptInterface(Object obj, String str) {
        this.f2099b.addJavascriptInterface(obj, str);
    }

    public void destroy() {
        this.f2099b.destroy();
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        evaluateJavascript(str, valueCallback, null);
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback, URL url) {
        this.f2099b.evaluateJavascript(str, valueCallback, url);
    }

    public JsValue evaluateScript(String str) {
        return evaluateScript(str, null);
    }

    public JsValue evaluateScript(String str, URL url) {
        IX5JsValue evaluateScript = this.f2099b.evaluateScript(str, url);
        if (evaluateScript == null) {
            return null;
        }
        return new JsValue(this, evaluateScript);
    }

    public void evaluateScriptAsync(String str, final ValueCallback<JsValue> valueCallback, URL url) {
        this.f2099b.evaluateScriptAsync(str, valueCallback == null ? null : new ValueCallback<IX5JsValue>() {
            /* class com.tencent.smtt.sdk.JsContext.C45761 */

            /* renamed from: a */
            public void onReceiveValue(IX5JsValue iX5JsValue) {
                valueCallback.onReceiveValue(iX5JsValue == null ? null : new JsValue(JsContext.this, iX5JsValue));
            }
        }, url);
    }

    public ExceptionHandler exceptionHandler() {
        return this.f2100c;
    }

    public byte[] getNativeBuffer(int i) {
        return this.f2099b.getNativeBuffer(i);
    }

    public int getNativeBufferId() {
        return this.f2099b.getNativeBufferId();
    }

    public String name() {
        return this.f2101d;
    }

    public void removeJavascriptInterface(String str) {
        this.f2099b.removeJavascriptInterface(str);
    }

    public void setExceptionHandler(ExceptionHandler exceptionHandler) {
        IX5JsContext iX5JsContext;
        C45772 r0;
        this.f2100c = exceptionHandler;
        if (exceptionHandler == null) {
            iX5JsContext = this.f2099b;
            r0 = null;
        } else {
            iX5JsContext = this.f2099b;
            r0 = new ValueCallback<IX5JsError>() {
                /* class com.tencent.smtt.sdk.JsContext.C45772 */

                /* renamed from: a */
                public void onReceiveValue(IX5JsError iX5JsError) {
                    JsContext.this.f2100c.handleException(JsContext.this, new JsError(iX5JsError));
                }
            };
        }
        iX5JsContext.setExceptionHandler(r0);
    }

    public void setName(String str) {
        this.f2101d = str;
        this.f2099b.setName(str);
    }

    public int setNativeBuffer(int i, byte[] bArr) {
        return this.f2099b.setNativeBuffer(i, bArr);
    }

    public void stealValueFromOtherCtx(String str, JsContext jsContext, String str2) {
        this.f2099b.stealValueFromOtherCtx(str, jsContext.f2099b, str2);
    }

    public JsVirtualMachine virtualMachine() {
        return this.f2098a;
    }
}
