package com.amap.api.p213a.p214a;

import java.util.HashMap;
import java.util.Map;

@EntityClass(m14729a = "file")
/* renamed from: com.amap.api.a.a.hu */
/* loaded from: classes.dex */
public class DynamicPlugin {
    @EntityField(m14727a = "fname", m14726b = 6)

    /* renamed from: a */
    private String f10103a;
    @EntityField(m14727a = "md", m14726b = 6)

    /* renamed from: b */
    private String f10104b;
    @EntityField(m14727a = "sname", m14726b = 6)

    /* renamed from: c */
    private String f10105c;
    @EntityField(m14727a = "version", m14726b = 6)

    /* renamed from: d */
    private String f10106d;
    @EntityField(m14727a = "dversion", m14726b = 6)

    /* renamed from: e */
    private String f10107e;
    @EntityField(m14727a = "status", m14726b = 6)

    /* renamed from: f */
    private String f10108f;

    public DynamicPlugin(C2124a aVar) {
        this.f10103a = aVar.f10109a;
        this.f10104b = aVar.f10110b;
        this.f10105c = aVar.f10111c;
        this.f10106d = aVar.f10112d;
        this.f10107e = aVar.f10113e;
        this.f10108f = aVar.f10114f;
    }

    private DynamicPlugin() {
    }

    /* renamed from: a */
    public static String m14654a(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("sname", str);
        hashMap.put("dversion", str2);
        return DBOperation.m14734a((Map<String, String>) hashMap);
    }

    /* renamed from: b */
    public static String m14650b(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put("sname", str);
        hashMap.put("status", str2);
        return DBOperation.m14734a((Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static String m14655a(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("sname", str);
        return DBOperation.m14734a((Map<String, String>) hashMap);
    }

    /* renamed from: b */
    public static String m14651b(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("fname", str);
        return DBOperation.m14734a((Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public static String m14653a(String str, String str2, String str3, String str4) {
        HashMap hashMap = new HashMap();
        hashMap.put("fname", str);
        hashMap.put("sname", str2);
        hashMap.put("dversion", str4);
        hashMap.put("version", str3);
        return DBOperation.m14734a((Map<String, String>) hashMap);
    }

    /* renamed from: a */
    public String m14656a() {
        return this.f10103a;
    }

    /* renamed from: b */
    public String m14652b() {
        return this.f10104b;
    }

    /* renamed from: c */
    public String m14649c() {
        return this.f10105c;
    }

    /* renamed from: d */
    public String m14647d() {
        return this.f10106d;
    }

    /* renamed from: e */
    public String m14646e() {
        return this.f10107e;
    }

    /* renamed from: f */
    public String m14645f() {
        return this.f10108f;
    }

    /* renamed from: c */
    public void m14648c(String str) {
        this.f10108f = str;
    }

    /* compiled from: DynamicPlugin.java */
    /* renamed from: com.amap.api.a.a.hu$a */
    /* loaded from: classes.dex */
    public static class C2124a {

        /* renamed from: a */
        private String f10109a;

        /* renamed from: b */
        private String f10110b;

        /* renamed from: c */
        private String f10111c;

        /* renamed from: d */
        private String f10112d;

        /* renamed from: e */
        private String f10113e;

        /* renamed from: f */
        private String f10114f = "copy";

        public C2124a(String str, String str2, String str3, String str4, String str5) {
            this.f10109a = str;
            this.f10110b = str2;
            this.f10111c = str3;
            this.f10112d = str4;
            this.f10113e = str5;
        }

        /* renamed from: a */
        public C2124a m14642a(String str) {
            this.f10114f = str;
            return this;
        }

        /* renamed from: a */
        public DynamicPlugin m14644a() {
            return new DynamicPlugin(this);
        }
    }
}
