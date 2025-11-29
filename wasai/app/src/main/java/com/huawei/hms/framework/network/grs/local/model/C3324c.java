package com.huawei.hms.framework.network.grs.local.model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: com.huawei.hms.framework.network.grs.local.model.c */
/* loaded from: classes.dex */
public class C3324c {

    /* renamed from: a */
    private String f15791a;

    /* renamed from: b */
    private String f15792b;

    /* renamed from: c */
    private Map<String, C3325d> f15793c = new HashMap(16);

    /* renamed from: d */
    private List<C3323b> f15794d = new ArrayList(16);

    /* renamed from: a */
    public String m8764a() {
        return this.f15791a;
    }

    /* renamed from: a */
    public void m8763a(String str) {
        this.f15791a = str;
    }

    /* renamed from: a */
    public void m8762a(String str, C3325d dVar) {
        this.f15793c.put(str, dVar);
    }

    /* renamed from: a */
    public void m8761a(List<C3323b> list) {
        this.f15794d = list;
    }

    /* renamed from: b */
    public C3325d m8759b(String str) {
        return this.f15793c.get(str);
    }

    /* renamed from: b */
    public String m8760b() {
        return this.f15792b;
    }

    /* renamed from: c */
    public List<C3323b> m8758c() {
        return this.f15794d;
    }

    /* renamed from: c */
    public void m8757c(String str) {
        this.f15792b = str;
    }
}
