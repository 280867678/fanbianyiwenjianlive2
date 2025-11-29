package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4993k;
import com.fasterxml.jackson.databind.node.C5040q;

@Deprecated
/* renamed from: com.fasterxml.jackson.databind.ser.b */
/* loaded from: classes3.dex */
public interface AbstractC5049b {
    void depositSchemaProperty(BeanPropertyWriter beanPropertyWriter, AbstractC4993k kVar, AbstractC5020l lVar) throws JsonMappingException;

    @Deprecated
    void depositSchemaProperty(BeanPropertyWriter beanPropertyWriter, C5040q qVar, AbstractC5020l lVar) throws JsonMappingException;

    void serializeAsField(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, BeanPropertyWriter beanPropertyWriter) throws Exception;
}
