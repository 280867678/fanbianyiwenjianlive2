package com.google.gson.internal;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.p239a.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.gson.internal.d */
/* loaded from: classes2.dex */
public final class Excluder implements TypeAdapterFactory, Cloneable {

    /* renamed from: a */
    public static final Excluder f25557a = new Excluder();

    /* renamed from: b */
    private static final double f25558b = -1.0d;

    /* renamed from: f */
    private boolean f25562f;

    /* renamed from: c */
    private double f25559c = f25558b;

    /* renamed from: d */
    private int f25560d = 136;

    /* renamed from: e */
    private boolean f25561e = true;

    /* renamed from: g */
    private List<ExclusionStrategy> f25563g = Collections.emptyList();

    /* renamed from: h */
    private List<ExclusionStrategy> f25564h = Collections.emptyList();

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
    public Excluder m16172a(double d) {
        Excluder a = clone();
        a.f25559c = d;
        return a;
    }

    /* renamed from: a */
    public Excluder m16164a(int... iArr) {
        Excluder a = clone();
        a.f25560d = 0;
        for (int i : iArr) {
            a.f25560d = i | a.f25560d;
        }
        return a;
    }

    /* renamed from: b */
    public Excluder m16163b() {
        Excluder a = clone();
        a.f25561e = false;
        return a;
    }

    /* renamed from: c */
    public Excluder m16160c() {
        Excluder a = clone();
        a.f25562f = true;
        return a;
    }

    /* renamed from: a */
    public Excluder m16168a(ExclusionStrategy bVar, boolean z, boolean z2) {
        Excluder a = clone();
        if (z) {
            a.f25563g = new ArrayList(this.f25563g);
            a.f25563g.add(bVar);
        }
        if (z2) {
            a.f25564h = new ArrayList(this.f25564h);
            a.f25564h.add(bVar);
        }
        return a;
    }

    @Override // com.google.gson.TypeAdapterFactory
    /* renamed from: a */
    public <T> TypeAdapter<T> mo16006a(final Gson eVar, final TypeToken<T> aVar) {
        Class<? super T> a = aVar.m16464a();
        boolean a2 = m16167a(a);
        final boolean z = a2 || m16161b(a, true);
        final boolean z2 = a2 || m16161b(a, false);
        if (z || z2) {
            return new TypeAdapter<T>() { // from class: com.google.gson.internal.d.1

                /* renamed from: f */
                private TypeAdapter<T> f25570f;

                /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
                @Override // com.google.gson.TypeAdapter
                /* renamed from: b */
                public T mo12164b(JsonReader aVar2) throws IOException {
                    if (!z2) {
                        return m16157b().mo12164b(aVar2);
                    }
                    aVar2.mo16050n();
                    return null;
                }

                @Override // com.google.gson.TypeAdapter
                /* renamed from: a */
                public void mo12166a(JsonWriter cVar, T t) throws IOException {
                    if (z) {
                        cVar.mo16014f();
                    } else {
                        m16157b().mo12166a(cVar, (JsonWriter) t);
                    }
                }

                /* renamed from: b */
                private TypeAdapter<T> m16157b() {
                    TypeAdapter<T> sVar = this.f25570f;
                    if (sVar != 0) {
                        return sVar;
                    }
                    TypeAdapter<T> a3 = eVar.m16426a(Excluder.this, aVar);
                    this.f25570f = a3;
                    return a3;
                }
            };
        }
        return null;
    }

    /* renamed from: a */
    public boolean m16165a(Field field, boolean z) {
        Expose expose;
        if ((this.f25560d & field.getModifiers()) != 0) {
            return true;
        }
        if (!(this.f25559c == f25558b || m16170a((Since) field.getAnnotation(Since.class), (Until) field.getAnnotation(Until.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f25562f && ((expose = (Expose) field.getAnnotation(Expose.class)) == null || (!z ? !expose.deserialize() : !expose.serialize()))) {
            return true;
        }
        if ((!this.f25561e && m16159c(field.getType())) || m16162b(field.getType())) {
            return true;
        }
        List<ExclusionStrategy> list = z ? this.f25563g : this.f25564h;
        if (list.isEmpty()) {
            return false;
        }
        FieldAttributes cVar = new FieldAttributes(field);
        for (ExclusionStrategy bVar : list) {
            if (bVar.m16449a(cVar)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    private boolean m16167a(Class<?> cls) {
        if (this.f25559c == f25558b || m16170a((Since) cls.getAnnotation(Since.class), (Until) cls.getAnnotation(Until.class))) {
            return (!this.f25561e && m16159c(cls)) || m16162b(cls);
        }
        return true;
    }

    /* renamed from: a */
    public boolean m16166a(Class<?> cls, boolean z) {
        return m16167a(cls) || m16161b(cls, z);
    }

    /* renamed from: b */
    private boolean m16161b(Class<?> cls, boolean z) {
        for (ExclusionStrategy bVar : z ? this.f25563g : this.f25564h) {
            if (bVar.m16448a(cls)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    private boolean m16162b(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    /* renamed from: c */
    private boolean m16159c(Class<?> cls) {
        return cls.isMemberClass() && !m16158d(cls);
    }

    /* renamed from: d */
    private boolean m16158d(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    /* renamed from: a */
    private boolean m16170a(Since since, Until until) {
        return m16171a(since) && m16169a(until);
    }

    /* renamed from: a */
    private boolean m16171a(Since since) {
        return since == null || since.value() <= this.f25559c;
    }

    /* renamed from: a */
    private boolean m16169a(Until until) {
        return until == null || until.value() > this.f25559c;
    }
}
