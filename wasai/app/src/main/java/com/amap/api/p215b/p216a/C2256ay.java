package com.amap.api.p215b.p216a;

import java.util.HashMap;
import java.util.Map;

/* compiled from: DynamicPlugin.java */
@AbstractC2237ak(m13604a = "file")
/* renamed from: com.amap.api.b.a.ay */
/* loaded from: classes.dex */
public class C2256ay {
    @AbstractC2238al(m13602a = "fname", m13601b = 6)

    /* renamed from: a */
    private String f11059a;
    @AbstractC2238al(m13602a = "md", m13601b = 6)

    /* renamed from: b */
    private String f11060b;
    @AbstractC2238al(m13602a = "sname", m13601b = 6)

    /* renamed from: c */
    private String f11061c;
    @AbstractC2238al(m13602a = "version", m13601b = 6)

    /* renamed from: d */
    private String f11062d;
    @AbstractC2238al(m13602a = "dversion", m13601b = 6)

    /* renamed from: e */
    private String f11063e;
    @AbstractC2238al(m13602a = "status", m13601b = 6)

    /* renamed from: f */
    private String f11064f;

    public C2256ay(C2257a aVar) {
        this.f11059a = aVar.f11065a;
        this.f11060b = aVar.f11066b;
        this.f11061c = aVar.f11067c;
        this.f11062d = aVar.f11068d;
        this.f11063e = aVar.f11069e;
        this.f11064f = aVar.f11070f;
    }

    private C2256ay() {
    }

    /* renamed from: a */
    public static String m13531a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("sname", str);
        hashMap.put("dversion", str2);
        return C2236aj.m13609a((Map<String, String>) hashMap);
    }

    /* renamed from: b */
    public static String m13527b(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("sname", str);
        hashMap.put("status", str2);
        return C2236aj.m13609a((Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static String m13532a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("sname", str);
        return C2236aj.m13609a((Map<String, String>) hashMap);
    }

    /* renamed from: b */
    public static String m13528b(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("fname", str);
        return C2236aj.m13609a((Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static String m13530a(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("fname", str);
        hashMap.put("sname", str2);
        hashMap.put("dversion", str4);
        hashMap.put("version", str3);
        return C2236aj.m13609a((Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public String m13533a() {
        return this.f11059a;
    }

    /* renamed from: b */
    public String m13529b() {
        return this.f11060b;
    }

    /* renamed from: c */
    public String m13526c() {
        return this.f11061c;
    }

    /* renamed from: d */
    public String m13524d() {
        return this.f11062d;
    }

    /* renamed from: e */
    public String m13523e() {
        return this.f11063e;
    }

    /* renamed from: f */
    public String m13522f() {
        return this.f11064f;
    }

    /* renamed from: c */
    public void m13525c(String str) {
        this.f11064f = str;
    }

    /* compiled from: DynamicPlugin.java */
    /* renamed from: com.amap.api.b.a.ay$a */
    /* loaded from: classes.dex */
    public static class C2257a {

        /* renamed from: a */
        private String f11065a;

        /* renamed from: b */
        private String f11066b;

        /* renamed from: c */
        private String f11067c;

        /* renamed from: d */
        private String f11068d;

        /* renamed from: e */
        private String f11069e;

        /* renamed from: f */
        private String f11070f = "copy";

        public C2257a(String str, String str2, String str3, String str4, String str5) {
            this.f11065a = str;
            this.f11066b = str2;
            this.f11067c = str3;
            this.f11068d = str4;
            this.f11069e = str5;
        }

        /* renamed from: a */
        public C2257a m13519a(String str) {
            this.f11070f = str;
            return this;
        }

        /* renamed from: a */
        public C2256ay m13521a() {
            return new C2256ay(this);
        }
    }
}
