package com.google.gson.internal;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.p219a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.gson.internal.d */
/* loaded from: classes.dex */
public final class Excluder implements TypeAdapterFactory, Cloneable {

    /* renamed from: a */
    public static final Excluder f23531a = new Excluder();

    /* renamed from: b */
    private static final double f23532b = -1.0d;

    /* renamed from: f */
    private boolean f23536f;

    /* renamed from: c */
    private double f23533c = f23532b;

    /* renamed from: d */
    private int f23534d = 136;

    /* renamed from: e */
    private boolean f23535e = true;

    /* renamed from: g */
    private List<ExclusionStrategy> f23537g = Collections.emptyList();

    /* renamed from: h */
    private List<ExclusionStrategy> f23538h = Collections.emptyList();

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public Excluder m13587a(double d) {
        Excluder a = clone();
        a.f23533c = d;
        return a;
    }

    /* renamed from: a */
    public Excluder m13579a(int... iArr) {
        Excluder a = clone();
        a.f23534d = 0;
        for (int i : iArr) {
            a.f23534d = i | a.f23534d;
        }
        return a;
    }

    /* renamed from: b */
    public Excluder m13578b() {
        Excluder a = clone();
        a.f23535e = false;
        return a;
    }

    /* renamed from: c */
    public Excluder m13575c() {
        Excluder a = clone();
        a.f23536f = true;
        return a;
    }

    /* renamed from: a */
    public Excluder m13583a(ExclusionStrategy bVar, boolean z, boolean z2) {
        Excluder a = clone();
        if (z) {
            a.f23537g = new ArrayList(this.f23537g);
            a.f23537g.add(bVar);
        }
        if (z2) {
            a.f23538h = new ArrayList(this.f23538h);
            a.f23538h.add(bVar);
        }
        return a;
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* renamed from: a */
    public <T> TypeAdapter<T> mo13421a(final Gson eVar, final TypeToken<T> aVar) {
        Class<? super T> a = aVar.m13879a();
        boolean a2 = m13582a(a);
        final boolean z = a2 || m13576b(a, true);
        final boolean z2 = a2 || m13576b(a, false);
        if (z || z2) {
            return new TypeAdapter<T>() { // from class: com.google.gson.internal.d.1

                /* renamed from: f */
                private TypeAdapter<T> f23544f;

                /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
                @Override // com.google.gson.TypeAdapter
                /* renamed from: b */
                public T mo9774b(JsonReader aVar2) throws IOException {
                    if (!z2) {
                        return m13572b().mo9774b(aVar2);
                    }
                    aVar2.mo13465n();
                    return null;
                }

                @Override // com.google.gson.TypeAdapter
                /* renamed from: a */
                public void mo9776a(JsonWriter cVar, T t) throws IOException {
                    if (z) {
                        cVar.mo13429f();
                    } else {
                        m13572b().mo9776a(cVar, (JsonWriter) t);
                    }
                }

                /* renamed from: b */
                private TypeAdapter<T> m13572b() {
                    TypeAdapter<T> sVar = this.f23544f;
                    if (sVar != 0) {
                        return sVar;
                    }
                    TypeAdapter<T> a3 = eVar.m13841a(Excluder.this, aVar);
                    this.f23544f = a3;
                    return a3;
                }
            };
        }
        return null;
    }

    /* renamed from: a */
    public boolean m13580a(Field field, boolean z) {
        Expose expose;
        if ((this.f23534d & field.getModifiers()) != 0) {
            return true;
        }
        if (!(this.f23533c == f23532b || m13585a((Since) field.getAnnotation(Since.class), (Until) field.getAnnotation(Until.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f23536f && ((expose = (Expose) field.getAnnotation(Expose.class)) == null || (!z ? !expose.deserialize() : !expose.serialize()))) {
            return true;
        }
        if ((!this.f23535e && m13574c(field.getType())) || m13577b(field.getType())) {
            return true;
        }
        List<ExclusionStrategy> list = z ? this.f23537g : this.f23538h;
        if (list.isEmpty()) {
            return false;
        }
        FieldAttributes cVar = new FieldAttributes(field);
        for (ExclusionStrategy bVar : list) {
            if (bVar.m13864a(cVar)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m13582a(Class<?> cls) {
        if (this.f23533c == f23532b || m13585a((Since) cls.getAnnotation(Since.class), (Until) cls.getAnnotation(Until.class))) {
            return (!this.f23535e && m13574c(cls)) || m13577b(cls);
        }
        return true;
    }

    /* renamed from: a */
    public boolean m13581a(Class<?> cls, boolean z) {
        return m13582a(cls) || m13576b(cls, z);
    }

    /* renamed from: b */
    private boolean m13576b(Class<?> cls, boolean z) {
        for (ExclusionStrategy bVar : z ? this.f23537g : this.f23538h) {
            if (bVar.m13863a(cls)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private boolean m13577b(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    /* renamed from: c */
    private boolean m13574c(Class<?> cls) {
        return cls.isMemberClass() && !m13573d(cls);
    }

    /* renamed from: d */
    private boolean m13573d(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    /* renamed from: a */
    private boolean m13585a(Since since, Until until) {
        return m13586a(since) && m13584a(until);
    }

    /* renamed from: a */
    private boolean m13586a(Since since) {
        return since == null || since.value() <= this.f23533c;
    }

    /* renamed from: a */
    private boolean m13584a(Until until) {
        return until == null || until.value() > this.f23533c;
    }
}
