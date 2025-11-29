package com.alibaba.fastjson.serializer;

import java.util.HashSet;
import java.util.Set;

/* renamed from: com.alibaba.fastjson.serializer.aa */
/* loaded from: classes.dex */
public class SimplePropertyPreFilter implements PropertyPreFilter {

    /* renamed from: a */
    private final Class<?> f10824a;

    /* renamed from: b */
    private final Set<String> f10825b;

    /* renamed from: c */
    private final Set<String> f10826c;

    /* renamed from: d */
    private int f10827d;

    public SimplePropertyPreFilter(String... strArr) {
        this(null, strArr);
    }

    public SimplePropertyPreFilter(Class<?> cls, String... strArr) {
        this.f10825b = new HashSet();
        this.f10826c = new HashSet();
        this.f10827d = 0;
        this.f10824a = cls;
        for (String str : strArr) {
            if (str != null) {
                this.f10825b.add(str);
            }
        }
    }

    /* renamed from: a */
    public int m33238a() {
        return this.f10827d;
    }

    /* renamed from: a */
    public void m33237a(int i) {
        this.f10827d = i;
    }

    /* renamed from: b */
    public Class<?> m33236b() {
        return this.f10824a;
    }

    /* renamed from: c */
    public Set<String> m33235c() {
        return this.f10825b;
    }

    /* renamed from: d */
    public Set<String> m33234d() {
        return this.f10826c;
    }

    @Override // com.alibaba.fastjson.serializer.PropertyPreFilter
    /* renamed from: a */
    public boolean mo33183a(JSONSerializer mVar, Object obj, String str) {
        if (obj == null) {
            return true;
        }
        Class<?> cls = this.f10824a;
        if (!(cls == null || cls.isInstance(obj))) {
            return true;
        }
        if (this.f10826c.contains(str)) {
            return false;
        }
        if (this.f10827d > 0) {
            int i = 0;
            for (SerialContext wVar = mVar.f10857j; wVar != null; wVar = wVar.f10873a) {
                i++;
                if (i > this.f10827d) {
                    return false;
                }
            }
        }
        return this.f10825b.size() == 0 || this.f10825b.contains(str);
    }
}
