package com.google.gson;

import com.google.gson.internal.a;
import com.google.gson.internal.d;
import com.google.gson.internal.m.l;
import com.google.gson.internal.m.n;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: GsonBuilder.java */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    private d f7191a;

    /* renamed from: b  reason: collision with root package name */
    private LongSerializationPolicy f7192b;

    /* renamed from: c  reason: collision with root package name */
    private d f7193c;

    /* renamed from: d  reason: collision with root package name */
    private final Map<Type, g<?>> f7194d;
    private final List<t> e;
    private final List<t> f;
    private boolean g;
    private String h;
    private int i;
    private int j;
    private boolean k;
    private boolean l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;

    public f() {
        this.f7191a = d.v0;
        this.f7192b = LongSerializationPolicy.DEFAULT;
        this.f7193c = FieldNamingPolicy.IDENTITY;
        this.f7194d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = false;
        this.i = 2;
        this.j = 2;
        this.k = false;
        this.l = false;
        this.m = true;
        this.n = false;
        this.o = false;
        this.p = false;
    }

    public f a(double d2) {
        this.f7191a = this.f7191a.a(d2);
        return this;
    }

    public f b(b bVar) {
        this.f7191a = this.f7191a.a(bVar, true, false);
        return this;
    }

    public f c() {
        this.f7191a = this.f7191a.c();
        return this;
    }

    public f d() {
        this.k = true;
        return this;
    }

    public f e() {
        this.f7191a = this.f7191a.d();
        return this;
    }

    public f f() {
        this.o = true;
        return this;
    }

    public f g() {
        this.g = true;
        return this;
    }

    public f h() {
        this.l = true;
        return this;
    }

    public f i() {
        this.p = true;
        return this;
    }

    public f j() {
        this.n = true;
        return this;
    }

    public f a(int... iArr) {
        this.f7191a = this.f7191a.a(iArr);
        return this;
    }

    public f b() {
        this.m = false;
        return this;
    }

    public f a(LongSerializationPolicy longSerializationPolicy) {
        this.f7192b = longSerializationPolicy;
        return this;
    }

    public f a(FieldNamingPolicy fieldNamingPolicy) {
        this.f7193c = fieldNamingPolicy;
        return this;
    }

    public f a(d dVar) {
        this.f7193c = dVar;
        return this;
    }

    public f a(b... bVarArr) {
        for (b bVar : bVarArr) {
            this.f7191a = this.f7191a.a(bVar, true, true);
        }
        return this;
    }

    public f a(b bVar) {
        this.f7191a = this.f7191a.a(bVar, false, true);
        return this;
    }

    public f a(String str) {
        this.h = str;
        return this;
    }

    public f a(int i) {
        this.i = i;
        this.h = null;
        return this;
    }

    public f a(int i, int i2) {
        this.i = i;
        this.j = i2;
        this.h = null;
        return this;
    }

    public f a(Type type, Object obj) {
        boolean z = obj instanceof q;
        a.a(z || (obj instanceof j) || (obj instanceof g) || (obj instanceof s));
        if (obj instanceof g) {
            this.f7194d.put(type, (g) obj);
        }
        if (z || (obj instanceof j)) {
            this.e.add(l.b(com.google.gson.u.a.b(type), obj));
        }
        if (obj instanceof s) {
            this.e.add(n.a(com.google.gson.u.a.b(type), (s) obj));
        }
        return this;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public f(e eVar) {
        this.f7191a = d.v0;
        this.f7192b = LongSerializationPolicy.DEFAULT;
        this.f7193c = FieldNamingPolicy.IDENTITY;
        this.f7194d = new HashMap();
        this.e = new ArrayList();
        this.f = new ArrayList();
        this.g = false;
        this.i = 2;
        this.j = 2;
        this.k = false;
        this.l = false;
        this.m = true;
        this.n = false;
        this.o = false;
        this.p = false;
        this.f7191a = eVar.f;
        this.f7193c = eVar.g;
        this.f7194d.putAll(eVar.h);
        this.g = eVar.i;
        this.k = eVar.j;
        this.o = eVar.k;
        this.m = eVar.l;
        this.n = eVar.m;
        this.p = eVar.n;
        this.l = eVar.o;
        this.f7192b = eVar.s;
        this.h = eVar.p;
        this.i = eVar.q;
        this.j = eVar.r;
        this.e.addAll(eVar.t);
        this.f.addAll(eVar.u);
    }

    public f a(t tVar) {
        this.e.add(tVar);
        return this;
    }

    public f a(Class<?> cls, Object obj) {
        boolean z = obj instanceof q;
        a.a(z || (obj instanceof j) || (obj instanceof s));
        if ((obj instanceof j) || z) {
            this.f.add(l.a(cls, obj));
        }
        if (obj instanceof s) {
            this.e.add(n.b(cls, (s) obj));
        }
        return this;
    }

    public e a() {
        List<t> arrayList = new ArrayList<>(this.e.size() + this.f.size() + 3);
        arrayList.addAll(this.e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        a(this.h, this.i, this.j, arrayList);
        return new e(this.f7191a, this.f7193c, this.f7194d, this.g, this.k, this.o, this.m, this.n, this.p, this.l, this.f7192b, this.h, this.i, this.j, this.e, this.f, arrayList);
    }

    private void a(String str, int i, int i2, List<t> list) {
        a aVar;
        a aVar2;
        a aVar3;
        if (str != null && !"".equals(str.trim())) {
            a aVar4 = new a(Date.class, str);
            aVar = new a(Timestamp.class, str);
            aVar3 = new a(java.sql.Date.class, str);
            aVar2 = aVar4;
        } else if (i != 2 && i2 != 2) {
            aVar2 = new a(Date.class, i, i2);
            a aVar5 = new a(Timestamp.class, i, i2);
            a aVar6 = new a(java.sql.Date.class, i, i2);
            aVar = aVar5;
            aVar3 = aVar6;
        } else {
            return;
        }
        list.add(n.a(Date.class, aVar2));
        list.add(n.a(Timestamp.class, aVar));
        list.add(n.a(java.sql.Date.class, aVar3));
    }
}
