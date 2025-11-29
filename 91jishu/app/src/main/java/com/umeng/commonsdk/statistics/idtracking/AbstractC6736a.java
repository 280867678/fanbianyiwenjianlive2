package com.umeng.commonsdk.statistics.idtracking;

import com.umeng.commonsdk.statistics.proto.C6764a;
import com.umeng.commonsdk.statistics.proto.C6771b;
import com.umeng.commonsdk.statistics.proto.C6778c;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.a */
/* loaded from: classes.dex */
public abstract class AbstractC6736a {

    /* renamed from: a */
    private final int f28023a = 10;

    /* renamed from: b */
    private final int f28024b = 100;

    /* renamed from: c */
    private final String f28025c;

    /* renamed from: d */
    private List<C6764a> f28026d;

    /* renamed from: e */
    private C6771b f28027e;

    public AbstractC6736a(String str) {
        this.f28025c = str;
    }

    /* renamed from: g */
    private boolean m3046g() {
        C6771b c6771b = this.f28027e;
        String m2951b = c6771b == null ? null : c6771b.m2951b();
        int m2942h = c6771b == null ? 0 : c6771b.m2942h();
        String m3052a = m3052a(mo3026f());
        if (m3052a == null || m3052a.equals(m2951b)) {
            return false;
        }
        if (c6771b == null) {
            c6771b = new C6771b();
        }
        c6771b.m2953a(m3052a);
        c6771b.m2956a(System.currentTimeMillis());
        c6771b.m2957a(m2942h + 1);
        C6764a c6764a = new C6764a();
        c6764a.m2992a(this.f28025c);
        c6764a.m2986c(m3052a);
        c6764a.m2989b(m2951b);
        c6764a.m2995a(c6771b.m2945e());
        if (this.f28026d == null) {
            this.f28026d = new ArrayList(2);
        }
        this.f28026d.add(c6764a);
        if (this.f28026d.size() > 10) {
            this.f28026d.remove(0);
        }
        this.f28027e = c6771b;
        return true;
    }

    /* renamed from: a */
    public String m3052a(String str) {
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
    public void m3054a(C6771b c6771b) {
        this.f28027e = c6771b;
    }

    /* renamed from: a */
    public void m3053a(C6778c c6778c) {
        this.f28027e = c6778c.m2913c().get(this.f28025c);
        List<C6764a> m2907h = c6778c.m2907h();
        if (m2907h == null || m2907h.size() <= 0) {
            return;
        }
        if (this.f28026d == null) {
            this.f28026d = new ArrayList();
        }
        for (C6764a c6764a : m2907h) {
            if (this.f28025c.equals(c6764a.f28089a)) {
                this.f28026d.add(c6764a);
            }
        }
    }

    /* renamed from: a */
    public void m3051a(List<C6764a> list) {
        this.f28026d = list;
    }

    /* renamed from: a */
    public boolean m3055a() {
        return m3046g();
    }

    /* renamed from: b */
    public String m3050b() {
        return this.f28025c;
    }

    /* renamed from: c */
    public boolean m3049c() {
        C6771b c6771b = this.f28027e;
        return c6771b == null || c6771b.m2942h() <= 100;
    }

    /* renamed from: d */
    public C6771b m3048d() {
        return this.f28027e;
    }

    /* renamed from: e */
    public List<C6764a> m3047e() {
        return this.f28026d;
    }

    /* renamed from: f */
    public abstract String mo3026f();
}
