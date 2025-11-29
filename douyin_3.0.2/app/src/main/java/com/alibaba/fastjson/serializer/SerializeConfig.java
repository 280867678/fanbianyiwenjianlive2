package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONAware;
import com.alibaba.fastjson.JSONStreamAware;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.p082a.IdentityHashMap;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.URI;
import java.net.URL;
import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.AbstractSequentialList;
import java.util.Calendar;
import java.util.Collection;
import java.util.Currency;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.regex.Pattern;

/* renamed from: com.alibaba.fastjson.serializer.x */
/* loaded from: classes.dex */
public class SerializeConfig {

    /* renamed from: a */
    public static final SerializeConfig f9347a = new SerializeConfig();

    /* renamed from: c */
    public PropertyNamingStrategy f9349c;

    /* renamed from: b */
    protected String f9348b = JSON.DEFAULT_TYPE_KEY;

    /* renamed from: d */
    private final IdentityHashMap<ObjectSerializer> f9350d = new IdentityHashMap<>(1024);

    /* renamed from: a */
    public static final SerializeConfig m29338a() {
        return f9347a;
    }

    /* renamed from: a */
    public ObjectSerializer m29337a(Class<?> cls) {
        return m29336a(cls, cls.getModifiers(), false, true, true, true);
    }

    /* renamed from: a */
    public ObjectSerializer m29336a(Class<?> cls, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        ObjectSerializer a = this.f9350d.m29616a(cls);
        if (a != null) {
            return a;
        }
        JavaBeanSerializer nVar = new JavaBeanSerializer(cls, i, null, z, z2, z3, z4, this.f9349c);
        this.f9350d.m29615a(cls, nVar);
        return nVar;
    }

    public SerializeConfig() {
        this.f9350d.m29615a(Boolean.class, BooleanCodec.f9306a);
        this.f9350d.m29615a(Character.class, MiscCodec.f9340a);
        this.f9350d.m29615a(Byte.class, IntegerCodec.f9317a);
        this.f9350d.m29615a(Short.class, IntegerCodec.f9317a);
        this.f9350d.m29615a(Integer.class, IntegerCodec.f9317a);
        this.f9350d.m29615a(Long.class, IntegerCodec.f9317a);
        this.f9350d.m29615a(Float.class, NumberCodec.f9341a);
        this.f9350d.m29615a(Double.class, NumberCodec.f9341a);
        this.f9350d.m29615a(Number.class, NumberCodec.f9341a);
        this.f9350d.m29615a(BigDecimal.class, BigDecimalCodec.f9305a);
        this.f9350d.m29615a(BigInteger.class, BigDecimalCodec.f9305a);
        this.f9350d.m29615a(String.class, StringCodec.f9298a);
        this.f9350d.m29615a(Object[].class, ArrayCodec.f9299a);
        this.f9350d.m29615a(Class.class, MiscCodec.f9340a);
        this.f9350d.m29615a(SimpleDateFormat.class, MiscCodec.f9340a);
        this.f9350d.m29615a(Locale.class, MiscCodec.f9340a);
        this.f9350d.m29615a(Currency.class, MiscCodec.f9340a);
        this.f9350d.m29615a(TimeZone.class, MiscCodec.f9340a);
        this.f9350d.m29615a(UUID.class, MiscCodec.f9340a);
        this.f9350d.m29615a(URI.class, MiscCodec.f9340a);
        this.f9350d.m29615a(URL.class, MiscCodec.f9340a);
        this.f9350d.m29615a(Pattern.class, MiscCodec.f9340a);
        this.f9350d.m29615a(Charset.class, MiscCodec.f9340a);
    }

    /* renamed from: b */
    public ObjectSerializer m29332b(Class<?> cls) {
        MapSerializer pVar;
        Class<? super Object> superclass;
        boolean z;
        MiscCodec qVar;
        ObjectSerializer a = this.f9350d.m29616a(cls);
        if (a != null) {
            return a;
        }
        if (Map.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar = this.f9350d;
            MapSerializer pVar2 = new MapSerializer();
            bVar.m29615a(cls, pVar2);
            pVar = pVar2;
        } else if (AbstractSequentialList.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar2 = this.f9350d;
            CollectionCodec gVar = CollectionCodec.f9307a;
            bVar2.m29615a(cls, gVar);
            pVar = gVar;
        } else if (List.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar3 = this.f9350d;
            ListSerializer oVar = new ListSerializer();
            bVar3.m29615a(cls, oVar);
            pVar = oVar;
        } else if (Collection.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar4 = this.f9350d;
            CollectionCodec gVar2 = CollectionCodec.f9307a;
            bVar4.m29615a(cls, gVar2);
            pVar = gVar2;
        } else if (Date.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar5 = this.f9350d;
            DateCodec hVar = DateCodec.f9308a;
            bVar5.m29615a(cls, hVar);
            pVar = hVar;
        } else if (JSONAware.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar6 = this.f9350d;
            MiscCodec qVar2 = MiscCodec.f9340a;
            bVar6.m29615a(cls, qVar2);
            pVar = qVar2;
        } else if (JSONSerializable.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar7 = this.f9350d;
            MiscCodec qVar3 = MiscCodec.f9340a;
            bVar7.m29615a(cls, qVar3);
            pVar = qVar3;
        } else if (JSONStreamAware.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar8 = this.f9350d;
            MiscCodec qVar4 = MiscCodec.f9340a;
            bVar8.m29615a(cls, qVar4);
            pVar = qVar4;
        } else if (cls.isEnum() || !((superclass = cls.getSuperclass()) == null || superclass == Object.class || !superclass.isEnum())) {
            IdentityHashMap<ObjectSerializer> bVar9 = this.f9350d;
            EnumSerializer iVar = new EnumSerializer();
            bVar9.m29615a(cls, iVar);
            pVar = iVar;
        } else if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            ObjectSerializer b = m29332b(componentType);
            IdentityHashMap<ObjectSerializer> bVar10 = this.f9350d;
            ArraySerializer cVar = new ArraySerializer(componentType, b);
            bVar10.m29615a(cls, cVar);
            pVar = cVar;
        } else if (Throwable.class.isAssignableFrom(cls)) {
            JavaBeanSerializer nVar = new JavaBeanSerializer(cls, this.f9349c);
            nVar.f9335a |= SerializerFeature.WriteClassName.mask;
            this.f9350d.m29615a(cls, nVar);
            pVar = nVar;
        } else if (TimeZone.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar11 = this.f9350d;
            MiscCodec qVar5 = MiscCodec.f9340a;
            bVar11.m29615a(cls, qVar5);
            pVar = qVar5;
        } else if (Charset.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar12 = this.f9350d;
            MiscCodec qVar6 = MiscCodec.f9340a;
            bVar12.m29615a(cls, qVar6);
            pVar = qVar6;
        } else if (Enumeration.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar13 = this.f9350d;
            MiscCodec qVar7 = MiscCodec.f9340a;
            bVar13.m29615a(cls, qVar7);
            pVar = qVar7;
        } else if (Calendar.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar14 = this.f9350d;
            DateCodec hVar2 = DateCodec.f9308a;
            bVar14.m29615a(cls, hVar2);
            pVar = hVar2;
        } else {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            boolean z2 = false;
            int i = 0;
            while (true) {
                z = true;
                if (i >= length) {
                    z = false;
                    break;
                }
                Class<?> cls2 = interfaces[i];
                if (cls2.getName().equals("net.sf.cglib.proxy.Factory") || cls2.getName().equals("org.springframework.cglib.proxy.Factory")) {
                    break;
                } else if (cls2.getName().equals("javassist.util.proxy.ProxyObject")) {
                    break;
                } else {
                    i++;
                }
            }
            z2 = true;
            z = false;
            if (z2 || z) {
                ObjectSerializer b2 = m29332b(cls.getSuperclass());
                this.f9350d.m29615a(cls, b2);
                return b2;
            }
            if (cls.getName().startsWith("android.net.Uri$")) {
                qVar = MiscCodec.f9340a;
            } else {
                qVar = new JavaBeanSerializer(cls, this.f9349c);
            }
            this.f9350d.m29615a(cls, qVar);
            pVar = qVar;
        }
        return pVar == null ? this.f9350d.m29616a(cls) : pVar;
    }

    /* renamed from: a */
    public boolean m29334a(Type type, ObjectSerializer tVar) {
        return this.f9350d.m29615a(type, tVar);
    }

    /* renamed from: b */
    public String m29333b() {
        return this.f9348b;
    }

    /* renamed from: a */
    public void m29335a(String str) {
        this.f9348b = str;
    }
}
