package com.fasterxml.jackson.databind.ser.impl;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.jsonFormatVisitors.AbstractC4993k;
import com.fasterxml.jackson.databind.node.C5040q;
import com.fasterxml.jackson.databind.ser.AbstractC5049b;
import com.fasterxml.jackson.databind.ser.AbstractC5056h;
import com.fasterxml.jackson.databind.ser.BeanPropertyWriter;
import com.fasterxml.jackson.databind.ser.PropertyWriter;
import java.io.Serializable;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes3.dex */
public class SimpleBeanPropertyFilter implements AbstractC5049b, AbstractC5056h {
    protected boolean include(BeanPropertyWriter beanPropertyWriter) {
        return true;
    }

    protected boolean include(PropertyWriter propertyWriter) {
        return true;
    }

    protected boolean includeElement(Object obj) {
        return true;
    }

    protected SimpleBeanPropertyFilter() {
    }

    public static SimpleBeanPropertyFilter serializeAll() {
        return SerializeExceptFilter.INCLUDE_ALL;
    }

    @Deprecated
    public static SimpleBeanPropertyFilter serializeAll(Set<String> set) {
        return new FilterExceptFilter(set);
    }

    public static SimpleBeanPropertyFilter filterOutAllExcept(Set<String> set) {
        return new FilterExceptFilter(set);
    }

    public static SimpleBeanPropertyFilter filterOutAllExcept(String... strArr) {
        HashSet hashSet = new HashSet(strArr.length);
        Collections.addAll(hashSet, strArr);
        return new FilterExceptFilter(hashSet);
    }

    public static SimpleBeanPropertyFilter serializeAllExcept(Set<String> set) {
        return new SerializeExceptFilter(set);
    }

    public static SimpleBeanPropertyFilter serializeAllExcept(String... strArr) {
        HashSet hashSet = new HashSet(strArr.length);
        Collections.addAll(hashSet, strArr);
        return new SerializeExceptFilter(hashSet);
    }

    public static AbstractC5056h from(final AbstractC5049b bVar) {
        return new AbstractC5056h() { // from class: com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter.1
            @Override // com.fasterxml.jackson.databind.ser.AbstractC5056h
            public void serializeAsField(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, PropertyWriter propertyWriter) throws Exception {
                AbstractC5049b.this.serializeAsField(obj, jsonGenerator, lVar, (BeanPropertyWriter) propertyWriter);
            }

            @Override // com.fasterxml.jackson.databind.ser.AbstractC5056h
            public void depositSchemaProperty(PropertyWriter propertyWriter, C5040q qVar, AbstractC5020l lVar) throws JsonMappingException {
                AbstractC5049b.this.depositSchemaProperty((BeanPropertyWriter) propertyWriter, qVar, lVar);
            }

            @Override // com.fasterxml.jackson.databind.ser.AbstractC5056h
            public void depositSchemaProperty(PropertyWriter propertyWriter, AbstractC4993k kVar, AbstractC5020l lVar) throws JsonMappingException {
                AbstractC5049b.this.depositSchemaProperty((BeanPropertyWriter) propertyWriter, kVar, lVar);
            }

            @Override // com.fasterxml.jackson.databind.ser.AbstractC5056h
            public void serializeAsElement(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, PropertyWriter propertyWriter) throws Exception {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5049b
    @Deprecated
    public void serializeAsField(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, BeanPropertyWriter beanPropertyWriter) throws Exception {
        if (include(beanPropertyWriter)) {
            beanPropertyWriter.serializeAsField(obj, jsonGenerator, lVar);
        } else if (!jsonGenerator.mo53978o()) {
            beanPropertyWriter.serializeAsOmittedField(obj, jsonGenerator, lVar);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5049b
    @Deprecated
    public void depositSchemaProperty(BeanPropertyWriter beanPropertyWriter, C5040q qVar, AbstractC5020l lVar) throws JsonMappingException {
        if (include(beanPropertyWriter)) {
            beanPropertyWriter.depositSchemaProperty(qVar, lVar);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5049b
    @Deprecated
    public void depositSchemaProperty(BeanPropertyWriter beanPropertyWriter, AbstractC4993k kVar, AbstractC5020l lVar) throws JsonMappingException {
        if (include(beanPropertyWriter)) {
            beanPropertyWriter.depositSchemaProperty(kVar, lVar);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5056h
    public void serializeAsField(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, PropertyWriter propertyWriter) throws Exception {
        if (include(propertyWriter)) {
            propertyWriter.serializeAsField(obj, jsonGenerator, lVar);
        } else if (!jsonGenerator.mo53978o()) {
            propertyWriter.serializeAsOmittedField(obj, jsonGenerator, lVar);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5056h
    public void serializeAsElement(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, PropertyWriter propertyWriter) throws Exception {
        if (includeElement(obj)) {
            propertyWriter.serializeAsElement(obj, jsonGenerator, lVar);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5056h
    @Deprecated
    public void depositSchemaProperty(PropertyWriter propertyWriter, C5040q qVar, AbstractC5020l lVar) throws JsonMappingException {
        if (include(propertyWriter)) {
            propertyWriter.depositSchemaProperty(qVar, lVar);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.AbstractC5056h
    public void depositSchemaProperty(PropertyWriter propertyWriter, AbstractC4993k kVar, AbstractC5020l lVar) throws JsonMappingException {
        if (include(propertyWriter)) {
            propertyWriter.depositSchemaProperty(kVar, lVar);
        }
    }

    /* loaded from: classes4.dex */
    public static class FilterExceptFilter extends SimpleBeanPropertyFilter implements Serializable {
        private static final long serialVersionUID = 1;
        protected final Set<String> _propertiesToInclude;

        public FilterExceptFilter(Set<String> set) {
            this._propertiesToInclude = set;
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter
        protected boolean include(BeanPropertyWriter beanPropertyWriter) {
            return this._propertiesToInclude.contains(beanPropertyWriter.getName());
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter
        protected boolean include(PropertyWriter propertyWriter) {
            return this._propertiesToInclude.contains(propertyWriter.getName());
        }
    }

    /* loaded from: classes4.dex */
    public static class SerializeExceptFilter extends SimpleBeanPropertyFilter implements Serializable {
        static final SerializeExceptFilter INCLUDE_ALL = new SerializeExceptFilter();
        private static final long serialVersionUID = 1;
        protected final Set<String> _propertiesToExclude;

        SerializeExceptFilter() {
            this._propertiesToExclude = Collections.emptySet();
        }

        public SerializeExceptFilter(Set<String> set) {
            this._propertiesToExclude = set;
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter
        protected boolean include(BeanPropertyWriter beanPropertyWriter) {
            return !this._propertiesToExclude.contains(beanPropertyWriter.getName());
        }

        @Override // com.fasterxml.jackson.databind.ser.impl.SimpleBeanPropertyFilter
        protected boolean include(PropertyWriter propertyWriter) {
            return !this._propertiesToExclude.contains(propertyWriter.getName());
        }
    }
}
