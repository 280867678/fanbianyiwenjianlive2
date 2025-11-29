package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.AbstractC4924f;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.util.l */
/* loaded from: classes4.dex */
public class C5113l implements AbstractC4924f {

    /* renamed from: a */
    protected final String f15074a;

    /* renamed from: b */
    protected final String f15075b;

    /* renamed from: c */
    protected final Object f15076c;

    /* renamed from: d */
    protected final JavaType f15077d;

    public C5113l(String str, String str2, Object obj) {
        this(str, str2, obj, null);
    }

    public C5113l(String str, String str2, Object obj, JavaType javaType) {
        this.f15074a = str;
        this.f15075b = str2;
        this.f15076c = obj;
        this.f15077d = javaType;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4924f
    public void serializeWithType(JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException, JsonProcessingException {
        serialize(jsonGenerator, lVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4924f
    public void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException, JsonProcessingException {
        String str = this.f15074a;
        if (str != null) {
            jsonGenerator.mo52610c(str);
        }
        Object obj = this.f15076c;
        if (obj == null) {
            lVar.defaultSerializeNull(jsonGenerator);
        } else {
            JavaType javaType = this.f15077d;
            if (javaType != null) {
                lVar.findTypedValueSerializer(javaType, true, (BeanProperty) null).serialize(this.f15076c, jsonGenerator, lVar);
            } else {
                lVar.findTypedValueSerializer(obj.getClass(), true, (BeanProperty) null).serialize(this.f15076c, jsonGenerator, lVar);
            }
        }
        String str2 = this.f15075b;
        if (str2 != null) {
            jsonGenerator.mo52610c(str2);
        }
    }

    /* renamed from: a */
    public String m52721a() {
        return this.f15074a;
    }

    /* renamed from: b */
    public String m52720b() {
        return this.f15075b;
    }

    /* renamed from: c */
    public Object m52719c() {
        return this.f15076c;
    }

    /* renamed from: d */
    public JavaType m52718d() {
        return this.f15077d;
    }
}
