package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.nio.ByteBuffer;

/* loaded from: classes9.dex */
public class JsValue {

    /* renamed from: a */
    private final JsContext f3356a;

    /* renamed from: b */
    private final IX5JsValue f3357b;

    /* renamed from: com.tencent.smtt.sdk.JsValue$a */
    /* loaded from: classes9.dex */
    private static class C8480a implements IX5JsValue.JsValueFactory {
        private C8480a() {
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue.JsValueFactory
        public String getJsValueClassName() {
            return JsValue.class.getName();
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue.JsValueFactory
        public IX5JsValue unwrap(Object obj) {
            if (obj == null || !(obj instanceof JsValue)) {
                return null;
            }
            return ((JsValue) obj).f3357b;
        }

        @Override // com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue.JsValueFactory
        public Object wrap(IX5JsValue iX5JsValue) {
            JsContext current;
            if (iX5JsValue == null || (current = JsContext.current()) == null) {
                return null;
            }
            return new JsValue(current, iX5JsValue);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public JsValue(JsContext jsContext, IX5JsValue iX5JsValue) {
        this.f3356a = jsContext;
        this.f3357b = iX5JsValue;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static IX5JsValue.JsValueFactory m1052a() {
        return new C8480a();
    }

    /* renamed from: a */
    private JsValue m1051a(IX5JsValue iX5JsValue) {
        if (iX5JsValue == null) {
            return null;
        }
        return new JsValue(this.f3356a, iX5JsValue);
    }

    public JsValue call(Object... objArr) {
        return m1051a(this.f3357b.call(objArr));
    }

    public JsValue construct(Object... objArr) {
        return m1051a(this.f3357b.construct(objArr));
    }

    public JsContext context() {
        return this.f3356a;
    }

    public boolean isArray() {
        return this.f3357b.isArray();
    }

    public boolean isArrayBufferOrArrayBufferView() {
        return this.f3357b.isArrayBufferOrArrayBufferView();
    }

    public boolean isBoolean() {
        return this.f3357b.isBoolean();
    }

    public boolean isFunction() {
        return this.f3357b.isFunction();
    }

    public boolean isInteger() {
        return this.f3357b.isInteger();
    }

    public boolean isJavascriptInterface() {
        return this.f3357b.isJavascriptInterface();
    }

    public boolean isNull() {
        return this.f3357b.isNull();
    }

    public boolean isNumber() {
        return this.f3357b.isNumber();
    }

    public boolean isObject() {
        return this.f3357b.isObject();
    }

    public boolean isPromise() {
        return this.f3357b.isPromise();
    }

    public boolean isString() {
        return this.f3357b.isString();
    }

    public boolean isUndefined() {
        return this.f3357b.isUndefined();
    }

    public void reject(Object obj) {
        this.f3357b.resolveOrReject(obj, false);
    }

    public void resolve(Object obj) {
        this.f3357b.resolveOrReject(obj, true);
    }

    public boolean toBoolean() {
        return this.f3357b.toBoolean();
    }

    public ByteBuffer toByteBuffer() {
        return this.f3357b.toByteBuffer();
    }

    public int toInteger() {
        return this.f3357b.toInteger();
    }

    public Object toJavascriptInterface() {
        return this.f3357b.toJavascriptInterface();
    }

    public Number toNumber() {
        return this.f3357b.toNumber();
    }

    public <T> T toObject(Class<T> cls) {
        return (T) this.f3357b.toObject(cls);
    }

    public String toString() {
        return this.f3357b.toString();
    }
}
