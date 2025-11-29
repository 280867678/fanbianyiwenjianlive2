package com.one.cucumber.utils;

import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

@Deprecated
/* renamed from: com.one.cucumber.utils.au */
/* loaded from: classes4.dex */
public class C10642au {

    /* renamed from: b */
    private static C10642au f36158b;

    /* renamed from: c */
    private HashMap<String, Object> f36160c = new HashMap<>();

    /* renamed from: a */
    private SoftReference<HashMap<String, Object>> f36159a = new SoftReference<>(this.f36160c);

    private C10642au() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        m36493a(C10643a.f36162b, arrayList);
        m36493a(C10643a.f36161a, arrayList2);
    }

    /* renamed from: a */
    public static C10642au m36495a() {
        if (f36158b == null) {
            synchronized (C10642au.class) {
                f36158b = new C10642au();
            }
        }
        return f36158b;
    }

    /* renamed from: b */
    public Set<String> m36492b() {
        return this.f36160c.keySet();
    }

    /* renamed from: a */
    public void m36493a(String str, Object obj) {
        m36488e().put(str, obj);
    }

    /* renamed from: a */
    public Object m36494a(String str) {
        return m36488e().get(str);
    }

    /* renamed from: c */
    public int m36490c() {
        return this.f36160c.size();
    }

    /* renamed from: d */
    public void m36489d() {
        this.f36160c.clear();
    }

    /* renamed from: e */
    private HashMap<String, Object> m36488e() {
        HashMap<String, Object> hashMap = this.f36159a.get();
        if (hashMap != null) {
            return hashMap;
        }
        HashMap<String, Object> hashMap2 = new HashMap<>();
        this.f36159a = new SoftReference<>(hashMap2);
        return hashMap2;
    }

    /* renamed from: b */
    public void m36491b(String str) {
        m36488e().remove(str);
    }

    /* renamed from: com.one.cucumber.utils.au$a */
    /* loaded from: classes4.dex */
    public class C10643a {

        /* renamed from: a */
        public static final String f36161a = "label_arrlist";

        /* renamed from: b */
        public static final String f36162b = "label_select";

        public C10643a() {
        }
    }
}
