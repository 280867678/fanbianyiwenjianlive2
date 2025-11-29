package com.alibaba.fastjson.parser;

import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.h.a;
import com.alibaba.fastjson.h.b;
import com.alibaba.fastjson.parser.p.d;
import com.alibaba.fastjson.parser.p.f;
import com.alibaba.fastjson.serializer.b0;
import com.alibaba.fastjson.serializer.e;
import com.alibaba.fastjson.serializer.g;
import com.alibaba.fastjson.serializer.h;
import com.alibaba.fastjson.serializer.k;
import com.alibaba.fastjson.serializer.q;
import com.alibaba.fastjson.serializer.s;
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

/* compiled from: ParserConfig.java */
/* loaded from: classes.dex */
public class l {
    private static long[] f = {-7600952144447537354L, -4082057040235125754L, -2364987994247679115L, -676156662527871184L, -254670111376247151L, 1502845958873959152L, 4147696707147271408L, 5347909877633654828L, 5751393439502795295L, 7702607466162283393L};
    public static l g = new l();

    /* renamed from: a  reason: collision with root package name */
    private final b<f> f2970a = new b<>(1024);

    /* renamed from: b  reason: collision with root package name */
    public final n f2971b = new n(16384);

    /* renamed from: c  reason: collision with root package name */
    public ClassLoader f2972c;

    /* renamed from: d  reason: collision with root package name */
    public PropertyNamingStrategy f2973d;
    public boolean e;

    public l() {
        this.f2970a.a(SimpleDateFormat.class, q.f3012a);
        this.f2970a.a(Date.class, h.f3000a);
        this.f2970a.a(Calendar.class, h.f3000a);
        this.f2970a.a(Map.class, j.f2965a);
        this.f2970a.a(HashMap.class, j.f2965a);
        this.f2970a.a(LinkedHashMap.class, j.f2965a);
        this.f2970a.a(TreeMap.class, j.f2965a);
        this.f2970a.a(ConcurrentMap.class, j.f2965a);
        this.f2970a.a(ConcurrentHashMap.class, j.f2965a);
        this.f2970a.a(Collection.class, g.f2999a);
        this.f2970a.a(List.class, g.f2999a);
        this.f2970a.a(ArrayList.class, g.f2999a);
        this.f2970a.a(Object.class, h.f2964a);
        this.f2970a.a(String.class, b0.f2991a);
        this.f2970a.a(Character.TYPE, q.f3012a);
        this.f2970a.a(Character.class, q.f3012a);
        this.f2970a.a(Byte.TYPE, s.f3013b);
        this.f2970a.a(Byte.class, s.f3013b);
        this.f2970a.a(Short.TYPE, s.f3013b);
        this.f2970a.a(Short.class, s.f3013b);
        this.f2970a.a(Integer.TYPE, k.f3003a);
        this.f2970a.a(Integer.class, k.f3003a);
        this.f2970a.a(Long.TYPE, k.f3003a);
        this.f2970a.a(Long.class, k.f3003a);
        this.f2970a.a(BigInteger.class, e.f2997a);
        this.f2970a.a(BigDecimal.class, e.f2997a);
        this.f2970a.a(Float.TYPE, s.f3013b);
        this.f2970a.a(Float.class, s.f3013b);
        this.f2970a.a(Double.TYPE, s.f3013b);
        this.f2970a.a(Double.class, s.f3013b);
        this.f2970a.a(Boolean.TYPE, com.alibaba.fastjson.serializer.f.f2998a);
        this.f2970a.a(Boolean.class, com.alibaba.fastjson.serializer.f.f2998a);
        this.f2970a.a(Class.class, q.f3012a);
        this.f2970a.a(char[].class, com.alibaba.fastjson.serializer.b.f2990a);
        this.f2970a.a(Object[].class, com.alibaba.fastjson.serializer.b.f2990a);
        this.f2970a.a(UUID.class, q.f3012a);
        this.f2970a.a(TimeZone.class, q.f3012a);
        this.f2970a.a(Locale.class, q.f3012a);
        this.f2970a.a(Currency.class, q.f3012a);
        this.f2970a.a(URI.class, q.f3012a);
        this.f2970a.a(URL.class, q.f3012a);
        this.f2970a.a(Pattern.class, q.f3012a);
        this.f2970a.a(Charset.class, q.f3012a);
        this.f2970a.a(Number.class, s.f3013b);
        this.f2970a.a(StackTraceElement.class, q.f3012a);
        this.f2970a.a(Serializable.class, h.f2964a);
        this.f2970a.a(Cloneable.class, h.f2964a);
        this.f2970a.a(Comparable.class, h.f2964a);
        this.f2970a.a(Closeable.class, h.f2964a);
    }

    public static l a() {
        return g;
    }

    public static boolean c(Class<?> cls) {
        return cls.isPrimitive() || cls == Boolean.class || cls == Character.class || cls == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == BigInteger.class || cls == BigDecimal.class || cls == String.class || cls == Date.class || cls == java.sql.Date.class || cls == Time.class || cls == Timestamp.class;
    }

    public f b(Class<?> cls) {
        return a(cls, cls.getModifiers(), false, true, true, true);
    }

    public f a(Type type) {
        f a2 = this.f2970a.a(type);
        if (a2 != null) {
            return a2;
        }
        if (type instanceof Class) {
            return a((Class) type, type);
        }
        if (type instanceof ParameterizedType) {
            Type rawType = ((ParameterizedType) type).getRawType();
            if (rawType instanceof Class) {
                return a((Class) rawType, type);
            }
            return a(rawType);
        }
        if (type instanceof WildcardType) {
            Type[] upperBounds = ((WildcardType) type).getUpperBounds();
            if (upperBounds.length == 1) {
                return a(upperBounds[0]);
            }
        }
        return h.f2964a;
    }

    public f a(Class<?> cls, Type type) {
        f fVar;
        JSONType jSONType;
        Class<?> mappingTo;
        f a2 = this.f2970a.a(type);
        if (a2 != null) {
            return a2;
        }
        if (type == null) {
            type = cls;
        }
        f a3 = this.f2970a.a(type);
        if (a3 != null) {
            return a3;
        }
        if (!c(cls) && (jSONType = (JSONType) cls.getAnnotation(JSONType.class)) != null && (mappingTo = jSONType.mappingTo()) != Void.class) {
            return a(mappingTo, mappingTo);
        }
        if ((type instanceof WildcardType) || (type instanceof TypeVariable) || (type instanceof ParameterizedType)) {
            a3 = this.f2970a.a(cls);
        }
        if (a3 != null) {
            return a3;
        }
        f a4 = this.f2970a.a(type);
        if (a4 != null) {
            return a4;
        }
        if (cls.isEnum()) {
            fVar = new c(cls);
        } else if (cls.isArray()) {
            fVar = com.alibaba.fastjson.serializer.b.f2990a;
        } else if (cls == Set.class || cls == HashSet.class || cls == Collection.class || cls == List.class || cls == ArrayList.class) {
            fVar = g.f2999a;
        } else if (Collection.class.isAssignableFrom(cls)) {
            fVar = g.f2999a;
        } else if (Map.class.isAssignableFrom(cls)) {
            fVar = j.f2965a;
        } else if (Throwable.class.isAssignableFrom(cls)) {
            fVar = new o(this, cls);
        } else if (cls.getName().equals("android.net.Uri")) {
            fVar = q.f3012a;
        } else {
            fVar = new f(this, cls, type);
        }
        a(type, fVar);
        return fVar;
    }

    public f a(Class<?> cls, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        f a2 = this.f2970a.a(cls);
        if (a2 != null) {
            return a2;
        }
        f fVar = new f(this, cls, cls, g.a(cls, i, cls, z, z2, z3, z4, this.f2973d));
        a(cls, fVar);
        return fVar;
    }

    public boolean a(Class cls) {
        return this.f2970a.a(cls) != null;
    }

    public d a(l lVar, Class<?> cls, a aVar) {
        Class<?> cls2 = aVar.u0;
        if (cls2 == List.class || cls2 == ArrayList.class || (cls2.isArray() && !cls2.getComponentType().isPrimitive())) {
            return new i(lVar, cls, aVar);
        }
        return new a(lVar, cls, aVar);
    }

    public void a(Type type, f fVar) {
        this.f2970a.a(type, fVar);
    }

    public Class<?> a(String str, Class<?> cls, int i) {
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
                        if (Arrays.binarySearch(f, charAt2) >= 0 && com.alibaba.fastjson.h.d.c(str) == null) {
                            throw new JSONException("autoType is not support. " + str);
                        }
                    }
                    Class<?> c2 = com.alibaba.fastjson.h.d.c(str);
                    if (c2 != null) {
                        return c2;
                    }
                    Class<?> a2 = this.f2970a.a(str);
                    if (a2 != null) {
                        return a2;
                    }
                    Class<?> a3 = com.alibaba.fastjson.h.d.a(str, this.f2972c, false);
                    if (a3 == null || cls == null || a3 == HashMap.class) {
                        if (a3.isAnnotationPresent(JSONType.class)) {
                            com.alibaba.fastjson.h.d.a(str, a3);
                            return a3;
                        }
                        int i3 = Feature.SupportAutoType.mask;
                        if ((i & i3) == 0 && (i3 & com.alibaba.fastjson.a.DEFAULT_PARSER_FEATURE) == 0 && !this.e) {
                            throw new JSONException("autoType is not support : " + str);
                        }
                        com.alibaba.fastjson.h.d.a(str, a3);
                        return a3;
                    } else if (cls.isAssignableFrom(a3)) {
                        com.alibaba.fastjson.h.d.a(str, a3);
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
