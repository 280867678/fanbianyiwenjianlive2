package com.fasterxml.jackson.core.type;

import com.fasterxml.jackson.core.JsonToken;

/* loaded from: classes3.dex */
public class WritableTypeId {

    /* renamed from: a */
    public Object f14432a;

    /* renamed from: b */
    public Class<?> f14433b;

    /* renamed from: c */
    public Object f14434c;

    /* renamed from: d */
    public String f14435d;

    /* renamed from: e */
    public Inclusion f14436e;

    /* renamed from: f */
    public JsonToken f14437f;

    /* renamed from: g */
    public boolean f14438g;

    /* renamed from: h */
    public Object f14439h;

    /* loaded from: classes3.dex */
    public enum Inclusion {
        WRAPPER_ARRAY,
        WRAPPER_OBJECT,
        METADATA_PROPERTY,
        PAYLOAD_PROPERTY,
        PARENT_PROPERTY;

        public boolean requiresObjectContext() {
            return this == METADATA_PROPERTY || this == PAYLOAD_PROPERTY;
        }
    }

    public WritableTypeId() {
    }

    public WritableTypeId(Object obj, JsonToken jsonToken) {
        this(obj, jsonToken, (Object) null);
    }

    public WritableTypeId(Object obj, Class<?> cls, JsonToken jsonToken) {
        this(obj, jsonToken, (Object) null);
        this.f14433b = cls;
    }

    public WritableTypeId(Object obj, JsonToken jsonToken, Object obj2) {
        this.f14432a = obj;
        this.f14434c = obj2;
        this.f14437f = jsonToken;
    }
}
