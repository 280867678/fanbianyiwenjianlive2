package com.umeng.p412qq.p413a;

/* renamed from: com.umeng.qq.a.h */
/* loaded from: classes5.dex */
public class C16239h {

    /* renamed from: a */
    private String f50538a;

    /* renamed from: b */
    private String f50539b;

    /* renamed from: c */
    private String f50540c;

    /* renamed from: d */
    private long f50541d = -1;

    public C16239h(String str) {
        this.f50538a = str;
    }

    /* renamed from: a */
    public boolean m23503a() {
        return this.f50539b != null && System.currentTimeMillis() < this.f50541d;
    }

    /* renamed from: b */
    public String m23500b() {
        return this.f50538a;
    }

    /* renamed from: c */
    public String m23499c() {
        return this.f50539b;
    }

    /* renamed from: a */
    public void m23501a(String str, String str2) throws NumberFormatException {
        this.f50539b = str;
        this.f50541d = 0L;
        if (str2 != null) {
            this.f50541d = System.currentTimeMillis() + (Long.parseLong(str2) * 1000);
        }
    }

    /* renamed from: d */
    public String m23498d() {
        return this.f50540c;
    }

    /* renamed from: a */
    public void m23502a(String str) {
        this.f50540c = str;
    }
}
