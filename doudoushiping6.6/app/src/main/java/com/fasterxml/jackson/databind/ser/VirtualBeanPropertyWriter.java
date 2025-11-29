package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.AbstractC4813i;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.PropertyName;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AbstractC4949j;
import com.fasterxml.jackson.databind.introspect.C4938b;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.impl.AbstractC5062b;
import com.fasterxml.jackson.databind.util.AbstractC5091a;
import java.io.Serializable;

/* loaded from: classes3.dex */
public abstract class VirtualBeanPropertyWriter extends BeanPropertyWriter implements Serializable {
    private static final long serialVersionUID = 1;

    @Override // com.fasterxml.jackson.databind.introspect.ConcreteBeanPropertyBase, com.fasterxml.jackson.databind.BeanProperty
    public boolean isVirtual() {
        return true;
    }

    protected abstract Object value(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws Exception;

    public abstract VirtualBeanPropertyWriter withConfig(MapperConfig<?> mapperConfig, C4938b bVar, AbstractC4949j jVar, JavaType javaType);

    protected VirtualBeanPropertyWriter(AbstractC4949j jVar, AbstractC5091a aVar, JavaType javaType) {
        this(jVar, aVar, javaType, null, null, null, jVar.mo52690D());
    }

    protected VirtualBeanPropertyWriter() {
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public VirtualBeanPropertyWriter(AbstractC4949j jVar, AbstractC5091a aVar, JavaType javaType, AbstractC4926g<?> gVar, AbstractC5004e eVar, JavaType javaType2, JsonInclude.Value value, Class<?>[] clsArr) {
        super(jVar, jVar.mo52663x(), aVar, javaType, gVar, eVar, javaType2, _suppressNulls(value), _suppressableValue(value), clsArr);
    }

    @Deprecated
    protected VirtualBeanPropertyWriter(AbstractC4949j jVar, AbstractC5091a aVar, JavaType javaType, AbstractC4926g<?> gVar, AbstractC5004e eVar, JavaType javaType2, JsonInclude.Value value) {
        this(jVar, aVar, javaType, gVar, eVar, javaType2, value, null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public VirtualBeanPropertyWriter(VirtualBeanPropertyWriter virtualBeanPropertyWriter) {
        super(virtualBeanPropertyWriter);
    }

    protected VirtualBeanPropertyWriter(VirtualBeanPropertyWriter virtualBeanPropertyWriter, PropertyName propertyName) {
        super(virtualBeanPropertyWriter, propertyName);
    }

    protected static boolean _suppressNulls(JsonInclude.Value value) {
        JsonInclude.Include valueInclusion;
        return (value == null || (valueInclusion = value.getValueInclusion()) == JsonInclude.Include.ALWAYS || valueInclusion == JsonInclude.Include.USE_DEFAULTS) ? false : true;
    }

    protected static Object _suppressableValue(JsonInclude.Value value) {
        if (value == null) {
            return false;
        }
        JsonInclude.Include valueInclusion = value.getValueInclusion();
        if (valueInclusion == JsonInclude.Include.ALWAYS || valueInclusion == JsonInclude.Include.NON_NULL || valueInclusion == JsonInclude.Include.USE_DEFAULTS) {
            return null;
        }
        return MARKER_FOR_EMPTY;
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter, com.fasterxml.jackson.databind.ser.PropertyWriter
    public void serializeAsField(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws Exception {
        Object value = value(obj, jsonGenerator, lVar);
        if (value != null) {
            AbstractC4926g<?> gVar = this._serializer;
            if (gVar == null) {
                Class<?> cls = value.getClass();
                AbstractC5062b bVar = this._dynamicSerializers;
                AbstractC4926g<?> a = bVar.mo52936a(cls);
                gVar = a == null ? _findAndAddDynamic(bVar, cls, lVar) : a;
            }
            if (this._suppressableValue != null) {
                if (MARKER_FOR_EMPTY == this._suppressableValue) {
                    if (gVar.isEmpty(lVar, value)) {
                        return;
                    }
                } else if (this._suppressableValue.equals(value)) {
                    return;
                }
            }
            if (value != obj || !_handleSelfReference(obj, jsonGenerator, lVar, gVar)) {
                jsonGenerator.mo52621b((AbstractC4813i) this._name);
                if (this._typeSerializer == null) {
                    gVar.serialize(value, jsonGenerator, lVar);
                } else {
                    gVar.serializeWithType(value, jsonGenerator, lVar, this._typeSerializer);
                }
            }
        } else if (this._nullSerializer != null) {
            jsonGenerator.mo52621b((AbstractC4813i) this._name);
            this._nullSerializer.serialize(null, jsonGenerator, lVar);
        }
    }

    @Override // com.fasterxml.jackson.databind.ser.BeanPropertyWriter, com.fasterxml.jackson.databind.ser.PropertyWriter
    public void serializeAsElement(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws Exception {
        Object value = value(obj, jsonGenerator, lVar);
        if (value != null) {
            AbstractC4926g<?> gVar = this._serializer;
            if (gVar == null) {
                Class<?> cls = value.getClass();
                AbstractC5062b bVar = this._dynamicSerializers;
                AbstractC4926g<?> a = bVar.mo52936a(cls);
                gVar = a == null ? _findAndAddDynamic(bVar, cls, lVar) : a;
            }
            if (this._suppressableValue != null) {
                if (MARKER_FOR_EMPTY == this._suppressableValue) {
                    if (gVar.isEmpty(lVar, value)) {
                        serializeAsPlaceholder(obj, jsonGenerator, lVar);
                        return;
                    }
                } else if (this._suppressableValue.equals(value)) {
                    serializeAsPlaceholder(obj, jsonGenerator, lVar);
                    return;
                }
            }
            if (value == obj && _handleSelfReference(obj, jsonGenerator, lVar, gVar)) {
                return;
            }
            if (this._typeSerializer == null) {
                gVar.serialize(value, jsonGenerator, lVar);
            } else {
                gVar.serializeWithType(value, jsonGenerator, lVar, this._typeSerializer);
            }
        } else if (this._nullSerializer != null) {
            this._nullSerializer.serialize(null, jsonGenerator, lVar);
        } else {
            jsonGenerator.mo52591u();
        }
    }
}
