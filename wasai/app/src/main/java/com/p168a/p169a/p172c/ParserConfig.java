package com.p168a.p169a.p172c;

import com.p168a.p169a.JSONArray;
import com.p168a.p169a.JSONException;
import com.p168a.p169a.JSONObject;
import com.p168a.p169a.JSONPObject;
import com.p168a.p169a.JSONPath;
import com.p168a.p169a.PropertyNamingStrategy;
import com.p168a.p169a.p170a.JSONField;
import com.p168a.p169a.p170a.JSONType;
import com.p168a.p169a.p172c.p173a.ASMDeserializerFactory;
import com.p168a.p169a.p172c.p173a.ArrayListTypeFieldDeserializer;
import com.p168a.p169a.p172c.p173a.AutowiredObjectDeserializer;
import com.p168a.p169a.p172c.p173a.DefaultFieldDeserializer;
import com.p168a.p169a.p172c.p173a.EnumDeserializer;
import com.p168a.p169a.p172c.p173a.FieldDeserializer;
import com.p168a.p169a.p172c.p173a.JSONPDeserializer;
import com.p168a.p169a.p172c.p173a.JavaBeanDeserializer;
import com.p168a.p169a.p172c.p173a.JavaObjectDeserializer;
import com.p168a.p169a.p172c.p173a.Jdk8DateCodec;
import com.p168a.p169a.p172c.p173a.MapDeserializer;
import com.p168a.p169a.p172c.p173a.NumberDeserializer;
import com.p168a.p169a.p172c.p173a.ObjectDeserializer;
import com.p168a.p169a.p172c.p173a.OptionalCodec;
import com.p168a.p169a.p172c.p173a.SqlDateDeserializer;
import com.p168a.p169a.p172c.p173a.StackTraceElementDeserializer;
import com.p168a.p169a.p172c.p173a.ThrowableDeserializer;
import com.p168a.p169a.p172c.p173a.TimeDeserializer;
import com.p168a.p169a.p174d.AtomicCodec;
import com.p168a.p169a.p174d.AwtCodec;
import com.p168a.p169a.p174d.BigDecimalCodec;
import com.p168a.p169a.p174d.BigIntegerCodec;
import com.p168a.p169a.p174d.BooleanCodec;
import com.p168a.p169a.p174d.CalendarCodec;
import com.p168a.p169a.p174d.CharArrayCodec;
import com.p168a.p169a.p174d.CharacterCodec;
import com.p168a.p169a.p174d.CollectionCodec;
import com.p168a.p169a.p174d.DateCodec;
import com.p168a.p169a.p174d.FloatCodec;
import com.p168a.p169a.p174d.IntegerCodec;
import com.p168a.p169a.p174d.LongCodec;
import com.p168a.p169a.p174d.MiscCodec;
import com.p168a.p169a.p174d.ObjectArrayCodec;
import com.p168a.p169a.p174d.ReferenceCodec;
import com.p168a.p169a.p174d.StringCodec;
import com.p168a.p169a.p177f.ASMClassLoader;
import com.p168a.p169a.p177f.ASMUtils;
import com.p168a.p169a.p177f.FieldInfo;
import com.p168a.p169a.p177f.IOUtils;
import com.p168a.p169a.p177f.IdentityHashMap;
import com.p168a.p169a.p177f.JavaBeanInfo;
import com.p168a.p169a.p177f.ServiceLoader;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.Closeable;
import java.io.File;
import java.io.Serializable;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.security.AccessControlException;
import java.sql.Date;
import java.sql.Time;
import java.sql.Timestamp;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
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
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import javax.xml.datatype.XMLGregorianCalendar;

/* renamed from: com.a.a.c.i */
/* loaded from: classes.dex */
public class ParserConfig {

    /* renamed from: a */
    public static final String[] f7585a = m17130c(IOUtils.m16927a("fastjson.parser.deny"));

    /* renamed from: b */
    public static final boolean f7586b = "true".equals(IOUtils.m16927a("fastjson.parser.autoTypeSupport"));

    /* renamed from: c */
    public static ParserConfig f7587c;

    /* renamed from: j */
    private static final String[] f7588j;

    /* renamed from: m */
    private static boolean f7589m;

    /* renamed from: n */
    private static boolean f7590n;

    /* renamed from: d */
    public final SymbolTable f7591d;

    /* renamed from: e */
    public PropertyNamingStrategy f7592e;

    /* renamed from: f */
    protected ClassLoader f7593f;

    /* renamed from: g */
    protected ASMDeserializerFactory f7594g;

    /* renamed from: h */
    public final boolean f7595h;

    /* renamed from: i */
    public boolean f7596i;

    /* renamed from: k */
    private final IdentityHashMap<Type, ObjectDeserializer> f7597k;

    /* renamed from: l */
    private boolean f7598l;

    /* renamed from: o */
    private boolean f7599o;

    /* renamed from: p */
    private String[] f7600p;

    /* renamed from: q */
    private String[] f7601q;

    /* renamed from: r */
    private int f7602r;

    static {
        String[] c = m17130c(IOUtils.m16927a("fastjson.parser.autoTypeAccept"));
        if (c == null) {
            c = new String[0];
        }
        f7588j = c;
        f7587c = new ParserConfig();
        f7589m = false;
        f7590n = false;
    }

    /* renamed from: a */
    public static ParserConfig m17146a() {
        return f7587c;
    }

    public ParserConfig() {
        this(false);
    }

    public ParserConfig(boolean z) {
        this(null, null, z);
    }

    private ParserConfig(ASMDeserializerFactory aVar, ClassLoader classLoader, boolean z) {
        this.f7597k = new IdentityHashMap<>();
        this.f7598l = !ASMUtils.f7796b;
        this.f7591d = new SymbolTable(4096);
        this.f7599o = f7586b;
        this.f7600p = "bsh,com.mchange,com.sun.,java.lang.Thread,java.net.Socket,java.rmi,javax.xml,org.apache.bcel,org.apache.commons.beanutils,org.apache.commons.collections.Transformer,org.apache.commons.collections.functors,org.apache.commons.collections4.comparators,org.apache.commons.fileupload,org.apache.myfaces.context.servlet,org.apache.tomcat,org.apache.wicket.util,org.apache.xalan,org.codehaus.groovy.runtime,org.hibernate,org.jboss,org.mozilla.javascript,org.python.core,org.springframework".split(",");
        this.f7601q = f7588j;
        this.f7602r = 256;
        this.f7596i = TypeUtils.f7858a;
        this.f7595h = z;
        if (aVar == null && !ASMUtils.f7796b) {
            try {
                if (classLoader == null) {
                    aVar = new ASMDeserializerFactory(new ASMClassLoader());
                } else {
                    aVar = new ASMDeserializerFactory(classLoader);
                }
            } catch (ExceptionInInitializerError | NoClassDefFoundError | AccessControlException unused) {
            }
        }
        this.f7594g = aVar;
        if (aVar == null) {
            this.f7598l = false;
        }
        this.f7597k.m16920a(SimpleDateFormat.class, MiscCodec.f7648a);
        this.f7597k.m16920a(Timestamp.class, SqlDateDeserializer.f7530b);
        this.f7597k.m16920a(Date.class, SqlDateDeserializer.f7529a);
        this.f7597k.m16920a(Time.class, TimeDeserializer.f7533a);
        this.f7597k.m16920a(java.util.Date.class, DateCodec.f7766a);
        this.f7597k.m16920a(Calendar.class, CalendarCodec.f7761a);
        this.f7597k.m16920a(XMLGregorianCalendar.class, CalendarCodec.f7761a);
        this.f7597k.m16920a(JSONObject.class, MapDeserializer.f7520a);
        this.f7597k.m16920a(JSONArray.class, CollectionCodec.f7765a);
        this.f7597k.m16920a(Map.class, MapDeserializer.f7520a);
        this.f7597k.m16920a(HashMap.class, MapDeserializer.f7520a);
        this.f7597k.m16920a(LinkedHashMap.class, MapDeserializer.f7520a);
        this.f7597k.m16920a(TreeMap.class, MapDeserializer.f7520a);
        this.f7597k.m16920a(ConcurrentMap.class, MapDeserializer.f7520a);
        this.f7597k.m16920a(ConcurrentHashMap.class, MapDeserializer.f7520a);
        this.f7597k.m16920a(Collection.class, CollectionCodec.f7765a);
        this.f7597k.m16920a(List.class, CollectionCodec.f7765a);
        this.f7597k.m16920a(ArrayList.class, CollectionCodec.f7765a);
        this.f7597k.m16920a(Object.class, JavaObjectDeserializer.f7499a);
        this.f7597k.m16920a(String.class, StringCodec.f7741a);
        this.f7597k.m16920a(StringBuffer.class, StringCodec.f7741a);
        this.f7597k.m16920a(StringBuilder.class, StringCodec.f7741a);
        this.f7597k.m16920a(Character.TYPE, CharacterCodec.f7763a);
        this.f7597k.m16920a(Character.class, CharacterCodec.f7763a);
        this.f7597k.m16920a(Byte.TYPE, NumberDeserializer.f7521a);
        this.f7597k.m16920a(Byte.class, NumberDeserializer.f7521a);
        this.f7597k.m16920a(Short.TYPE, NumberDeserializer.f7521a);
        this.f7597k.m16920a(Short.class, NumberDeserializer.f7521a);
        this.f7597k.m16920a(Integer.TYPE, IntegerCodec.f7629a);
        this.f7597k.m16920a(Integer.class, IntegerCodec.f7629a);
        this.f7597k.m16920a(Long.TYPE, LongCodec.f7646a);
        this.f7597k.m16920a(Long.class, LongCodec.f7646a);
        this.f7597k.m16920a(BigInteger.class, BigIntegerCodec.f7759a);
        this.f7597k.m16920a(BigDecimal.class, BigDecimalCodec.f7758a);
        this.f7597k.m16920a(Float.TYPE, FloatCodec.f7626a);
        this.f7597k.m16920a(Float.class, FloatCodec.f7626a);
        this.f7597k.m16920a(Double.TYPE, NumberDeserializer.f7521a);
        this.f7597k.m16920a(Double.class, NumberDeserializer.f7521a);
        this.f7597k.m16920a(Boolean.TYPE, BooleanCodec.f7760a);
        this.f7597k.m16920a(Boolean.class, BooleanCodec.f7760a);
        this.f7597k.m16920a(Class.class, MiscCodec.f7648a);
        this.f7597k.m16920a(char[].class, new CharArrayCodec());
        this.f7597k.m16920a(AtomicBoolean.class, BooleanCodec.f7760a);
        this.f7597k.m16920a(AtomicInteger.class, IntegerCodec.f7629a);
        this.f7597k.m16920a(AtomicLong.class, LongCodec.f7646a);
        this.f7597k.m16920a(AtomicReference.class, ReferenceCodec.f7653a);
        this.f7597k.m16920a(WeakReference.class, ReferenceCodec.f7653a);
        this.f7597k.m16920a(SoftReference.class, ReferenceCodec.f7653a);
        this.f7597k.m16920a(UUID.class, MiscCodec.f7648a);
        this.f7597k.m16920a(TimeZone.class, MiscCodec.f7648a);
        this.f7597k.m16920a(Locale.class, MiscCodec.f7648a);
        this.f7597k.m16920a(Currency.class, MiscCodec.f7648a);
        this.f7597k.m16920a(InetAddress.class, MiscCodec.f7648a);
        this.f7597k.m16920a(Inet4Address.class, MiscCodec.f7648a);
        this.f7597k.m16920a(Inet6Address.class, MiscCodec.f7648a);
        this.f7597k.m16920a(InetSocketAddress.class, MiscCodec.f7648a);
        this.f7597k.m16920a(File.class, MiscCodec.f7648a);
        this.f7597k.m16920a(URI.class, MiscCodec.f7648a);
        this.f7597k.m16920a(URL.class, MiscCodec.f7648a);
        this.f7597k.m16920a(Pattern.class, MiscCodec.f7648a);
        this.f7597k.m16920a(Charset.class, MiscCodec.f7648a);
        this.f7597k.m16920a(JSONPath.class, MiscCodec.f7648a);
        this.f7597k.m16920a(Number.class, NumberDeserializer.f7521a);
        this.f7597k.m16920a(AtomicIntegerArray.class, AtomicCodec.f7750a);
        this.f7597k.m16920a(AtomicLongArray.class, AtomicCodec.f7750a);
        this.f7597k.m16920a(StackTraceElement.class, StackTraceElementDeserializer.f7532a);
        this.f7597k.m16920a(Serializable.class, JavaObjectDeserializer.f7499a);
        this.f7597k.m16920a(Cloneable.class, JavaObjectDeserializer.f7499a);
        this.f7597k.m16920a(Comparable.class, JavaObjectDeserializer.f7499a);
        this.f7597k.m16920a(Closeable.class, JavaObjectDeserializer.f7499a);
        this.f7597k.m16920a(JSONPObject.class, new JSONPDeserializer());
        m17136a(f7585a);
        m17132b(f7588j);
    }

    /* renamed from: c */
    private static String[] m17130c(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        return str.split(",");
    }

    /* renamed from: a */
    private void m17136a(String[] strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                m17141a(str);
            }
        }
    }

    /* renamed from: b */
    private void m17132b(String[] strArr) {
        if (strArr != null) {
            for (String str : strArr) {
                m17133b(str);
            }
        }
    }

    /* renamed from: b */
    public IdentityHashMap<Type, ObjectDeserializer> m17135b() {
        return this.f7597k;
    }

    /* renamed from: a */
    public ObjectDeserializer m17138a(Type type) {
        ObjectDeserializer a = this.f7597k.m16921a((IdentityHashMap<Type, ObjectDeserializer>) type);
        if (a != null) {
            return a;
        }
        if (type instanceof Class) {
            return m17143a((Class) type, type);
        }
        if (!(type instanceof ParameterizedType)) {
            return JavaObjectDeserializer.f7499a;
        }
        Type rawType = ((ParameterizedType) type).getRawType();
        if (rawType instanceof Class) {
            return m17143a((Class) rawType, type);
        }
        return m17138a(rawType);
    }

    /* renamed from: a */
    public ObjectDeserializer m17143a(Class<?> cls, Type type) {
        ObjectDeserializer sVar;
        Class<?> h;
        ObjectDeserializer a = this.f7597k.m16921a((IdentityHashMap<Type, ObjectDeserializer>) type);
        if (a != null) {
            return a;
        }
        if (type == null) {
            type = cls;
        }
        ObjectDeserializer a2 = this.f7597k.m16921a((IdentityHashMap<Type, ObjectDeserializer>) type);
        if (a2 != null) {
            return a2;
        }
        JSONType dVar = (JSONType) cls.getAnnotation(JSONType.class);
        if (!(dVar == null || (h = dVar.m17410h()) == Void.class)) {
            return m17143a(h, h);
        }
        if ((type instanceof WildcardType) || (type instanceof TypeVariable) || (type instanceof ParameterizedType)) {
            a2 = this.f7597k.m16921a((IdentityHashMap<Type, ObjectDeserializer>) cls);
        }
        if (a2 != null) {
            return a2;
        }
        String replace = cls.getName().replace('$', '.');
        if (replace.startsWith("java.awt.") && AwtCodec.m16987a(cls) && !f7589m) {
            try {
                this.f7597k.m16920a(Class.forName("java.awt.Point"), AwtCodec.f7751a);
                this.f7597k.m16920a(Class.forName("java.awt.Font"), AwtCodec.f7751a);
                this.f7597k.m16920a(Class.forName("java.awt.Rectangle"), AwtCodec.f7751a);
                this.f7597k.m16920a(Class.forName("java.awt.Color"), AwtCodec.f7751a);
            } catch (Throwable unused) {
                f7589m = true;
            }
            a2 = AwtCodec.f7751a;
        }
        if (!f7590n) {
            try {
                if (replace.startsWith("java.time.")) {
                    this.f7597k.m16920a(Class.forName("java.time.LocalDateTime"), Jdk8DateCodec.f7500a);
                    this.f7597k.m16920a(Class.forName("java.time.LocalDate"), Jdk8DateCodec.f7500a);
                    this.f7597k.m16920a(Class.forName("java.time.LocalTime"), Jdk8DateCodec.f7500a);
                    this.f7597k.m16920a(Class.forName("java.time.ZonedDateTime"), Jdk8DateCodec.f7500a);
                    this.f7597k.m16920a(Class.forName("java.time.OffsetDateTime"), Jdk8DateCodec.f7500a);
                    this.f7597k.m16920a(Class.forName("java.time.OffsetTime"), Jdk8DateCodec.f7500a);
                    this.f7597k.m16920a(Class.forName("java.time.ZoneOffset"), Jdk8DateCodec.f7500a);
                    this.f7597k.m16920a(Class.forName("java.time.ZoneRegion"), Jdk8DateCodec.f7500a);
                    this.f7597k.m16920a(Class.forName("java.time.ZoneId"), Jdk8DateCodec.f7500a);
                    this.f7597k.m16920a(Class.forName("java.time.Period"), Jdk8DateCodec.f7500a);
                    this.f7597k.m16920a(Class.forName("java.time.Duration"), Jdk8DateCodec.f7500a);
                    this.f7597k.m16920a(Class.forName("java.time.Instant"), Jdk8DateCodec.f7500a);
                    a2 = this.f7597k.m16921a((IdentityHashMap<Type, ObjectDeserializer>) cls);
                } else if (replace.startsWith("java.util.Optional")) {
                    this.f7597k.m16920a(Class.forName("java.util.Optional"), OptionalCodec.f7522a);
                    this.f7597k.m16920a(Class.forName("java.util.OptionalDouble"), OptionalCodec.f7522a);
                    this.f7597k.m16920a(Class.forName("java.util.OptionalInt"), OptionalCodec.f7522a);
                    this.f7597k.m16920a(Class.forName("java.util.OptionalLong"), OptionalCodec.f7522a);
                    a2 = this.f7597k.m16921a((IdentityHashMap<Type, ObjectDeserializer>) cls);
                }
            } catch (Throwable unused2) {
                f7590n = true;
            }
        }
        if (replace.equals("java.nio.file.Path")) {
            this.f7597k.m16920a(cls, MiscCodec.f7648a);
        }
        if (cls == Map.Entry.class) {
            this.f7597k.m16920a(cls, MiscCodec.f7648a);
        }
        try {
            for (AutowiredObjectDeserializer dVar2 : ServiceLoader.m16909a(AutowiredObjectDeserializer.class, Thread.currentThread().getContextClassLoader())) {
                for (Type type2 : dVar2.m17274a()) {
                    this.f7597k.m16920a(type2, dVar2);
                }
            }
        } catch (Exception unused3) {
        }
        if (a2 == null) {
            a2 = this.f7597k.m16921a((IdentityHashMap<Type, ObjectDeserializer>) type);
        }
        if (a2 != null) {
            return a2;
        }
        if (cls.isEnum()) {
            sVar = new EnumDeserializer(cls);
        } else if (cls.isArray()) {
            sVar = ObjectArrayCodec.f7651a;
        } else if (cls == Set.class || cls == HashSet.class || cls == Collection.class || cls == List.class || cls == ArrayList.class) {
            sVar = CollectionCodec.f7765a;
        } else if (Collection.class.isAssignableFrom(cls)) {
            sVar = CollectionCodec.f7765a;
        } else if (Map.class.isAssignableFrom(cls)) {
            sVar = MapDeserializer.f7520a;
        } else if (Throwable.class.isAssignableFrom(cls)) {
            sVar = new ThrowableDeserializer(this, cls);
        } else {
            sVar = m17134b(cls, type);
        }
        m17137a(type, sVar);
        return sVar;
    }

    /* renamed from: b */
    public ObjectDeserializer m17134b(Class<?> cls, Type type) {
        ASMDeserializerFactory aVar;
        boolean z = this.f7598l & (!this.f7595h);
        if (z) {
            JSONType dVar = (JSONType) cls.getAnnotation(JSONType.class);
            if (dVar != null) {
                Class<?> n = dVar.m17404n();
                if (n != Void.class) {
                    try {
                        Object newInstance = n.newInstance();
                        if (newInstance instanceof ObjectDeserializer) {
                            return (ObjectDeserializer) newInstance;
                        }
                    } catch (Throwable unused) {
                    }
                }
                z = dVar.m17417a();
            }
            if (z) {
                Class<?> a = JavaBeanInfo.m16918a(dVar);
                if (a == null) {
                    a = cls;
                }
                while (true) {
                    if (Modifier.isPublic(a.getModifiers())) {
                        a = a.getSuperclass();
                        if (a != Object.class) {
                            if (a == null) {
                                break;
                            }
                        } else {
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
            }
        }
        if (cls.getTypeParameters().length != 0) {
            z = false;
        }
        if (z && (aVar = this.f7594g) != null && aVar.f7474a.m16954a(cls)) {
            z = false;
        }
        if (z) {
            z = ASMUtils.m16948b(cls.getSimpleName());
        }
        if (z) {
            if (cls.isInterface()) {
                z = false;
            }
            JavaBeanInfo a2 = JavaBeanInfo.m16916a(cls, type, this.f7592e);
            if (z && a2.f7848h.length > 200) {
                z = false;
            }
            Constructor<?> constructor = a2.f7843c;
            if (z && constructor == null && !cls.isInterface()) {
                z = false;
            }
            FieldInfo[] cVarArr = a2.f7848h;
            int length = cVarArr.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    break;
                }
                FieldInfo cVar = cVarArr[i];
                if (!cVar.f7803g) {
                    Class<?> cls2 = cVar.f7800d;
                    if (Modifier.isPublic(cls2.getModifiers())) {
                        if (!cls2.isMemberClass() || Modifier.isStatic(cls2.getModifiers())) {
                            if (cVar.m16939b() != null && !ASMUtils.m16948b(cVar.m16939b().getName())) {
                                z = false;
                                break;
                            }
                            JSONField d = cVar.m16937d();
                            if (d == null || (ASMUtils.m16948b(d.m17431b()) && d.m17430c().length() == 0 && d.m17422k() == Void.class && !d.m17420m())) {
                                if (cls2.isEnum() && !(m17138a((Type) cls2) instanceof EnumDeserializer)) {
                                    z = false;
                                    break;
                                }
                                i++;
                            }
                        } else {
                            z = false;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                } else {
                    z = false;
                    break;
                }
            }
            z = false;
        }
        if (z && cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) {
            z = false;
        }
        if (!z) {
            return new JavaBeanDeserializer(this, cls, type);
        }
        JavaBeanInfo a3 = JavaBeanInfo.m16916a(cls, type, this.f7592e);
        try {
            return this.f7594g.m17295a(this, a3);
        } catch (JSONException unused2) {
            return new JavaBeanDeserializer(this, a3);
        } catch (NoSuchMethodException unused3) {
            return new JavaBeanDeserializer(this, cls, type);
        } catch (Exception e) {
            throw new JSONException("create asm deserializer error, " + cls.getName(), e);
        }
    }

    /* renamed from: a */
    public FieldDeserializer m17145a(ParserConfig iVar, JavaBeanInfo fVar, FieldInfo cVar) {
        Class<?> k;
        Class<?> cls = fVar.f7841a;
        Class<?> cls2 = cVar.f7800d;
        JSONField d = cVar.m16937d();
        Class<?> cls3 = null;
        if (!(d == null || (k = d.m17422k()) == Void.class)) {
            cls3 = k;
        }
        if (cls3 == null && (cls2 == List.class || cls2 == ArrayList.class)) {
            return new ArrayListTypeFieldDeserializer(iVar, cls, cVar);
        }
        return new DefaultFieldDeserializer(iVar, cls, cVar);
    }

    /* renamed from: a */
    public void m17137a(Type type, ObjectDeserializer sVar) {
        this.f7597k.m16920a(type, sVar);
    }

    /* renamed from: a */
    public static boolean m17144a(Class<?> cls) {
        return cls.isPrimitive() || cls == Boolean.class || cls == Character.class || cls == Byte.class || cls == Short.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == BigInteger.class || cls == BigDecimal.class || cls == String.class || cls == java.util.Date.class || cls == Date.class || cls == Time.class || cls == Timestamp.class || cls.isEnum();
    }

    /* renamed from: a */
    public static void m17142a(Class<?> cls, Map<String, Field> map) {
        Field[] declaredFields;
        for (Field field : cls.getDeclaredFields()) {
            String name = field.getName();
            if (!map.containsKey(name)) {
                map.put(name, field);
            }
        }
        if (!(cls.getSuperclass() == null || cls.getSuperclass() == Object.class)) {
            m17142a(cls.getSuperclass(), map);
        }
    }

    /* renamed from: a */
    public static Field m17139a(String str, Map<String, Field> map) {
        char charAt;
        Field field = map.get(str);
        if (field == null) {
            field = map.get("_" + str);
        }
        if (field == null) {
            field = map.get("m_" + str);
        }
        if (field != null || (charAt = str.charAt(0)) < 'a' || charAt > 'z') {
            return field;
        }
        char[] charArray = str.toCharArray();
        charArray[0] = (char) (charArray[0] - ' ');
        return map.get(new String(charArray));
    }

    /* renamed from: c */
    public ClassLoader m17131c() {
        return this.f7593f;
    }

    /* renamed from: a */
    public void m17141a(String str) {
        if (!(str == null || str.length() == 0)) {
            for (String str2 : this.f7600p) {
                if (str.equals(str2)) {
                    return;
                }
            }
            String[] strArr = this.f7600p;
            String[] strArr2 = new String[strArr.length + 1];
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            strArr2[strArr2.length - 1] = str;
            this.f7600p = strArr2;
        }
    }

    /* renamed from: b */
    public void m17133b(String str) {
        if (!(str == null || str.length() == 0)) {
            for (String str2 : this.f7601q) {
                if (str.equals(str2)) {
                    return;
                }
            }
            String[] strArr = this.f7601q;
            String[] strArr2 = new String[strArr.length + 1];
            System.arraycopy(strArr, 0, strArr2, 0, strArr.length);
            strArr2[strArr2.length - 1] = str;
            this.f7601q = strArr2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x00c9, code lost:
        r3 = r6.f7601q;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cc, code lost:
        if (r2 >= r3.length) goto L_0x010c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00d4, code lost:
        if (r0.startsWith(r3[r2]) == false) goto L_0x0109;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d6, code lost:
        r0 = com.p168a.p169a.p177f.TypeUtils.m16891a(r7, r6.f7593f);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00dc, code lost:
        if (r8 == null) goto L_0x0108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00e2, code lost:
        if (r8.isAssignableFrom(r0) != false) goto L_0x00e5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x0107, code lost:
        throw new com.p168a.p169a.JSONException("type not match. " + r7 + " -> " + r8.getName());
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0108, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0109, code lost:
        r2 = r2 + 1;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Class<?> m17140a(java.lang.String r7, java.lang.Class<?> r8) {
        /*
            Method dump skipped, instructions count: 416
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p172c.ParserConfig.m17140a(java.lang.String, java.lang.Class):java.lang.Class");
    }
}
