package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AbstractC4949j;
import com.fasterxml.jackson.databind.introspect.C4938b;
import com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter;
import com.fasterxml.jackson.databind.util.AbstractC5091a;

/* loaded from: classes3.dex */
public class AttributePropertyWriter extends VirtualBeanPropertyWriter {
    private static final long serialVersionUID = 1;
    protected final String _attrName;

    protected AttributePropertyWriter(String str, AbstractC4949j jVar, AbstractC5091a aVar, JavaType javaType) {
        this(str, jVar, aVar, javaType, jVar.mo52690D());
    }

    protected AttributePropertyWriter(String str, AbstractC4949j jVar, AbstractC5091a aVar, JavaType javaType, JsonInclude.Value value) {
        super(jVar, aVar, javaType, null, null, null, value, null);
        this._attrName = str;
    }

    public static AttributePropertyWriter construct(String str, AbstractC4949j jVar, AbstractC5091a aVar, JavaType javaType) {
        return new AttributePropertyWriter(str, jVar, aVar, javaType);
    }

    protected AttributePropertyWriter(AttributePropertyWriter attributePropertyWriter) {
        super(attributePropertyWriter);
        this._attrName = attributePropertyWriter._attrName;
    }

    @Override // com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter
    public VirtualBeanPropertyWriter withConfig(MapperConfig<?> mapperConfig, C4938b bVar, AbstractC4949j jVar, JavaType javaType) {
        throw new IllegalStateException("Should not be called on this type");
    }

    @Override // com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter
    protected Object value(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws Exception {
        return lVar.getAttribute(this._attrName);
    }
}
