package com.p232b;

import java.util.HashMap;
import java.util.Map;

/* compiled from: DynamicPlugin.java */
@AbstractC2675q(m11623a = "file")
/* renamed from: com.b.af */
/* loaded from: classes.dex */
public class C2517af {
    @AbstractC2676r(m11621a = "fname", m11620b = 6)

    /* renamed from: a */
    private String f12412a;
    @AbstractC2676r(m11621a = "md", m11620b = 6)

    /* renamed from: b */
    private String f12413b;
    @AbstractC2676r(m11621a = "sname", m11620b = 6)

    /* renamed from: c */
    private String f12414c;
    @AbstractC2676r(m11621a = "version", m11620b = 6)

    /* renamed from: d */
    private String f12415d;
    @AbstractC2676r(m11621a = "dversion", m11620b = 6)

    /* renamed from: e */
    private String f12416e;
    @AbstractC2676r(m11621a = "status", m11620b = 6)

    /* renamed from: f */
    private String f12417f;

    /* compiled from: DynamicPlugin.java */
    /* renamed from: com.b.af$a */
    /* loaded from: classes.dex */
    public static class C2518a {

        /* renamed from: a */
        private String f12418a;

        /* renamed from: b */
        private String f12419b;

        /* renamed from: c */
        private String f12420c;

        /* renamed from: d */
        private String f12421d;

        /* renamed from: e */
        private String f12422e;

        /* renamed from: f */
        private String f12423f = "copy";

        public C2518a(String str, String str2, String str3, String str4, String str5) {
            this.f12418a = str;
            this.f12419b = str2;
            this.f12420c = str3;
            this.f12421d = str4;
            this.f12422e = str5;
        }

        /* renamed from: a */
        public final C2518a m12551a(String str) {
            this.f12423f = str;
            return this;
        }

        /* renamed from: a */
        public final C2517af m12553a() {
            return new C2517af(this);
        }
    }

    private C2517af() {
    }

    public C2517af(C2518a aVar) {
        this.f12412a = aVar.f12418a;
        this.f12413b = aVar.f12419b;
        this.f12414c = aVar.f12420c;
        this.f12415d = aVar.f12421d;
        this.f12416e = aVar.f12422e;
        this.f12417f = aVar.f12423f;
    }

    /* renamed from: a */
    public static String m12564a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("sname", str);
        return C2674p.m11627a((Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static String m12563a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("sname", str);
        hashMap.put("dversion", str2);
        return C2674p.m11627a((Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static String m12562a(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("fname", str);
        hashMap.put("sname", str2);
        hashMap.put("dversion", str4);
        hashMap.put("version", str3);
        return C2674p.m11627a((Map<String, String>) hashMap);
    }

    /* renamed from: b */
    public static String m12560b(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("fname", str);
        return C2674p.m11627a((Map<String, String>) hashMap);
    }

    /* renamed from: b */
    public static String m12559b(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("sname", str);
        hashMap.put("status", str2);
        return C2674p.m11627a((Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public final String m12565a() {
        return this.f12412a;
    }

    /* renamed from: b */
    public final String m12561b() {
        return this.f12413b;
    }

    /* renamed from: c */
    public final String m12558c() {
        return this.f12414c;
    }

    /* renamed from: c */
    public final void m12557c(String str) {
        this.f12417f = str;
    }

    /* renamed from: d */
    public final String m12556d() {
        return this.f12415d;
    }

    /* renamed from: e */
    public final String m12555e() {
        return this.f12416e;
    }

    /* renamed from: f */
    public final String m12554f() {
        return this.f12417f;
    }
}
