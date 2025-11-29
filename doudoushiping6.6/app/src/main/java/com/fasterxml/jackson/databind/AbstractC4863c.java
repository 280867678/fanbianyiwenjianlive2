package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.annotation.AbstractC4738ab;
import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.databind.cfg.AbstractC4867c;
import com.fasterxml.jackson.databind.cfg.MapperConfig;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.introspect.C4954n;
import com.fasterxml.jackson.databind.type.TypeFactory;
import com.fasterxml.jackson.databind.util.AbstractC5109i;
import com.fasterxml.jackson.databind.util.C5105g;
import java.lang.reflect.Type;
import java.util.Locale;
import java.util.TimeZone;

/* renamed from: com.fasterxml.jackson.databind.c */
/* loaded from: classes3.dex */
public abstract class AbstractC4863c {

    /* renamed from: a */
    private static final int f14523a = 500;

    public abstract boolean canOverrideAccessModifiers();

    public abstract Class<?> getActiveView();

    public abstract AnnotationIntrospector getAnnotationIntrospector();

    public abstract Object getAttribute(Object obj);

    public abstract MapperConfig<?> getConfig();

    public abstract JsonFormat.Value getDefaultPropertyFormat(Class<?> cls);

    public abstract Locale getLocale();

    public abstract TimeZone getTimeZone();

    public abstract TypeFactory getTypeFactory();

    protected abstract JsonMappingException invalidTypeIdException(JavaType javaType, String str, String str2);

    public abstract boolean isEnabled(MapperFeature mapperFeature);

    public abstract <T> T reportBadDefinition(JavaType javaType, String str) throws JsonMappingException;

    public abstract AbstractC4863c setAttribute(Object obj, Object obj2);

    public JavaType constructType(Type type) {
        if (type == null) {
            return null;
        }
        return getTypeFactory().constructType(type);
    }

    public JavaType constructSpecializedType(JavaType javaType, Class<?> cls) {
        return javaType.getRawClass() == cls ? javaType : getConfig().constructSpecializedType(javaType, cls);
    }

    public JavaType resolveSubType(JavaType javaType, String str) throws JsonMappingException {
        if (str.indexOf(60) > 0) {
            JavaType constructFromCanonical = getTypeFactory().constructFromCanonical(str);
            if (constructFromCanonical.isTypeOrSubTypeOf(javaType.getRawClass())) {
                return constructFromCanonical;
            }
        } else {
            try {
                Class<?> findClass = getTypeFactory().findClass(str);
                if (javaType.isTypeOrSuperTypeOf(findClass)) {
                    return getTypeFactory().constructSpecializedType(javaType, findClass);
                }
            } catch (ClassNotFoundException unused) {
                return null;
            } catch (Exception e) {
                throw invalidTypeIdException(javaType, str, String.format("problem: (%s) %s", e.getClass().getName(), C5105g.m52760h(e)));
            }
        }
        throw invalidTypeIdException(javaType, str, "Not a subtype");
    }

    public ObjectIdGenerator<?> objectIdGeneratorInstance(AbstractC4937a aVar, C4954n nVar) throws JsonMappingException {
        Class<? extends ObjectIdGenerator<?>> d = nVar.m53409d();
        MapperConfig<?> config = getConfig();
        AbstractC4867c handlerInstantiator = config.getHandlerInstantiator();
        ObjectIdGenerator<?> d2 = handlerInstantiator == null ? null : handlerInstantiator.m53803d(config, aVar, d);
        if (d2 == null) {
            d2 = (ObjectIdGenerator) C5105g.m52781b(d, config.canOverrideAccessModifiers());
        }
        return d2.forScope(nVar.m53410c());
    }

    public AbstractC4738ab objectIdResolverInstance(AbstractC4937a aVar, C4954n nVar) {
        Class<? extends AbstractC4738ab> e = nVar.m53408e();
        MapperConfig<?> config = getConfig();
        AbstractC4867c handlerInstantiator = config.getHandlerInstantiator();
        AbstractC4738ab e2 = handlerInstantiator == null ? null : handlerInstantiator.m53802e(config, aVar, e);
        return e2 == null ? (AbstractC4738ab) C5105g.m52781b(e, config.canOverrideAccessModifiers()) : e2;
    }

    public AbstractC5109i<Object, Object> converterInstance(AbstractC4937a aVar, Object obj) throws JsonMappingException {
        AbstractC5109i<?, ?> iVar = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof AbstractC5109i) {
            return (AbstractC5109i) obj;
        }
        if (obj instanceof Class) {
            Class<?> cls = (Class) obj;
            if (cls == AbstractC5109i.AbstractC5110a.class || C5105g.m52765f(cls)) {
                return null;
            }
            if (AbstractC5109i.class.isAssignableFrom(cls)) {
                MapperConfig<?> config = getConfig();
                AbstractC4867c handlerInstantiator = config.getHandlerInstantiator();
                if (handlerInstantiator != null) {
                    iVar = handlerInstantiator.m53800g(config, aVar, cls);
                }
                return iVar == null ? (AbstractC5109i) C5105g.m52781b(cls, config.canOverrideAccessModifiers()) : iVar;
            }
            throw new IllegalStateException("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<Converter>");
        }
        throw new IllegalStateException("AnnotationIntrospector returned Converter definition of type " + obj.getClass().getName() + "; expected type Converter or Class<Converter> instead");
    }

    public <T> T reportBadDefinition(Class<?> cls, String str) throws JsonMappingException {
        return (T) reportBadDefinition(constructType(cls), str);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final String _format(String str, Object... objArr) {
        return objArr.length > 0 ? String.format(str, objArr) : str;
    }

    protected final String _truncate(String str) {
        if (str == null) {
            return "";
        }
        if (str.length() <= 500) {
            return str;
        }
        return str.substring(0, 500) + "]...[" + str.substring(str.length() - 500);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String _quotedString(String str) {
        return str == null ? "[N/A]" : String.format("\"%s\"", _truncate(str));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public String _colonConcat(String str, String str2) {
        if (str2 == null) {
            return str;
        }
        return str + ": " + str2;
    }

    protected String _desc(String str) {
        return str == null ? "[N/A]" : _truncate(str);
    }
}
