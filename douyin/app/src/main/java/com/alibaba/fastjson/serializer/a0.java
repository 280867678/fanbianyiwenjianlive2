package com.alibaba.fastjson.serializer;

import java.util.HashSet;
import java.util.Set;

/* compiled from: SimplePropertyPreFilter.java */
/* loaded from: classes.dex */
public class a0 implements v {

    /* renamed from: a  reason: collision with root package name */
    private final Class<?> f2986a;

    /* renamed from: b  reason: collision with root package name */
    private final Set<String> f2987b;

    /* renamed from: c  reason: collision with root package name */
    private final Set<String> f2988c;

    /* renamed from: d  reason: collision with root package name */
    private int f2989d;

    public a0(String... strArr) {
        this(null, strArr);
    }

    public void a(int i) {
        this.f2989d = i;
    }

    public Set<String> b() {
        return this.f2988c;
    }

    public Set<String> c() {
        return this.f2987b;
    }

    public int d() {
        return this.f2989d;
    }

    public a0(Class<?> cls, String... strArr) {
        this.f2987b = new HashSet();
        this.f2988c = new HashSet();
        this.f2989d = 0;
        this.f2986a = cls;
        for (String str : strArr) {
            if (str != null) {
                this.f2987b.add(str);
            }
        }
    }

    public Class<?> a() {
        return this.f2986a;
    }

    @Override // com.alibaba.fastjson.serializer.v
    public boolean a(m mVar, Object obj, String str) {
        if (obj == null) {
            return true;
        }
        Class<?> cls = this.f2986a;
        if (!(cls == null || cls.isInstance(obj))) {
            return true;
        }
        if (this.f2988c.contains(str)) {
            return false;
        }
        if (this.f2989d > 0) {
            int i = 0;
            for (w wVar = mVar.m; wVar != null; wVar = wVar.f3015a) {
                i++;
                if (i > this.f2989d) {
                    return false;
                }
            }
        }
        return this.f2987b.size() == 0 || this.f2987b.contains(str);
    }
}
