package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4993k;
import com.fasterxml.jackson.databind.node.C5040q;

/* renamed from: com.fasterxml.jackson.databind.ser.h */
/* loaded from: classes3.dex */
public interface AbstractC5056h {
    void depositSchemaProperty(PropertyWriter propertyWriter, AbstractC4993k kVar, AbstractC5020l lVar) throws JsonMappingException;

    @Deprecated
    void depositSchemaProperty(PropertyWriter propertyWriter, C5040q qVar, AbstractC5020l lVar) throws JsonMappingException;

    void serializeAsElement(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, PropertyWriter propertyWriter) throws Exception;

    void serializeAsField(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, PropertyWriter propertyWriter) throws Exception;
}
