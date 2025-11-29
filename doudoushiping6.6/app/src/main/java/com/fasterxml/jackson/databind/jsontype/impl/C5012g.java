package com.fasterxml.jackson.databind.jsontype.impl;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.AbstractC4863c;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.type.TypeFactory;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.jsontype.impl.g */
/* loaded from: classes4.dex */
public class C5012g extends C5011f {

    /* renamed from: a */
    protected final String f14844a;

    /* renamed from: b */
    protected final String f14845b;

    /* JADX INFO: Access modifiers changed from: protected */
    public C5012g(JavaType javaType, TypeFactory typeFactory) {
        super(javaType, typeFactory);
        String name = javaType.getRawClass().getName();
        int lastIndexOf = name.lastIndexOf(46);
        if (lastIndexOf < 0) {
            this.f14844a = "";
            this.f14845b = ".";
            return;
        }
        this.f14845b = name.substring(0, lastIndexOf + 1);
        this.f14844a = name.substring(0, lastIndexOf);
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.C5011f, com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: c */
    public JsonTypeInfo.EnumC4734Id mo53221c() {
        return JsonTypeInfo.EnumC4734Id.MINIMAL_CLASS;
    }

    @Override // com.fasterxml.jackson.databind.jsontype.impl.C5011f, com.fasterxml.jackson.databind.jsontype.AbstractC5002c
    /* renamed from: a */
    public String mo53226a(Object obj) {
        String name = obj.getClass().getName();
        return name.startsWith(this.f14845b) ? name.substring(this.f14845b.length() - 1) : name;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.fasterxml.jackson.databind.jsontype.impl.C5011f
    /* renamed from: a */
    public JavaType mo53234a(String str, AbstractC4863c cVar) throws IOException {
        if (str.startsWith(".")) {
            StringBuilder sb = new StringBuilder(str.length() + this.f14844a.length());
            if (this.f14844a.length() == 0) {
                sb.append(str.substring(1));
            } else {
                sb.append(this.f14844a);
                sb.append(str);
            }
            str = sb.toString();
        }
        return super.mo53234a(str, cVar);
    }
}
