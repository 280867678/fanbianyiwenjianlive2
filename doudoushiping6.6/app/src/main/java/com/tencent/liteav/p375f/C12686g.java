package com.tencent.liteav.p375f;

import com.tencent.liteav.p378i.C12757a;
import java.util.List;

/* renamed from: com.tencent.liteav.f.g */
/* loaded from: classes5.dex */
public class C12686g {

    /* renamed from: a */
    private static C12686g f43929a;

    /* renamed from: b */
    private List<C12757a.C12766i> f43930b;

    /* renamed from: a */
    public float m28850a(int i) {
        if (i == 0) {
            return 0.25f;
        }
        if (i == 1) {
            return 0.5f;
        }
        if (i == 2) {
            return 1.0f;
        }
        if (i != 3) {
            return i != 4 ? 1.0f : 2.0f;
        }
        return 1.5f;
    }

    /* renamed from: a */
    public static C12686g m28851a() {
        if (f43929a == null) {
            f43929a = new C12686g();
        }
        return f43929a;
    }

    private C12686g() {
    }

    /* renamed from: a */
    public void m28848a(List<C12757a.C12766i> list) {
        this.f43930b = list;
    }

    /* renamed from: b */
    public List<C12757a.C12766i> m28847b() {
        return this.f43930b;
    }

    /* renamed from: c */
    public boolean m28845c() {
        List<C12757a.C12766i> list = this.f43930b;
        if (!(list == null || list.size() == 0)) {
            for (C12757a.C12766i iVar : this.f43930b) {
                if (iVar.f44374a != 2) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: a */
    public float m28849a(long j) {
        List<C12757a.C12766i> list = this.f43930b;
        if (list == null || list.size() == 0) {
            return 1.0f;
        }
        for (C12757a.C12766i iVar : this.f43930b) {
            if (j > iVar.f44375b * 1000 && j < iVar.f44376c * 1000) {
                return m28850a(iVar.f44374a);
            }
        }
        return 1.0f;
    }

    /* renamed from: d */
    public void m28844d() {
        List<C12757a.C12766i> list = this.f43930b;
        if (list != null) {
            list.clear();
        }
        this.f43930b = null;
    }

    /* renamed from: b */
    public long m28846b(long j) {
        List<C12757a.C12766i> b = m28851a().m28847b();
        for (int i = 0; i < b.size(); i++) {
            C12757a.C12766i iVar = b.get(i);
            float a = m28850a(iVar.f44374a);
            long j2 = (iVar.f44376c - iVar.f44375b) * 1000;
            j = (j + (((float) j2) / a)) - j2;
        }
        return j;
    }
}
