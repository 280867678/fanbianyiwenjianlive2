package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.nio.ByteBuffer;

/* loaded from: classes4.dex */
public class JsValue {

    /* renamed from: a */
    public final JsContext f1311a;

    /* renamed from: b */
    public final IX5JsValue f1312b;

    /* renamed from: com.tencent.smtt.sdk.JsValue$a */
    /* loaded from: classes4.dex */
    public static class C2524a implements IX5JsValue.JsValueFactory {
        public C2524a() {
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
            return ((JsValue) obj).f1312b;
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

    public JsValue(JsContext jsContext, IX5JsValue iX5JsValue) {
        this.f1311a = jsContext;
        this.f1312b = iX5JsValue;
    }

    /* renamed from: a */
    public static IX5JsValue.JsValueFactory m906a() {
        return new C2524a();
    }

    /* renamed from: a */
    private JsValue m905a(IX5JsValue iX5JsValue) {
        if (iX5JsValue == null) {
            return null;
        }
        return new JsValue(this.f1311a, iX5JsValue);
    }

    public JsValue call(Object... objArr) {
        return m905a(this.f1312b.call(objArr));
    }

    public JsValue construct(Object... objArr) {
        return m905a(this.f1312b.construct(objArr));
    }

    public JsContext context() {
        return this.f1311a;
    }

    public boolean isArray() {
        return this.f1312b.isArray();
    }

    public boolean isArrayBufferOrArrayBufferView() {
        return this.f1312b.isArrayBufferOrArrayBufferView();
    }

    public boolean isBoolean() {
        return this.f1312b.isBoolean();
    }

    public boolean isFunction() {
        return this.f1312b.isFunction();
    }

    public boolean isInteger() {
        return this.f1312b.isInteger();
    }

    public boolean isJavascriptInterface() {
        return this.f1312b.isJavascriptInterface();
    }

    public boolean isNull() {
        return this.f1312b.isNull();
    }

    public boolean isNumber() {
        return this.f1312b.isNumber();
    }

    public boolean isObject() {
        return this.f1312b.isObject();
    }

    public boolean isPromise() {
        return this.f1312b.isPromise();
    }

    public boolean isString() {
        return this.f1312b.isString();
    }

    public boolean isUndefined() {
        return this.f1312b.isUndefined();
    }

    public void reject(Object obj) {
        this.f1312b.resolveOrReject(obj, false);
    }

    public void resolve(Object obj) {
        this.f1312b.resolveOrReject(obj, true);
    }

    public boolean toBoolean() {
        return this.f1312b.toBoolean();
    }

    public ByteBuffer toByteBuffer() {
        return this.f1312b.toByteBuffer();
    }

    public int toInteger() {
        return this.f1312b.toInteger();
    }

    public Object toJavascriptInterface() {
        return this.f1312b.toJavascriptInterface();
    }

    public Number toNumber() {
        return this.f1312b.toNumber();
    }

    public <T> T toObject(Class<T> cls) {
        return (T) this.f1312b.toObject(cls);
    }

    public String toString() {
        return this.f1312b.toString();
    }
}
