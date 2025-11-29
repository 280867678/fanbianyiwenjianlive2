package com.tencent.smtt.sdk;

import com.tencent.smtt.export.external.jscore.interfaces.IX5JsValue;
import java.nio.ByteBuffer;

/* loaded from: classes2.dex */
public class JsValue {

    /* renamed from: a */
    public final JsContext f10761a;

    /* renamed from: b */
    public final IX5JsValue f10762b;

    /* renamed from: com.tencent.smtt.sdk.JsValue$a */
    /* loaded from: classes2.dex */
    public static class C3642a implements IX5JsValue.JsValueFactory {
        public C3642a() {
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
            return ((JsValue) obj).f10762b;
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
        this.f10761a = jsContext;
        this.f10762b = iX5JsValue;
    }

    /* renamed from: a */
    public static IX5JsValue.JsValueFactory m11992a() {
        return new C3642a();
    }

    /* renamed from: a */
    private JsValue m11991a(IX5JsValue iX5JsValue) {
        if (iX5JsValue == null) {
            return null;
        }
        return new JsValue(this.f10761a, iX5JsValue);
    }

    public JsValue call(Object... objArr) {
        return m11991a(this.f10762b.call(objArr));
    }

    public JsValue construct(Object... objArr) {
        return m11991a(this.f10762b.construct(objArr));
    }

    public JsContext context() {
        return this.f10761a;
    }

    public boolean isArray() {
        return this.f10762b.isArray();
    }

    public boolean isArrayBufferOrArrayBufferView() {
        return this.f10762b.isArrayBufferOrArrayBufferView();
    }

    public boolean isBoolean() {
        return this.f10762b.isBoolean();
    }

    public boolean isFunction() {
        return this.f10762b.isFunction();
    }

    public boolean isInteger() {
        return this.f10762b.isInteger();
    }

    public boolean isJavascriptInterface() {
        return this.f10762b.isJavascriptInterface();
    }

    public boolean isNull() {
        return this.f10762b.isNull();
    }

    public boolean isNumber() {
        return this.f10762b.isNumber();
    }

    public boolean isObject() {
        return this.f10762b.isObject();
    }

    public boolean isPromise() {
        return this.f10762b.isPromise();
    }

    public boolean isString() {
        return this.f10762b.isString();
    }

    public boolean isUndefined() {
        return this.f10762b.isUndefined();
    }

    public void reject(Object obj) {
        this.f10762b.resolveOrReject(obj, false);
    }

    public void resolve(Object obj) {
        this.f10762b.resolveOrReject(obj, true);
    }

    public boolean toBoolean() {
        return this.f10762b.toBoolean();
    }

    public ByteBuffer toByteBuffer() {
        return this.f10762b.toByteBuffer();
    }

    public int toInteger() {
        return this.f10762b.toInteger();
    }

    public Object toJavascriptInterface() {
        return this.f10762b.toJavascriptInterface();
    }

    public Number toNumber() {
        return this.f10762b.toNumber();
    }

    public <T> T toObject(Class<T> cls) {
        return (T) this.f10762b.toObject(cls);
    }

    public String toString() {
        return this.f10762b.toString();
    }
}
