package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.databind.AbstractC4863c;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.jsontype.impl.j */
/* loaded from: classes4.dex */
public abstract class AbstractC5016j implements AbstractC5002c {

    /* renamed from: c */
    protected final TypeFactory f14853c;

    /* renamed from: d */
    protected final JavaType f14854d;

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: a */
    public void mo53230a(JavaType javaType) {
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: b */
    public String mo53223b() {
        return null;
    }

    protected AbstractC5016j() {
        this(null, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public AbstractC5016j(JavaType javaType, TypeFactory typeFactory) {
        this.f14854d = javaType;
        this.f14853c = typeFactory;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: a */
    public String mo53231a() {
        return mo53225a((Object) null, this.f14854d.getRawClass());
    }

    @Override // com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: a */
    public JavaType mo53229a(AbstractC4863c cVar, String str) throws IOException {
        throw new IllegalStateException("Sub-class " + getClass().getName() + " MUST implement `typeFromId(DatabindContext,String)");
    }
}
