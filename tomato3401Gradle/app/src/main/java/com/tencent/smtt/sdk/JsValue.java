package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.nio.ByteBuffer;

/* loaded from: classes3.dex */
public class JsValue {

    /* renamed from: a  reason: collision with root package name */
    private final JsContext f1627a;

    /* renamed from: b  reason: collision with root package name */
    private final IX5JsValue f1628b;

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
            return ((JsValue) obj).f1628b;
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
        this.f1627a = jsContext;
        this.f1628b = iX5JsValue;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static IX5JsValue.JsValueFactory a() {
        return new a();
    }

    private JsValue a(IX5JsValue iX5JsValue) {
        if (iX5JsValue == null) {
            return null;
        }
        return new JsValue(this.f1627a, iX5JsValue);
    }

    public JsValue call(Object... objArr) {
        return a(this.f1628b.call(objArr));
    }

    public JsValue construct(Object... objArr) {
        return a(this.f1628b.construct(objArr));
    }

    public JsContext context() {
        return this.f1627a;
    }

    public boolean isArray() {
        return this.f1628b.isArray();
    }

    public boolean isArrayBufferOrArrayBufferView() {
        return this.f1628b.isArrayBufferOrArrayBufferView();
    }

    public boolean isBoolean() {
        return this.f1628b.isBoolean();
    }

    public boolean isFunction() {
        return this.f1628b.isFunction();
    }

    public boolean isInteger() {
        return this.f1628b.isInteger();
    }

    public boolean isJavascriptInterface() {
        return this.f1628b.isJavascriptInterface();
    }

    public boolean isNull() {
        return this.f1628b.isNull();
    }

    public boolean isNumber() {
        return this.f1628b.isNumber();
    }

    public boolean isObject() {
        return this.f1628b.isObject();
    }

    public boolean isPromise() {
        return this.f1628b.isPromise();
    }

    public boolean isString() {
        return this.f1628b.isString();
    }

    public boolean isUndefined() {
        return this.f1628b.isUndefined();
    }

    public void reject(Object obj) {
        this.f1628b.resolveOrReject(obj, false);
    }

    public void resolve(Object obj) {
        this.f1628b.resolveOrReject(obj, true);
    }

    public boolean toBoolean() {
        return this.f1628b.toBoolean();
    }

    public ByteBuffer toByteBuffer() {
        return this.f1628b.toByteBuffer();
    }

    public int toInteger() {
        return this.f1628b.toInteger();
    }

    public Object toJavascriptInterface() {
        return this.f1628b.toJavascriptInterface();
    }

    public Number toNumber() {
        return this.f1628b.toNumber();
    }

    public <T> T toObject(Class<T> cls) {
        return (T) this.f1628b.toObject(cls);
    }

    public String toString() {
        return this.f1628b.toString();
    }
}
