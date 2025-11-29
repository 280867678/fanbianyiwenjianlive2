package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.nio.ByteBuffer;

/* loaded from: classes5.dex */
public class JsValue {

    /* renamed from: a */
    private final JsContext f45813a;

    /* renamed from: b */
    private final IX5JsValue f45814b;

    /* renamed from: com.tencent.smtt.sdk.JsValue$a */
    /* loaded from: classes5.dex */
    private static class C13118a implements IX5JsValue.JsValueFactory {
        private C13118a() {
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
            return ((JsValue) obj).f45814b;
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
        this.f45813a = jsContext;
        this.f45814b = iX5JsValue;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public static IX5JsValue.JsValueFactory m27253a() {
        return new C13118a();
    }

    /* renamed from: a */
    private JsValue m27252a(IX5JsValue iX5JsValue) {
        if (iX5JsValue == null) {
            return null;
        }
        return new JsValue(this.f45813a, iX5JsValue);
    }

    public JsValue call(Object... objArr) {
        return m27252a(this.f45814b.call(objArr));
    }

    public JsValue construct(Object... objArr) {
        return m27252a(this.f45814b.construct(objArr));
    }

    public JsContext context() {
        return this.f45813a;
    }

    public boolean isArray() {
        return this.f45814b.isArray();
    }

    public boolean isArrayBufferOrArrayBufferView() {
        return this.f45814b.isArrayBufferOrArrayBufferView();
    }

    public boolean isBoolean() {
        return this.f45814b.isBoolean();
    }

    public boolean isFunction() {
        return this.f45814b.isFunction();
    }

    public boolean isInteger() {
        return this.f45814b.isInteger();
    }

    public boolean isJavascriptInterface() {
        return this.f45814b.isJavascriptInterface();
    }

    public boolean isNull() {
        return this.f45814b.isNull();
    }

    public boolean isNumber() {
        return this.f45814b.isNumber();
    }

    public boolean isObject() {
        return this.f45814b.isObject();
    }

    public boolean isPromise() {
        return this.f45814b.isPromise();
    }

    public boolean isString() {
        return this.f45814b.isString();
    }

    public boolean isUndefined() {
        return this.f45814b.isUndefined();
    }

    public void reject(Object obj) {
        this.f45814b.resolveOrReject(obj, false);
    }

    public void resolve(Object obj) {
        this.f45814b.resolveOrReject(obj, true);
    }

    public boolean toBoolean() {
        return this.f45814b.toBoolean();
    }

    public ByteBuffer toByteBuffer() {
        return this.f45814b.toByteBuffer();
    }

    public int toInteger() {
        return this.f45814b.toInteger();
    }

    public Object toJavascriptInterface() {
        return this.f45814b.toJavascriptInterface();
    }

    public Number toNumber() {
        return this.f45814b.toNumber();
    }

    public <T> T toObject(Class<T> cls) {
        return (T) this.f45814b.toObject(cls);
    }

    public String toString() {
        return this.f45814b.toString();
    }
}
