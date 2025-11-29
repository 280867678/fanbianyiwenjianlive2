package com.umeng.commonsdk.statistics.idtracking;

import com.umeng.commonsdk.statistics.proto.C6737a;
import com.umeng.commonsdk.statistics.proto.C6744b;
import com.umeng.commonsdk.statistics.proto.C6751c;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: com.umeng.commonsdk.statistics.idtracking.a */
/* loaded from: classes.dex */
public abstract class AbstractC6709a {

    /* renamed from: a */
    private final int f25174a = 10;

    /* renamed from: b */
    private final int f25175b = 100;

    /* renamed from: c */
    private final String f25176c;

    /* renamed from: d */
    private List<C6737a> f25177d;

    /* renamed from: e */
    private C6744b f25178e;

    public AbstractC6709a(String str) {
        this.f25176c = str;
    }

    /* renamed from: g */
    private boolean m29211g() {
        C6744b c6744b = this.f25178e;
        String mo24170b = c6744b == null ? null : c6744b.mo24170b();
        int mo24178h = c6744b == null ? 0 : c6744b.mo24178h();
        String mo24049a = mo24049a(mo24058f());
        if (mo24049a == null || mo24049a.equals(mo24170b)) {
            return false;
        }
        if (c6744b == null) {
            c6744b = new C6744b();
        }
        c6744b.mo24167a(mo24049a);
        c6744b.mo24166a(System.currentTimeMillis());
        c6744b.mo24165a(mo24178h + 1);
        C6737a c6737a = new C6737a();
        c6737a.mo24137a(this.f25176c);
        c6737a.mo24142c(mo24049a);
        c6737a.mo24139b(mo24170b);
        c6737a.mo24136a(c6744b.mo24175e());
        if (this.f25177d == null) {
            this.f25177d = new ArrayList(2);
        }
        this.f25177d.add(c6737a);
        if (this.f25177d.size() > 10) {
            this.f25177d.remove(0);
        }
        this.f25178e = c6744b;
        return true;
    }

    /* renamed from: a */
    public String mo24049a(String str) {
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
    public void mo24050a(C6744b c6744b) {
        this.f25178e = c6744b;
    }

    /* renamed from: a */
    public void mo24051a(C6751c c6751c) {
        this.f25178e = c6751c.mo24199c().get(this.f25176c);
        List<C6737a> mo24205h = c6751c.mo24205h();
        if (mo24205h == null || mo24205h.size() <= 0) {
            return;
        }
        if (this.f25177d == null) {
            this.f25177d = new ArrayList();
        }
        for (C6737a c6737a : mo24205h) {
            if (this.f25176c.equals(c6737a.f25240a)) {
                this.f25177d.add(c6737a);
            }
        }
    }

    /* renamed from: a */
    public void mo24052a(List<C6737a> list) {
        this.f25177d = list;
    }

    /* renamed from: a */
    public boolean mo24053a() {
        return m29211g();
    }

    /* renamed from: b */
    public String mo24054b() {
        return this.f25176c;
    }

    /* renamed from: c */
    public boolean mo24055c() {
        C6744b c6744b = this.f25178e;
        return c6744b == null || c6744b.mo24178h() <= 100;
    }

    /* renamed from: d */
    public C6744b mo24056d() {
        return this.f25178e;
    }

    /* renamed from: e */
    public List<C6737a> mo24057e() {
        return this.f25177d;
    }

    /* renamed from: f */
    public abstract String mo24058f();
}
