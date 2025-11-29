package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class JsValue {

    /* renamed from: a  reason: collision with root package name */
    public final JsContext f6743a;

    /* renamed from: b  reason: collision with root package name */
    public final IX5JsValue f6744b;

    /* loaded from: classes2.dex */
    public static class a implements IX5JsValue.JsValueFactory {
        public a() {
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
            return ((JsValue) obj).f6744b;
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
        this.f6743a = jsContext;
        this.f6744b = iX5JsValue;
    }

    public static IX5JsValue.JsValueFactory a() {
        return new a();
    }

    private JsValue a(IX5JsValue iX5JsValue) {
        if (iX5JsValue == null) {
            return null;
        }
        return new JsValue(this.f6743a, iX5JsValue);
    }

    public JsValue call(Object... objArr) {
        return a(this.f6744b.call(objArr));
    }

    public JsValue construct(Object... objArr) {
        return a(this.f6744b.construct(objArr));
    }

    public JsContext context() {
        return this.f6743a;
    }

    public boolean isArray() {
        return this.f6744b.isArray();
    }

    public boolean isArrayBufferOrArrayBufferView() {
        return this.f6744b.isArrayBufferOrArrayBufferView();
    }

    public boolean isBoolean() {
        return this.f6744b.isBoolean();
    }

    public boolean isFunction() {
        return this.f6744b.isFunction();
    }

    public boolean isInteger() {
        return this.f6744b.isInteger();
    }

    public boolean isJavascriptInterface() {
        return this.f6744b.isJavascriptInterface();
    }

    public boolean isNull() {
        return this.f6744b.isNull();
    }

    public boolean isNumber() {
        return this.f6744b.isNumber();
    }

    public boolean isObject() {
        return this.f6744b.isObject();
    }

    public boolean isPromise() {
        return this.f6744b.isPromise();
    }

    public boolean isString() {
        return this.f6744b.isString();
    }

    public boolean isUndefined() {
        return this.f6744b.isUndefined();
    }

    public void reject(Object obj) {
        this.f6744b.resolveOrReject(obj, false);
    }

    public void resolve(Object obj) {
        this.f6744b.resolveOrReject(obj, true);
    }

    public boolean toBoolean() {
        return this.f6744b.toBoolean();
    }

    public ByteBuffer toByteBuffer() {
        return this.f6744b.toByteBuffer();
    }

    public int toInteger() {
        return this.f6744b.toInteger();
    }

    public Object toJavascriptInterface() {
        return this.f6744b.toJavascriptInterface();
    }

    public Number toNumber() {
        return this.f6744b.toNumber();
    }

    public <T> T toObject(Class<T> cls) {
        return (T) this.f6744b.toObject(cls);
    }

    public String toString() {
        return this.f6744b.toString();
    }
}
