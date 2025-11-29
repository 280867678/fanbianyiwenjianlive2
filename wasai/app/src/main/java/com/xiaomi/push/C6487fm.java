package com.xiaomi.push;

import java.util.Map;

/* renamed from: com.xiaomi.push.fm */
/* loaded from: classes2.dex */
public class C6487fm implements Cloneable {

    /* renamed from: a */
    public static String f24641a = "wcc-ml-test10.bj";

    /* renamed from: b */
    public static final String f24642b = C6298ae.f23987a;

    /* renamed from: c */
    public static String f24643c = null;

    /* renamed from: a */
    private int f24644a;

    /* renamed from: a */
    private AbstractC6490fp f24645a;

    /* renamed from: a */
    private boolean f24646a = AbstractC6485fl.f24621a;

    /* renamed from: b */
    private boolean f24647b = true;

    /* renamed from: d */
    private String f24648d;

    /* renamed from: e */
    private String f24649e;

    /* renamed from: f */
    private String f24650f;

    public C6487fm(Map<String, Integer> map, int i, String str, AbstractC6490fp fpVar) {
        m1853a(map, i, str, fpVar);
    }

    /* renamed from: a */
    public static final String m1857a() {
        String str = f24643c;
        return str != null ? str : C6295ab.m2699a() ? "sandbox.xmpush.xiaomi.com" : C6295ab.m2697b() ? f24642b : "app.chat.xiaomi.net";
    }

    /* renamed from: a */
    public static final void m1854a(String str) {
        f24643c = str;
    }

    /* renamed from: a */
    private void m1853a(Map<String, Integer> map, int i, String str, AbstractC6490fp fpVar) {
        this.f24644a = i;
        this.f24648d = str;
        this.f24645a = fpVar;
    }

    /* renamed from: a */
    public int mo554a() {
        return this.f24644a;
    }

    /* renamed from: a */
    public void m1852a(boolean z) {
        this.f24646a = z;
    }

    /* renamed from: a */
    public boolean m1856a() {
        return this.f24646a;
    }

    /* renamed from: a */
    public byte[] m1855a() {
        return null;
    }

    /* renamed from: b */
    public String m1851b() {
        return this.f24650f;
    }

    /* renamed from: b */
    public void m1850b(String str) {
        this.f24650f = str;
    }

    /* renamed from: c */
    public String m1849c() {
        if (this.f24649e == null) {
            this.f24649e = m1857a();
        }
        return this.f24649e;
    }

    /* renamed from: c */
    public void m1848c(String str) {
        this.f24649e = str;
    }
}
