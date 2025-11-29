package com.fasterxml.jackson.databind.ser;

import com.fasterxml.jackson.databind.AbstractC4926g;
import com.fasterxml.jackson.databind.AbstractC5020l;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ser.impl.C5069c;
import com.fasterxml.jackson.databind.util.C5127v;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.fasterxml.jackson.databind.ser.j */
/* loaded from: classes3.dex */
public final class C5073j {

    /* renamed from: a */
    private final HashMap<C5127v, AbstractC4926g<Object>> f14983a = new HashMap<>(64);

    /* renamed from: b */
    private final AtomicReference<C5069c> f14984b = new AtomicReference<>();

    /* renamed from: a */
    public C5069c m52918a() {
        C5069c cVar = this.f14984b.get();
        return cVar != null ? cVar : m52906d();
    }

    /* renamed from: d */
    private final synchronized C5069c m52906d() {
        C5069c cVar;
        cVar = this.f14984b.get();
        if (cVar == null) {
            cVar = C5069c.m52930a(this.f14983a);
            this.f14984b.set(cVar);
        }
        return cVar;
    }

    /* renamed from: b */
    public synchronized int m52910b() {
        return this.f14983a.size();
    }

    /* renamed from: a */
    public AbstractC4926g<Object> m52914a(Class<?> cls) {
        AbstractC4926g<Object> gVar;
        synchronized (this) {
            gVar = this.f14983a.get(new C5127v(cls, false));
        }
        return gVar;
    }

    /* renamed from: a */
    public AbstractC4926g<Object> m52917a(JavaType javaType) {
        AbstractC4926g<Object> gVar;
        synchronized (this) {
            gVar = this.f14983a.get(new C5127v(javaType, false));
        }
        return gVar;
    }

    /* renamed from: b */
    public AbstractC4926g<Object> m52909b(JavaType javaType) {
        AbstractC4926g<Object> gVar;
        synchronized (this) {
            gVar = this.f14983a.get(new C5127v(javaType, true));
        }
        return gVar;
    }

    /* renamed from: b */
    public AbstractC4926g<Object> m52908b(Class<?> cls) {
        AbstractC4926g<Object> gVar;
        synchronized (this) {
            gVar = this.f14983a.get(new C5127v(cls, true));
        }
        return gVar;
    }

    /* renamed from: a */
    public void m52916a(JavaType javaType, AbstractC4926g<Object> gVar) {
        synchronized (this) {
            if (this.f14983a.put(new C5127v(javaType, true), gVar) == null) {
                this.f14984b.set(null);
            }
        }
    }

    /* renamed from: a */
    public void m52912a(Class<?> cls, AbstractC4926g<Object> gVar) {
        synchronized (this) {
            if (this.f14983a.put(new C5127v(cls, true), gVar) == null) {
                this.f14984b.set(null);
            }
        }
    }

    /* renamed from: a */
    public void m52911a(Class<?> cls, AbstractC4926g<Object> gVar, AbstractC5020l lVar) throws JsonMappingException {
        synchronized (this) {
            if (this.f14983a.put(new C5127v(cls, false), gVar) == null) {
                this.f14984b.set(null);
            }
            if (gVar instanceof AbstractC5057i) {
                ((AbstractC5057i) gVar).resolve(lVar);
            }
        }
    }

    /* renamed from: a */
    public void m52915a(JavaType javaType, AbstractC4926g<Object> gVar, AbstractC5020l lVar) throws JsonMappingException {
        synchronized (this) {
            if (this.f14983a.put(new C5127v(javaType, false), gVar) == null) {
                this.f14984b.set(null);
            }
            if (gVar instanceof AbstractC5057i) {
                ((AbstractC5057i) gVar).resolve(lVar);
            }
        }
    }

    /* renamed from: a */
    public void m52913a(Class<?> cls, JavaType javaType, AbstractC4926g<Object> gVar, AbstractC5020l lVar) throws JsonMappingException {
        synchronized (this) {
            AbstractC4926g<Object> put = this.f14983a.put(new C5127v(cls, false), gVar);
            AbstractC4926g<Object> put2 = this.f14983a.put(new C5127v(javaType, false), gVar);
            if (put == null || put2 == null) {
                this.f14984b.set(null);
            }
            if (gVar instanceof AbstractC5057i) {
                ((AbstractC5057i) gVar).resolve(lVar);
            }
        }
    }

    /* renamed from: c */
    public synchronized void m52907c() {
        this.f14983a.clear();
    }
}
