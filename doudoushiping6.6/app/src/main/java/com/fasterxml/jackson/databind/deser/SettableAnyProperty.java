package com.fasterxml.jackson.databind.deser;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.core.JsonToken;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.BeanProperty;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.DeserializationContext;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.MapperFeature;
import com.fasterxml.jackson.databind.deser.impl.C4902g;
import com.fasterxml.jackson.databind.introspect.AnnotatedField;
import com.fasterxml.jackson.databind.introspect.AnnotatedMember;
import com.fasterxml.jackson.databind.introspect.AnnotatedMethod;
import com.fasterxml.jackson.databind.jsontype.AbstractC5000b;
import com.fasterxml.jackson.databind.util.C5105g;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes3.dex */
public class SettableAnyProperty implements Serializable {
    private static final long serialVersionUID = 1;
    protected final AbstractC4928h _keyDeserializer;
    protected final BeanProperty _property;
    protected final AnnotatedMember _setter;
    final boolean _setterIsField;
    protected final JavaType _type;
    protected AbstractC4869d<Object> _valueDeserializer;
    protected final AbstractC5000b _valueTypeDeserializer;

    public SettableAnyProperty(BeanProperty beanProperty, AnnotatedMember annotatedMember, JavaType javaType, AbstractC4928h hVar, AbstractC4869d<Object> dVar, AbstractC5000b bVar) {
        this._property = beanProperty;
        this._setter = annotatedMember;
        this._type = javaType;
        this._valueDeserializer = dVar;
        this._valueTypeDeserializer = bVar;
        this._keyDeserializer = hVar;
        this._setterIsField = annotatedMember instanceof AnnotatedField;
    }

    @Deprecated
    public SettableAnyProperty(BeanProperty beanProperty, AnnotatedMember annotatedMember, JavaType javaType, AbstractC4869d<Object> dVar, AbstractC5000b bVar) {
        this(beanProperty, annotatedMember, javaType, null, dVar, bVar);
    }

    public SettableAnyProperty withValueDeserializer(AbstractC4869d<Object> dVar) {
        return new SettableAnyProperty(this._property, this._setter, this._type, this._keyDeserializer, dVar, this._valueTypeDeserializer);
    }

    public void fixAccess(DeserializationConfig deserializationConfig) {
        this._setter.fixAccess(deserializationConfig.isEnabled(MapperFeature.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    Object readResolve() {
        AnnotatedMember annotatedMember = this._setter;
        if (annotatedMember != null && annotatedMember.getAnnotated() != null) {
            return this;
        }
        throw new IllegalArgumentException("Missing method (broken JDK (de)serialization?)");
    }

    public BeanProperty getProperty() {
        return this._property;
    }

    public boolean hasValueDeserializer() {
        return this._valueDeserializer != null;
    }

    public JavaType getType() {
        return this._type;
    }

    public final void deserializeAndSet(JsonParser jsonParser, DeserializationContext deserializationContext, Object obj, String str) throws IOException {
        try {
            set(obj, this._keyDeserializer == null ? str : this._keyDeserializer.deserializeKey(str, deserializationContext), deserialize(jsonParser, deserializationContext));
        } catch (UnresolvedForwardReference e) {
            if (this._valueDeserializer.getObjectIdReader() != null) {
                e.getRoid().m53626a((C4902g.AbstractC4903a) new C4874a(this, e, this._type.getRawClass(), obj, str));
                return;
            }
            throw JsonMappingException.from(jsonParser, "Unresolved forward reference but no identity info.", e);
        }
    }

    public Object deserialize(JsonParser jsonParser, DeserializationContext deserializationContext) throws IOException {
        if (jsonParser.mo53940w() == JsonToken.VALUE_NULL) {
            return this._valueDeserializer.getNullValue(deserializationContext);
        }
        AbstractC5000b bVar = this._valueTypeDeserializer;
        if (bVar != null) {
            return this._valueDeserializer.deserializeWithType(jsonParser, deserializationContext, bVar);
        }
        return this._valueDeserializer.deserialize(jsonParser, deserializationContext);
    }

    public void set(Object obj, Object obj2, Object obj3) throws IOException {
        try {
            if (this._setterIsField) {
                Map map = (Map) ((AnnotatedField) this._setter).getValue(obj);
                if (map != null) {
                    map.put(obj2, obj3);
                }
            } else {
                ((AnnotatedMethod) this._setter).callOnWith(obj, obj2, obj3);
            }
        } catch (Exception e) {
            _throwAsIOE(e, obj2, obj3);
        }
    }

    protected void _throwAsIOE(Exception exc, Object obj, Object obj2) throws IOException {
        if (exc instanceof IllegalArgumentException) {
            String d = C5105g.m52770d(obj2);
            StringBuilder sb = new StringBuilder("Problem deserializing \"any\" property '");
            sb.append(obj);
            sb.append("' of class " + m53780a() + " (expected type: ");
            sb.append(this._type);
            sb.append("; actual type: ");
            sb.append(d);
            sb.append(")");
            String h = C5105g.m52760h(exc);
            if (h != null) {
                sb.append(", problem: ");
                sb.append(h);
            } else {
                sb.append(" (no error message provided)");
            }
            throw new JsonMappingException((Closeable) null, sb.toString(), exc);
        }
        C5105g.m52772c((Throwable) exc);
        C5105g.m52778b((Throwable) exc);
        Throwable d2 = C5105g.m52769d((Throwable) exc);
        throw new JsonMappingException((Closeable) null, C5105g.m52760h(d2), d2);
    }

    /* renamed from: a */
    private String m53780a() {
        return this._setter.getDeclaringClass().getName();
    }

    public String toString() {
        return "[any property on class " + m53780a() + "]";
    }

    /* renamed from: com.fasterxml.jackson.databind.deser.SettableAnyProperty$a */
    /* loaded from: classes4.dex */
    private static class C4874a extends C4902g.AbstractC4903a {

        /* renamed from: a */
        private final SettableAnyProperty f14541a;

        /* renamed from: b */
        private final Object f14542b;

        /* renamed from: c */
        private final String f14543c;

        public C4874a(SettableAnyProperty settableAnyProperty, UnresolvedForwardReference unresolvedForwardReference, Class<?> cls, Object obj, String str) {
            super(unresolvedForwardReference, cls);
            this.f14541a = settableAnyProperty;
            this.f14542b = obj;
            this.f14543c = str;
        }

        @Override // com.fasterxml.jackson.databind.deser.impl.C4902g.AbstractC4903a
        /* renamed from: a */
        public void mo53603a(Object obj, Object obj2) throws IOException {
            if (m53618b(obj)) {
                this.f14541a.set(this.f14542b, this.f14543c, obj2);
                return;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj.toString() + "] that wasn't previously registered.");
        }
    }
}
