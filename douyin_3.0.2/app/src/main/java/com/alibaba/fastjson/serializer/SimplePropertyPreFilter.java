package com.alibaba.fastjson.serializer;

import java.util.HashSet;
import java.util.Set;

/* renamed from: com.alibaba.fastjson.serializer.aa */
/* loaded from: classes.dex */
public class SimplePropertyPreFilter implements PropertyPreFilter {

    /* renamed from: a */
    private final Class<?> f9294a;

    /* renamed from: b */
    private final Set<String> f9295b;

    /* renamed from: c */
    private final Set<String> f9296c;

    /* renamed from: d */
    private int f9297d;

    public SimplePropertyPreFilter(String... strArr) {
        this(null, strArr);
    }

    public SimplePropertyPreFilter(Class<?> cls, String... strArr) {
        this.f9295b = new HashSet();
        this.f9296c = new HashSet();
        this.f9297d = 0;
        this.f9294a = cls;
        for (String str : strArr) {
            if (str != null) {
                this.f9295b.add(str);
            }
        }
    }

    /* renamed from: a */
    public int m29394a() {
        return this.f9297d;
    }

    /* renamed from: a */
    public void m29393a(int i) {
        this.f9297d = i;
    }

    /* renamed from: b */
    public Class<?> m29392b() {
        return this.f9294a;
    }

    /* renamed from: c */
    public Set<String> m29391c() {
        return this.f9295b;
    }

    /* renamed from: d */
    public Set<String> m29390d() {
        return this.f9296c;
    }

    @Override // com.alibaba.fastjson.serializer.PropertyPreFilter
    /* renamed from: a */
    public boolean mo29339a(JSONSerializer mVar, Object obj, String str) {
        if (obj == null) {
            return true;
        }
        Class<?> cls = this.f9294a;
        if (!(cls == null || cls.isInstance(obj))) {
            return true;
        }
        if (this.f9296c.contains(str)) {
            return false;
        }
        if (this.f9297d > 0) {
            int i = 0;
            for (SerialContext wVar = mVar.f9327j; wVar != null; wVar = wVar.f9343a) {
                i++;
                if (i > this.f9297d) {
                    return false;
                }
            }
        }
        return this.f9295b.size() == 0 || this.f9295b.contains(str);
    }
}
