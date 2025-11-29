package com.google.gson;

import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.p240a.TreeTypeAdapter;
import com.google.gson.internal.p240a.TypeAdapters;
import com.google.gson.p239a.TypeToken;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.google.gson.f */
/* loaded from: classes2.dex */
public final class GsonBuilder {

    /* renamed from: a */
    private Excluder f25323a;

    /* renamed from: b */
    private LongSerializationPolicy f25324b;

    /* renamed from: c */
    private FieldNamingStrategy f25325c;

    /* renamed from: d */
    private final Map<Type, InstanceCreator<?>> f25326d;

    /* renamed from: e */
    private final List<TypeAdapterFactory> f25327e;

    /* renamed from: f */
    private final List<TypeAdapterFactory> f25328f;

    /* renamed from: g */
    private boolean f25329g;

    /* renamed from: h */
    private String f25330h;

    /* renamed from: i */
    private int f25331i;

    /* renamed from: j */
    private int f25332j;

    /* renamed from: k */
    private boolean f25333k;

    /* renamed from: l */
    private boolean f25334l;

    /* renamed from: m */
    private boolean f25335m;

    /* renamed from: n */
    private boolean f25336n;

    /* renamed from: o */
    private boolean f25337o;

    /* renamed from: p */
    private boolean f25338p;

    public GsonBuilder() {
        this.f25323a = Excluder.f25557a;
        this.f25324b = LongSerializationPolicy.DEFAULT;
        this.f25325c = FieldNamingPolicy.IDENTITY;
        this.f25326d = new HashMap();
        this.f25327e = new ArrayList();
        this.f25328f = new ArrayList();
        this.f25329g = false;
        this.f25331i = 2;
        this.f25332j = 2;
        this.f25333k = false;
        this.f25334l = false;
        this.f25335m = true;
        this.f25336n = false;
        this.f25337o = false;
        this.f25338p = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public GsonBuilder(Gson eVar) {
        this.f25323a = Excluder.f25557a;
        this.f25324b = LongSerializationPolicy.DEFAULT;
        this.f25325c = FieldNamingPolicy.IDENTITY;
        this.f25326d = new HashMap();
        this.f25327e = new ArrayList();
        this.f25328f = new ArrayList();
        this.f25329g = false;
        this.f25331i = 2;
        this.f25332j = 2;
        this.f25333k = false;
        this.f25334l = false;
        this.f25335m = true;
        this.f25336n = false;
        this.f25337o = false;
        this.f25338p = false;
        this.f25323a = eVar.f25302i;
        this.f25325c = eVar.f25303j;
        this.f25326d.putAll(eVar.f25304k);
        this.f25329g = eVar.f25305l;
        this.f25333k = eVar.f25306m;
        this.f25337o = eVar.f25307n;
        this.f25335m = eVar.f25308o;
        this.f25336n = eVar.f25309p;
        this.f25338p = eVar.f25310q;
        this.f25334l = eVar.f25311r;
        this.f25324b = eVar.f25315v;
        this.f25330h = eVar.f25312s;
        this.f25331i = eVar.f25313t;
        this.f25332j = eVar.f25314u;
        this.f25327e.addAll(eVar.f25316w);
        this.f25328f.addAll(eVar.f25317x);
    }

    /* renamed from: a */
    public GsonBuilder m16391a(double d) {
        this.f25323a = this.f25323a.m16172a(d);
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16379a(int... iArr) {
        this.f25323a = this.f25323a.m16164a(iArr);
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16392a() {
        this.f25337o = true;
        return this;
    }

    /* renamed from: b */
    public GsonBuilder m16377b() {
        this.f25323a = this.f25323a.m16160c();
        return this;
    }

    /* renamed from: c */
    public GsonBuilder m16375c() {
        this.f25329g = true;
        return this;
    }

    /* renamed from: d */
    public GsonBuilder m16374d() {
        this.f25333k = true;
        return this;
    }

    /* renamed from: e */
    public GsonBuilder m16373e() {
        this.f25323a = this.f25323a.m16163b();
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16387a(LongSerializationPolicy longSerializationPolicy) {
        this.f25324b = longSerializationPolicy;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16388a(FieldNamingPolicy fieldNamingPolicy) {
        this.f25325c = fieldNamingPolicy;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16385a(FieldNamingStrategy dVar) {
        this.f25325c = dVar;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16378a(ExclusionStrategy... bVarArr) {
        for (ExclusionStrategy bVar : bVarArr) {
            this.f25323a = this.f25323a.m16168a(bVar, true, true);
        }
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16386a(ExclusionStrategy bVar) {
        this.f25323a = this.f25323a.m16168a(bVar, true, false);
        return this;
    }

    /* renamed from: b */
    public GsonBuilder m16376b(ExclusionStrategy bVar) {
        this.f25323a = this.f25323a.m16168a(bVar, false, true);
        return this;
    }

    /* renamed from: f */
    public GsonBuilder m16372f() {
        this.f25336n = true;
        return this;
    }

    /* renamed from: g */
    public GsonBuilder m16371g() {
        this.f25338p = true;
        return this;
    }

    /* renamed from: h */
    public GsonBuilder m16370h() {
        this.f25335m = false;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16382a(String str) {
        this.f25330h = str;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16390a(int i) {
        this.f25331i = i;
        this.f25330h = null;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16389a(int i, int i2) {
        this.f25331i = i;
        this.f25332j = i2;
        this.f25330h = null;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16380a(Type type, Object obj) {
        boolean z = obj instanceof JsonSerializer;
        C$Gson$Preconditions.m16314a(z || (obj instanceof JsonDeserializer) || (obj instanceof InstanceCreator) || (obj instanceof TypeAdapter));
        if (obj instanceof InstanceCreator) {
            this.f25326d.put(type, (InstanceCreator) obj);
        }
        if (z || (obj instanceof JsonDeserializer)) {
            this.f25327e.add(TreeTypeAdapter.m16271b(TypeToken.m16452b(type), obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f25327e.add(TypeAdapters.m16268a(TypeToken.m16452b(type), (TypeAdapter) obj));
        }
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16384a(TypeAdapterFactory tVar) {
        this.f25327e.add(tVar);
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m16383a(Class<?> cls, Object obj) {
        boolean z = obj instanceof JsonSerializer;
        C$Gson$Preconditions.m16314a(z || (obj instanceof JsonDeserializer) || (obj instanceof TypeAdapter));
        if ((obj instanceof JsonDeserializer) || z) {
            this.f25328f.add(TreeTypeAdapter.m16273a(cls, obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f25327e.add(TypeAdapters.m16265b(cls, (TypeAdapter) obj));
        }
        return this;
    }

    /* renamed from: i */
    public GsonBuilder m16369i() {
        this.f25334l = true;
        return this;
    }

    /* renamed from: j */
    public Gson m16368j() {
        List<TypeAdapterFactory> arrayList = new ArrayList<>(this.f25327e.size() + this.f25328f.size() + 3);
        arrayList.addAll(this.f25327e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f25328f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        m16381a(this.f25330h, this.f25331i, this.f25332j, arrayList);
        return new Gson(this.f25323a, this.f25325c, this.f25326d, this.f25329g, this.f25333k, this.f25337o, this.f25335m, this.f25336n, this.f25338p, this.f25334l, this.f25324b, this.f25330h, this.f25331i, this.f25332j, this.f25327e, this.f25328f, arrayList);
    }

    /* renamed from: a */
    private void m16381a(String str, int i, int i2, List<TypeAdapterFactory> list) {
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
        list.add(TypeAdapters.m16267a(Date.class, aVar2));
        list.add(TypeAdapters.m16267a(Timestamp.class, aVar));
        list.add(TypeAdapters.m16267a(java.sql.Date.class, aVar3));
    }
}
