package com.alibaba.fastjson.p089a;

import androidx.exifinterface.media.ExifInterface;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONException;
import com.alibaba.fastjson.JSONObject;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.annotation.JSONField;
import com.alibaba.fastjson.annotation.JSONType;
import com.alibaba.fastjson.parser.JSONLexer;
import com.alibaba.fastjson.parser.JavaBeanDeserializer;
import com.alibaba.fastjson.parser.ParserConfig;
import com.alibaba.fastjson.parser.p090a.ObjectDeserializer;
import com.alibaba.fastjson.serializer.SerializerFeature;
import com.alipay.sdk.util.C1705g;
import com.lzy.okgo.model.Progress;
import java.lang.annotation.Annotation;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.security.AccessControlException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Collection;
import java.util.Collections;
import java.util.Currency;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.alibaba.fastjson.a.d */
/* loaded from: classes.dex */
public class TypeUtils {

    /* renamed from: a */
    public static boolean f10657a = false;

    /* renamed from: b */
    private static boolean f10658b = true;

    /* renamed from: c */
    private static volatile Class f10659c;

    /* renamed from: d */
    private static volatile boolean f10660d;

    /* renamed from: e */
    private static volatile boolean f10661e;

    /* renamed from: f */
    private static volatile Constructor f10662f;

    /* renamed from: g */
    private static volatile Method f10663g;

    /* renamed from: h */
    private static volatile Method f10664h;

    /* renamed from: i */
    private static volatile Method f10665i;

    /* renamed from: j */
    private static volatile boolean f10666j;

    /* renamed from: k */
    private static volatile Map<Class, String[]> f10667k;

    /* renamed from: l */
    private static volatile boolean f10668l;

    /* renamed from: m */
    private static final ConcurrentMap<String, Class<?>> f10669m = new ConcurrentHashMap(36, 0.75f, 1);

    /* renamed from: a */
    public static boolean m33458a(Class cls) {
        if (f10659c == null && !f10660d) {
            try {
                f10659c = Class.forName("kotlin.Metadata");
            } catch (Throwable unused) {
                f10660d = true;
            }
        }
        if (f10659c == null) {
            return false;
        }
        return cls.isAnnotationPresent(f10659c);
    }

    /* renamed from: a */
    private static boolean m33455a(Class cls, String str) {
        String[] strArr;
        if (f10667k == null && !f10668l) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put(Class.forName("kotlin.ranges.CharRange"), new String[]{"getEndInclusive", "isEmpty"});
                hashMap.put(Class.forName("kotlin.ranges.IntRange"), new String[]{"getEndInclusive", "isEmpty"});
                hashMap.put(Class.forName("kotlin.ranges.LongRange"), new String[]{"getEndInclusive", "isEmpty"});
                hashMap.put(Class.forName("kotlin.ranges.ClosedFloatRange"), new String[]{"getEndInclusive", "isEmpty"});
                hashMap.put(Class.forName("kotlin.ranges.ClosedDoubleRange"), new String[]{"getEndInclusive", "isEmpty"});
                f10667k = hashMap;
            } catch (Throwable unused) {
                f10668l = true;
            }
        }
        return (f10667k == null || (strArr = f10667k.get(cls)) == null || Arrays.binarySearch(strArr, str) < 0) ? false : true;
    }

    /* renamed from: b */
    public static String[] m33435b(Class cls) {
        if (f10662f == null && !f10661e) {
            try {
                Class<?> cls2 = Class.forName("kotlin.reflect.jvm.internal.KClassImpl");
                f10662f = cls2.getConstructor(Class.class);
                f10663g = cls2.getMethod("getConstructors", new Class[0]);
                f10664h = Class.forName("kotlin.reflect.KFunction").getMethod("getParameters", new Class[0]);
                f10665i = Class.forName("kotlin.reflect.KParameter").getMethod("getName", new Class[0]);
            } catch (Throwable unused) {
                f10661e = true;
            }
        }
        if (f10662f == null || f10666j) {
            return null;
        }
        try {
            Iterator it = ((Iterable) f10663g.invoke(f10662f.newInstance(cls), new Object[0])).iterator();
            Object obj = null;
            while (it.hasNext()) {
                Object next = it.next();
                List list = (List) f10664h.invoke(next, new Object[0]);
                if (obj == null || list.size() != 0) {
                    obj = next;
                }
                it.hasNext();
            }
            List list2 = (List) f10664h.invoke(obj, new Object[0]);
            String[] strArr = new String[list2.size()];
            for (int i = 0; i < list2.size(); i++) {
                strArr[i] = (String) f10665i.invoke(list2.get(i), new Object[0]);
            }
            return strArr;
        } catch (Throwable unused2) {
            f10666j = true;
            return null;
        }
    }

    /* renamed from: a */
    public static final String m33450a(Object obj) {
        if (obj == null) {
            return null;
        }
        return obj.toString();
    }

    /* renamed from: b */
    public static final Byte m33433b(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Byte.valueOf(((Number) obj).byteValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            return Byte.valueOf(Byte.parseByte(str));
        }
        throw new JSONException("can not cast to byte, value : " + obj);
    }

    /* renamed from: c */
    public static final Character m33428c(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Character) {
            return (Character) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0) {
                return null;
            }
            if (str.length() == 1) {
                return Character.valueOf(str.charAt(0));
            }
            throw new JSONException("can not cast to byte, value : " + obj);
        }
        throw new JSONException("can not cast to byte, value : " + obj);
    }

    /* renamed from: d */
    public static final Short m33425d(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Short.valueOf(((Number) obj).shortValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            return Short.valueOf(Short.parseShort(str));
        }
        throw new JSONException("can not cast to short, value : " + obj);
    }

    /* renamed from: e */
    public static final BigDecimal m33423e(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigDecimal) {
            return (BigDecimal) obj;
        }
        if (obj instanceof BigInteger) {
            return new BigDecimal((BigInteger) obj);
        }
        String obj2 = obj.toString();
        if (obj2.length() == 0 || "null".equals(obj2)) {
            return null;
        }
        return new BigDecimal(obj2);
    }

    /* renamed from: f */
    public static final BigInteger m33422f(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        if ((obj instanceof Float) || (obj instanceof Double)) {
            return BigInteger.valueOf(((Number) obj).longValue());
        }
        String obj2 = obj.toString();
        if (obj2.length() == 0 || "null".equals(obj2)) {
            return null;
        }
        return new BigInteger(obj2);
    }

    /* renamed from: g */
    public static final Float m33421g(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Float.valueOf(((Number) obj).floatValue());
        }
        if (obj instanceof String) {
            String obj2 = obj.toString();
            if (obj2.length() == 0 || "null".equals(obj2)) {
                return null;
            }
            return Float.valueOf(Float.parseFloat(obj2));
        }
        throw new JSONException("can not cast to float, value : " + obj);
    }

    /* renamed from: h */
    public static final Double m33420h(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Double.valueOf(((Number) obj).doubleValue());
        }
        if (obj instanceof String) {
            String obj2 = obj.toString();
            if (obj2.length() == 0 || "null".equals(obj2) || "NULL".equals(obj2)) {
                return null;
            }
            return Double.valueOf(Double.parseDouble(obj2));
        }
        throw new JSONException("can not cast to double, value : " + obj);
    }

    /* renamed from: i */
    public static final Date m33419i(Object obj) {
        String str;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Calendar) {
            return ((Calendar) obj).getTime();
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        long j = -1;
        if (obj instanceof Number) {
            j = ((Number) obj).longValue();
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.indexOf(45) != -1) {
                if (str2.length() == JSON.DEFFAULT_DATE_FORMAT.length()) {
                    str = JSON.DEFFAULT_DATE_FORMAT;
                } else if (str2.length() == 10) {
                    str = "yyyy-MM-dd";
                } else if (str2.length() == 19) {
                    str = "yyyy-MM-dd HH:mm:ss";
                } else {
                    str = (str2.length() == 29 && str2.charAt(26) == ':' && str2.charAt(28) == '0') ? "yyyy-MM-dd'T'HH:mm:ss.SSSXXX" : "yyyy-MM-dd HH:mm:ss.SSS";
                }
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, JSON.defaultLocale);
                simpleDateFormat.setTimeZone(JSON.defaultTimeZone);
                try {
                    return simpleDateFormat.parse(str2);
                } catch (ParseException unused) {
                    throw new JSONException("can not cast to Date, value : " + str2);
                }
            } else if (str2.length() == 0 || "null".equals(str2)) {
                return null;
            } else {
                j = Long.parseLong(str2);
            }
        }
        if (j >= 0) {
            return new Date(j);
        }
        throw new JSONException("can not cast to Date, value : " + obj);
    }

    /* renamed from: j */
    public static final Long m33418j(Object obj) {
        Calendar calendar = null;
        if (obj == null) {
            return null;
        }
        if (obj instanceof Number) {
            return Long.valueOf(((Number) obj).longValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            try {
                return Long.valueOf(Long.parseLong(str));
            } catch (NumberFormatException unused) {
                JSONLexer dVar = new JSONLexer(str);
                if (dVar.m33308b(false)) {
                    calendar = dVar.f10743u;
                }
                dVar.m33315b();
                if (calendar != null) {
                    return Long.valueOf(calendar.getTimeInMillis());
                }
            }
        }
        throw new JSONException("can not cast to long, value : " + obj);
    }

    /* renamed from: k */
    public static final Integer m33417k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Integer) {
            return (Integer) obj;
        }
        if (obj instanceof Number) {
            return Integer.valueOf(((Number) obj).intValue());
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            return Integer.valueOf(Integer.parseInt(str));
        }
        throw new JSONException("can not cast to int, value : " + obj);
    }

    /* renamed from: l */
    public static final byte[] m33416l(Object obj) {
        if (obj instanceof byte[]) {
            return (byte[]) obj;
        }
        if (obj instanceof String) {
            String str = (String) obj;
            return JSONLexer.m33319a(str, 0, str.length());
        }
        throw new JSONException("can not cast to int, value : " + obj);
    }

    /* renamed from: m */
    public static final Boolean m33415m(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Boolean) {
            return (Boolean) obj;
        }
        if (obj instanceof Number) {
            boolean z = true;
            if (((Number) obj).intValue() != 1) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
            if ("true".equalsIgnoreCase(str) || "1".equals(str)) {
                return Boolean.TRUE;
            }
            if ("false".equalsIgnoreCase(str) || "0".equals(str)) {
                return Boolean.FALSE;
            }
        }
        throw new JSONException("can not cast to int, value : " + obj);
    }

    /* renamed from: a */
    public static final <T> T m33449a(Object obj, Class<T> cls) {
        return (T) m33448a(obj, (Class<Object>) cls, ParserConfig.f10802a);
    }

    /* renamed from: a */
    public static final <T> T m33448a(Object obj, Class<T> cls, ParserConfig lVar) {
        return (T) m33447a(obj, cls, lVar, 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final <T> T m33447a(Object obj, Class<T> cls, ParserConfig lVar, int i) {
        T t;
        if (obj == 0) {
            return null;
        }
        if (cls == null) {
            throw new IllegalArgumentException("clazz is null");
        } else if (cls == obj.getClass()) {
            return obj;
        } else {
            if (!(obj instanceof Map)) {
                int i2 = 0;
                if (cls.isArray()) {
                    if (obj instanceof Collection) {
                        Collection<Object> collection = (Collection) obj;
                        T t2 = (T) Array.newInstance(cls.getComponentType(), collection.size());
                        for (Object obj2 : collection) {
                            Array.set(t2, i2, m33448a(obj2, (Class<Object>) cls.getComponentType(), lVar));
                            i2++;
                        }
                        return t2;
                    } else if (cls == byte[].class) {
                        return (T) m33416l(obj);
                    }
                }
                if (cls.isAssignableFrom(obj.getClass())) {
                    return obj;
                }
                if (cls == Boolean.TYPE || cls == Boolean.class) {
                    return (T) m33415m(obj);
                }
                if (cls == Byte.TYPE || cls == Byte.class) {
                    return (T) m33433b(obj);
                }
                if ((cls == Character.TYPE || cls == Character.class) && (obj instanceof String)) {
                    String str = (String) obj;
                    if (str.length() == 1) {
                        return (T) Character.valueOf(str.charAt(0));
                    }
                }
                if (cls == Short.TYPE || cls == Short.class) {
                    return (T) m33425d(obj);
                }
                if (cls == Integer.TYPE || cls == Integer.class) {
                    return (T) m33417k(obj);
                }
                if (cls == Long.TYPE || cls == Long.class) {
                    return (T) m33418j(obj);
                }
                if (cls == Float.TYPE || cls == Float.class) {
                    return (T) m33421g(obj);
                }
                if (cls == Double.TYPE || cls == Double.class) {
                    return (T) m33420h(obj);
                }
                if (cls == String.class) {
                    return (T) m33450a(obj);
                }
                if (cls == BigDecimal.class) {
                    return (T) m33423e(obj);
                }
                if (cls == BigInteger.class) {
                    return (T) m33422f(obj);
                }
                if (cls == Date.class) {
                    return (T) m33419i(obj);
                }
                if (cls.isEnum()) {
                    return (T) m33432b(obj, cls, lVar);
                }
                if (Calendar.class.isAssignableFrom(cls)) {
                    Date i3 = m33419i(obj);
                    if (cls == Calendar.class) {
                        t = (T) Calendar.getInstance(JSON.defaultTimeZone, JSON.defaultLocale);
                    } else {
                        try {
                            t = (T) ((Calendar) cls.newInstance());
                        } catch (Exception e) {
                            throw new JSONException("can not cast to : " + cls.getName(), e);
                        }
                    }
                    ((Calendar) t).setTime(i3);
                    return t;
                }
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (str2.length() == 0 || "null".equals(str2)) {
                        return null;
                    }
                    if (cls == Currency.class) {
                        return (T) Currency.getInstance(str2);
                    }
                }
                throw new JSONException("can not cast to : " + cls.getName());
            } else if (cls == Map.class) {
                return obj;
            } else {
                Map map = (Map) obj;
                return (cls != Object.class || map.containsKey(JSON.DEFAULT_TYPE_KEY)) ? (T) m33437a((Map<String, Object>) map, (Class<Object>) cls, lVar, i) : obj;
            }
        }
    }

    /* renamed from: b */
    public static final <T> T m33432b(Object obj, Class<T> cls, ParserConfig lVar) {
        try {
            if (obj instanceof String) {
                String str = (String) obj;
                if (str.length() == 0) {
                    return null;
                }
                return (T) Enum.valueOf(cls, str);
            }
            if (obj instanceof Number) {
                int intValue = ((Number) obj).intValue();
                T[] enumConstants = cls.getEnumConstants();
                if (intValue < enumConstants.length) {
                    return enumConstants[intValue];
                }
            }
            throw new JSONException("can not cast to : " + cls.getName());
        } catch (Exception e) {
            throw new JSONException("can not cast to : " + cls.getName(), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final <T> T m33445a(Object obj, Type type, ParserConfig lVar) {
        if (obj == 0) {
            return null;
        }
        if (type instanceof Class) {
            return (T) m33448a(obj, (Class<Object>) type, lVar);
        }
        if (type instanceof ParameterizedType) {
            return (T) m33446a(obj, (ParameterizedType) type, lVar);
        }
        if (obj instanceof String) {
            String str = (String) obj;
            if (str.length() == 0 || "null".equals(str)) {
                return null;
            }
        }
        if (type instanceof TypeVariable) {
            return obj;
        }
        throw new JSONException("can not cast to : " + type);
    }

    /* JADX WARN: Type inference failed for: r7v2, types: [T, java.util.Map, java.util.HashMap] */
    /* JADX WARN: Unknown variable types count: 1 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final <T> T m33446a(java.lang.Object r6, java.lang.reflect.ParameterizedType r7, com.alibaba.fastjson.parser.ParserConfig r8) {
        /*
            java.lang.reflect.Type r0 = r7.getRawType()
            java.lang.Class<java.util.Set> r1 = java.util.Set.class
            r2 = 0
            if (r0 == r1) goto L_0x0019
            java.lang.Class<java.util.HashSet> r1 = java.util.HashSet.class
            if (r0 == r1) goto L_0x0019
            java.lang.Class<java.util.TreeSet> r1 = java.util.TreeSet.class
            if (r0 == r1) goto L_0x0019
            java.lang.Class<java.util.List> r1 = java.util.List.class
            if (r0 == r1) goto L_0x0019
            java.lang.Class<java.util.ArrayList> r1 = java.util.ArrayList.class
            if (r0 != r1) goto L_0x005a
        L_0x0019:
            java.lang.reflect.Type[] r1 = r7.getActualTypeArguments()
            r1 = r1[r2]
            boolean r3 = r6 instanceof java.lang.Iterable
            if (r3 == 0) goto L_0x005a
            java.lang.Class<java.util.Set> r7 = java.util.Set.class
            if (r0 == r7) goto L_0x003c
            java.lang.Class<java.util.HashSet> r7 = java.util.HashSet.class
            if (r0 != r7) goto L_0x002c
            goto L_0x003c
        L_0x002c:
            java.lang.Class<java.util.TreeSet> r7 = java.util.TreeSet.class
            if (r0 != r7) goto L_0x0036
            java.util.TreeSet r7 = new java.util.TreeSet
            r7.<init>()
            goto L_0x0041
        L_0x0036:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            goto L_0x0041
        L_0x003c:
            java.util.HashSet r7 = new java.util.HashSet
            r7.<init>()
        L_0x0041:
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x0047:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x0059
            java.lang.Object r0 = r6.next()
            java.lang.Object r0 = m33445a(r0, r1, r8)
            r7.add(r0)
            goto L_0x0047
        L_0x0059:
            return r7
        L_0x005a:
            java.lang.Class<java.util.Map> r1 = java.util.Map.class
            r3 = 1
            if (r0 == r1) goto L_0x0063
            java.lang.Class<java.util.HashMap> r1 = java.util.HashMap.class
            if (r0 != r1) goto L_0x00a3
        L_0x0063:
            java.lang.reflect.Type[] r1 = r7.getActualTypeArguments()
            r1 = r1[r2]
            java.lang.reflect.Type[] r4 = r7.getActualTypeArguments()
            r4 = r4[r3]
            boolean r5 = r6 instanceof java.util.Map
            if (r5 == 0) goto L_0x00a3
            java.util.HashMap r7 = new java.util.HashMap
            r7.<init>()
            java.util.Map r6 = (java.util.Map) r6
            java.util.Set r6 = r6.entrySet()
            java.util.Iterator r6 = r6.iterator()
        L_0x0082:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x00a2
            java.lang.Object r0 = r6.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            java.lang.Object r2 = m33445a(r2, r1, r8)
            java.lang.Object r0 = r0.getValue()
            java.lang.Object r0 = m33445a(r0, r4, r8)
            r7.put(r2, r0)
            goto L_0x0082
        L_0x00a2:
            return r7
        L_0x00a3:
            boolean r1 = r6 instanceof java.lang.String
            if (r1 == 0) goto L_0x00ba
            r1 = r6
            java.lang.String r1 = (java.lang.String) r1
            int r4 = r1.length()
            if (r4 == 0) goto L_0x00b8
            java.lang.String r4 = "null"
            boolean r1 = r4.equals(r1)
            if (r1 == 0) goto L_0x00ba
        L_0x00b8:
            r6 = 0
            return r6
        L_0x00ba:
            java.lang.reflect.Type[] r1 = r7.getActualTypeArguments()
            int r1 = r1.length
            if (r1 != r3) goto L_0x00d0
            java.lang.reflect.Type[] r1 = r7.getActualTypeArguments()
            r1 = r1[r2]
            boolean r1 = r1 instanceof java.lang.reflect.WildcardType
            if (r1 == 0) goto L_0x00d0
            java.lang.Object r6 = m33445a(r6, r0, r8)
            return r6
        L_0x00d0:
            com.alibaba.fastjson.JSONException r6 = new com.alibaba.fastjson.JSONException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r0 = "can not cast to : "
            r8.append(r0)
            r8.append(r7)
            java.lang.String r7 = r8.toString()
            r6.<init>(r7)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.fastjson.p089a.TypeUtils.m33446a(java.lang.Object, java.lang.reflect.ParameterizedType, com.alibaba.fastjson.parser.l):java.lang.Object");
    }

    /* renamed from: a */
    public static final <T> T m33438a(Map<String, Object> map, Class<T> cls, ParserConfig lVar) {
        return (T) m33437a(map, (Class<Object>) cls, lVar, 0);
    }

    /* renamed from: a */
    public static final <T> T m33437a(Map<String, Object> map, Class<T> cls, ParserConfig lVar, int i) {
        JSONObject jSONObject;
        int i2 = 0;
        try {
            if (cls == StackTraceElement.class) {
                String str = (String) map.get("className");
                String str2 = (String) map.get("methodName");
                String str3 = (String) map.get(Progress.FILE_NAME);
                Number number = (Number) map.get("lineNumber");
                if (number != null) {
                    i2 = number.intValue();
                }
                return (T) new StackTraceElement(str, str2, str3, i2);
            }
            Object obj = map.get(JSON.DEFAULT_TYPE_KEY);
            JavaBeanDeserializer fVar = null;
            if (obj instanceof String) {
                String str4 = (String) obj;
                if (lVar == null) {
                    lVar = ParserConfig.f10802a;
                }
                Class<?> a = lVar.m33252a(str4, (Class<?>) null, i);
                if (a == null) {
                    throw new ClassNotFoundException(str4 + " not found");
                } else if (!a.equals(cls)) {
                    return (T) m33437a(map, (Class<Object>) a, lVar, i);
                }
            }
            if (cls.isInterface()) {
                if (map instanceof JSONObject) {
                    jSONObject = (JSONObject) map;
                } else {
                    jSONObject = new JSONObject(map);
                }
                if (lVar == null) {
                    lVar = ParserConfig.m33257a();
                }
                return lVar.m33251a(cls) != null ? (T) JSON.parseObject(JSON.toJSONString(jSONObject), cls) : (T) Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{cls}, jSONObject);
            } else if (cls == String.class && (map instanceof JSONObject)) {
                return (T) map.toString();
            } else {
                if (lVar == null) {
                    lVar = ParserConfig.f10802a;
                }
                ObjectDeserializer a2 = lVar.m33251a(cls);
                if (a2 instanceof JavaBeanDeserializer) {
                    fVar = (JavaBeanDeserializer) a2;
                }
                if (fVar != null) {
                    return (T) fVar.m33266a(map, lVar);
                }
                throw new JSONException("can not get javaBeanDeserializer");
            }
        } catch (Exception e) {
            throw new JSONException(e.getMessage(), e);
        }
    }

    static {
        f10669m.put("byte", Byte.TYPE);
        f10669m.put("short", Short.TYPE);
        f10669m.put("int", Integer.TYPE);
        f10669m.put("long", Long.TYPE);
        f10669m.put("float", Float.TYPE);
        f10669m.put("double", Double.TYPE);
        f10669m.put("boolean", Boolean.TYPE);
        f10669m.put("char", Character.TYPE);
        f10669m.put("[byte", byte[].class);
        f10669m.put("[short", short[].class);
        f10669m.put("[int", int[].class);
        f10669m.put("[long", long[].class);
        f10669m.put("[float", float[].class);
        f10669m.put("[double", double[].class);
        f10669m.put("[boolean", boolean[].class);
        f10669m.put("[char", char[].class);
        f10669m.put("[B", byte[].class);
        f10669m.put("[S", short[].class);
        f10669m.put("[I", int[].class);
        f10669m.put("[J", long[].class);
        f10669m.put("[F", float[].class);
        f10669m.put("[D", double[].class);
        f10669m.put("[C", char[].class);
        f10669m.put("[Z", boolean[].class);
        f10669m.put("java.util.HashMap", HashMap.class);
        f10669m.put("java.util.TreeMap", TreeMap.class);
        f10669m.put("java.util.Date", Date.class);
        f10669m.put("com.alibaba.fastjson.JSONObject", JSONObject.class);
        f10669m.put("java.util.concurrent.ConcurrentHashMap", ConcurrentHashMap.class);
        f10669m.put("java.text.SimpleDateFormat", SimpleDateFormat.class);
        f10669m.put("java.lang.StackTraceElement", StackTraceElement.class);
        f10669m.put("java.lang.RuntimeException", RuntimeException.class);
    }

    /* renamed from: a */
    public static Class<?> m33444a(String str) {
        return f10669m.get(str);
    }

    /* renamed from: a */
    public static Class<?> m33442a(String str, ClassLoader classLoader) {
        return m33441a(str, classLoader, false);
    }

    /* renamed from: a */
    public static Class<?> m33441a(String str, ClassLoader classLoader, boolean z) {
        if (str == null || str.length() == 0) {
            return null;
        }
        if (str.length() < 256) {
            Class<?> cls = f10669m.get(str);
            if (cls != null) {
                return cls;
            }
            if (str.charAt(0) == '[') {
                Class<?> a = m33441a(str.substring(1), classLoader, false);
                if (a == null) {
                    return null;
                }
                return Array.newInstance(a, 0).getClass();
            } else if (str.startsWith("L") && str.endsWith(C1705g.f11536b)) {
                return m33441a(str.substring(1, str.length() - 1), classLoader, false);
            } else {
                if (classLoader != null) {
                    try {
                        cls = classLoader.loadClass(str);
                        if (z) {
                            f10669m.put(str, cls);
                        }
                        return cls;
                    } catch (Exception unused) {
                    }
                }
                try {
                    ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
                    if (!(contextClassLoader == null || contextClassLoader == classLoader)) {
                        Class<?> loadClass = contextClassLoader.loadClass(str);
                        if (z) {
                            try {
                                f10669m.put(str, loadClass);
                            } catch (Exception unused2) {
                                cls = loadClass;
                            }
                        }
                        return loadClass;
                    }
                } catch (Exception unused3) {
                }
                try {
                    cls = Class.forName(str);
                    f10669m.put(str, cls);
                    return cls;
                } catch (Exception unused4) {
                    return cls;
                }
            }
        } else {
            throw new JSONException("className too long. " + str);
        }
    }

    /* renamed from: a */
    public static List<FieldInfo> m33457a(Class<?> cls, int i, boolean z, JSONType jSONType, Map<String, String> map, boolean z2, boolean z3, boolean z4, PropertyNamingStrategy propertyNamingStrategy) {
        Field[] fieldArr;
        Map<String, String> map2;
        LinkedHashMap linkedHashMap;
        boolean z5;
        String[] strArr;
        int i2;
        int i3;
        PropertyNamingStrategy propertyNamingStrategy2;
        Field[] declaredFields;
        JSONField jSONField;
        Field[] fieldArr2;
        int i4;
        int i5;
        LinkedHashMap linkedHashMap2;
        HashMap hashMap;
        Method method;
        String str;
        char c;
        Field[] fieldArr3;
        LinkedHashMap linkedHashMap3;
        String str2;
        JSONField jSONField2;
        PropertyNamingStrategy propertyNamingStrategy3;
        int i6;
        int i7;
        String str3;
        String str4;
        JSONField jSONField3;
        String str5;
        boolean z6;
        int i8;
        String str6;
        Annotation[][] annotationArr;
        Constructor<?>[] constructorArr;
        int i9;
        Method[] declaredMethods;
        int i10 = i;
        JSONType jSONType2 = jSONType;
        Map<String, String> map3 = map;
        PropertyNamingStrategy propertyNamingStrategy4 = propertyNamingStrategy;
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        HashMap hashMap2 = new HashMap();
        Field[] declaredFields2 = cls.getDeclaredFields();
        if (!z) {
            boolean a = m33458a((Class) cls);
            ArrayList<Method> arrayList = new ArrayList();
            for (Class<?> cls2 = cls; cls2 != null && cls2 != Object.class; cls2 = cls2.getSuperclass()) {
                for (Method method2 : cls2.getDeclaredMethods()) {
                    int modifiers = method2.getModifiers();
                    if ((modifiers & 8) == 0 && (modifiers & 2) == 0 && (modifiers & 256) == 0 && (modifiers & 4) == 0 && !method2.getReturnType().equals(Void.TYPE) && method2.getParameterTypes().length == 0 && method2.getReturnType() != ClassLoader.class && method2.getDeclaringClass() != Object.class) {
                        arrayList.add(method2);
                    }
                }
            }
            Annotation[][] annotationArr2 = null;
            Constructor<?>[] constructorArr2 = null;
            String[] strArr2 = null;
            short[] sArr = null;
            for (Method method3 : arrayList) {
                String name = method3.getName();
                if (!name.equals("getMetaClass") || !method3.getReturnType().getName().equals("groovy.lang.MetaClass")) {
                    JSONField jSONField4 = z3 ? (JSONField) method3.getAnnotation(JSONField.class) : null;
                    if (jSONField4 == null && z3) {
                        jSONField4 = m33451a(cls, method3);
                    }
                    if (!a || !m33455a(cls, name)) {
                        if (jSONField4 != null || !a) {
                            strArr2 = strArr2;
                            sArr = sArr;
                            jSONField = jSONField4;
                            annotationArr2 = annotationArr2;
                            constructorArr2 = constructorArr2;
                        } else {
                            if (constructorArr2 == null) {
                                Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
                                annotationArr = annotationArr2;
                                if (declaredConstructors.length == 1) {
                                    Annotation[][] parameterAnnotations = declaredConstructors[0].getParameterAnnotations();
                                    String[] b = m33435b((Class) cls);
                                    if (b != null) {
                                        String[] strArr3 = new String[b.length];
                                        constructorArr = declaredConstructors;
                                        System.arraycopy(b, 0, strArr3, 0, b.length);
                                        Arrays.sort(strArr3);
                                        short[] sArr2 = new short[b.length];
                                        annotationArr = parameterAnnotations;
                                        for (short s = 0; s < b.length; s = (short) (s + 1)) {
                                            sArr2[Arrays.binarySearch(strArr3, b[s])] = s;
                                        }
                                        strArr2 = strArr3;
                                        sArr = sArr2;
                                    } else {
                                        constructorArr = declaredConstructors;
                                        annotationArr = parameterAnnotations;
                                        strArr2 = b;
                                    }
                                } else {
                                    constructorArr = declaredConstructors;
                                }
                            } else {
                                annotationArr = annotationArr2;
                                constructorArr = constructorArr2;
                            }
                            if (strArr2 == null || sArr == null || !name.startsWith("get")) {
                                strArr2 = strArr2;
                            } else {
                                String b2 = m33431b(name.substring(3));
                                int binarySearch = Arrays.binarySearch(strArr2, b2);
                                if (binarySearch < 0) {
                                    i9 = binarySearch;
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= strArr2.length) {
                                            break;
                                        } else if (b2.equalsIgnoreCase(strArr2[i11])) {
                                            i9 = i11;
                                            break;
                                        } else {
                                            i11++;
                                        }
                                    }
                                } else {
                                    i9 = binarySearch;
                                }
                                if (i9 >= 0) {
                                    Annotation[] annotationArr3 = annotationArr[sArr[i9]];
                                    if (annotationArr3 != null) {
                                        int length = annotationArr3.length;
                                        int i12 = 0;
                                        while (i12 < length) {
                                            Annotation annotation = annotationArr3[i12];
                                            if (annotation instanceof JSONField) {
                                                sArr = sArr;
                                                strArr2 = strArr2;
                                                annotationArr2 = annotationArr;
                                                constructorArr2 = constructorArr;
                                                jSONField = (JSONField) annotation;
                                                break;
                                            }
                                            i12++;
                                            strArr2 = strArr2;
                                            annotationArr3 = annotationArr3;
                                        }
                                        strArr2 = strArr2;
                                    } else {
                                        strArr2 = strArr2;
                                    }
                                } else {
                                    strArr2 = strArr2;
                                }
                            }
                            sArr = sArr;
                            annotationArr2 = annotationArr;
                            constructorArr2 = constructorArr;
                            jSONField = jSONField4;
                        }
                        if (jSONField != null) {
                            if (!jSONField.serialize()) {
                                declaredFields2 = declaredFields2;
                                hashMap2 = hashMap2;
                                linkedHashMap4 = linkedHashMap4;
                                map3 = map3;
                            } else {
                                i5 = jSONField.ordinal();
                                i4 = SerializerFeature.m33242of(jSONField.serialzeFeatures());
                                if (jSONField.name().length() != 0) {
                                    String name2 = jSONField.name();
                                    if (map3 != null) {
                                        String str7 = map3.get(name2);
                                        if (str7 == null) {
                                            declaredFields2 = declaredFields2;
                                            hashMap2 = hashMap2;
                                            linkedHashMap4 = linkedHashMap4;
                                            map3 = map3;
                                        } else {
                                            str6 = str7;
                                        }
                                    } else {
                                        str6 = name2;
                                    }
                                    m33452a(cls, method3, i10);
                                    hashMap2 = hashMap2;
                                    linkedHashMap4.put(str6, new FieldInfo(str6, method3, null, cls, null, i5, i4, jSONField, null, true));
                                    linkedHashMap4 = linkedHashMap4;
                                    map3 = map3;
                                    declaredFields2 = declaredFields2;
                                    i10 = i;
                                } else {
                                    fieldArr2 = declaredFields2;
                                    hashMap2 = hashMap2;
                                    linkedHashMap2 = linkedHashMap4;
                                }
                            }
                            jSONType2 = jSONType;
                            propertyNamingStrategy4 = propertyNamingStrategy;
                        } else {
                            fieldArr2 = declaredFields2;
                            hashMap2 = hashMap2;
                            linkedHashMap2 = linkedHashMap4;
                            i5 = 0;
                            i4 = 0;
                        }
                        if (name.startsWith("get")) {
                            if (name.length() < 4) {
                                linkedHashMap4 = linkedHashMap2;
                                declaredFields2 = fieldArr2;
                                i10 = i;
                                map3 = map;
                            } else if (name.equals("getClass")) {
                                linkedHashMap4 = linkedHashMap2;
                                map3 = map3;
                                declaredFields2 = fieldArr2;
                                i10 = i;
                            } else {
                                char charAt = name.charAt(3);
                                if (Character.isUpperCase(charAt)) {
                                    str4 = f10657a ? m33431b(name.substring(3)) : Character.toLowerCase(name.charAt(3)) + name.substring(4);
                                } else if (charAt == '_') {
                                    str4 = name.substring(4);
                                } else if (charAt == 'f') {
                                    str4 = name.substring(3);
                                } else if (name.length() < 5 || !Character.isUpperCase(name.charAt(4))) {
                                    linkedHashMap4 = linkedHashMap2;
                                    declaredFields2 = fieldArr2;
                                    i10 = i;
                                    map3 = map;
                                } else {
                                    str4 = m33431b(name.substring(3));
                                }
                                if (m33456a(cls, jSONType2, str4)) {
                                    linkedHashMap4 = linkedHashMap2;
                                    map3 = map3;
                                    declaredFields2 = fieldArr2;
                                    i10 = i;
                                } else {
                                    Field a2 = m33453a(cls, str4, fieldArr2, hashMap2);
                                    if (a2 != null) {
                                        JSONField jSONField5 = z3 ? (JSONField) a2.getAnnotation(JSONField.class) : null;
                                        if (jSONField5 == null) {
                                            jSONField3 = jSONField5;
                                            str5 = str4;
                                            z6 = false;
                                        } else if (!jSONField5.serialize()) {
                                            declaredFields2 = fieldArr2;
                                            hashMap2 = hashMap2;
                                            linkedHashMap4 = linkedHashMap2;
                                            map3 = map3;
                                            i10 = i;
                                        } else {
                                            int ordinal = jSONField5.ordinal();
                                            int of = SerializerFeature.m33242of(jSONField5.serialzeFeatures());
                                            if (jSONField5.name().length() != 0) {
                                                String name3 = jSONField5.name();
                                                if (map3 != null) {
                                                    String str8 = map3.get(name3);
                                                    if (str8 == null) {
                                                        declaredFields2 = fieldArr2;
                                                        hashMap2 = hashMap2;
                                                        linkedHashMap4 = linkedHashMap2;
                                                        map3 = map3;
                                                        i10 = i;
                                                    } else {
                                                        jSONField3 = jSONField5;
                                                        i4 = of;
                                                        str5 = str8;
                                                        i5 = ordinal;
                                                        z6 = true;
                                                    }
                                                } else {
                                                    jSONField3 = jSONField5;
                                                    i4 = of;
                                                    str5 = name3;
                                                    i5 = ordinal;
                                                    z6 = true;
                                                }
                                            } else {
                                                jSONField3 = jSONField5;
                                                i4 = of;
                                                str5 = str4;
                                                i5 = ordinal;
                                                z6 = false;
                                            }
                                        }
                                    } else {
                                        str5 = str4;
                                        jSONField3 = null;
                                        z6 = false;
                                    }
                                    if (propertyNamingStrategy4 != null && !z6) {
                                        str5 = propertyNamingStrategy4.translate(str5);
                                    }
                                    if (map3 != null) {
                                        String str9 = map3.get(str5);
                                        if (str9 == null) {
                                            declaredFields2 = fieldArr2;
                                            hashMap2 = hashMap2;
                                            linkedHashMap4 = linkedHashMap2;
                                            map3 = map3;
                                            i10 = i;
                                        } else {
                                            str5 = str9;
                                            linkedHashMap3 = linkedHashMap2;
                                            i8 = i;
                                        }
                                    } else {
                                        linkedHashMap3 = linkedHashMap2;
                                        i8 = i;
                                    }
                                    m33452a(cls, method3, i8);
                                    fieldArr3 = fieldArr2;
                                    str = name;
                                    method = method3;
                                    hashMap = hashMap2;
                                    c = 'f';
                                    linkedHashMap3.put(str5, new FieldInfo(str5, method3, a2, cls, null, i5, i4, jSONField, jSONField3, z4));
                                }
                            }
                            jSONType2 = jSONType;
                            propertyNamingStrategy4 = propertyNamingStrategy;
                        } else {
                            str = name;
                            method = method3;
                            linkedHashMap3 = linkedHashMap2;
                            fieldArr3 = fieldArr2;
                            hashMap = hashMap2;
                            c = 'f';
                        }
                        if (!str.startsWith("is")) {
                            linkedHashMap4 = linkedHashMap3;
                            declaredFields2 = fieldArr3;
                            hashMap2 = hashMap;
                            i10 = i;
                            map3 = map;
                        } else if (str.length() < 3) {
                            linkedHashMap4 = linkedHashMap3;
                            declaredFields2 = fieldArr3;
                            hashMap2 = hashMap;
                            i10 = i;
                            map3 = map;
                        } else {
                            char charAt2 = str.charAt(2);
                            if (Character.isUpperCase(charAt2)) {
                                str2 = f10657a ? m33431b(str.substring(2)) : Character.toLowerCase(str.charAt(2)) + str.substring(3);
                            } else if (charAt2 == '_') {
                                str2 = str.substring(3);
                            } else if (charAt2 == c) {
                                str2 = str.substring(2);
                            } else {
                                linkedHashMap4 = linkedHashMap3;
                                declaredFields2 = fieldArr3;
                                hashMap2 = hashMap;
                                i10 = i;
                                map3 = map;
                            }
                            if (m33456a(cls, jSONType2, str2)) {
                                linkedHashMap4 = linkedHashMap3;
                                declaredFields2 = fieldArr3;
                                hashMap2 = hashMap;
                                i10 = i;
                                map3 = map;
                            } else {
                                Field a3 = m33453a(cls, str2, fieldArr3, hashMap);
                                Field a4 = a3 == null ? m33453a(cls, str, fieldArr3, hashMap) : a3;
                                if (a4 != null) {
                                    JSONField jSONField6 = z3 ? (JSONField) a4.getAnnotation(JSONField.class) : null;
                                    if (jSONField6 == null) {
                                        map3 = map;
                                        i7 = i5;
                                        i6 = i4;
                                        propertyNamingStrategy3 = propertyNamingStrategy;
                                        jSONField2 = jSONField6;
                                    } else if (!jSONField6.serialize()) {
                                        linkedHashMap4 = linkedHashMap3;
                                        declaredFields2 = fieldArr3;
                                        hashMap2 = hashMap;
                                        i10 = i;
                                        map3 = map;
                                    } else {
                                        int ordinal2 = jSONField6.ordinal();
                                        int of2 = SerializerFeature.m33242of(jSONField6.serialzeFeatures());
                                        if (jSONField6.name().length() != 0) {
                                            str2 = jSONField6.name();
                                            map3 = map;
                                            if (map3 != null) {
                                                str2 = map3.get(str2);
                                                if (str2 == null) {
                                                    linkedHashMap4 = linkedHashMap3;
                                                    declaredFields2 = fieldArr3;
                                                    hashMap2 = hashMap;
                                                    i10 = i;
                                                } else {
                                                    jSONField2 = jSONField6;
                                                    i7 = ordinal2;
                                                    i6 = of2;
                                                    propertyNamingStrategy3 = propertyNamingStrategy;
                                                }
                                            } else {
                                                jSONField2 = jSONField6;
                                                i7 = ordinal2;
                                                i6 = of2;
                                                propertyNamingStrategy3 = propertyNamingStrategy;
                                            }
                                        } else {
                                            map3 = map;
                                            jSONField2 = jSONField6;
                                            i7 = ordinal2;
                                            i6 = of2;
                                            propertyNamingStrategy3 = propertyNamingStrategy;
                                        }
                                    }
                                } else {
                                    map3 = map;
                                    i7 = i5;
                                    i6 = i4;
                                    propertyNamingStrategy3 = propertyNamingStrategy;
                                    jSONField2 = null;
                                }
                                if (propertyNamingStrategy3 != null) {
                                    str2 = propertyNamingStrategy3.translate(str2);
                                }
                                if (map3 != null) {
                                    String str10 = map3.get(str2);
                                    if (str10 == null) {
                                        linkedHashMap4 = linkedHashMap3;
                                        declaredFields2 = fieldArr3;
                                        hashMap2 = hashMap;
                                        i10 = i;
                                    } else {
                                        str3 = str10;
                                        declaredFields2 = fieldArr3;
                                        i10 = i;
                                    }
                                } else {
                                    str3 = str2;
                                    declaredFields2 = fieldArr3;
                                    i10 = i;
                                }
                                m33452a(cls, a4, i10);
                                m33452a(cls, method, i10);
                                hashMap2 = hashMap;
                                linkedHashMap4 = linkedHashMap3;
                                linkedHashMap4.put(str3, new FieldInfo(str3, method, a4, cls, null, i7, i6, jSONField, jSONField2, z4));
                            }
                        }
                        jSONType2 = jSONType;
                        propertyNamingStrategy4 = propertyNamingStrategy;
                    }
                }
            }
            fieldArr = declaredFields2;
            linkedHashMap = linkedHashMap4;
            map2 = map3;
        } else {
            fieldArr = declaredFields2;
            linkedHashMap = linkedHashMap4;
            map2 = map3;
        }
        ArrayList<Field> arrayList2 = new ArrayList(fieldArr.length);
        for (Field field : fieldArr) {
            if ((field.getModifiers() & 8) == 0 && !field.getName().equals("this$0") && (field.getModifiers() & 1) != 0) {
                arrayList2.add(field);
            }
        }
        for (Class<? super Object> superclass = cls.getSuperclass(); superclass != null && superclass != Object.class; superclass = superclass.getSuperclass()) {
            for (Field field2 : superclass.getDeclaredFields()) {
                if ((field2.getModifiers() & 8) == 0 && (field2.getModifiers() & 1) != 0) {
                    arrayList2.add(field2);
                }
            }
        }
        for (Field field3 : arrayList2) {
            JSONField jSONField7 = z3 ? (JSONField) field3.getAnnotation(JSONField.class) : null;
            String name4 = field3.getName();
            if (jSONField7 == null) {
                i2 = 0;
                i3 = 0;
            } else if (jSONField7.serialize()) {
                int ordinal3 = jSONField7.ordinal();
                int of3 = SerializerFeature.m33242of(jSONField7.serialzeFeatures());
                if (jSONField7.name().length() != 0) {
                    name4 = jSONField7.name();
                    i2 = ordinal3;
                    i3 = of3;
                } else {
                    i2 = ordinal3;
                    i3 = of3;
                }
            }
            if (map2 != null) {
                name4 = map2.get(name4);
                if (name4 != null) {
                    propertyNamingStrategy2 = propertyNamingStrategy;
                }
            } else {
                propertyNamingStrategy2 = propertyNamingStrategy;
            }
            String translate = propertyNamingStrategy2 != null ? propertyNamingStrategy2.translate(name4) : name4;
            if (!linkedHashMap.containsKey(translate)) {
                m33452a(cls, field3, i10);
                linkedHashMap.put(translate, new FieldInfo(translate, null, field3, cls, null, i2, i3, null, jSONField7, z4));
            }
        }
        ArrayList arrayList3 = new ArrayList();
        if (jSONType != null) {
            strArr = jSONType.orders();
            if (strArr != null && strArr.length == linkedHashMap.size()) {
                int length2 = strArr.length;
                int i13 = 0;
                while (true) {
                    if (i13 >= length2) {
                        z5 = true;
                        break;
                    } else if (!linkedHashMap.containsKey(strArr[i13])) {
                        z5 = false;
                        break;
                    } else {
                        i13++;
                    }
                }
            } else {
                z5 = false;
            }
        } else {
            strArr = null;
            z5 = false;
        }
        if (z5) {
            for (String str11 : strArr) {
                arrayList3.add((FieldInfo) linkedHashMap.get(str11));
            }
        } else {
            for (FieldInfo aVar : linkedHashMap.values()) {
                arrayList3.add(aVar);
            }
            if (z2) {
                Collections.sort(arrayList3);
            }
        }
        return arrayList3;
    }

    /* renamed from: a */
    public static JSONField m33451a(Class<?> cls, Method method) {
        Method[] methods;
        boolean z;
        JSONField jSONField;
        Method[] methods2;
        boolean z2;
        JSONField jSONField2;
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Method method2 : cls2.getMethods()) {
                if (method2.getName().equals(method.getName())) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    Class<?>[] parameterTypes2 = method.getParameterTypes();
                    if (parameterTypes.length != parameterTypes2.length) {
                        continue;
                    } else {
                        int i = 0;
                        while (true) {
                            if (i >= parameterTypes.length) {
                                z2 = true;
                                break;
                            } else if (!parameterTypes[i].equals(parameterTypes2[i])) {
                                z2 = false;
                                break;
                            } else {
                                i++;
                            }
                        }
                        if (z2 && (jSONField2 = (JSONField) method2.getAnnotation(JSONField.class)) != null) {
                            return jSONField2;
                        }
                    }
                }
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null && Modifier.isAbstract(superclass.getModifiers())) {
            Class<?>[] parameterTypes3 = method.getParameterTypes();
            for (Method method3 : superclass.getMethods()) {
                Class<?>[] parameterTypes4 = method3.getParameterTypes();
                if (parameterTypes4.length == parameterTypes3.length && method3.getName().equals(method.getName())) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= parameterTypes3.length) {
                            z = true;
                            break;
                        } else if (!parameterTypes4[i2].equals(parameterTypes3[i2])) {
                            z = false;
                            break;
                        } else {
                            i2++;
                        }
                    }
                    if (z && (jSONField = (JSONField) method3.getAnnotation(JSONField.class)) != null) {
                        return jSONField;
                    }
                }
            }
        }
        return null;
    }

    /* renamed from: a */
    private static boolean m33456a(Class<?> cls, JSONType jSONType, String str) {
        if (!(jSONType == null || jSONType.ignores() == null)) {
            for (String str2 : jSONType.ignores()) {
                if (str.equalsIgnoreCase(str2)) {
                    return true;
                }
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        return (superclass == Object.class || superclass == null || !m33456a(superclass, (JSONType) superclass.getAnnotation(JSONType.class), str)) ? false : true;
    }

    /* renamed from: a */
    public static boolean m33439a(Type type) {
        Type genericSuperclass;
        if (type instanceof ParameterizedType) {
            return true;
        }
        return (type instanceof Class) && (genericSuperclass = ((Class) type).getGenericSuperclass()) != Object.class && m33439a(genericSuperclass);
    }

    /* renamed from: b */
    public static Type m33430b(Type type) {
        return type instanceof Class ? m33430b(((Class) type).getGenericSuperclass()) : type;
    }

    /* renamed from: c */
    public static Class<?> m33426c(Type type) {
        if (type.getClass() == Class.class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return m33426c(((ParameterizedType) type).getRawType());
        }
        if (type instanceof TypeVariable) {
            return (Class) ((TypeVariable) type).getBounds()[0];
        }
        if (!(type instanceof WildcardType)) {
            return Object.class;
        }
        Type[] upperBounds = ((WildcardType) type).getUpperBounds();
        if (upperBounds.length == 1) {
            return m33426c(upperBounds[0]);
        }
        return Object.class;
    }

    /* renamed from: b */
    public static String m33431b(String str) {
        if (str == null || str.length() == 0 || (str.length() > 1 && Character.isUpperCase(str.charAt(1)) && Character.isUpperCase(str.charAt(0)))) {
            return str;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = Character.toLowerCase(charArray[0]);
        return new String(charArray);
    }

    /* renamed from: a */
    public static boolean m33452a(Class<?> cls, Member member, int i) {
        if (member == null || !f10658b) {
            return false;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if ((superclass == null || superclass == Object.class) && (member.getModifiers() & 1) != 0 && (i & 1) != 0) {
            return false;
        }
        try {
            ((AccessibleObject) member).setAccessible(true);
            return true;
        } catch (AccessControlException unused) {
            f10658b = false;
            return false;
        }
    }

    /* renamed from: a */
    public static Field m33454a(Class<?> cls, String str, Field[] fieldArr) {
        return m33453a(cls, str, fieldArr, (Map<Class<?>, Field[]>) null);
    }

    /* renamed from: a */
    public static Field m33453a(Class<?> cls, String str, Field[] fieldArr, Map<Class<?>, Field[]> map) {
        Field b = m33434b(cls, str, fieldArr, map);
        if (b == null) {
            b = m33434b(cls, "_" + str, fieldArr, map);
        }
        if (b == null) {
            b = m33434b(cls, "m_" + str, fieldArr, map);
        }
        if (b != null) {
            return b;
        }
        return m33434b(cls, "m" + str.substring(0, 1).toUpperCase() + str.substring(1), fieldArr, map);
    }

    /* renamed from: b */
    private static Field m33434b(Class<?> cls, String str, Field[] fieldArr, Map<Class<?>, Field[]> map) {
        char charAt;
        char charAt2;
        for (Field field : fieldArr) {
            String name = field.getName();
            if (str.equals(name)) {
                return field;
            }
            if (str.length() > 2 && (charAt = str.charAt(0)) >= 'a' && charAt <= 'z' && (charAt2 = str.charAt(1)) >= 'A' && charAt2 <= 'Z' && str.equalsIgnoreCase(name)) {
                return field;
            }
        }
        Class<? super Object> superclass = cls.getSuperclass();
        Field[] fieldArr2 = null;
        if (superclass == null || superclass == Object.class) {
            return null;
        }
        if (map != null) {
            fieldArr2 = map.get(superclass);
        }
        if (fieldArr2 == null) {
            fieldArr2 = superclass.getDeclaredFields();
            if (map != null) {
                map.put(superclass, fieldArr2);
            }
        }
        return m33453a(superclass, str, fieldArr2, map);
    }

    /* renamed from: d */
    public static Type m33424d(Type type) {
        Type type2;
        if (type instanceof ParameterizedType) {
            type2 = ((ParameterizedType) type).getActualTypeArguments()[0];
            if (type2 instanceof WildcardType) {
                Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
                if (upperBounds.length == 1) {
                    type2 = upperBounds[0];
                }
            }
        } else {
            if (type instanceof Class) {
                Class cls = (Class) type;
                if (!cls.getName().startsWith("java.")) {
                    type2 = m33424d(cls.getGenericSuperclass());
                }
            }
            type2 = null;
        }
        return type2 == null ? Object.class : type2;
    }

    /* renamed from: c */
    public static Object m33429c(Class<?> cls) {
        if (cls == Byte.TYPE) {
            return (byte) 0;
        }
        if (cls == Short.TYPE) {
            return (short) 0;
        }
        if (cls == Integer.TYPE) {
            return 0;
        }
        if (cls == Long.TYPE) {
            return 0L;
        }
        if (cls == Float.TYPE) {
            return Float.valueOf(0.0f);
        }
        if (cls == Double.TYPE) {
            return Double.valueOf(0.0d);
        }
        if (cls == Boolean.TYPE) {
            return Boolean.FALSE;
        }
        return cls == Character.TYPE ? '0' : null;
    }

    /* renamed from: a */
    public static boolean m33436a(Type[] typeArr, TypeVariable[] typeVariableArr, Type[] typeArr2) {
        if (typeArr2 == null || typeVariableArr.length == 0) {
            return false;
        }
        boolean z = false;
        for (int i = 0; i < typeArr.length; i++) {
            Type type = typeArr[i];
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                if (m33436a(actualTypeArguments, typeVariableArr, typeArr2)) {
                    typeArr[i] = new ParameterizedTypeImpl(actualTypeArguments, parameterizedType.getOwnerType(), parameterizedType.getRawType());
                    z = true;
                }
            } else if (type instanceof TypeVariable) {
                boolean z2 = z;
                for (int i2 = 0; i2 < typeVariableArr.length; i2++) {
                    if (type.equals(typeVariableArr[i2])) {
                        typeArr[i] = typeArr2[i2];
                        z2 = true;
                    }
                }
                z = z2;
            }
        }
        return z;
    }

    /* renamed from: c */
    public static long m33427c(String str) {
        long j = -3750763034362895579L;
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (!(charAt == '_' || charAt == '-')) {
                if (charAt >= 'A' && charAt <= 'Z') {
                    charAt = (char) (charAt + ' ');
                }
                j = (j ^ charAt) * 1099511628211L;
            }
        }
        return j;
    }

    /* renamed from: a */
    public static void m33443a(String str, Class<?> cls) {
        f10669m.put(str, cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v11, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v7, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Class] */
    /* renamed from: a */
    public static Type m33440a(GenericArrayType genericArrayType) {
        Type genericComponentType = genericArrayType.getGenericComponentType();
        String str = "[";
        while (genericComponentType instanceof GenericArrayType) {
            genericComponentType = ((GenericArrayType) genericComponentType).getGenericComponentType();
            str = str + str;
        }
        if (genericComponentType instanceof Class) {
            Class cls = (Class) genericComponentType;
            if (cls.isPrimitive()) {
                try {
                    if (cls == Boolean.TYPE) {
                        genericArrayType = Class.forName(str + "Z");
                    } else if (cls == Character.TYPE) {
                        genericArrayType = Class.forName(str + "C");
                    } else if (cls == Byte.TYPE) {
                        genericArrayType = Class.forName(str + "B");
                    } else if (cls == Short.TYPE) {
                        genericArrayType = Class.forName(str + ExifInterface.f6152el);
                    } else if (cls == Integer.TYPE) {
                        genericArrayType = Class.forName(str + "I");
                    } else if (cls == Long.TYPE) {
                        genericArrayType = Class.forName(str + "J");
                    } else if (cls == Float.TYPE) {
                        genericArrayType = Class.forName(str + "F");
                    } else {
                        genericArrayType = genericArrayType;
                        if (cls == Double.TYPE) {
                            genericArrayType = Class.forName(str + "D");
                        }
                    }
                } catch (ClassNotFoundException unused) {
                }
            }
        }
        return genericArrayType;
    }
}
