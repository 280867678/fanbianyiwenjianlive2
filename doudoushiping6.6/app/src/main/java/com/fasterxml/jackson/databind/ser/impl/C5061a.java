package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.core.p168io.SerializedString;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyName;

/* renamed from: com.fasterxml.jackson.databind.ser.impl.a */
/* loaded from: classes2.dex */
public final class C5061a {

    /* renamed from: a */
    public final JavaType f14950a;

    /* renamed from: b */
    public final AbstractC4813i f14951b;

    /* renamed from: c */
    public final ObjectIdGenerator<?> f14952c;

    /* renamed from: d */
    public final AbstractC4926g<Object> f14953d;

    /* renamed from: e */
    public final boolean f14954e;

    protected C5061a(JavaType javaType, AbstractC4813i iVar, ObjectIdGenerator<?> objectIdGenerator, AbstractC4926g<?> gVar, boolean z) {
        this.f14950a = javaType;
        this.f14951b = iVar;
        this.f14952c = objectIdGenerator;
        this.f14953d = gVar;
        this.f14954e = z;
    }

    /* renamed from: a */
    public static C5061a m52951a(JavaType javaType, PropertyName propertyName, ObjectIdGenerator<?> objectIdGenerator, boolean z) {
        SerializedString serializedString = null;
        String simpleName = propertyName == null ? null : propertyName.getSimpleName();
        if (simpleName != null) {
            serializedString = new SerializedString(simpleName);
        }
        return new C5061a(javaType, serializedString, objectIdGenerator, null, z);
    }

    /* renamed from: a */
    public C5061a m52950a(AbstractC4926g<?> gVar) {
        return new C5061a(this.f14950a, this.f14951b, this.f14952c, gVar, this.f14954e);
    }

    /* renamed from: a */
    public C5061a m52949a(boolean z) {
        return z == this.f14954e ? this : new C5061a(this.f14950a, this.f14951b, this.f14952c, this.f14953d, z);
    }
}
