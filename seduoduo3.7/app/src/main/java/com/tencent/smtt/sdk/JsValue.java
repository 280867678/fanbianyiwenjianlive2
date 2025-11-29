package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class JsValue {

    /* renamed from: a */
    public final JsContext f33176a;

    /* renamed from: b */
    public final IX5JsValue f33177b;

    /* renamed from: com.tencent.smtt.sdk.JsValue$a */
    /* loaded from: classes2.dex */
    private static class C4737a implements IX5JsValue.JsValueFactory {
        public C4737a() {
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
            return ((JsValue) obj).f33177b;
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
        this.f33176a = jsContext;
        this.f33177b = iX5JsValue;
    }

    /* renamed from: a */
    public static IX5JsValue.JsValueFactory m8212a() {
        return new C4737a();
    }

    /* renamed from: a */
    private JsValue m8211a(IX5JsValue iX5JsValue) {
        if (iX5JsValue == null) {
            return null;
        }
        return new JsValue(this.f33176a, iX5JsValue);
    }

    public JsValue call(Object... objArr) {
        return m8211a(this.f33177b.call(objArr));
    }

    public JsValue construct(Object... objArr) {
        return m8211a(this.f33177b.construct(objArr));
    }

    public JsContext context() {
        return this.f33176a;
    }

    public boolean isArray() {
        return this.f33177b.isArray();
    }

    public boolean isArrayBufferOrArrayBufferView() {
        return this.f33177b.isArrayBufferOrArrayBufferView();
    }

    public boolean isBoolean() {
        return this.f33177b.isBoolean();
    }

    public boolean isFunction() {
        return this.f33177b.isFunction();
    }

    public boolean isInteger() {
        return this.f33177b.isInteger();
    }

    public boolean isJavascriptInterface() {
        return this.f33177b.isJavascriptInterface();
    }

    public boolean isNull() {
        return this.f33177b.isNull();
    }

    public boolean isNumber() {
        return this.f33177b.isNumber();
    }

    public boolean isObject() {
        return this.f33177b.isObject();
    }

    public boolean isPromise() {
        return this.f33177b.isPromise();
    }

    public boolean isString() {
        return this.f33177b.isString();
    }

    public boolean isUndefined() {
        return this.f33177b.isUndefined();
    }

    public void reject(Object obj) {
        this.f33177b.resolveOrReject(obj, false);
    }

    public void resolve(Object obj) {
        this.f33177b.resolveOrReject(obj, true);
    }

    public boolean toBoolean() {
        return this.f33177b.toBoolean();
    }

    public ByteBuffer toByteBuffer() {
        return this.f33177b.toByteBuffer();
    }

    public int toInteger() {
        return this.f33177b.toInteger();
    }

    public Object toJavascriptInterface() {
        return this.f33177b.toJavascriptInterface();
    }

    public Number toNumber() {
        return this.f33177b.toNumber();
    }

    public <T> T toObject(Class<T> cls) {
        return (T) this.f33177b.toObject(cls);
    }

    public String toString() {
        return this.f33177b.toString();
    }
}
