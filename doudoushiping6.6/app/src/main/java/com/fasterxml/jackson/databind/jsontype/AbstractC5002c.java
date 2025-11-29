package com.fasterxml.jackson.databind.jsontype;

import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.databind.AbstractC4863c;
import com.fasterxml.jackson.databind.JavaType;
import java.io.IOException;

/* renamed from: com.fasterxml.jackson.databind.jsontype.c */
/* loaded from: classes3.dex */
public interface AbstractC5002c {
    /* renamed from: a */
    JavaType mo53229a(AbstractC4863c cVar, String str) throws IOException;

    /* renamed from: a */
    String mo53231a();

    /* renamed from: a */
    String mo53226a(Object obj);

    /* renamed from: a */
    String mo53225a(Object obj, Class<?> cls);

    /* renamed from: a */
    void mo53230a(JavaType javaType);

    /* renamed from: b */
    String mo53223b();

    /* renamed from: c */
    JsonTypeInfo.EnumC4734Id mo53221c();
}
