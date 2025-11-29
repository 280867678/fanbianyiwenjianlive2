package com.xiaomi.push;

import java.util.Map;

/* renamed from: com.xiaomi.push.eq */
/* loaded from: classes5.dex */
public class C16938eq implements Cloneable {

    /* renamed from: a */
    public static String f53211a = "wcc-ml-test10.bj";

    /* renamed from: b */
    public static final String f53212b = C17043i.f54040b;

    /* renamed from: c */
    public static String f53213c = null;

    /* renamed from: d */
    private String f53214d;

    /* renamed from: e */
    private String f53215e;

    /* renamed from: f */
    private int f53216f;

    /* renamed from: g */
    private boolean f53217g = AbstractC16936ep.f53190a;

    /* renamed from: h */
    private boolean f53218h = true;

    /* renamed from: i */
    private String f53219i;

    /* renamed from: j */
    private AbstractC16941et f53220j;

    public C16938eq(Map<String, Integer> map, int i, String str, AbstractC16941et etVar) {
        m20640a(map, i, str, etVar);
    }

    /* renamed from: a */
    public static final String m20642a() {
        String str = f53213c;
        return str != null ? str : C16915e.m20737a() ? "sandbox.xmpush.xiaomi.com" : C16915e.m20735b() ? f53212b : "app.chat.xiaomi.net";
    }

    /* renamed from: a */
    public static final void m20641a(String str) {
        f53213c = str;
    }

    /* renamed from: a */
    private void m20640a(Map<String, Integer> map, int i, String str, AbstractC16941et etVar) {
        this.f53216f = i;
        this.f53214d = str;
        this.f53220j = etVar;
    }

    /* renamed from: a */
    public void m20639a(boolean z) {
        this.f53217g = z;
    }

    /* renamed from: b */
    public String m20638b() {
        return this.f53219i;
    }

    /* renamed from: b */
    public void m20637b(String str) {
        this.f53219i = str;
    }

    /* renamed from: c */
    public void m20636c(String str) {
        this.f53215e = str;
    }

    /* renamed from: c */
    public byte[] mo19377c() {
        return null;
    }

    /* renamed from: d */
    public int m20635d() {
        return this.f53216f;
    }

    /* renamed from: e */
    public String m20634e() {
        if (this.f53215e == null) {
            this.f53215e = m20642a();
        }
        return this.f53215e;
    }

    /* renamed from: f */
    public boolean m20633f() {
        return this.f53217g;
    }
}
