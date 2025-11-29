package com.bumptech.glide.load.engine;

import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry;
import com.bumptech.glide.e;
import com.bumptech.glide.load.c;
import com.bumptech.glide.load.engine.a0.a;
import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.engine.z.b;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.i;
import com.bumptech.glide.load.k.n;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: DecodeHelper.java */
/* loaded from: classes.dex */
public final class g<Transcode> {

    /* renamed from: a  reason: collision with root package name */
    private final List<n.a<?>> f3809a = new ArrayList();

    /* renamed from: b  reason: collision with root package name */
    private final List<c> f3810b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private e f3811c;

    /* renamed from: d  reason: collision with root package name */
    private Object f3812d;
    private int e;
    private int f;
    private Class<?> g;
    private h.e h;
    private f i;
    private Map<Class<?>, i<?>> j;
    private Class<Transcode> k;
    private boolean l;
    private boolean m;
    private c n;
    private Priority o;
    private j p;
    private boolean q;
    private boolean r;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public <R> void a(e eVar, Object obj, c cVar, int i, int i2, j jVar, Class<?> cls, Class<R> cls2, Priority priority, f fVar, Map<Class<?>, i<?>> map, boolean z, boolean z2, h.e eVar2) {
        this.f3811c = eVar;
        this.f3812d = obj;
        this.n = cVar;
        this.e = i;
        this.f = i2;
        this.p = jVar;
        this.g = cls;
        this.h = eVar2;
        this.k = cls2;
        this.o = priority;
        this.i = fVar;
        this.j = map;
        this.q = z;
        this.r = z2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b b() {
        return this.f3811c.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: Multi-variable type inference failed */
    public boolean c(Class<?> cls) {
        return a((Class) cls) != null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public a d() {
        return this.h.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j e() {
        return this.p;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int f() {
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<n.a<?>> g() {
        if (!this.l) {
            this.l = true;
            this.f3809a.clear();
            List a2 = this.f3811c.f().a((Registry) this.f3812d);
            int size = a2.size();
            for (int i = 0; i < size; i++) {
                n.a<?> a3 = ((n) a2.get(i)).a(this.f3812d, this.e, this.f, this.i);
                if (a3 != null) {
                    this.f3809a.add(a3);
                }
            }
        }
        return this.f3809a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Class<?> h() {
        return this.f3812d.getClass();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f i() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Priority j() {
        return this.o;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<Class<?>> k() {
        return this.f3811c.f().b(this.f3812d.getClass(), this.g, this.k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c l() {
        return this.n;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Class<?> m() {
        return (Class<Transcode>) this.k;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int n() {
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean o() {
        return this.r;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <Z> i<Z> b(Class<Z> cls) {
        i<Z> iVar = (i<Z>) this.j.get(cls);
        if (iVar == null) {
            Iterator<Map.Entry<Class<?>, i<?>>> it = this.j.entrySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry<Class<?>, i<?>> next = it.next();
                if (next.getKey().isAssignableFrom(cls)) {
                    iVar = (i<Z>) next.getValue();
                    break;
                }
            }
        }
        if (iVar != null) {
            return iVar;
        }
        if (!this.j.isEmpty() || !this.q) {
            return com.bumptech.glide.load.l.c.a();
        }
        throw new IllegalArgumentException("Missing transformation for " + cls + ". If you wish to ignore unknown resource types, use the optional transformation methods.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<c> c() {
        if (!this.m) {
            this.m = true;
            this.f3810b.clear();
            List<n.a<?>> g = g();
            int size = g.size();
            for (int i = 0; i < size; i++) {
                n.a<?> aVar = g.get(i);
                if (!this.f3810b.contains(aVar.f3965a)) {
                    this.f3810b.add(aVar.f3965a);
                }
                for (int i2 = 0; i2 < aVar.f3966b.size(); i2++) {
                    if (!this.f3810b.contains(aVar.f3966b.get(i2))) {
                        this.f3810b.add(aVar.f3966b.get(i2));
                    }
                }
            }
        }
        return this.f3810b;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean b(u<?> uVar) {
        return this.f3811c.f().b(uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        this.f3811c = null;
        this.f3812d = null;
        this.n = null;
        this.g = null;
        this.k = null;
        this.i = null;
        this.o = null;
        this.j = null;
        this.p = null;
        this.f3809a.clear();
        this.l = false;
        this.f3810b.clear();
        this.m = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <Data> s<Data, ?, Transcode> a(Class<Data> cls) {
        return this.f3811c.f().a(cls, this.g, this.k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <Z> com.bumptech.glide.load.h<Z> a(u<Z> uVar) {
        return this.f3811c.f().a((u) uVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<n<File, ?>> a(File file) throws Registry.NoModelLoaderAvailableException {
        return this.f3811c.f().a((Registry) file);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(c cVar) {
        List<n.a<?>> g = g();
        int size = g.size();
        for (int i = 0; i < size; i++) {
            if (g.get(i).f3965a.equals(cVar)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public <X> com.bumptech.glide.load.a<X> a(X x) throws Registry.NoSourceEncoderAvailableException {
        return this.f3811c.f().c(x);
    }
}
