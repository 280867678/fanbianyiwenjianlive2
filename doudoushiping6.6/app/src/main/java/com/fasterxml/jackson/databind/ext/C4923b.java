package com.fasterxml.jackson.databind.ext;

import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.introspect.AnnotatedParameter;
import com.fasterxml.jackson.databind.introspect.AnnotatedWithParams;
import java.beans.ConstructorProperties;
import java.beans.Transient;
import java.nio.file.Path;

/* renamed from: com.fasterxml.jackson.databind.ext.b */
/* loaded from: classes2.dex */
public class C4923b extends AbstractC4922a {

    /* renamed from: a */
    private final Class<?> f14698a = ConstructorProperties.class;

    @Override // com.fasterxml.jackson.databind.ext.AbstractC4922a
    /* renamed from: b */
    public Class<?> mo53564b() {
        return Path.class;
    }

    @Override // com.fasterxml.jackson.databind.ext.AbstractC4922a
    /* renamed from: a */
    public AbstractC4869d<?> mo53565a(Class<?> cls) {
        if (cls == Path.class) {
            return new NioPathDeserializer();
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.ext.AbstractC4922a
    /* renamed from: b */
    public AbstractC4926g<?> mo53562b(Class<?> cls) {
        if (Path.class.isAssignableFrom(cls)) {
            return new NioPathSerializer();
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.ext.AbstractC4922a
    /* renamed from: a */
    public Boolean mo53566a(AbstractC4937a aVar) {
        Transient annotation = aVar.getAnnotation(Transient.class);
        if (annotation != null) {
            return Boolean.valueOf(annotation.value());
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.ext.AbstractC4922a
    /* renamed from: b */
    public Boolean mo53563b(AbstractC4937a aVar) {
        if (aVar.getAnnotation(ConstructorProperties.class) != null) {
            return Boolean.TRUE;
        }
        return null;
    }

    @Override // com.fasterxml.jackson.databind.ext.AbstractC4922a
    /* renamed from: a */
    public PropertyName mo53567a(AnnotatedParameter annotatedParameter) {
        ConstructorProperties annotation;
        AnnotatedWithParams owner = annotatedParameter.getOwner();
        if (owner == null || (annotation = owner.getAnnotation(ConstructorProperties.class)) == null) {
            return null;
        }
        String[] value = annotation.value();
        int index = annotatedParameter.getIndex();
        if (index < value.length) {
            return PropertyName.construct(value[index]);
        }
        return null;
    }
}
