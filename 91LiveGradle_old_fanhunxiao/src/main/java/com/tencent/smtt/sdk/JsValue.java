package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.nio.ByteBuffer;

public class JsValue {

    /* renamed from: a */
    private final JsContext f2106a;

    /* renamed from: b */
    private final IX5JsValue f2107b;

    /* renamed from: com.tencent.smtt.sdk.JsValue$a */
    private static class C4579a implements IX5JsValue.JsValueFactory {
        private C4579a() {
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
            return ((JsValue) obj).f2107b;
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

    protected JsValue(JsContext jsContext, IX5JsValue iX5JsValue) {
        this.f2106a = jsContext;
        this.f2107b = iX5JsValue;
    }

    /* renamed from: a */
    protected static IX5JsValue.JsValueFactory m2308a() {
        return new C4579a();
    }

    /* renamed from: a */
    private JsValue m2310a(IX5JsValue iX5JsValue) {
        if (iX5JsValue == null) {
            return null;
        }
        return new JsValue(this.f2106a, iX5JsValue);
    }

    public JsValue call(Object... objArr) {
        return m2310a(this.f2107b.call(objArr));
    }

    public JsValue construct(Object... objArr) {
        return m2310a(this.f2107b.construct(objArr));
    }

    public JsContext context() {
        return this.f2106a;
    }

    public boolean isArray() {
        return this.f2107b.isArray();
    }

    public boolean isArrayBufferOrArrayBufferView() {
        return this.f2107b.isArrayBufferOrArrayBufferView();
    }

    public boolean isBoolean() {
        return this.f2107b.isBoolean();
    }

    public boolean isFunction() {
        return this.f2107b.isFunction();
    }

    public boolean isInteger() {
        return this.f2107b.isInteger();
    }

    public boolean isJavascriptInterface() {
        return this.f2107b.isJavascriptInterface();
    }

    public boolean isNull() {
        return this.f2107b.isNull();
    }

    public boolean isNumber() {
        return this.f2107b.isNumber();
    }

    public boolean isObject() {
        return this.f2107b.isObject();
    }

    public boolean isPromise() {
        return this.f2107b.isPromise();
    }

    public boolean isString() {
        return this.f2107b.isString();
    }

    public boolean isUndefined() {
        return this.f2107b.isUndefined();
    }

    public void reject(Object obj) {
        this.f2107b.resolveOrReject(obj, false);
    }

    public void resolve(Object obj) {
        this.f2107b.resolveOrReject(obj, true);
    }

    public boolean toBoolean() {
        return this.f2107b.toBoolean();
    }

    public ByteBuffer toByteBuffer() {
        return this.f2107b.toByteBuffer();
    }

    public int toInteger() {
        return this.f2107b.toInteger();
    }

    public Object toJavascriptInterface() {
        return this.f2107b.toJavascriptInterface();
    }

    public Number toNumber() {
        return this.f2107b.toNumber();
    }

    public <T> T toObject(Class<T> cls) {
        return (T) this.f2107b.toObject(cls);
    }

    public String toString() {
        return this.f2107b.toString();
    }
}
