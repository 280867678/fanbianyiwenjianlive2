package com.fasterxml.jackson.databind.util;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.JsonpCharacterEscapes;
import com.fasterxml.jackson.core.p168io.CharacterEscapes;
import com.fasterxml.jackson.databind.AbstractC4924f;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.util.k */
/* loaded from: classes4.dex */
public class C5112k implements AbstractC4924f {

    /* renamed from: a */
    protected final String f15071a;

    /* renamed from: b */
    protected final Object f15072b;

    /* renamed from: c */
    protected final JavaType f15073c;

    public C5112k(String str, Object obj) {
        this(str, obj, null);
    }

    public C5112k(String str, Object obj, JavaType javaType) {
        this.f15071a = str;
        this.f15072b = obj;
        this.f15073c = javaType;
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4924f
    public void serializeWithType(JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5004e eVar) throws IOException {
        serialize(jsonGenerator, lVar);
    }

    @Override // com.fasterxml.jackson.databind.AbstractC4924f
    public void serialize(JsonGenerator jsonGenerator, AbstractC5020l lVar) throws IOException {
        jsonGenerator.mo52610c(this.f15071a);
        jsonGenerator.mo52654a('(');
        if (this.f15072b == null) {
            lVar.defaultSerializeNull(jsonGenerator);
        } else {
            boolean z = jsonGenerator.mo53983h() == null;
            if (z) {
                jsonGenerator.mo53997a((CharacterEscapes) JsonpCharacterEscapes.instance());
            }
            try {
                if (this.f15073c != null) {
                    lVar.findTypedValueSerializer(this.f15073c, true, (BeanProperty) null).serialize(this.f15072b, jsonGenerator, lVar);
                } else {
                    lVar.findTypedValueSerializer(this.f15072b.getClass(), true, (BeanProperty) null).serialize(this.f15072b, jsonGenerator, lVar);
                }
            } finally {
                if (z) {
                    jsonGenerator.mo53997a((CharacterEscapes) null);
                }
            }
        }
        jsonGenerator.mo52654a(')');
    }

    /* renamed from: a */
    public String m52724a() {
        return this.f15071a;
    }

    /* renamed from: b */
    public Object m52723b() {
        return this.f15072b;
    }

    /* renamed from: c */
    public JavaType m52722c() {
        return this.f15073c;
    }
}
