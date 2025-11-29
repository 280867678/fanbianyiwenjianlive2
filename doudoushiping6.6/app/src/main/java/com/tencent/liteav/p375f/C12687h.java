package com.tencent.liteav.p375f;

import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p378i.C12757a;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: com.tencent.liteav.f.h */
/* loaded from: classes5.dex */
public class C12687h extends C12682c {

    /* renamed from: d */
    private static C12687h f43931d;

    /* renamed from: e */
    private List<C12757a.C12767j> f43932e;

    /* renamed from: f */
    private CopyOnWriteArrayList<C12757a.C12767j> f43933f = new CopyOnWriteArrayList<>();

    /* renamed from: a */
    public static C12687h m28843a() {
        if (f43931d == null) {
            f43931d = new C12687h();
        }
        return f43931d;
    }

    private C12687h() {
    }

    /* renamed from: a */
    public void m28840a(List<C12757a.C12767j> list) {
        this.f43932e = list;
        this.f43933f.clear();
        if (this.f43832c != null) {
            m28842a(this.f43832c);
        }
    }

    /* renamed from: b */
    public List<C12757a.C12767j> m28839b() {
        return this.f43933f;
    }

    /* renamed from: a */
    public void m28842a(C12586e eVar) {
        List<C12757a.C12767j> list;
        if (!(this.f43830a == 0 || this.f43831b == 0 || (list = this.f43932e) == null || list.size() == 0)) {
            C12588g b = m28884b(eVar);
            for (C12757a.C12767j jVar : this.f43932e) {
                if (jVar != null) {
                    this.f43933f.add(m28841a(jVar, m28885a(jVar.f44378b, b)));
                }
            }
        }
    }

    /* renamed from: a */
    private C12757a.C12767j m28841a(C12757a.C12767j jVar, C12757a.C12764g gVar) {
        C12757a.C12767j jVar2 = new C12757a.C12767j();
        jVar2.f44378b = gVar;
        jVar2.f44377a = jVar.f44377a;
        jVar2.f44379c = jVar.f44379c;
        jVar2.f44380d = jVar.f44380d;
        return jVar2;
    }

    /* renamed from: c */
    public void m28837c() {
        m28838b(this.f43933f);
        m28838b(this.f43932e);
        this.f43932e = null;
    }

    /* renamed from: b */
    protected void m28838b(List<C12757a.C12767j> list) {
        if (list != null) {
            for (C12757a.C12767j jVar : list) {
                if (!(jVar == null || jVar.f44377a == null || jVar.f44377a.isRecycled())) {
                    jVar.f44377a.recycle();
                    jVar.f44377a = null;
                }
            }
            list.clear();
        }
    }
}
