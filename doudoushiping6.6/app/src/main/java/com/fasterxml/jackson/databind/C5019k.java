package com.fasterxml.jackson.databind;

import com.fasterxml.jackson.core.AbstractC4826l;
import com.fasterxml.jackson.core.JsonGenerator;
import com.fasterxml.jackson.core.Version;
import com.fasterxml.jackson.databind.ObjectWriter;
import com.fasterxml.jackson.databind.cfg.C4868d;
import com.fasterxml.jackson.databind.jsontype.AbstractC5004e;
import com.fasterxml.jackson.databind.ser.DefaultSerializerProvider;
import com.fasterxml.jackson.databind.ser.impl.AbstractC5062b;
import com.fasterxml.jackson.databind.ser.impl.C5071d;
import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;

/* renamed from: com.fasterxml.jackson.databind.k */
/* loaded from: classes4.dex */
public class C5019k implements AbstractC4826l, Closeable, Flushable {

    /* renamed from: a */
    protected final DefaultSerializerProvider f14860a;

    /* renamed from: b */
    protected final SerializationConfig f14861b;

    /* renamed from: c */
    protected final JsonGenerator f14862c;

    /* renamed from: d */
    protected final AbstractC4926g<Object> f14863d;

    /* renamed from: e */
    protected final AbstractC5004e f14864e;

    /* renamed from: f */
    protected final boolean f14865f;

    /* renamed from: g */
    protected final boolean f14866g;

    /* renamed from: h */
    protected final boolean f14867h;

    /* renamed from: i */
    protected AbstractC5062b f14868i = AbstractC5062b.m52938c();

    /* renamed from: j */
    protected boolean f14869j;

    /* renamed from: k */
    protected boolean f14870k;

    public C5019k(DefaultSerializerProvider defaultSerializerProvider, JsonGenerator jsonGenerator, boolean z, ObjectWriter.Prefetch prefetch) throws IOException {
        this.f14860a = defaultSerializerProvider;
        this.f14862c = jsonGenerator;
        this.f14865f = z;
        this.f14863d = prefetch.getValueSerializer();
        this.f14864e = prefetch.getTypeSerializer();
        this.f14861b = defaultSerializerProvider.getConfig();
        this.f14866g = this.f14861b.isEnabled(SerializationFeature.FLUSH_AFTER_WRITE_VALUE);
        this.f14867h = this.f14861b.isEnabled(SerializationFeature.CLOSE_CLOSEABLE);
    }

    /* renamed from: a */
    public C5019k m53210a(boolean z) throws IOException {
        if (z) {
            this.f14862c.mo52595q();
            this.f14869j = true;
        }
        return this;
    }

    @Override // com.fasterxml.jackson.core.AbstractC4826l
    public Version version() {
        return C4868d.f14528a;
    }

    /* renamed from: a */
    public C5019k m53213a(Object obj) throws IOException {
        if (obj == null) {
            this.f14860a.serializeValue(this.f14862c, null);
            return this;
        } else if (this.f14867h && (obj instanceof Closeable)) {
            return m53208b(obj);
        } else {
            AbstractC4926g<Object> gVar = this.f14863d;
            if (gVar == null) {
                Class<?> cls = obj.getClass();
                AbstractC4926g<Object> a = this.f14868i.mo52936a(cls);
                gVar = a == null ? m53215a(cls) : a;
            }
            this.f14860a.serializeValue(this.f14862c, obj, null, gVar);
            if (this.f14866g) {
                this.f14862c.flush();
            }
            return this;
        }
    }

    /* renamed from: a */
    public C5019k m53212a(Object obj, JavaType javaType) throws IOException {
        if (obj == null) {
            this.f14860a.serializeValue(this.f14862c, null);
            return this;
        } else if (this.f14867h && (obj instanceof Closeable)) {
            return m53207b(obj, javaType);
        } else {
            AbstractC4926g<Object> a = this.f14868i.mo52936a(javaType.getRawClass());
            if (a == null) {
                a = m53216a(javaType);
            }
            this.f14860a.serializeValue(this.f14862c, obj, javaType, a);
            if (this.f14866g) {
                this.f14862c.flush();
            }
            return this;
        }
    }

    /* renamed from: a */
    public C5019k m53209a(Object[] objArr) throws IOException {
        for (Object obj : objArr) {
            m53213a(obj);
        }
        return this;
    }

    /* renamed from: a */
    public <C extends Collection<?>> C5019k m53211a(C c) throws IOException {
        for (Object obj : c) {
            m53213a(obj);
        }
        return this;
    }

    /* renamed from: a */
    public C5019k m53214a(Iterable<?> iterable) throws IOException {
        Iterator<?> it2 = iterable.iterator();
        while (it2.hasNext()) {
            m53213a(it2.next());
        }
        return this;
    }

    @Override // java.io.Flushable
    public void flush() throws IOException {
        if (!this.f14870k) {
            this.f14862c.flush();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (!this.f14870k) {
            this.f14870k = true;
            if (this.f14869j) {
                this.f14869j = false;
                this.f14862c.mo52594r();
            }
            if (this.f14865f) {
                this.f14862c.close();
            }
        }
    }

    /* renamed from: b */
    protected C5019k m53208b(Object obj) throws IOException {
        Throwable th;
        Closeable closeable = (Closeable) obj;
        try {
            AbstractC4926g<Object> gVar = this.f14863d;
            if (gVar == null) {
                Class<?> cls = obj.getClass();
                AbstractC4926g<Object> a = this.f14868i.mo52936a(cls);
                gVar = a == null ? m53215a(cls) : a;
            }
            this.f14860a.serializeValue(this.f14862c, obj, null, gVar);
            if (this.f14866g) {
                this.f14862c.flush();
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            closeable.close();
            return this;
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            if (closeable != null) {
                try {
                    closeable.close();
                } catch (IOException unused) {
                }
            }
            throw th;
        }
    }

    /* renamed from: b */
    protected C5019k m53207b(Object obj, JavaType javaType) throws IOException {
        Throwable th;
        Closeable closeable = (Closeable) obj;
        try {
            AbstractC4926g<Object> a = this.f14868i.mo52936a(javaType.getRawClass());
            if (a == null) {
                a = m53216a(javaType);
            }
            this.f14860a.serializeValue(this.f14862c, obj, javaType, a);
            if (this.f14866g) {
                this.f14862c.flush();
            }
            closeable = null;
            try {
                closeable.close();
                return this;
            } catch (Throwable th2) {
                th = th2;
                if (closeable != null) {
                    try {
                        closeable.close();
                    } catch (IOException unused) {
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* renamed from: a */
    private final AbstractC4926g<Object> m53215a(Class<?> cls) throws JsonMappingException {
        AbstractC5062b.C5066d dVar;
        AbstractC5004e eVar = this.f14864e;
        if (eVar == null) {
            dVar = this.f14868i.m52943a(cls, this.f14860a);
        } else {
            dVar = this.f14868i.m52944a(cls, new C5071d(eVar, this.f14860a.findValueSerializer(cls, (BeanProperty) null)));
        }
        this.f14868i = dVar.f14965b;
        return dVar.f14964a;
    }

    /* renamed from: a */
    private final AbstractC4926g<Object> m53216a(JavaType javaType) throws JsonMappingException {
        AbstractC5062b.C5066d dVar;
        AbstractC5004e eVar = this.f14864e;
        if (eVar == null) {
            dVar = this.f14868i.m52946a(javaType, this.f14860a);
        } else {
            dVar = this.f14868i.m52947a(javaType, new C5071d(eVar, this.f14860a.findValueSerializer(javaType, (BeanProperty) null)));
        }
        this.f14868i = dVar.f14965b;
        return dVar.f14964a;
    }
}
