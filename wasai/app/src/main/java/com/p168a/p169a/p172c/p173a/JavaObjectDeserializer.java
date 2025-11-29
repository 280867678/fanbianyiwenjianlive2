package com.p168a.p169a.p172c.p173a;

import com.p168a.p169a.p172c.DefaultJSONParser;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;

/* renamed from: com.a.a.c.a.o */
/* loaded from: classes.dex */
public class JavaObjectDeserializer implements ObjectDeserializer {

    /* renamed from: a */
    public static final JavaObjectDeserializer f7499a = new JavaObjectDeserializer();

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: b_ */
    public int mo16970b_() {
        return 12;
    }

    @Override // com.p168a.p169a.p172c.p173a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo16974a(DefaultJSONParser aVar, Type type, Object obj) {
        if (type instanceof GenericArrayType) {
            Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
            if (genericComponentType instanceof TypeVariable) {
                genericComponentType = ((TypeVariable) genericComponentType).getBounds()[0];
            }
            ArrayList arrayList = new ArrayList();
            aVar.m17334a(genericComponentType, (Collection) arrayList);
            if (!(genericComponentType instanceof Class)) {
                return (T) arrayList.toArray();
            }
            T t = (T) ((Object[]) Array.newInstance((Class) genericComponentType, arrayList.size()));
            arrayList.toArray(t);
            return t;
        } else if (!(type instanceof Class) || type == Object.class || type == Serializable.class) {
            return (T) aVar.m17325b(obj);
        } else {
            return (T) aVar.m17336a(type);
        }
    }
}
