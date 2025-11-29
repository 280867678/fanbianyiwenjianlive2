package com.google.gson.internal.m;

import com.google.gson.JsonParseException;
import com.google.gson.e;
import com.google.gson.i;
import com.google.gson.j;
import com.google.gson.k;
import com.google.gson.p;
import com.google.gson.q;
import com.google.gson.s;
import com.google.gson.t;
import java.io.IOException;
import java.lang.reflect.Type;

/* compiled from: TreeTypeAdapter.java */
/* loaded from: classes.dex */
public final class l<T> extends s<T> {

    /* renamed from: a  reason: collision with root package name */
    private final q<T> f7264a;

    /* renamed from: b  reason: collision with root package name */
    private final j<T> f7265b;

    /* renamed from: c  reason: collision with root package name */
    final e f7266c;

    /* renamed from: d  reason: collision with root package name */
    private final com.google.gson.u.a<T> f7267d;
    private final t e;
    private final l<T>.b f = new b();
    private s<T> g;

    /* compiled from: TreeTypeAdapter.java */
    /* loaded from: classes.dex */
    private final class b implements p, i {
        private b() {
        }

        @Override // com.google.gson.p
        public k a(Object obj) {
            return l.this.f7266c.b(obj);
        }

        @Override // com.google.gson.p
        public k a(Object obj, Type type) {
            return l.this.f7266c.b(obj, type);
        }

        @Override // com.google.gson.i
        public <R> R a(k kVar, Type type) throws JsonParseException {
            return (R) l.this.f7266c.a(kVar, type);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: TreeTypeAdapter.java */
    /* loaded from: classes.dex */
    public static final class c implements t {
        private final com.google.gson.u.a<?> o0;
        private final boolean p0;
        private final Class<?> q0;
        private final q<?> r0;
        private final j<?> s0;

        c(Object obj, com.google.gson.u.a<?> aVar, boolean z, Class<?> cls) {
            j<?> jVar = null;
            this.r0 = obj instanceof q ? (q) obj : null;
            this.s0 = obj instanceof j ? (j) obj : jVar;
            com.google.gson.internal.a.a((this.r0 == null && this.s0 == null) ? false : true);
            this.o0 = aVar;
            this.p0 = z;
            this.q0 = cls;
        }

        @Override // com.google.gson.t
        public <T> s<T> a(e eVar, com.google.gson.u.a<T> aVar) {
            boolean z;
            com.google.gson.u.a<?> aVar2 = this.o0;
            if (aVar2 != null) {
                z = aVar2.equals(aVar) || (this.p0 && this.o0.b() == aVar.a());
            } else {
                z = this.q0.isAssignableFrom(aVar.a());
            }
            if (z) {
                return new l(this.r0, this.s0, eVar, aVar, this);
            }
            return null;
        }
    }

    public l(q<T> qVar, j<T> jVar, e eVar, com.google.gson.u.a<T> aVar, t tVar) {
        this.f7264a = qVar;
        this.f7265b = jVar;
        this.f7266c = eVar;
        this.f7267d = aVar;
        this.e = tVar;
    }

    private s<T> b() {
        s<T> sVar = this.g;
        if (sVar != null) {
            return sVar;
        }
        s<T> a2 = this.f7266c.a(this.e, this.f7267d);
        this.g = a2;
        return a2;
    }

    @Override // com.google.gson.s
    public T a(com.google.gson.stream.a aVar) throws IOException {
        if (this.f7265b == null) {
            return b().a(aVar);
        }
        k a2 = com.google.gson.internal.k.a(aVar);
        if (a2.t()) {
            return null;
        }
        return this.f7265b.a(a2, this.f7267d.b(), this.f);
    }

    public static t b(com.google.gson.u.a<?> aVar, Object obj) {
        return new c(obj, aVar, aVar.b() == aVar.a(), null);
    }

    @Override // com.google.gson.s
    public void a(com.google.gson.stream.c cVar, T t) throws IOException {
        q<T> qVar = this.f7264a;
        if (qVar == null) {
            b().a(cVar, (com.google.gson.stream.c) t);
        } else if (t == null) {
            cVar.X();
        } else {
            com.google.gson.internal.k.a(qVar.a(t, this.f7267d.b(), this.f), cVar);
        }
    }

    public static t a(com.google.gson.u.a<?> aVar, Object obj) {
        return new c(obj, aVar, false, null);
    }

    public static t a(Class<?> cls, Object obj) {
        return new c(obj, null, false, cls);
    }
}
