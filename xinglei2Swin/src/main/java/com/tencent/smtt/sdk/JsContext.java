package com.tencent.smtt.sdk;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsContext;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsError;
import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.net.URL;

public final class JsContext {
    private final JsVirtualMachine a;
    private final IX5JsContext b;
    private ExceptionHandler c;
    private String d;

    public interface ExceptionHandler {
        void handleException(JsContext jsContext, JsError jsError);
    }

    public JsContext(Context context) {
        this(new JsVirtualMachine(context));
    }

    public JsContext(com.tencent.smtt.sdk.JsVirtualMachine r2) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r1 = this;
        r1.<init>();
        if (r2 == 0) goto L_0x0015;
    L_0x0005:
        r1.a = r2;
        r2 = r1.a;
        r2 = r2.a();
        r1.b = r2;
        r2 = r1.b;	 Catch:{ AbstractMethodError -> 0x0014 }
        r2.setPerContextData(r1);	 Catch:{ AbstractMethodError -> 0x0014 }
    L_0x0014:
        return;
    L_0x0015:
        r2 = new java.lang.IllegalArgumentException;
        r0 = "The virtualMachine value can not be null";
        r2.<init>(r0);
        throw r2;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.smtt.sdk.JsContext.<init>(com.tencent.smtt.sdk.JsVirtualMachine):void");
    }

    public static JsContext current() {
        return (JsContext) X5JsCore.a();
    }

    public void addJavascriptInterface(Object obj, String str) {
        this.b.addJavascriptInterface(obj, str);
    }

    public void destroy() {
        this.b.destroy();
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback) {
        evaluateJavascript(str, valueCallback, null);
    }

    public void evaluateJavascript(String str, ValueCallback<String> valueCallback, URL url) {
        this.b.evaluateJavascript(str, valueCallback, url);
    }

    public JsValue evaluateScript(String str) {
        return evaluateScript(str, null);
    }

    public JsValue evaluateScript(String str, URL url) {
        IX5JsValue evaluateScript = this.b.evaluateScript(str, url);
        return evaluateScript == null ? null : new JsValue(this, evaluateScript);
    }

    public void evaluateScriptAsync(String str, final ValueCallback<JsValue> valueCallback, URL url) {
        this.b.evaluateScriptAsync(str, valueCallback == null ? null : new ValueCallback<IX5JsValue>(this) {
            final /* synthetic */ JsContext b;

            public void a(IX5JsValue iX5JsValue) {
                valueCallback.onReceiveValue(iX5JsValue == null ? null : new JsValue(this.b, iX5JsValue));
            }

            public /* synthetic */ void onReceiveValue(Object obj) {
                a((IX5JsValue) obj);
            }
        }, url);
    }

    public ExceptionHandler exceptionHandler() {
        return this.c;
    }

    public byte[] getNativeBuffer(int i) {
        return this.b.getNativeBuffer(i);
    }

    public int getNativeBufferId() {
        return this.b.getNativeBufferId();
    }

    public String name() {
        return this.d;
    }

    public void removeJavascriptInterface(String str) {
        this.b.removeJavascriptInterface(str);
    }

    public void setExceptionHandler(ExceptionHandler exceptionHandler) {
        IX5JsContext iX5JsContext;
        ValueCallback valueCallback;
        this.c = exceptionHandler;
        if (exceptionHandler == null) {
            iX5JsContext = this.b;
            valueCallback = null;
        } else {
            iX5JsContext = this.b;
            valueCallback = new ValueCallback<IX5JsError>(this) {
                final /* synthetic */ JsContext a;

                {
                    this.a = r1;
                }

                public void a(IX5JsError iX5JsError) {
                    this.a.c.handleException(this.a, new JsError(iX5JsError));
                }

                public /* synthetic */ void onReceiveValue(Object obj) {
                    a((IX5JsError) obj);
                }
            };
        }
        iX5JsContext.setExceptionHandler(valueCallback);
    }

    public void setName(String str) {
        this.d = str;
        this.b.setName(str);
    }

    public int setNativeBuffer(int i, byte[] bArr) {
        return this.b.setNativeBuffer(i, bArr);
    }

    public void stealValueFromOtherCtx(String str, JsContext jsContext, String str2) {
        this.b.stealValueFromOtherCtx(str, jsContext.b, str2);
    }

    public JsVirtualMachine virtualMachine() {
        return this.a;
    }
}
