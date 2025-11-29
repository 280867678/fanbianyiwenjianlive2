package com.umeng.commonsdk.statistics.idtracking;

import com.umeng.commonsdk.statistics.proto.C7106a;
import com.umeng.commonsdk.statistics.proto.C7113b;
import com.umeng.commonsdk.statistics.proto.C7120c;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.a */
/* loaded from: classes2.dex */
public abstract class AbstractC7078a {

    /* renamed from: a */
    private final int f28781a = 10;

    /* renamed from: b */
    private final int f28782b = 100;

    /* renamed from: c */
    private final String f28783c;

    /* renamed from: d */
    private List<C7106a> f28784d;

    /* renamed from: e */
    private C7113b f28785e;

    public AbstractC7078a(String str) {
        this.f28783c = str;
    }

    /* renamed from: g */
    private boolean m3175g() {
        C7113b c7113b = this.f28785e;
        String m3080b = c7113b == null ? null : c7113b.m3080b();
        int m3071h = c7113b == null ? 0 : c7113b.m3071h();
        String m3181a = m3181a(mo3155f());
        if (m3181a == null || m3181a.equals(m3080b)) {
            return false;
        }
        if (c7113b == null) {
            c7113b = new C7113b();
        }
        c7113b.m3082a(m3181a);
        c7113b.m3085a(System.currentTimeMillis());
        c7113b.m3086a(m3071h + 1);
        C7106a c7106a = new C7106a();
        c7106a.m3121a(this.f28783c);
        c7106a.m3115c(m3181a);
        c7106a.m3118b(m3080b);
        c7106a.m3124a(c7113b.m3074e());
        if (this.f28784d == null) {
            this.f28784d = new ArrayList(2);
        }
        this.f28784d.add(c7106a);
        if (this.f28784d.size() > 10) {
            this.f28784d.remove(0);
        }
        this.f28785e = c7113b;
        return true;
    }

    /* renamed from: a */
    public String m3181a(String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() == 0 || "0".equals(trim) || "unknown".equals(trim.toLowerCase(Locale.US))) {
            return null;
        }
        return trim;
    }

    /* renamed from: a */
    public void m3183a(C7113b c7113b) {
        this.f28785e = c7113b;
    }

    /* renamed from: a */
    public void m3182a(C7120c c7120c) {
        this.f28785e = c7120c.m3042c().get(this.f28783c);
        List<C7106a> m3036h = c7120c.m3036h();
        if (m3036h == null || m3036h.size() <= 0) {
            return;
        }
        if (this.f28784d == null) {
            this.f28784d = new ArrayList();
        }
        for (C7106a c7106a : m3036h) {
            if (this.f28783c.equals(c7106a.f28847a)) {
                this.f28784d.add(c7106a);
            }
        }
    }

    /* renamed from: a */
    public void m3180a(List<C7106a> list) {
        this.f28784d = list;
    }

    /* renamed from: a */
    public boolean m3184a() {
        return m3175g();
    }

    /* renamed from: b */
    public String m3179b() {
        return this.f28783c;
    }

    /* renamed from: c */
    public boolean m3178c() {
        C7113b c7113b = this.f28785e;
        return c7113b == null || c7113b.m3071h() <= 100;
    }

    /* renamed from: d */
    public C7113b m3177d() {
        return this.f28785e;
    }

    /* renamed from: e */
    public List<C7106a> m3176e() {
        return this.f28784d;
    }

    /* renamed from: f */
    public abstract String mo3155f();
}
