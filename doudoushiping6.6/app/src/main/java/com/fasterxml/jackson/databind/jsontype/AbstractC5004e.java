package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.core.type.WritableTypeId;
import com.fasterxml.jackson.core.util.C4840j;
import com.fasterxml.jackson.databind.BeanProperty;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.jsontype.e */
/* loaded from: classes3.dex */
public abstract class AbstractC5004e {
    /* renamed from: a */
    public abstract JsonTypeInfo.EnumC4733As mo52903a();

    /* renamed from: a */
    public abstract WritableTypeId mo52902a(JsonGenerator jsonGenerator, WritableTypeId writableTypeId) throws IOException;

    /* renamed from: a */
    public abstract AbstractC5004e mo52901a(BeanProperty beanProperty);

    /* renamed from: b */
    public abstract WritableTypeId mo52896b(JsonGenerator jsonGenerator, WritableTypeId writableTypeId) throws IOException;

    /* renamed from: b */
    public abstract String mo52897b();

    /* renamed from: c */
    public abstract AbstractC5002c mo52892c();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.fasterxml.jackson.databind.jsontype.e$1 */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C50051 {

        /* renamed from: a */
        static final /* synthetic */ int[] f14840a = new int[JsonTypeInfo.EnumC4733As.values().length];

        static {
            try {
                f14840a[JsonTypeInfo.EnumC4733As.EXISTING_PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14840a[JsonTypeInfo.EnumC4733As.EXTERNAL_PROPERTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14840a[JsonTypeInfo.EnumC4733As.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14840a[JsonTypeInfo.EnumC4733As.WRAPPER_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f14840a[JsonTypeInfo.EnumC4733As.WRAPPER_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    /* renamed from: a */
    public WritableTypeId m53253a(Object obj, JsonToken jsonToken) {
        WritableTypeId writableTypeId = new WritableTypeId(obj, jsonToken);
        int i = C50051.f14840a[mo52903a().ordinal()];
        if (i == 1) {
            writableTypeId.f14436e = WritableTypeId.Inclusion.PAYLOAD_PROPERTY;
            writableTypeId.f14435d = mo52897b();
        } else if (i == 2) {
            writableTypeId.f14436e = WritableTypeId.Inclusion.PARENT_PROPERTY;
            writableTypeId.f14435d = mo52897b();
        } else if (i == 3) {
            writableTypeId.f14436e = WritableTypeId.Inclusion.METADATA_PROPERTY;
            writableTypeId.f14435d = mo52897b();
        } else if (i == 4) {
            writableTypeId.f14436e = WritableTypeId.Inclusion.WRAPPER_ARRAY;
        } else if (i != 5) {
            C4840j.m53883b();
        } else {
            writableTypeId.f14436e = WritableTypeId.Inclusion.WRAPPER_OBJECT;
        }
        return writableTypeId;
    }

    /* renamed from: a */
    public WritableTypeId m53252a(Object obj, JsonToken jsonToken, Object obj2) {
        WritableTypeId a = m53253a(obj, jsonToken);
        a.f14434c = obj2;
        return a;
    }

    /* renamed from: a */
    public WritableTypeId m53251a(Object obj, Class<?> cls, JsonToken jsonToken) {
        WritableTypeId a = m53253a(obj, jsonToken);
        a.f14433b = cls;
        return a;
    }

    @Deprecated
    /* renamed from: a */
    public void mo52900a(Object obj, JsonGenerator jsonGenerator) throws IOException {
        mo52902a(jsonGenerator, m53253a(obj, JsonToken.VALUE_STRING));
    }

    @Deprecated
    /* renamed from: b */
    public void mo52895b(Object obj, JsonGenerator jsonGenerator) throws IOException {
        mo52902a(jsonGenerator, m53253a(obj, JsonToken.START_OBJECT));
    }

    @Deprecated
    /* renamed from: c */
    public void mo52891c(Object obj, JsonGenerator jsonGenerator) throws IOException {
        mo52902a(jsonGenerator, m53253a(obj, JsonToken.START_ARRAY));
    }

    @Deprecated
    /* renamed from: d */
    public void mo52888d(Object obj, JsonGenerator jsonGenerator) throws IOException {
        m53250c(jsonGenerator, m53253a(obj, JsonToken.VALUE_STRING));
    }

    @Deprecated
    /* renamed from: e */
    public void mo52886e(Object obj, JsonGenerator jsonGenerator) throws IOException {
        m53250c(jsonGenerator, m53253a(obj, JsonToken.START_OBJECT));
    }

    @Deprecated
    /* renamed from: f */
    public void mo52884f(Object obj, JsonGenerator jsonGenerator) throws IOException {
        m53250c(jsonGenerator, m53253a(obj, JsonToken.START_ARRAY));
    }

    @Deprecated
    /* renamed from: a */
    public void mo52899a(Object obj, JsonGenerator jsonGenerator, Class<?> cls) throws IOException {
        mo52902a(jsonGenerator, m53251a(obj, cls, JsonToken.VALUE_STRING));
    }

    @Deprecated
    /* renamed from: b */
    public void mo52894b(Object obj, JsonGenerator jsonGenerator, Class<?> cls) throws IOException {
        mo52902a(jsonGenerator, m53251a(obj, cls, JsonToken.START_OBJECT));
    }

    @Deprecated
    /* renamed from: c */
    public void mo52890c(Object obj, JsonGenerator jsonGenerator, Class<?> cls) throws IOException {
        mo52902a(jsonGenerator, m53251a(obj, cls, JsonToken.START_ARRAY));
    }

    @Deprecated
    /* renamed from: a */
    public void mo52898a(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        mo52902a(jsonGenerator, m53252a(obj, JsonToken.VALUE_STRING, str));
    }

    @Deprecated
    /* renamed from: b */
    public void mo52893b(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        mo52902a(jsonGenerator, m53252a(obj, JsonToken.START_OBJECT, str));
    }

    @Deprecated
    /* renamed from: c */
    public void mo52889c(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        mo52902a(jsonGenerator, m53252a(obj, JsonToken.START_ARRAY, str));
    }

    @Deprecated
    /* renamed from: d */
    public void mo52887d(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        m53250c(jsonGenerator, m53252a(obj, JsonToken.VALUE_STRING, str));
    }

    @Deprecated
    /* renamed from: e */
    public void mo52885e(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        m53250c(jsonGenerator, m53252a(obj, JsonToken.START_OBJECT, str));
    }

    @Deprecated
    /* renamed from: f */
    public void mo52883f(Object obj, JsonGenerator jsonGenerator, String str) throws IOException {
        m53250c(jsonGenerator, m53252a(obj, JsonToken.START_ARRAY, str));
    }

    /* renamed from: c */
    protected final void m53250c(JsonGenerator jsonGenerator, WritableTypeId writableTypeId) throws IOException {
        writableTypeId.f14438g = !jsonGenerator.mo52597m();
        mo52896b(jsonGenerator, writableTypeId);
    }
}
