package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.p082a.FieldInfo;
import com.alibaba.fastjson.p082a.IdentityHashMap;
import com.alibaba.fastjson.p082a.TypeUtils;
import com.alibaba.fastjson.parser.p083a.FieldDeserializer;
import com.alibaba.fastjson.parser.p083a.ObjectDeserializer;
import com.alibaba.fastjson.serializer.ArrayCodec;
import com.alibaba.fastjson.serializer.BigDecimalCodec;
import com.alibaba.fastjson.serializer.BooleanCodec;
import com.alibaba.fastjson.serializer.CollectionCodec;
import com.alibaba.fastjson.serializer.DateCodec;
import com.alibaba.fastjson.serializer.IntegerCodec;
import com.alibaba.fastjson.serializer.MiscCodec;
import com.alibaba.fastjson.serializer.NumberCodec;
import com.alibaba.fastjson.serializer.StringCodec;
import java.io.Closeable;
import java.io.Serializable;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.TreeMap;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.regex.Pattern;

/* renamed from: com.alibaba.fastjson.parser.l */
/* loaded from: classes.dex */
public class ParserConfig {

    /* renamed from: c */
    public ClassLoader f9275c;

    /* renamed from: d */
    public PropertyNamingStrategy f9276d;

    /* renamed from: e */
    public boolean f9277e;

    /* renamed from: f */
    private static long[] f9273f = {-7600952144447537354L, -4082057040235125754L, -2364987994247679115L, -676156662527871184L, -254670111376247151L, 1502845958873959152L, 4147696707147271408L, 5347909877633654828L, 5751393439502795295L, 7702607466162283393L};

    /* renamed from: a */
    public static ParserConfig f9272a = new ParserConfig();

    /* renamed from: g */
    private final IdentityHashMap<ObjectDeserializer> f9278g = new IdentityHashMap<>(1024);

    /* renamed from: b */
    public final SymbolTable f9274b = new SymbolTable(16384);

    /* renamed from: a */
    public static ParserConfig m29413a() {
        return f9272a;
    }

    public ParserConfig() {
        this.f9278g.m29615a(SimpleDateFormat.class, MiscCodec.f9340a);
        this.f9278g.m29615a(Date.class, DateCodec.f9308a);
        this.f9278g.m29615a(Calendar.class, DateCodec.f9308a);
        this.f9278g.m29615a(Map.class, MapDeserializer.f9266a);
        this.f9278g.m29615a(HashMap.class, MapDeserializer.f9266a);
        this.f9278g.m29615a(LinkedHashMap.class, MapDeserializer.f9266a);
        this.f9278g.m29615a(TreeMap.class, MapDeserializer.f9266a);
        this.f9278g.m29615a(ConcurrentMap.class, MapDeserializer.f9266a);
        this.f9278g.m29615a(ConcurrentHashMap.class, MapDeserializer.f9266a);
        this.f9278g.m29615a(Collection.class, CollectionCodec.f9307a);
        this.f9278g.m29615a(List.class, CollectionCodec.f9307a);
        this.f9278g.m29615a(ArrayList.class, CollectionCodec.f9307a);
        this.f9278g.m29615a(Object.class, JavaObjectDeserializer.f9262a);
        this.f9278g.m29615a(String.class, StringCodec.f9298a);
        this.f9278g.m29615a(Character.TYPE, MiscCodec.f9340a);
        this.f9278g.m29615a(Character.class, MiscCodec.f9340a);
        this.f9278g.m29615a(Byte.TYPE, NumberCodec.f9341a);
        this.f9278g.m29615a(Byte.class, NumberCodec.f9341a);
        this.f9278g.m29615a(Short.TYPE, NumberCodec.f9341a);
        this.f9278g.m29615a(Short.class, NumberCodec.f9341a);
        this.f9278g.m29615a(Integer.TYPE, IntegerCodec.f9317a);
        this.f9278g.m29615a(Integer.class, IntegerCodec.f9317a);
        this.f9278g.m29615a(Long.TYPE, IntegerCodec.f9317a);
        this.f9278g.m29615a(Long.class, IntegerCodec.f9317a);
        this.f9278g.m29615a(BigInteger.class, BigDecimalCodec.f9305a);
        this.f9278g.m29615a(BigDecimal.class, BigDecimalCodec.f9305a);
        this.f9278g.m29615a(Float.TYPE, NumberCodec.f9341a);
        this.f9278g.m29615a(Float.class, NumberCodec.f9341a);
        this.f9278g.m29615a(Double.TYPE, NumberCodec.f9341a);
        this.f9278g.m29615a(Double.class, NumberCodec.f9341a);
        this.f9278g.m29615a(Boolean.TYPE, BooleanCodec.f9306a);
        this.f9278g.m29615a(Boolean.class, BooleanCodec.f9306a);
        this.f9278g.m29615a(Class.class, MiscCodec.f9340a);
        this.f9278g.m29615a(char[].class, ArrayCodec.f9299a);
        this.f9278g.m29615a(Object[].class, ArrayCodec.f9299a);
        this.f9278g.m29615a(UUID.class, MiscCodec.f9340a);
        this.f9278g.m29615a(TimeZone.class, MiscCodec.f9340a);
        this.f9278g.m29615a(Locale.class, MiscCodec.f9340a);
        this.f9278g.m29615a(Currency.class, MiscCodec.f9340a);
        this.f9278g.m29615a(URI.class, MiscCodec.f9340a);
        this.f9278g.m29615a(URL.class, MiscCodec.f9340a);
        this.f9278g.m29615a(Pattern.class, MiscCodec.f9340a);
        this.f9278g.m29615a(Charset.class, MiscCodec.f9340a);
        this.f9278g.m29615a(Number.class, NumberCodec.f9341a);
        this.f9278g.m29615a(StackTraceElement.class, MiscCodec.f9340a);
        this.f9278g.m29615a(Serializable.class, JavaObjectDeserializer.f9262a);
        this.f9278g.m29615a(Cloneable.class, JavaObjectDeserializer.f9262a);
        this.f9278g.m29615a(Comparable.class, JavaObjectDeserializer.f9262a);
        this.f9278g.m29615a(Closeable.class, JavaObjectDeserializer.f9262a);
    }

    /* renamed from: a */
    public ObjectDeserializer m29407a(Type type) {
        ObjectDeserializer a = this.f9278g.m29616a(type);
        if (a != null) {
            return a;
        }
        if (type instanceof Class) {
            return m29409a((Class) type, type);
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return m29409a((Class) rawType, type);
            }
            return m29407a(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return m29407a(upperBounds[0]);
            }
        }
        return JavaObjectDeserializer.f9262a;
    }

    /* renamed from: a */
    public ObjectDeserializer m29409a(Class<?> cls, Type type) {
        ObjectDeserializer fVar;
        JSONType jSONType;
        Class<?> mappingTo;
        ObjectDeserializer a = this.f9278g.m29616a(type);
        if (a != null) {
            return a;
        }
        if (type == null) {
            type = cls;
        }
        ObjectDeserializer a2 = this.f9278g.m29616a(type);
        if (a2 != null) {
            return a2;
        }
        if (!m29404c(cls) && (jSONType = (JSONType) cls.getAnnotation(JSONType.class)) != null && (mappingTo = jSONType.mappingTo()) != Void.class) {
            return m29409a(mappingTo, mappingTo);
        }
        if ((type instanceof WildcardType) || (type instanceof TypeVariable) || (type instanceof ParameterizedType)) {
            a2 = this.f9278g.m29616a(cls);
        }
        if (a2 != null) {
            return a2;
        }
        ObjectDeserializer a3 = this.f9278g.m29616a(type);
        if (a3 != null) {
            return a3;
        }
        if (cls.isEnum()) {
            fVar = new EnumDeserializer(cls);
        } else if (cls.isArray()) {
            fVar = ArrayCodec.f9299a;
        } else if (cls == Set.class || cls == HashSet.class || cls == Collection.class || cls == List.class || cls == ArrayList.class) {
            fVar = CollectionCodec.f9307a;
        } else if (Collection.class.isAssignableFrom(cls)) {
            fVar = CollectionCodec.f9307a;
        } else if (Map.class.isAssignableFrom(cls)) {
            fVar = MapDeserializer.f9266a;
        } else if (Throwable.class.isAssignableFrom(cls)) {
            fVar = new ThrowableDeserializer(this, cls);
        } else if (cls.getName().equals("android.net.Uri")) {
            fVar = MiscCodec.f9340a;
        } else {
            fVar = new JavaBeanDeserializer(this, cls, type);
        }
        m29406a(type, fVar);
        return fVar;
    }

    /* renamed from: a */
    public ObjectDeserializer m29411a(Class<?> cls) {
        return m29410a(cls, cls.getModifiers(), false, true, true, true);
    }

    /* renamed from: a */
    public ObjectDeserializer m29410a(Class<?> cls, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        ObjectDeserializer a = this.f9278g.m29616a(cls);
        if (a != null) {
            return a;
        }
        JavaBeanDeserializer fVar = new JavaBeanDeserializer(this, cls, cls, JavaBeanInfo.m29420a(cls, i, cls, z, z2, z3, z4, this.f9276d));
        m29406a(cls, fVar);
        return fVar;
    }

    /* renamed from: b */
    public boolean m29405b(Class cls) {
        return this.f9278g.m29616a(cls) != null;
    }

    /* renamed from: a */
    public FieldDeserializer m29412a(ParserConfig lVar, Class<?> cls, FieldInfo aVar) {
        Class<?> cls2 = aVar.f9106f;
        if (cls2 == List.class || cls2 == ArrayList.class || (cls2.isArray() && !cls2.getComponentType().isPrimitive())) {
            return new ListTypeFieldDeserializer(lVar, cls, aVar);
        }
        return new DefaultFieldDeserializer(lVar, cls, aVar);
    }

    /* renamed from: a */
    public void m29406a(Type type, ObjectDeserializer fVar) {
        this.f9278g.m29615a(type, fVar);
    }

    /* renamed from: c */
    public static boolean m29404c(Class<?> cls) {
        return cls.isPrimitive() || cls == Boolean.class || cls == Character.class || cls == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == BigInteger.class || cls == BigDecimal.class || cls == String.class || cls == Date.class || cls == java.sql.Date.class || cls == Time.class || cls == Timestamp.class;
    }

    /* renamed from: a */
    public Class<?> m29408a(String str, Class<?> cls, int i) {
        if (str == null) {
            return null;
        }
        if (str.length() < 128) {
            if (str.length() >= 3) {
                long charAt = (str.charAt(0) ^ (-3750763034362895579L)) * 1099511628211L;
                if (charAt == -5808493101479473382L) {
                    throw new JSONException("autoType is not support. " + str);
                } else if ((charAt ^ str.charAt(str.length() - 1)) * 1099511628211L != 655701488918567152L) {
                    long charAt2 = (((((str.charAt(0) ^ (-3750763034362895579L)) * 1099511628211L) ^ str.charAt(1)) * 1099511628211L) ^ str.charAt(2)) * 1099511628211L;
                    for (int i2 = 3; i2 < str.length(); i2++) {
                        charAt2 = (charAt2 ^ str.charAt(i2)) * 1099511628211L;
                        if (Arrays.binarySearch(f9273f, charAt2) >= 0 && TypeUtils.m29600a(str) == null) {
                            throw new JSONException("autoType is not support. " + str);
                        }
                    }
                    Class<?> a = TypeUtils.m29600a(str);
                    if (a != null) {
                        return a;
                    }
                    Class<?> a2 = this.f9278g.m29617a(str);
                    if (a2 != null) {
                        return a2;
                    }
                    Class<?> a3 = TypeUtils.m29597a(str, this.f9275c, false);
                    if (a3 == null || cls == null || a3 == HashMap.class) {
                        if (a3.isAnnotationPresent(JSONType.class)) {
                            TypeUtils.m29599a(str, a3);
                            return a3;
                        }
                        int i3 = Feature.SupportAutoType.mask;
                        if ((i & i3) == 0 && (i3 & JSON.DEFAULT_PARSER_FEATURE) == 0 && !this.f9277e) {
                            throw new JSONException("autoType is not support : " + str);
                        }
                        TypeUtils.m29599a(str, a3);
                        return a3;
                    } else if (cls.isAssignableFrom(a3)) {
                        TypeUtils.m29599a(str, a3);
                        return a3;
                    } else {
                        throw new JSONException("type not match. " + str + " -> " + cls.getName());
                    }
                } else {
                    throw new JSONException("autoType is not support. " + str);
                }
            }
        }
        throw new JSONException("autoType is not support. " + str);
    }
}
