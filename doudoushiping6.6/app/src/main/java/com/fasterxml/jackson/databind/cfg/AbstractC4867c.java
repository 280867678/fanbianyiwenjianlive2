package com.fasterxml.jackson.databind.cfg;

import com.fasterxml.jackson.annotation.AbstractC4738ab;
import com.fasterxml.jackson.annotation.ObjectIdGenerator;
import com.fasterxml.jackson.databind.AbstractC4869d;
import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC4928h;
import com.fasterxml.jackson.databind.DeserializationConfig;
import com.fasterxml.jackson.databind.PropertyNamingStrategy;
import com.fasterxml.jackson.databind.SerializationConfig;
import com.fasterxml.jackson.databind.deser.AbstractC4908m;
import com.fasterxml.jackson.databind.introspect.AbstractC4937a;
import com.fasterxml.jackson.databind.introspect.AbstractC4949j;
import com.fasterxml.jackson.databind.jsontype.AbstractC5002c;
import com.fasterxml.jackson.databind.jsontype.AbstractC5003d;
import com.fasterxml.jackson.databind.ser.VirtualBeanPropertyWriter;
import com.fasterxml.jackson.databind.util.AbstractC5109i;

/* renamed from: com.fasterxml.jackson.databind.cfg.c */
/* loaded from: classes3.dex */
public abstract class AbstractC4867c {
    /* renamed from: a */
    public abstract AbstractC4869d<?> m53811a(DeserializationConfig deserializationConfig, AbstractC4937a aVar, Class<?> cls);

    /* renamed from: a */
    public abstract AbstractC4926g<?> m53810a(SerializationConfig serializationConfig, AbstractC4937a aVar, Class<?> cls);

    /* renamed from: a */
    public abstract AbstractC5003d<?> m53808a(MapperConfig<?> mapperConfig, AbstractC4937a aVar, Class<?> cls);

    /* renamed from: a */
    public VirtualBeanPropertyWriter m53807a(MapperConfig<?> mapperConfig, Class<?> cls) {
        return null;
    }

    /* renamed from: a */
    public Object m53809a(SerializationConfig serializationConfig, AbstractC4949j jVar, Class<?> cls) {
        return null;
    }

    /* renamed from: b */
    public abstract AbstractC4928h m53806b(DeserializationConfig deserializationConfig, AbstractC4937a aVar, Class<?> cls);

    /* renamed from: b */
    public abstract AbstractC5002c m53805b(MapperConfig<?> mapperConfig, AbstractC4937a aVar, Class<?> cls);

    /* renamed from: c */
    public AbstractC4908m m53804c(MapperConfig<?> mapperConfig, AbstractC4937a aVar, Class<?> cls) {
        return null;
    }

    /* renamed from: d */
    public ObjectIdGenerator<?> m53803d(MapperConfig<?> mapperConfig, AbstractC4937a aVar, Class<?> cls) {
        return null;
    }

    /* renamed from: e */
    public AbstractC4738ab m53802e(MapperConfig<?> mapperConfig, AbstractC4937a aVar, Class<?> cls) {
        return null;
    }

    /* renamed from: f */
    public PropertyNamingStrategy m53801f(MapperConfig<?> mapperConfig, AbstractC4937a aVar, Class<?> cls) {
        return null;
    }

    /* renamed from: g */
    public AbstractC5109i<?, ?> m53800g(MapperConfig<?> mapperConfig, AbstractC4937a aVar, Class<?> cls) {
        return null;
    }
}
