package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.p089a.FieldInfo;
import com.alibaba.fastjson.p089a.IdentityHashMap;
import com.alibaba.fastjson.p089a.TypeUtils;
import com.alibaba.fastjson.parser.p090a.FieldDeserializer;
import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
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
    public ClassLoader f10805c;

    /* renamed from: d */
    public PropertyNamingStrategy f10806d;

    /* renamed from: e */
    public boolean f10807e;

    /* renamed from: f */
    private static long[] f10803f = {-7600952144447537354L, -4082057040235125754L, -2364987994247679115L, -676156662527871184L, -254670111376247151L, 1502845958873959152L, 4147696707147271408L, 5347909877633654828L, 5751393439502795295L, 7702607466162283393L};

    /* renamed from: a */
    public static ParserConfig f10802a = new ParserConfig();

    /* renamed from: g */
    private final IdentityHashMap<ObjectDeserializer> f10808g = new IdentityHashMap<>(1024);

    /* renamed from: b */
    public final SymbolTable f10804b = new SymbolTable(16384);

    /* renamed from: a */
    public static ParserConfig m33257a() {
        return f10802a;
    }

    public ParserConfig() {
        this.f10808g.m33459a(SimpleDateFormat.class, MiscCodec.f10870a);
        this.f10808g.m33459a(Date.class, DateCodec.f10838a);
        this.f10808g.m33459a(Calendar.class, DateCodec.f10838a);
        this.f10808g.m33459a(Map.class, MapDeserializer.f10796a);
        this.f10808g.m33459a(HashMap.class, MapDeserializer.f10796a);
        this.f10808g.m33459a(LinkedHashMap.class, MapDeserializer.f10796a);
        this.f10808g.m33459a(TreeMap.class, MapDeserializer.f10796a);
        this.f10808g.m33459a(ConcurrentMap.class, MapDeserializer.f10796a);
        this.f10808g.m33459a(ConcurrentHashMap.class, MapDeserializer.f10796a);
        this.f10808g.m33459a(Collection.class, CollectionCodec.f10837a);
        this.f10808g.m33459a(List.class, CollectionCodec.f10837a);
        this.f10808g.m33459a(ArrayList.class, CollectionCodec.f10837a);
        this.f10808g.m33459a(Object.class, JavaObjectDeserializer.f10792a);
        this.f10808g.m33459a(String.class, StringCodec.f10828a);
        this.f10808g.m33459a(Character.TYPE, MiscCodec.f10870a);
        this.f10808g.m33459a(Character.class, MiscCodec.f10870a);
        this.f10808g.m33459a(Byte.TYPE, NumberCodec.f10871a);
        this.f10808g.m33459a(Byte.class, NumberCodec.f10871a);
        this.f10808g.m33459a(Short.TYPE, NumberCodec.f10871a);
        this.f10808g.m33459a(Short.class, NumberCodec.f10871a);
        this.f10808g.m33459a(Integer.TYPE, IntegerCodec.f10847a);
        this.f10808g.m33459a(Integer.class, IntegerCodec.f10847a);
        this.f10808g.m33459a(Long.TYPE, IntegerCodec.f10847a);
        this.f10808g.m33459a(Long.class, IntegerCodec.f10847a);
        this.f10808g.m33459a(BigInteger.class, BigDecimalCodec.f10835a);
        this.f10808g.m33459a(BigDecimal.class, BigDecimalCodec.f10835a);
        this.f10808g.m33459a(Float.TYPE, NumberCodec.f10871a);
        this.f10808g.m33459a(Float.class, NumberCodec.f10871a);
        this.f10808g.m33459a(Double.TYPE, NumberCodec.f10871a);
        this.f10808g.m33459a(Double.class, NumberCodec.f10871a);
        this.f10808g.m33459a(Boolean.TYPE, BooleanCodec.f10836a);
        this.f10808g.m33459a(Boolean.class, BooleanCodec.f10836a);
        this.f10808g.m33459a(Class.class, MiscCodec.f10870a);
        this.f10808g.m33459a(char[].class, ArrayCodec.f10829a);
        this.f10808g.m33459a(Object[].class, ArrayCodec.f10829a);
        this.f10808g.m33459a(UUID.class, MiscCodec.f10870a);
        this.f10808g.m33459a(TimeZone.class, MiscCodec.f10870a);
        this.f10808g.m33459a(Locale.class, MiscCodec.f10870a);
        this.f10808g.m33459a(Currency.class, MiscCodec.f10870a);
        this.f10808g.m33459a(URI.class, MiscCodec.f10870a);
        this.f10808g.m33459a(URL.class, MiscCodec.f10870a);
        this.f10808g.m33459a(Pattern.class, MiscCodec.f10870a);
        this.f10808g.m33459a(Charset.class, MiscCodec.f10870a);
        this.f10808g.m33459a(Number.class, NumberCodec.f10871a);
        this.f10808g.m33459a(StackTraceElement.class, MiscCodec.f10870a);
        this.f10808g.m33459a(Serializable.class, JavaObjectDeserializer.f10792a);
        this.f10808g.m33459a(Cloneable.class, JavaObjectDeserializer.f10792a);
        this.f10808g.m33459a(Comparable.class, JavaObjectDeserializer.f10792a);
        this.f10808g.m33459a(Closeable.class, JavaObjectDeserializer.f10792a);
    }

    /* renamed from: a */
    public ObjectDeserializer m33251a(Type type) {
        ObjectDeserializer a = this.f10808g.m33460a(type);
        if (a != null) {
            return a;
        }
        if (type instanceof Class) {
            return m33253a((Class) type, type);
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return m33253a((Class) rawType, type);
            }
            return m33251a(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return m33251a(upperBounds[0]);
            }
        }
        return JavaObjectDeserializer.f10792a;
    }

    /* renamed from: a */
    public ObjectDeserializer m33253a(Class<?> cls, Type type) {
        ObjectDeserializer fVar;
        JSONType jSONType;
        Class<?> mappingTo;
        ObjectDeserializer a = this.f10808g.m33460a(type);
        if (a != null) {
            return a;
        }
        if (type == null) {
            type = cls;
        }
        ObjectDeserializer a2 = this.f10808g.m33460a(type);
        if (a2 != null) {
            return a2;
        }
        if (!m33248c(cls) && (jSONType = (JSONType) cls.getAnnotation(JSONType.class)) != null && (mappingTo = jSONType.mappingTo()) != Void.class) {
            return m33253a(mappingTo, mappingTo);
        }
        if ((type instanceof WildcardType) || (type instanceof TypeVariable) || (type instanceof ParameterizedType)) {
            a2 = this.f10808g.m33460a(cls);
        }
        if (a2 != null) {
            return a2;
        }
        ObjectDeserializer a3 = this.f10808g.m33460a(type);
        if (a3 != null) {
            return a3;
        }
        if (cls.isEnum()) {
            fVar = new EnumDeserializer(cls);
        } else if (cls.isArray()) {
            fVar = ArrayCodec.f10829a;
        } else if (cls == Set.class || cls == HashSet.class || cls == Collection.class || cls == List.class || cls == ArrayList.class) {
            fVar = CollectionCodec.f10837a;
        } else if (Collection.class.isAssignableFrom(cls)) {
            fVar = CollectionCodec.f10837a;
        } else if (Map.class.isAssignableFrom(cls)) {
            fVar = MapDeserializer.f10796a;
        } else if (Throwable.class.isAssignableFrom(cls)) {
            fVar = new ThrowableDeserializer(this, cls);
        } else if (cls.getName().equals("android.net.Uri")) {
            fVar = MiscCodec.f10870a;
        } else {
            fVar = new JavaBeanDeserializer(this, cls, type);
        }
        m33250a(type, fVar);
        return fVar;
    }

    /* renamed from: a */
    public ObjectDeserializer m33255a(Class<?> cls) {
        return m33254a(cls, cls.getModifiers(), false, true, true, true);
    }

    /* renamed from: a */
    public ObjectDeserializer m33254a(Class<?> cls, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        ObjectDeserializer a = this.f10808g.m33460a(cls);
        if (a != null) {
            return a;
        }
        JavaBeanDeserializer fVar = new JavaBeanDeserializer(this, cls, cls, JavaBeanInfo.m33264a(cls, i, cls, z, z2, z3, z4, this.f10806d));
        m33250a(cls, fVar);
        return fVar;
    }

    /* renamed from: b */
    public boolean m33249b(Class cls) {
        return this.f10808g.m33460a(cls) != null;
    }

    /* renamed from: a */
    public FieldDeserializer m33256a(ParserConfig lVar, Class<?> cls, FieldInfo aVar) {
        Class<?> cls2 = aVar.f10636f;
        if (cls2 == List.class || cls2 == ArrayList.class || (cls2.isArray() && !cls2.getComponentType().isPrimitive())) {
            return new ListTypeFieldDeserializer(lVar, cls, aVar);
        }
        return new DefaultFieldDeserializer(lVar, cls, aVar);
    }

    /* renamed from: a */
    public void m33250a(Type type, ObjectDeserializer fVar) {
        this.f10808g.m33459a(type, fVar);
    }

    /* renamed from: c */
    public static boolean m33248c(Class<?> cls) {
        return cls.isPrimitive() || cls == Boolean.class || cls == Character.class || cls == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == BigInteger.class || cls == BigDecimal.class || cls == String.class || cls == Date.class || cls == java.sql.Date.class || cls == Time.class || cls == Timestamp.class;
    }

    /* renamed from: a */
    public Class<?> m33252a(String str, Class<?> cls, int i) {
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
                        if (Arrays.binarySearch(f10803f, charAt2) >= 0 && TypeUtils.m33444a(str) == null) {
                            throw new JSONException("autoType is not support. " + str);
                        }
                    }
                    Class<?> a = TypeUtils.m33444a(str);
                    if (a != null) {
                        return a;
                    }
                    Class<?> a2 = this.f10808g.m33461a(str);
                    if (a2 != null) {
                        return a2;
                    }
                    Class<?> a3 = TypeUtils.m33441a(str, this.f10805c, false);
                    if (a3 == null || cls == null || a3 == HashMap.class) {
                        if (a3.isAnnotationPresent(JSONType.class)) {
                            TypeUtils.m33443a(str, a3);
                            return a3;
                        }
                        int i3 = Feature.SupportAutoType.mask;
                        if ((i & i3) == 0 && (i3 & JSON.DEFAULT_PARSER_FEATURE) == 0 && !this.f10807e) {
                            throw new JSONException("autoType is not support : " + str);
                        }
                        TypeUtils.m33443a(str, a3);
                        return a3;
                    } else if (cls.isAssignableFrom(a3)) {
                        TypeUtils.m33443a(str, a3);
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
