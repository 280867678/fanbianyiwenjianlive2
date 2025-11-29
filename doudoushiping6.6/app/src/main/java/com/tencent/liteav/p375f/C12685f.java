package com.tencent.liteav.p375f;

import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p378i.C12757a;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.tencent.liteav.f.f */
/* loaded from: classes5.dex */
public class C12685f extends C12682c {

    /* renamed from: d */
    private static C12685f f43926d;

    /* renamed from: e */
    private List<C12757a.C12762e> f43927e;

    /* renamed from: f */
    private CopyOnWriteArrayList<C12757a.C12762e> f43928f = new CopyOnWriteArrayList<>();

    /* renamed from: a */
    public static C12685f m28858a() {
        if (f43926d == null) {
            f43926d = new C12685f();
        }
        return f43926d;
    }

    private C12685f() {
    }

    /* renamed from: a */
    public void m28855a(List<C12757a.C12762e> list) {
        this.f43927e = list;
        m28853b(this.f43928f);
        if (this.f43832c != null) {
            m28857a(this.f43832c);
        }
    }

    /* renamed from: b */
    public List<C12757a.C12762e> m28854b() {
        return this.f43928f;
    }

    /* renamed from: a */
    public void m28857a(C12586e eVar) {
        List<C12757a.C12762e> list;
        if (!(this.f43830a == 0 || this.f43831b == 0 || (list = this.f43927e) == null || list.size() == 0)) {
            C12588g b = m28884b(eVar);
            for (C12757a.C12762e eVar2 : this.f43927e) {
                if (eVar2 != null) {
                    this.f43928f.add(m28856a(eVar2, m28885a(eVar2.f44363b, b)));
                }
            }
        }
    }

    /* renamed from: a */
    private C12757a.C12762e m28856a(C12757a.C12762e eVar, C12757a.C12764g gVar) {
        C12757a.C12762e eVar2 = new C12757a.C12762e();
        eVar2.f44363b = gVar;
        eVar2.f44362a = eVar.f44362a;
        eVar2.f44364c = eVar.f44364c;
        eVar2.f44365d = eVar.f44365d;
        return eVar2;
    }

    /* renamed from: c */
    public void m28852c() {
        m28853b(this.f43928f);
        m28853b(this.f43927e);
        this.f43927e = null;
    }

    /* renamed from: b */
    protected void m28853b(List<C12757a.C12762e> list) {
        if (list != null) {
            for (C12757a.C12762e eVar : list) {
                if (!(eVar == null || eVar.f44362a == null || eVar.f44362a.isRecycled())) {
                    eVar.f44362a.recycle();
                    eVar.f44362a = null;
                }
            }
            list.clear();
        }
    }
}
