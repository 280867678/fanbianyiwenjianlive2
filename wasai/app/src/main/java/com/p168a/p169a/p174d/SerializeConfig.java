package com.p168a.p169a.p174d;

import com.p168a.p169a.JSON;
import com.p168a.p169a.JSONAware;
import com.p168a.p169a.JSONStreamAware;
import com.p168a.p169a.PropertyNamingStrategy;
import com.p168a.p169a.p170a.JSONType;
import com.p168a.p169a.p172c.p173a.Jdk8DateCodec;
import com.p168a.p169a.p172c.p173a.OptionalCodec;
import com.p168a.p169a.p175e.p176a.SwaggerJsonSerializer;
import com.p168a.p169a.p177f.ASMUtils;
import com.p168a.p169a.p177f.IdentityHashMap;
import com.p168a.p169a.p177f.ServiceLoader;
import com.p168a.p169a.p177f.TypeUtils;
import java.io.File;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.Inet4Address;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.sql.Clob;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicLongArray;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import javax.xml.datatype.XMLGregorianCalendar;

/* renamed from: com.a.a.d.ax */
/* loaded from: classes.dex */
public class SerializeConfig {

    /* renamed from: a */
    public static final SerializeConfig f7665a = new SerializeConfig();

    /* renamed from: d */
    private static boolean f7666d = false;

    /* renamed from: e */
    private static boolean f7667e = false;

    /* renamed from: f */
    private static boolean f7668f = false;

    /* renamed from: g */
    private static boolean f7669g = false;

    /* renamed from: h */
    private static boolean f7670h = false;

    /* renamed from: b */
    protected String f7671b;

    /* renamed from: c */
    public PropertyNamingStrategy f7672c;

    /* renamed from: i */
    private boolean f7673i;

    /* renamed from: j */
    private ASMSerializerFactory f7674j;

    /* renamed from: k */
    private final IdentityHashMap<Type, ObjectSerializer> f7675k;

    /* renamed from: l */
    private final boolean f7676l;

    /* renamed from: b */
    private final JavaBeanSerializer m17044b(SerializeBeanInfo awVar) throws Exception {
        JavaBeanSerializer a = this.f7674j.m17120a(awVar);
        for (int i = 0; i < a.f7643b.length; i++) {
            Class<?> cls = a.f7643b[i].f7771a.f7800d;
            if (cls.isEnum() && !(m17047a(cls) instanceof EnumSerializer)) {
                a.f7685o = false;
            }
        }
        return a;
    }

    /* renamed from: b */
    private final ObjectSerializer m17043b(Class<?> cls) {
        SerializeBeanInfo a = TypeUtils.m16899a(cls, (Map<String, String>) null, this.f7672c, this.f7676l);
        if (a.f7662e.length != 0 || !Iterable.class.isAssignableFrom(cls)) {
            return m17048a(a);
        }
        return MiscCodec.f7648a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x0108, code lost:
        r0 = m17044b(r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x010c, code lost:
        if (r0 == null) goto L_0x0127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x010e, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x010f, code lost:
        r14 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0126, code lost:
        throw new com.p168a.p169a.JSONException("create asm serializer error, class " + r0, r14);
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.p168a.p169a.p174d.ObjectSerializer m17048a(com.p168a.p169a.p174d.SerializeBeanInfo r14) {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p168a.p169a.p174d.SerializeConfig.m17048a(com.a.a.d.aw):com.a.a.d.aq");
    }

    /* renamed from: a */
    public static SerializeConfig m17049a() {
        return f7665a;
    }

    public SerializeConfig() {
        this(1024);
    }

    public SerializeConfig(int i) {
        this(i, false);
    }

    public SerializeConfig(int i, boolean z) {
        this.f7673i = !ASMUtils.f7796b;
        this.f7671b = JSON.f7382c;
        this.f7676l = z;
        this.f7675k = new IdentityHashMap<>(1024);
        try {
            if (this.f7673i) {
                this.f7674j = new ASMSerializerFactory();
            }
        } catch (Throwable unused) {
            this.f7673i = false;
        }
        m17045a(Boolean.class, BooleanCodec.f7760a);
        m17045a(Character.class, CharacterCodec.f7763a);
        m17045a(Byte.class, IntegerCodec.f7629a);
        m17045a(Short.class, IntegerCodec.f7629a);
        m17045a(Integer.class, IntegerCodec.f7629a);
        m17045a(Long.class, LongCodec.f7646a);
        m17045a(Float.class, FloatCodec.f7626a);
        m17045a(Double.class, DoubleSerializer.f7767a);
        m17045a(BigDecimal.class, BigDecimalCodec.f7758a);
        m17045a(BigInteger.class, BigIntegerCodec.f7759a);
        m17045a(String.class, StringCodec.f7741a);
        m17045a(byte[].class, PrimitiveArraySerializer.f7652a);
        m17045a(short[].class, PrimitiveArraySerializer.f7652a);
        m17045a(int[].class, PrimitiveArraySerializer.f7652a);
        m17045a(long[].class, PrimitiveArraySerializer.f7652a);
        m17045a(float[].class, PrimitiveArraySerializer.f7652a);
        m17045a(double[].class, PrimitiveArraySerializer.f7652a);
        m17045a(boolean[].class, PrimitiveArraySerializer.f7652a);
        m17045a(char[].class, PrimitiveArraySerializer.f7652a);
        m17045a(Object[].class, ObjectArrayCodec.f7651a);
        m17045a(Class.class, MiscCodec.f7648a);
        m17045a(SimpleDateFormat.class, MiscCodec.f7648a);
        m17045a(Currency.class, new MiscCodec());
        m17045a(TimeZone.class, MiscCodec.f7648a);
        m17045a(InetAddress.class, MiscCodec.f7648a);
        m17045a(Inet4Address.class, MiscCodec.f7648a);
        m17045a(Inet6Address.class, MiscCodec.f7648a);
        m17045a(InetSocketAddress.class, MiscCodec.f7648a);
        m17045a(File.class, MiscCodec.f7648a);
        m17045a(Appendable.class, AppendableSerializer.f7747a);
        m17045a(StringBuffer.class, AppendableSerializer.f7747a);
        m17045a(StringBuilder.class, AppendableSerializer.f7747a);
        m17045a(Charset.class, ToStringSerializer.f7742a);
        m17045a(Pattern.class, ToStringSerializer.f7742a);
        m17045a(Locale.class, ToStringSerializer.f7742a);
        m17045a(URI.class, ToStringSerializer.f7742a);
        m17045a(URL.class, ToStringSerializer.f7742a);
        m17045a(UUID.class, ToStringSerializer.f7742a);
        m17045a(AtomicBoolean.class, AtomicCodec.f7750a);
        m17045a(AtomicInteger.class, AtomicCodec.f7750a);
        m17045a(AtomicLong.class, AtomicCodec.f7750a);
        m17045a(AtomicReference.class, ReferenceCodec.f7653a);
        m17045a(AtomicIntegerArray.class, AtomicCodec.f7750a);
        m17045a(AtomicLongArray.class, AtomicCodec.f7750a);
        m17045a(WeakReference.class, ReferenceCodec.f7653a);
        m17045a(SoftReference.class, ReferenceCodec.f7653a);
    }

    /* renamed from: a */
    public ObjectSerializer m17047a(Class<?> cls) {
        return m17046a(cls, true);
    }

    /* renamed from: a */
    private ObjectSerializer m17046a(Class<?> cls, boolean z) {
        ClassLoader classLoader;
        ObjectSerializer a = this.f7675k.m16921a((IdentityHashMap<Type, ObjectSerializer>) cls);
        if (a == null) {
            try {
                for (Object obj : ServiceLoader.m16909a(AutowiredObjectSerializer.class, Thread.currentThread().getContextClassLoader())) {
                    if (obj instanceof AutowiredObjectSerializer) {
                        AutowiredObjectSerializer hVar = (AutowiredObjectSerializer) obj;
                        for (Type type : hVar.m16991a()) {
                            m17045a(type, hVar);
                        }
                    }
                }
            } catch (ClassCastException unused) {
            }
            a = this.f7675k.m16921a((IdentityHashMap<Type, ObjectSerializer>) cls);
        }
        if (a == null && (classLoader = JSON.class.getClassLoader()) != Thread.currentThread().getContextClassLoader()) {
            try {
                for (Object obj2 : ServiceLoader.m16909a(AutowiredObjectSerializer.class, classLoader)) {
                    if (obj2 instanceof AutowiredObjectSerializer) {
                        AutowiredObjectSerializer hVar2 = (AutowiredObjectSerializer) obj2;
                        for (Type type2 : hVar2.m16991a()) {
                            m17045a(type2, hVar2);
                        }
                    }
                }
            } catch (ClassCastException unused2) {
            }
            a = this.f7675k.m16921a((IdentityHashMap<Type, ObjectSerializer>) cls);
        }
        if (a != null) {
            return a;
        }
        String name = cls.getName();
        if (Map.class.isAssignableFrom(cls)) {
            m17045a(cls, MapSerializer.f7647a);
        } else if (List.class.isAssignableFrom(cls)) {
            m17045a(cls, ListSerializer.f7645a);
        } else if (Collection.class.isAssignableFrom(cls)) {
            m17045a(cls, CollectionCodec.f7765a);
        } else if (Date.class.isAssignableFrom(cls)) {
            m17045a(cls, DateCodec.f7766a);
        } else if (JSONAware.class.isAssignableFrom(cls)) {
            m17045a(cls, JSONAwareSerializer.f7630a);
        } else if (JSONSerializable.class.isAssignableFrom(cls)) {
            m17045a(cls, JSONSerializableSerializer.f7631a);
        } else if (JSONStreamAware.class.isAssignableFrom(cls)) {
            m17045a(cls, MiscCodec.f7648a);
        } else if (cls.isEnum() || (cls.getSuperclass() != null && cls.getSuperclass().isEnum())) {
            JSONType dVar = (JSONType) cls.getAnnotation(JSONType.class);
            if (dVar == null || !dVar.m17403o()) {
                m17045a(cls, EnumSerializer.f7769a);
            } else {
                m17045a(cls, m17043b(cls));
            }
        } else if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            m17045a(cls, new ArraySerializer(componentType, m17047a(componentType)));
        } else if (Throwable.class.isAssignableFrom(cls)) {
            SerializeBeanInfo a2 = TypeUtils.m16901a(cls, (Map<String, String>) null, this.f7672c);
            a2.f7664g |= SerializerFeature.WriteClassName.f7740E;
            m17045a(cls, new JavaBeanSerializer(a2));
        } else if (TimeZone.class.isAssignableFrom(cls) || Map.Entry.class.isAssignableFrom(cls)) {
            m17045a(cls, MiscCodec.f7648a);
        } else if (Appendable.class.isAssignableFrom(cls)) {
            m17045a(cls, AppendableSerializer.f7747a);
        } else if (Charset.class.isAssignableFrom(cls)) {
            m17045a(cls, ToStringSerializer.f7742a);
        } else if (Enumeration.class.isAssignableFrom(cls)) {
            m17045a(cls, EnumerationSerializer.f7770a);
        } else if (Calendar.class.isAssignableFrom(cls) || XMLGregorianCalendar.class.isAssignableFrom(cls)) {
            m17045a(cls, CalendarCodec.f7761a);
        } else if (Clob.class.isAssignableFrom(cls)) {
            m17045a(cls, ClobSeriliazer.f7764a);
        } else if (TypeUtils.m16906a(cls)) {
            m17045a(cls, ToStringSerializer.f7742a);
        } else if (Iterator.class.isAssignableFrom(cls)) {
            m17045a(cls, MiscCodec.f7648a);
        } else if (!name.startsWith("java.awt.") || !AwtCodec.m16987a(cls)) {
            if (!f7667e && (name.startsWith("java.time.") || name.startsWith("java.util.Optional") || name.equals("java.util.concurrent.atomic.LongAdder") || name.equals("java.util.concurrent.atomic.DoubleAdder"))) {
                try {
                    m17045a(Class.forName("java.time.LocalDateTime"), Jdk8DateCodec.f7500a);
                    m17045a(Class.forName("java.time.LocalDate"), Jdk8DateCodec.f7500a);
                    m17045a(Class.forName("java.time.LocalTime"), Jdk8DateCodec.f7500a);
                    m17045a(Class.forName("java.time.ZonedDateTime"), Jdk8DateCodec.f7500a);
                    m17045a(Class.forName("java.time.OffsetDateTime"), Jdk8DateCodec.f7500a);
                    m17045a(Class.forName("java.time.OffsetTime"), Jdk8DateCodec.f7500a);
                    m17045a(Class.forName("java.time.ZoneOffset"), Jdk8DateCodec.f7500a);
                    m17045a(Class.forName("java.time.ZoneRegion"), Jdk8DateCodec.f7500a);
                    m17045a(Class.forName("java.time.Period"), Jdk8DateCodec.f7500a);
                    m17045a(Class.forName("java.time.Duration"), Jdk8DateCodec.f7500a);
                    m17045a(Class.forName("java.time.Instant"), Jdk8DateCodec.f7500a);
                    m17045a(Class.forName("java.util.Optional"), OptionalCodec.f7522a);
                    m17045a(Class.forName("java.util.OptionalDouble"), OptionalCodec.f7522a);
                    m17045a(Class.forName("java.util.OptionalInt"), OptionalCodec.f7522a);
                    m17045a(Class.forName("java.util.OptionalLong"), OptionalCodec.f7522a);
                    m17045a(Class.forName("java.util.concurrent.atomic.LongAdder"), AdderSerializer.f7686a);
                    m17045a(Class.forName("java.util.concurrent.atomic.DoubleAdder"), AdderSerializer.f7686a);
                    ObjectSerializer a3 = this.f7675k.m16921a((IdentityHashMap<Type, ObjectSerializer>) cls);
                    if (a3 != null) {
                        return a3;
                    }
                } catch (Throwable unused3) {
                    f7667e = true;
                }
            }
            if (!f7668f && name.startsWith("oracle.sql.")) {
                try {
                    m17045a(Class.forName("oracle.sql.DATE"), DateCodec.f7766a);
                    m17045a(Class.forName("oracle.sql.TIMESTAMP"), DateCodec.f7766a);
                    ObjectSerializer a4 = this.f7675k.m16921a((IdentityHashMap<Type, ObjectSerializer>) cls);
                    if (a4 != null) {
                        return a4;
                    }
                } catch (Throwable unused4) {
                    f7668f = true;
                }
            }
            if (!f7669g && name.equals("springfox.documentation.spring.web.json.Json")) {
                try {
                    m17045a(Class.forName("springfox.documentation.spring.web.json.Json"), SwaggerJsonSerializer.f7788a);
                    ObjectSerializer a5 = this.f7675k.m16921a((IdentityHashMap<Type, ObjectSerializer>) cls);
                    if (a5 != null) {
                        return a5;
                    }
                } catch (ClassNotFoundException unused5) {
                    f7669g = true;
                }
            }
            if (!f7670h && name.startsWith("com.google.common.collect.")) {
                try {
                    m17045a(Class.forName("com.google.common.collect.HashMultimap"), GuavaCodec.f7628a);
                    m17045a(Class.forName("com.google.common.collect.LinkedListMultimap"), GuavaCodec.f7628a);
                    m17045a(Class.forName("com.google.common.collect.ArrayListMultimap"), GuavaCodec.f7628a);
                    m17045a(Class.forName("com.google.common.collect.TreeMultimap"), GuavaCodec.f7628a);
                    ObjectSerializer a6 = this.f7675k.m16921a((IdentityHashMap<Type, ObjectSerializer>) cls);
                    if (a6 != null) {
                        return a6;
                    }
                } catch (ClassNotFoundException unused6) {
                    f7670h = true;
                }
            }
            if (name.equals("net.sf.json.JSONNull")) {
                try {
                    m17045a(Class.forName("net.sf.json.JSONNull"), MiscCodec.f7648a);
                } catch (ClassNotFoundException unused7) {
                }
                ObjectSerializer a7 = this.f7675k.m16921a((IdentityHashMap<Type, ObjectSerializer>) cls);
                if (a7 != null) {
                    return a7;
                }
            }
            Class<?>[] interfaces = cls.getInterfaces();
            if (interfaces.length == 1 && interfaces[0].isAnnotation()) {
                return AnnotationSerializer.f7746a;
            }
            if (TypeUtils.m16879c(cls)) {
                ObjectSerializer a8 = m17047a(cls.getSuperclass());
                m17045a(cls, a8);
                return a8;
            } else if (z) {
                m17045a(cls, m17043b(cls));
            }
        } else {
            if (!f7666d) {
                try {
                    m17045a(Class.forName("java.awt.Color"), AwtCodec.f7751a);
                    m17045a(Class.forName("java.awt.Font"), AwtCodec.f7751a);
                    m17045a(Class.forName("java.awt.Point"), AwtCodec.f7751a);
                    m17045a(Class.forName("java.awt.Rectangle"), AwtCodec.f7751a);
                } catch (Throwable unused8) {
                    f7666d = true;
                }
            }
            return AwtCodec.f7751a;
        }
        return this.f7675k.m16921a((IdentityHashMap<Type, ObjectSerializer>) cls);
    }

    /* renamed from: a */
    public boolean m17045a(Type type, ObjectSerializer aqVar) {
        return this.f7675k.m16920a(type, aqVar);
    }
}
