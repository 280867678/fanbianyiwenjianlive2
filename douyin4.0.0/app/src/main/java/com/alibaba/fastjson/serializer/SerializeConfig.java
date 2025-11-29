package com.alibaba.fastjson.serializer;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONAware;
import com.alibaba.fastjson.JSONStreamAware;
import com.alibaba.fastjson.PropertyNamingStrategy;
import com.alibaba.fastjson.p089a.IdentityHashMap;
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
    public static final SerializeConfig f10877a = new SerializeConfig();

    /* renamed from: c */
    public PropertyNamingStrategy f10879c;

    /* renamed from: b */
    protected String f10878b = JSON.DEFAULT_TYPE_KEY;

    /* renamed from: d */
    private final IdentityHashMap<ObjectSerializer> f10880d = new IdentityHashMap<>(1024);

    /* renamed from: a */
    public static final SerializeConfig m33182a() {
        return f10877a;
    }

    /* renamed from: a */
    public ObjectSerializer m33181a(Class<?> cls) {
        return m33180a(cls, cls.getModifiers(), false, true, true, true);
    }

    /* renamed from: a */
    public ObjectSerializer m33180a(Class<?> cls, int i, boolean z, boolean z2, boolean z3, boolean z4) {
        ObjectSerializer a = this.f10880d.m33460a(cls);
        if (a != null) {
            return a;
        }
        JavaBeanSerializer nVar = new JavaBeanSerializer(cls, i, null, z, z2, z3, z4, this.f10879c);
        this.f10880d.m33459a(cls, nVar);
        return nVar;
    }

    public SerializeConfig() {
        this.f10880d.m33459a(Boolean.class, BooleanCodec.f10836a);
        this.f10880d.m33459a(Character.class, MiscCodec.f10870a);
        this.f10880d.m33459a(Byte.class, IntegerCodec.f10847a);
        this.f10880d.m33459a(Short.class, IntegerCodec.f10847a);
        this.f10880d.m33459a(Integer.class, IntegerCodec.f10847a);
        this.f10880d.m33459a(Long.class, IntegerCodec.f10847a);
        this.f10880d.m33459a(Float.class, NumberCodec.f10871a);
        this.f10880d.m33459a(Double.class, NumberCodec.f10871a);
        this.f10880d.m33459a(Number.class, NumberCodec.f10871a);
        this.f10880d.m33459a(BigDecimal.class, BigDecimalCodec.f10835a);
        this.f10880d.m33459a(BigInteger.class, BigDecimalCodec.f10835a);
        this.f10880d.m33459a(String.class, StringCodec.f10828a);
        this.f10880d.m33459a(Object[].class, ArrayCodec.f10829a);
        this.f10880d.m33459a(Class.class, MiscCodec.f10870a);
        this.f10880d.m33459a(SimpleDateFormat.class, MiscCodec.f10870a);
        this.f10880d.m33459a(Locale.class, MiscCodec.f10870a);
        this.f10880d.m33459a(Currency.class, MiscCodec.f10870a);
        this.f10880d.m33459a(TimeZone.class, MiscCodec.f10870a);
        this.f10880d.m33459a(UUID.class, MiscCodec.f10870a);
        this.f10880d.m33459a(URI.class, MiscCodec.f10870a);
        this.f10880d.m33459a(URL.class, MiscCodec.f10870a);
        this.f10880d.m33459a(Pattern.class, MiscCodec.f10870a);
        this.f10880d.m33459a(Charset.class, MiscCodec.f10870a);
    }

    /* renamed from: b */
    public ObjectSerializer m33176b(Class<?> cls) {
        MapSerializer pVar;
        Class<? super Object> superclass;
        boolean z;
        MiscCodec qVar;
        ObjectSerializer a = this.f10880d.m33460a(cls);
        if (a != null) {
            return a;
        }
        if (Map.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar = this.f10880d;
            MapSerializer pVar2 = new MapSerializer();
            bVar.m33459a(cls, pVar2);
            pVar = pVar2;
        } else if (AbstractSequentialList.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar2 = this.f10880d;
            CollectionCodec gVar = CollectionCodec.f10837a;
            bVar2.m33459a(cls, gVar);
            pVar = gVar;
        } else if (List.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar3 = this.f10880d;
            ListSerializer oVar = new ListSerializer();
            bVar3.m33459a(cls, oVar);
            pVar = oVar;
        } else if (Collection.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar4 = this.f10880d;
            CollectionCodec gVar2 = CollectionCodec.f10837a;
            bVar4.m33459a(cls, gVar2);
            pVar = gVar2;
        } else if (Date.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar5 = this.f10880d;
            DateCodec hVar = DateCodec.f10838a;
            bVar5.m33459a(cls, hVar);
            pVar = hVar;
        } else if (JSONAware.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar6 = this.f10880d;
            MiscCodec qVar2 = MiscCodec.f10870a;
            bVar6.m33459a(cls, qVar2);
            pVar = qVar2;
        } else if (JSONSerializable.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar7 = this.f10880d;
            MiscCodec qVar3 = MiscCodec.f10870a;
            bVar7.m33459a(cls, qVar3);
            pVar = qVar3;
        } else if (JSONStreamAware.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar8 = this.f10880d;
            MiscCodec qVar4 = MiscCodec.f10870a;
            bVar8.m33459a(cls, qVar4);
            pVar = qVar4;
        } else if (cls.isEnum() || !((superclass = cls.getSuperclass()) == null || superclass == Object.class || !superclass.isEnum())) {
            IdentityHashMap<ObjectSerializer> bVar9 = this.f10880d;
            EnumSerializer iVar = new EnumSerializer();
            bVar9.m33459a(cls, iVar);
            pVar = iVar;
        } else if (cls.isArray()) {
            Class<?> componentType = cls.getComponentType();
            ObjectSerializer b = m33176b(componentType);
            IdentityHashMap<ObjectSerializer> bVar10 = this.f10880d;
            ArraySerializer cVar = new ArraySerializer(componentType, b);
            bVar10.m33459a(cls, cVar);
            pVar = cVar;
        } else if (Throwable.class.isAssignableFrom(cls)) {
            JavaBeanSerializer nVar = new JavaBeanSerializer(cls, this.f10879c);
            nVar.f10865a |= SerializerFeature.WriteClassName.mask;
            this.f10880d.m33459a(cls, nVar);
            pVar = nVar;
        } else if (TimeZone.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar11 = this.f10880d;
            MiscCodec qVar5 = MiscCodec.f10870a;
            bVar11.m33459a(cls, qVar5);
            pVar = qVar5;
        } else if (Charset.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar12 = this.f10880d;
            MiscCodec qVar6 = MiscCodec.f10870a;
            bVar12.m33459a(cls, qVar6);
            pVar = qVar6;
        } else if (Enumeration.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar13 = this.f10880d;
            MiscCodec qVar7 = MiscCodec.f10870a;
            bVar13.m33459a(cls, qVar7);
            pVar = qVar7;
        } else if (Calendar.class.isAssignableFrom(cls)) {
            IdentityHashMap<ObjectSerializer> bVar14 = this.f10880d;
            DateCodec hVar2 = DateCodec.f10838a;
            bVar14.m33459a(cls, hVar2);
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
                ObjectSerializer b2 = m33176b(cls.getSuperclass());
                this.f10880d.m33459a(cls, b2);
                return b2;
            }
            if (cls.getName().startsWith("android.net.Uri$")) {
                qVar = MiscCodec.f10870a;
            } else {
                qVar = new JavaBeanSerializer(cls, this.f10879c);
            }
            this.f10880d.m33459a(cls, qVar);
            pVar = qVar;
        }
        return pVar == null ? this.f10880d.m33460a(cls) : pVar;
    }

    /* renamed from: a */
    public boolean m33178a(Type type, ObjectSerializer tVar) {
        return this.f10880d.m33459a(type, tVar);
    }

    /* renamed from: b */
    public String m33177b() {
        return this.f10878b;
    }

    /* renamed from: a */
    public void m33179a(String str) {
        this.f10878b = str;
    }
}
