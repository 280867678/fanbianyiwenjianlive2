package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alibaba.fastjson.parser.h */
/* loaded from: classes.dex */
public class JavaObjectDeserializer implements ObjectDeserializer {

    /* renamed from: a */
    public static final JavaObjectDeserializer f10792a = new JavaObjectDeserializer();

    JavaObjectDeserializer() {
    }

    @Override // com.alibaba.fastjson.parser.p090a.ObjectDeserializer
    /* renamed from: a */
    public <T> T mo33186a(DefaultJSONParser bVar, Type type, Object obj) {
        if (!(type instanceof GenericArrayType)) {
            return (T) bVar.m33346b(obj);
        }
        Type genericComponentType = ((GenericArrayType) type).getGenericComponentType();
        if (genericComponentType instanceof TypeVariable) {
            genericComponentType = ((TypeVariable) genericComponentType).getBounds()[0];
        }
        ArrayList arrayList = new ArrayList();
        bVar.m33356a(genericComponentType, (Collection) arrayList);
        if (!(genericComponentType instanceof Class)) {
            return (T) arrayList.toArray();
        }
        T t = (T) ((Object[]) Array.newInstance((Class) genericComponentType, arrayList.size()));
        arrayList.toArray(t);
        return t;
    }
}
