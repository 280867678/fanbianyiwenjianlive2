package com.google.gson.internal;

import com.google.gson.ExclusionStrategy;
import com.google.gson.FieldAttributes;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Collections;
import java.util.List;

/* loaded from: classes2.dex */
public final class Excluder implements TypeAdapterFactory, Cloneable {

    /* renamed from: a */
    public static final Excluder f27698a = new Excluder();

    /* renamed from: e */
    public boolean f27702e;

    /* renamed from: b */
    public double f27699b = -1.0d;

    /* renamed from: c */
    public int f27700c = 136;

    /* renamed from: d */
    public boolean f27701d = true;

    /* renamed from: f */
    public List<ExclusionStrategy> f27703f = Collections.emptyList();

    /* renamed from: g */
    public List<ExclusionStrategy> f27704g = Collections.emptyList();

    @Override // com.google.gson.TypeAdapterFactory
    /* renamed from: a */
    public <T> TypeAdapter<T> mo15242a(final Gson gson, final TypeToken<T> typeToken) {
        Class<? super T> rawType = typeToken.getRawType();
        boolean a = m15360a(rawType);
        final boolean z = a || m15356b(rawType, true);
        final boolean z2 = a || m15356b(rawType, false);
        if (z || z2) {
            return new TypeAdapter<T>() { // from class: com.google.gson.internal.Excluder.1

                /* renamed from: a */
                public TypeAdapter<T> f27705a;

                /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
                @Override // com.google.gson.TypeAdapter
                /* renamed from: a */
                public T mo15235a(JsonReader jsonReader) throws IOException {
                    if (!z2) {
                        return m15353b().mo15235a(jsonReader);
                    }
                    jsonReader.mo15192ga();
                    return null;
                }

                /* renamed from: b */
                public final TypeAdapter<T> m15353b() {
                    TypeAdapter<T> typeAdapter = this.f27705a;
                    if (typeAdapter != 0) {
                        return typeAdapter;
                    }
                    TypeAdapter<T> a2 = gson.m15444a(Excluder.this, typeToken);
                    this.f27705a = a2;
                    return a2;
                }

                @Override // com.google.gson.TypeAdapter
                /* renamed from: a */
                public void mo15233a(JsonWriter jsonWriter, T t) throws IOException {
                    if (z) {
                        jsonWriter.mo15187S();
                    } else {
                        m15353b().mo15233a(jsonWriter, t);
                    }
                }
            };
        }
        return null;
    }

    /* renamed from: b */
    public final boolean m15356b(Class<?> cls, boolean z) {
        for (ExclusionStrategy exclusionStrategy : z ? this.f27703f : this.f27704g) {
            if (exclusionStrategy.m15455a(cls)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: c */
    public final boolean m15355c(Class<?> cls) {
        return cls.isMemberClass() && !m15354d(cls);
    }

    /* renamed from: d */
    public final boolean m15354d(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    public Excluder clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: b */
    public final boolean m15357b(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    /* renamed from: a */
    public boolean m15358a(Field field, boolean z) {
        Expose expose;
        if ((this.f27700c & field.getModifiers()) != 0) {
            return true;
        }
        if (!(this.f27699b == -1.0d || m15362a((Since) field.getAnnotation(Since.class), (Until) field.getAnnotation(Until.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.f27702e && ((expose = (Expose) field.getAnnotation(Expose.class)) == null || (!z ? !expose.deserialize() : !expose.serialize()))) {
            return true;
        }
        if ((!this.f27701d && m15355c(field.getType())) || m15357b(field.getType())) {
            return true;
        }
        List<ExclusionStrategy> list = z ? this.f27703f : this.f27704g;
        if (list.isEmpty()) {
            return false;
        }
        FieldAttributes fieldAttributes = new FieldAttributes(field);
        for (ExclusionStrategy exclusionStrategy : list) {
            if (exclusionStrategy.m15456a(fieldAttributes)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: a */
    public final boolean m15360a(Class<?> cls) {
        if (this.f27699b == -1.0d || m15362a((Since) cls.getAnnotation(Since.class), (Until) cls.getAnnotation(Until.class))) {
            return (!this.f27701d && m15355c(cls)) || m15357b(cls);
        }
        return true;
    }

    /* renamed from: a */
    public boolean m15359a(Class<?> cls, boolean z) {
        return m15360a(cls) || m15356b(cls, z);
    }

    /* renamed from: a */
    public final boolean m15362a(Since since, Until until) {
        return m15363a(since) && m15361a(until);
    }

    /* renamed from: a */
    public final boolean m15363a(Since since) {
        return since == null || since.value() <= this.f27699b;
    }

    /* renamed from: a */
    public final boolean m15361a(Until until) {
        return until == null || until.value() > this.f27699b;
    }
}
