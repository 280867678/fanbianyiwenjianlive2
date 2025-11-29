package com.google.gson.internal;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import com.google.gson.b;
import com.google.gson.e;
import com.google.gson.s;
import com.google.gson.stream.c;
import com.google.gson.t;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: Excluder.java */
/* loaded from: classes.dex */
public final class d implements t, Cloneable {
    private static final double u0 = -1.0d;
    public static final d v0 = new d();
    private boolean r0;
    private double o0 = u0;
    private int p0 = 136;
    private boolean q0 = true;
    private List<b> s0 = Collections.emptyList();
    private List<b> t0 = Collections.emptyList();

    private boolean b(Class<?> cls, boolean z) {
        for (b bVar : z ? this.s0 : this.t0) {
            if (bVar.a(cls)) {
                return true;
            }
        }
        return false;
    }

    public d a(double d2) {
        d clone = clone();
        clone.o0 = d2;
        return clone;
    }

    public d c() {
        d clone = clone();
        clone.q0 = false;
        return clone;
    }

    public d d() {
        d clone = clone();
        clone.r0 = true;
        return clone;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public d clone() {
        try {
            return (d) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* compiled from: Excluder.java */
    /* loaded from: classes.dex */
    class a extends s<T> {

        /* renamed from: a  reason: collision with root package name */
        private s<T> f7226a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ boolean f7227b;

        /* renamed from: c  reason: collision with root package name */
        final /* synthetic */ boolean f7228c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ e f7229d;
        final /* synthetic */ com.google.gson.u.a e;

        a(boolean z, boolean z2, e eVar, com.google.gson.u.a aVar) {
            this.f7227b = z;
            this.f7228c = z2;
            this.f7229d = eVar;
            this.e = aVar;
        }

        private s<T> b() {
            s<T> sVar = this.f7226a;
            if (sVar != 0) {
                return sVar;
            }
            s<T> a2 = this.f7229d.a(d.this, this.e);
            this.f7226a = a2;
            return a2;
        }

        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
        @Override // com.google.gson.s
        public T a(com.google.gson.stream.a aVar) throws IOException {
            if (!this.f7227b) {
                return b().a(aVar);
            }
            aVar.g0();
            return null;
        }

        @Override // com.google.gson.s
        public void a(c cVar, T t) throws IOException {
            if (this.f7228c) {
                cVar.X();
            } else {
                b().a(cVar, (c) t);
            }
        }
    }

    private boolean c(Class<?> cls) {
        return cls.isMemberClass() && !d(cls);
    }

    private boolean d(Class<?> cls) {
        return (cls.getModifiers() & 8) != 0;
    }

    public d a(int... iArr) {
        d clone = clone();
        clone.p0 = 0;
        for (int i : iArr) {
            clone.p0 = i | clone.p0;
        }
        return clone;
    }

    private boolean b(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    public d a(b bVar, boolean z, boolean z2) {
        d clone = clone();
        if (z) {
            clone.s0 = new ArrayList(this.s0);
            clone.s0.add(bVar);
        }
        if (z2) {
            clone.t0 = new ArrayList(this.t0);
            clone.t0.add(bVar);
        }
        return clone;
    }

    @Override // com.google.gson.t
    public <T> s<T> a(e eVar, com.google.gson.u.a<T> aVar) {
        Class<? super T> a2 = aVar.a();
        boolean a3 = a(a2);
        boolean z = a3 || b(a2, true);
        boolean z2 = a3 || b(a2, false);
        if (z || z2) {
            return new a(z2, z, eVar, aVar);
        }
        return null;
    }

    public boolean a(Field field, boolean z) {
        Expose expose;
        if ((this.p0 & field.getModifiers()) != 0) {
            return true;
        }
        if (!(this.o0 == u0 || a((Since) field.getAnnotation(Since.class), (Until) field.getAnnotation(Until.class))) || field.isSynthetic()) {
            return true;
        }
        if (this.r0 && ((expose = (Expose) field.getAnnotation(Expose.class)) == null || (!z ? !expose.deserialize() : !expose.serialize()))) {
            return true;
        }
        if ((!this.q0 && c(field.getType())) || b(field.getType())) {
            return true;
        }
        List<b> list = z ? this.s0 : this.t0;
        if (list.isEmpty()) {
            return false;
        }
        com.google.gson.c cVar = new com.google.gson.c(field);
        for (b bVar : list) {
            if (bVar.a(cVar)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(Class<?> cls) {
        if (this.o0 == u0 || a((Since) cls.getAnnotation(Since.class), (Until) cls.getAnnotation(Until.class))) {
            return (!this.q0 && c(cls)) || b(cls);
        }
        return true;
    }

    public boolean a(Class<?> cls, boolean z) {
        return a(cls) || b(cls, z);
    }

    private boolean a(Since since, Until until) {
        return a(since) && a(until);
    }

    private boolean a(Since since) {
        return since == null || since.value() <= this.o0;
    }

    private boolean a(Until until) {
        return until == null || until.value() > this.o0;
    }
}
