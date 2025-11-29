package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.ser.std.MapSerializer;
import java.util.Map;

/* renamed from: com.fasterxml.jackson.databind.ser.a */
/* loaded from: classes3.dex */
public class C5048a {

    /* renamed from: a */
    protected final BeanProperty f14924a;

    /* renamed from: b */
    protected final AnnotatedMember f14925b;

    /* renamed from: c */
    protected AbstractC4926g<Object> f14926c;

    /* renamed from: d */
    protected MapSerializer f14927d;

    public C5048a(BeanProperty beanProperty, AnnotatedMember annotatedMember, AbstractC4926g<?> gVar) {
        this.f14925b = annotatedMember;
        this.f14924a = beanProperty;
        this.f14926c = gVar;
        if (gVar instanceof MapSerializer) {
            this.f14927d = (MapSerializer) gVar;
        }
    }

    /* renamed from: a */
    public void m53000a(SerializationConfig serializationConfig) {
        this.f14925b.fixAccess(serializationConfig.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    /* renamed from: a */
    public void m52998a(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar) throws Exception {
        Object value = this.f14925b.getValue(obj);
        if (value != null) {
            if (!(value instanceof Map)) {
                lVar.reportBadDefinition(this.f14924a.getType(), String.format("Value returned by 'any-getter' %s() not java.util.Map but %s", this.f14925b.getName(), value.getClass().getName()));
            }
            MapSerializer mapSerializer = this.f14927d;
            if (mapSerializer != null) {
                mapSerializer.serializeFields((Map) value, jsonGenerator, lVar);
            } else {
                this.f14926c.serialize(value, jsonGenerator, lVar);
            }
        }
    }

    /* renamed from: a */
    public void m52997a(Object obj, JsonGenerator jsonGenerator, AbstractC5020l lVar, AbstractC5056h hVar) throws Exception {
        Object value = this.f14925b.getValue(obj);
        if (value != null) {
            if (!(value instanceof Map)) {
                lVar.reportBadDefinition(this.f14924a.getType(), String.format("Value returned by 'any-getter' (%s()) not java.util.Map but %s", this.f14925b.getName(), value.getClass().getName()));
            }
            MapSerializer mapSerializer = this.f14927d;
            if (mapSerializer != null) {
                mapSerializer.serializeFilteredAnyProperties(lVar, jsonGenerator, obj, (Map) value, hVar, null);
            } else {
                this.f14926c.serialize(value, jsonGenerator, lVar);
            }
        }
    }

    /* renamed from: a */
    public void m52999a(AbstractC5020l lVar) throws JsonMappingException {
        AbstractC4926g<?> gVar = this.f14926c;
        if (gVar instanceof AbstractC5052e) {
            AbstractC4926g<?> handlePrimaryContextualization = lVar.handlePrimaryContextualization(gVar, this.f14924a);
            this.f14926c = handlePrimaryContextualization;
            if (handlePrimaryContextualization instanceof MapSerializer) {
                this.f14927d = (MapSerializer) handlePrimaryContextualization;
            }
        }
    }
}
