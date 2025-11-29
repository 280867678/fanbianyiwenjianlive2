package com.umeng.commonsdk.statistics.p408b;

import com.umeng.commonsdk.statistics.proto.C16191a;
import com.umeng.commonsdk.statistics.proto.C16198b;
import com.umeng.commonsdk.statistics.proto.C16205c;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* renamed from: com.umeng.commonsdk.statistics.b.c */
/* loaded from: classes3.dex */
public abstract class AbstractC16143c {

    /* renamed from: a */
    private final int f50229a = 10;

    /* renamed from: b */
    private final int f50230b = 20;

    /* renamed from: c */
    private final String f50231c;

    /* renamed from: d */
    private List<C16191a> f50232d;

    /* renamed from: e */
    private C16198b f50233e;

    /* renamed from: f */
    public abstract String mo23798f();

    public AbstractC16143c(String str) {
        this.f50231c = str;
    }

    /* renamed from: a */
    public boolean m23837a() {
        return m23828g();
    }

    /* renamed from: b */
    public String m23832b() {
        return this.f50231c;
    }

    /* renamed from: c */
    public boolean m23831c() {
        C16198b bVar = this.f50233e;
        return bVar == null || bVar.m23660h() <= 20;
    }

    /* renamed from: g */
    private boolean m23828g() {
        C16198b bVar = this.f50233e;
        String b = bVar == null ? null : bVar.m23669b();
        int h = bVar == null ? 0 : bVar.m23660h();
        String a = m23834a(mo23798f());
        if (a == null || a.equals(b)) {
            return false;
        }
        if (bVar == null) {
            bVar = new C16198b();
        }
        bVar.m23671a(a);
        bVar.m23674a(System.currentTimeMillis());
        bVar.m23675a(h + 1);
        C16191a aVar = new C16191a();
        aVar.m23710a(this.f50231c);
        aVar.m23704c(a);
        aVar.m23707b(b);
        aVar.m23713a(bVar.m23663e());
        if (this.f50232d == null) {
            this.f50232d = new ArrayList(2);
        }
        this.f50232d.add(aVar);
        if (this.f50232d.size() > 10) {
            this.f50232d.remove(0);
        }
        this.f50233e = bVar;
        return true;
    }

    /* renamed from: d */
    public C16198b m23830d() {
        return this.f50233e;
    }

    /* renamed from: a */
    public void m23836a(C16198b bVar) {
        this.f50233e = bVar;
    }

    /* renamed from: e */
    public List<C16191a> m23829e() {
        return this.f50232d;
    }

    /* renamed from: a */
    public void m23833a(List<C16191a> list) {
        this.f50232d = list;
    }

    /* renamed from: a */
    public String m23834a(String str) {
        if (str == null) {
            return null;
        }
        String trim = str.trim();
        if (trim.length() != 0 && !"0".equals(trim) && !"unknown".equals(trim.toLowerCase(Locale.US))) {
            return trim;
        }
        return null;
    }

    /* renamed from: a */
    public void m23835a(C16205c cVar) {
        this.f50233e = cVar.m23631c().get(this.f50231c);
        List<C16191a> h = cVar.m23625h();
        if (h != null && h.size() > 0) {
            if (this.f50232d == null) {
                this.f50232d = new ArrayList();
            }
            for (C16191a aVar : h) {
                if (this.f50231c.equals(aVar.f50411a)) {
                    this.f50232d.add(aVar);
                }
            }
        }
    }
}
