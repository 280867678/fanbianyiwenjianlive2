package com.google.gson;

import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.p220a.TreeTypeAdapter;
import com.google.gson.internal.p220a.TypeAdapters;
import com.google.gson.p219a.TypeToken;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.gson.f */
/* loaded from: classes.dex */
public final class GsonBuilder {

    /* renamed from: a */
    private Excluder f23297a;

    /* renamed from: b */
    private LongSerializationPolicy f23298b;

    /* renamed from: c */
    private FieldNamingStrategy f23299c;

    /* renamed from: d */
    private final Map<Type, InstanceCreator<?>> f23300d;

    /* renamed from: e */
    private final List<TypeAdapterFactory> f23301e;

    /* renamed from: f */
    private final List<TypeAdapterFactory> f23302f;

    /* renamed from: g */
    private boolean f23303g;

    /* renamed from: h */
    private String f23304h;

    /* renamed from: i */
    private int f23305i;

    /* renamed from: j */
    private int f23306j;

    /* renamed from: k */
    private boolean f23307k;

    /* renamed from: l */
    private boolean f23308l;

    /* renamed from: m */
    private boolean f23309m;

    /* renamed from: n */
    private boolean f23310n;

    /* renamed from: o */
    private boolean f23311o;

    /* renamed from: p */
    private boolean f23312p;

    public GsonBuilder() {
        this.f23297a = Excluder.f23531a;
        this.f23298b = LongSerializationPolicy.DEFAULT;
        this.f23299c = FieldNamingPolicy.IDENTITY;
        this.f23300d = new HashMap();
        this.f23301e = new ArrayList();
        this.f23302f = new ArrayList();
        this.f23303g = false;
        this.f23305i = 2;
        this.f23306j = 2;
        this.f23307k = false;
        this.f23308l = false;
        this.f23309m = true;
        this.f23310n = false;
        this.f23311o = false;
        this.f23312p = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GsonBuilder(Gson eVar) {
        this.f23297a = Excluder.f23531a;
        this.f23298b = LongSerializationPolicy.DEFAULT;
        this.f23299c = FieldNamingPolicy.IDENTITY;
        this.f23300d = new HashMap();
        this.f23301e = new ArrayList();
        this.f23302f = new ArrayList();
        this.f23303g = false;
        this.f23305i = 2;
        this.f23306j = 2;
        this.f23307k = false;
        this.f23308l = false;
        this.f23309m = true;
        this.f23310n = false;
        this.f23311o = false;
        this.f23312p = false;
        this.f23297a = eVar.f23276i;
        this.f23299c = eVar.f23277j;
        this.f23300d.putAll(eVar.f23278k);
        this.f23303g = eVar.f23279l;
        this.f23307k = eVar.f23280m;
        this.f23311o = eVar.f23281n;
        this.f23309m = eVar.f23282o;
        this.f23310n = eVar.f23283p;
        this.f23312p = eVar.f23284q;
        this.f23308l = eVar.f23285r;
        this.f23298b = eVar.f23289v;
        this.f23304h = eVar.f23286s;
        this.f23305i = eVar.f23287t;
        this.f23306j = eVar.f23288u;
        this.f23301e.addAll(eVar.f23290w);
        this.f23302f.addAll(eVar.f23291x);
    }

    /* renamed from: a */
    public GsonBuilder m13806a(double d) {
        this.f23297a = this.f23297a.m13587a(d);
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13794a(int... iArr) {
        this.f23297a = this.f23297a.m13579a(iArr);
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13807a() {
        this.f23311o = true;
        return this;
    }

    /* renamed from: b */
    public GsonBuilder m13792b() {
        this.f23297a = this.f23297a.m13575c();
        return this;
    }

    /* renamed from: c */
    public GsonBuilder m13790c() {
        this.f23303g = true;
        return this;
    }

    /* renamed from: d */
    public GsonBuilder m13789d() {
        this.f23307k = true;
        return this;
    }

    /* renamed from: e */
    public GsonBuilder m13788e() {
        this.f23297a = this.f23297a.m13578b();
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13802a(LongSerializationPolicy longSerializationPolicy) {
        this.f23298b = longSerializationPolicy;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13803a(FieldNamingPolicy fieldNamingPolicy) {
        this.f23299c = fieldNamingPolicy;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13800a(FieldNamingStrategy dVar) {
        this.f23299c = dVar;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13793a(ExclusionStrategy... bVarArr) {
        for (ExclusionStrategy bVar : bVarArr) {
            this.f23297a = this.f23297a.m13583a(bVar, true, true);
        }
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13801a(ExclusionStrategy bVar) {
        this.f23297a = this.f23297a.m13583a(bVar, true, false);
        return this;
    }

    /* renamed from: b */
    public GsonBuilder m13791b(ExclusionStrategy bVar) {
        this.f23297a = this.f23297a.m13583a(bVar, false, true);
        return this;
    }

    /* renamed from: f */
    public GsonBuilder m13787f() {
        this.f23310n = true;
        return this;
    }

    /* renamed from: g */
    public GsonBuilder m13786g() {
        this.f23312p = true;
        return this;
    }

    /* renamed from: h */
    public GsonBuilder m13785h() {
        this.f23309m = false;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13797a(String str) {
        this.f23304h = str;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13805a(int i) {
        this.f23305i = i;
        this.f23304h = null;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13804a(int i, int i2) {
        this.f23305i = i;
        this.f23306j = i2;
        this.f23304h = null;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13795a(Type type, Object obj) {
        boolean z = obj instanceof JsonSerializer;
        C$Gson$Preconditions.m13729a(z || (obj instanceof JsonDeserializer) || (obj instanceof InstanceCreator) || (obj instanceof TypeAdapter));
        if (obj instanceof InstanceCreator) {
            this.f23300d.put(type, (InstanceCreator) obj);
        }
        if (z || (obj instanceof JsonDeserializer)) {
            this.f23301e.add(TreeTypeAdapter.m13686b(TypeToken.m13867b(type), obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f23301e.add(TypeAdapters.m13683a(TypeToken.m13867b(type), (TypeAdapter) obj));
        }
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13799a(TypeAdapterFactory tVar) {
        this.f23301e.add(tVar);
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m13798a(Class<?> cls, Object obj) {
        boolean z = obj instanceof JsonSerializer;
        C$Gson$Preconditions.m13729a(z || (obj instanceof JsonDeserializer) || (obj instanceof TypeAdapter));
        if ((obj instanceof JsonDeserializer) || z) {
            this.f23302f.add(TreeTypeAdapter.m13688a(cls, obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f23301e.add(TypeAdapters.m13680b(cls, (TypeAdapter) obj));
        }
        return this;
    }

    /* renamed from: i */
    public GsonBuilder m13784i() {
        this.f23308l = true;
        return this;
    }

    /* renamed from: j */
    public Gson m13783j() {
        List<TypeAdapterFactory> arrayList = new ArrayList<>(this.f23301e.size() + this.f23302f.size() + 3);
        arrayList.addAll(this.f23301e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f23302f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        m13796a(this.f23304h, this.f23305i, this.f23306j, arrayList);
        return new Gson(this.f23297a, this.f23299c, this.f23300d, this.f23303g, this.f23307k, this.f23311o, this.f23309m, this.f23310n, this.f23312p, this.f23308l, this.f23298b, this.f23304h, this.f23305i, this.f23306j, this.f23301e, this.f23302f, arrayList);
    }

    /* renamed from: a */
    private void m13796a(String str, int i, int i2, List<TypeAdapterFactory> list) {
        DefaultDateTypeAdapter aVar;
        DefaultDateTypeAdapter aVar2;
        DefaultDateTypeAdapter aVar3;
        if (str != null && !"".equals(str.trim())) {
            DefaultDateTypeAdapter aVar4 = new DefaultDateTypeAdapter(Date.class, str);
            aVar = new DefaultDateTypeAdapter(Timestamp.class, str);
            aVar3 = new DefaultDateTypeAdapter(java.sql.Date.class, str);
            aVar2 = aVar4;
        } else if (i != 2 && i2 != 2) {
            aVar2 = new DefaultDateTypeAdapter(Date.class, i, i2);
            DefaultDateTypeAdapter aVar5 = new DefaultDateTypeAdapter(Timestamp.class, i, i2);
            DefaultDateTypeAdapter aVar6 = new DefaultDateTypeAdapter(java.sql.Date.class, i, i2);
            aVar = aVar5;
            aVar3 = aVar6;
        } else {
            return;
        }
        list.add(TypeAdapters.m13682a(Date.class, aVar2));
        list.add(TypeAdapters.m13682a(Timestamp.class, aVar));
        list.add(TypeAdapters.m13682a(java.sql.Date.class, aVar3));
    }
}
