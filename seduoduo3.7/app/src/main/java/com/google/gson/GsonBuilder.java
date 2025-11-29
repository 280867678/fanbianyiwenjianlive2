package com.google.gson;

import com.google.gson.internal.C$Gson$Preconditions;
import com.google.gson.internal.Excluder;
import com.google.gson.internal.bind.TreeTypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.reflect.TypeToken;
import java.lang.reflect.Type;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class GsonBuilder {

    /* renamed from: h */
    public String f27662h;

    /* renamed from: a */
    public Excluder f27655a = Excluder.f27698a;

    /* renamed from: b */
    public LongSerializationPolicy f27656b = LongSerializationPolicy.DEFAULT;

    /* renamed from: c */
    public FieldNamingStrategy f27657c = FieldNamingPolicy.IDENTITY;

    /* renamed from: d */
    public final Map<Type, InstanceCreator<?>> f27658d = new HashMap();

    /* renamed from: e */
    public final List<TypeAdapterFactory> f27659e = new ArrayList();

    /* renamed from: f */
    public final List<TypeAdapterFactory> f27660f = new ArrayList();

    /* renamed from: g */
    public boolean f27661g = false;

    /* renamed from: i */
    public int f27663i = 2;

    /* renamed from: j */
    public int f27664j = 2;

    /* renamed from: k */
    public boolean f27665k = false;

    /* renamed from: l */
    public boolean f27666l = false;

    /* renamed from: m */
    public boolean f27667m = true;

    /* renamed from: n */
    public boolean f27668n = false;

    /* renamed from: o */
    public boolean f27669o = false;

    /* renamed from: p */
    public boolean f27670p = false;

    /* renamed from: a */
    public GsonBuilder m15420a(String str) {
        this.f27662h = str;
        return this;
    }

    /* renamed from: b */
    public GsonBuilder m15417b() {
        this.f27661g = true;
        return this;
    }

    /* renamed from: c */
    public GsonBuilder m15416c() {
        this.f27668n = true;
        return this;
    }

    /* renamed from: a */
    public GsonBuilder m15418a(Type type, Object obj) {
        boolean z = obj instanceof JsonSerializer;
        C$Gson$Preconditions.m15389a(z || (obj instanceof JsonDeserializer) || (obj instanceof InstanceCreator) || (obj instanceof TypeAdapter));
        if (obj instanceof InstanceCreator) {
            this.f27658d.put(type, (InstanceCreator) obj);
        }
        if (z || (obj instanceof JsonDeserializer)) {
            this.f27659e.add(TreeTypeAdapter.m15273a(TypeToken.get(type), obj));
        }
        if (obj instanceof TypeAdapter) {
            this.f27659e.add(TypeAdapters.m15270a(TypeToken.get(type), (TypeAdapter) obj));
        }
        return this;
    }

    /* renamed from: a */
    public Gson m15421a() {
        List<TypeAdapterFactory> arrayList = new ArrayList<>(this.f27659e.size() + this.f27660f.size() + 3);
        arrayList.addAll(this.f27659e);
        Collections.reverse(arrayList);
        ArrayList arrayList2 = new ArrayList(this.f27660f);
        Collections.reverse(arrayList2);
        arrayList.addAll(arrayList2);
        m15419a(this.f27662h, this.f27663i, this.f27664j, arrayList);
        return new Gson(this.f27655a, this.f27657c, this.f27658d, this.f27661g, this.f27665k, this.f27669o, this.f27667m, this.f27668n, this.f27670p, this.f27666l, this.f27656b, this.f27662h, this.f27663i, this.f27664j, this.f27659e, this.f27660f, arrayList);
    }

    /* renamed from: a */
    public final void m15419a(String str, int i, int i2, List<TypeAdapterFactory> list) {
        DefaultDateTypeAdapter defaultDateTypeAdapter;
        DefaultDateTypeAdapter defaultDateTypeAdapter2;
        DefaultDateTypeAdapter defaultDateTypeAdapter3;
        if (str != null && !"".equals(str.trim())) {
            DefaultDateTypeAdapter defaultDateTypeAdapter4 = new DefaultDateTypeAdapter(Date.class, str);
            defaultDateTypeAdapter = new DefaultDateTypeAdapter(Timestamp.class, str);
            defaultDateTypeAdapter3 = new DefaultDateTypeAdapter(java.sql.Date.class, str);
            defaultDateTypeAdapter2 = defaultDateTypeAdapter4;
        } else if (i != 2 && i2 != 2) {
            defaultDateTypeAdapter2 = new DefaultDateTypeAdapter(Date.class, i, i2);
            DefaultDateTypeAdapter defaultDateTypeAdapter5 = new DefaultDateTypeAdapter(Timestamp.class, i, i2);
            DefaultDateTypeAdapter defaultDateTypeAdapter6 = new DefaultDateTypeAdapter(java.sql.Date.class, i, i2);
            defaultDateTypeAdapter = defaultDateTypeAdapter5;
            defaultDateTypeAdapter3 = defaultDateTypeAdapter6;
        } else {
            return;
        }
        list.add(TypeAdapters.m15269a(Date.class, defaultDateTypeAdapter2));
        list.add(TypeAdapters.m15269a(Timestamp.class, defaultDateTypeAdapter));
        list.add(TypeAdapters.m15269a(java.sql.Date.class, defaultDateTypeAdapter3));
    }
}
