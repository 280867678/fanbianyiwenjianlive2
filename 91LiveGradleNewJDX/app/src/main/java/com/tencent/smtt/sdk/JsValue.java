package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class JsValue {

    /* renamed from: a  reason: collision with root package name */
    private final JsContext f662a;

    /* renamed from: b  reason: collision with root package name */
    private final IX5JsValue f663b;

    /* loaded from: classes3.dex */
    private static class a implements IX5JsValue.JsValueFactory {
        private a() {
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
            return ((JsValue) obj).f663b;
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
        this.f662a = jsContext;
        this.f663b = iX5JsValue;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static IX5JsValue.JsValueFactory a() {
        return new a();
    }

    private JsValue a(IX5JsValue iX5JsValue) {
        if (iX5JsValue == null) {
            return null;
        }
        return new JsValue(this.f662a, iX5JsValue);
    }

    public JsValue call(Object... objArr) {
        return a(this.f663b.call(objArr));
    }

    public JsValue construct(Object... objArr) {
        return a(this.f663b.construct(objArr));
    }

    public JsContext context() {
        return this.f662a;
    }

    public boolean isArray() {
        return this.f663b.isArray();
    }

    public boolean isArrayBufferOrArrayBufferView() {
        return this.f663b.isArrayBufferOrArrayBufferView();
    }

    public boolean isBoolean() {
        return this.f663b.isBoolean();
    }

    public boolean isFunction() {
        return this.f663b.isFunction();
    }

    public boolean isInteger() {
        return this.f663b.isInteger();
    }

    public boolean isJavascriptInterface() {
        return this.f663b.isJavascriptInterface();
    }

    public boolean isNull() {
        return this.f663b.isNull();
    }

    public boolean isNumber() {
        return this.f663b.isNumber();
    }

    public boolean isObject() {
        return this.f663b.isObject();
    }

    public boolean isPromise() {
        return this.f663b.isPromise();
    }

    public boolean isString() {
        return this.f663b.isString();
    }

    public boolean isUndefined() {
        return this.f663b.isUndefined();
    }

    public void reject(Object obj) {
        this.f663b.resolveOrReject(obj, false);
    }

    public void resolve(Object obj) {
        this.f663b.resolveOrReject(obj, true);
    }

    public boolean toBoolean() {
        return this.f663b.toBoolean();
    }

    public ByteBuffer toByteBuffer() {
        return this.f663b.toByteBuffer();
    }

    public int toInteger() {
        return this.f663b.toInteger();
    }

    public Object toJavascriptInterface() {
        return this.f663b.toJavascriptInterface();
    }

    public Number toNumber() {
        return this.f663b.toNumber();
    }

    public <T> T toObject(Class<T> cls) {
        return (T) this.f663b.toObject(cls);
    }

    public String toString() {
        return this.f663b.toString();
    }
}
