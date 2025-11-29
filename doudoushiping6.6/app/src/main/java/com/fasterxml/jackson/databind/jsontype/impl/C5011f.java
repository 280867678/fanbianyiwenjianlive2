package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.AbstractC4863c;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.IOException;
import java.util.EnumMap;
import java.util.EnumSet;

/* renamed from: com.fasterxml.jackson.databind.jsontype.impl.f */
/* loaded from: classes4.dex */
public class C5011f extends AbstractC5016j {

    /* renamed from: a */
    private static final String f14843a = "java.util.";

    /* renamed from: a */
    public void m53236a(Class<?> cls, String str) {
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AbstractC5016j, com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: b */
    public String mo53223b() {
        return "class name used as type id";
    }

    public C5011f(JavaType javaType, TypeFactory typeFactory) {
        super(javaType, typeFactory);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: c */
    public JsonTypeInfo.EnumC4734Id mo53221c() {
        return JsonTypeInfo.EnumC4734Id.CLASS;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: a */
    public String mo53226a(Object obj) {
        return m53235a(obj, obj.getClass(), this.f14853c);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: a */
    public String mo53225a(Object obj, Class<?> cls) {
        return m53235a(obj, cls, this.f14853c);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.AbstractC5016j, com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: a */
    public JavaType mo53229a(AbstractC4863c cVar, String str) throws IOException {
        return mo53234a(str, cVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public JavaType mo53234a(String str, AbstractC4863c cVar) throws IOException {
        JavaType resolveSubType = cVar.resolveSubType(this.f14854d, str);
        return (resolveSubType != null || !(cVar instanceof DeserializationContext)) ? resolveSubType : ((DeserializationContext) cVar).handleUnknownTypeId(this.f14854d, str, this, "no such class found");
    }

    /* renamed from: a */
    protected String m53235a(Object obj, Class<?> cls, TypeFactory typeFactory) {
        if (Enum.class.isAssignableFrom(cls) && !cls.isEnum()) {
            cls = cls.getSuperclass();
        }
        String name = cls.getName();
        if (!name.startsWith(f14843a)) {
            return (name.indexOf(36) < 0 || C5105g.m52784b(cls) == null || C5105g.m52784b(this.f14854d.getRawClass()) != null) ? name : this.f14854d.getRawClass().getName();
        }
        if (obj instanceof EnumSet) {
            return typeFactory.constructCollectionType(EnumSet.class, C5105g.m52785a((EnumSet<?>) obj)).toCanonical();
        }
        return obj instanceof EnumMap ? typeFactory.constructMapType(EnumMap.class, C5105g.m52786a((EnumMap<?, ?>) obj), Object.class).toCanonical() : name;
    }
}
