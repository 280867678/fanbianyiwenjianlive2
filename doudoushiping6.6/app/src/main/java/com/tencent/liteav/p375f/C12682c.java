package com.tencent.liteav.p375f;

import com.tencent.liteav.p372c.C12573i;
import com.tencent.liteav.p373d.C12586e;
import com.tencent.liteav.p373d.C12588g;
import com.tencent.liteav.p378i.C12757a;

/* renamed from: com.tencent.liteav.f.c */
/* loaded from: classes5.dex */
public class C12682c {

    /* renamed from: a */
    protected int f43830a;

    /* renamed from: b */
    protected int f43831b;

    /* renamed from: c */
    protected C12586e f43832c;

    /* renamed from: a */
    public void m28886a(C12588g gVar) {
        this.f43830a = gVar.f43455a;
        this.f43831b = gVar.f43456b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C12588g m28884b(C12586e eVar) {
        C12588g gVar = new C12588g();
        float m = (this.f43830a * 1.0f) / eVar.m29315m();
        float n = (this.f43831b * 1.0f) / eVar.m29313n();
        if (C12573i.m29459a().f43369s != 2 ? m < n : m > n) {
            m = n;
        }
        gVar.f43455a = (int) (eVar.m29315m() * m);
        gVar.f43456b = (int) (eVar.m29313n() * m);
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public C12757a.C12764g m28885a(C12757a.C12764g gVar, C12588g gVar2) {
        C12757a.C12764g gVar3 = new C12757a.C12764g();
        gVar3.f44368a = (gVar.f44368a - ((this.f43830a - gVar2.f43455a) / 2)) / gVar2.f43455a;
        gVar3.f44369b = (gVar.f44369b - ((this.f43831b - gVar2.f43456b) / 2)) / gVar2.f43456b;
        gVar3.f44370c = gVar.f44370c / gVar2.f43455a;
        return gVar3;
    }

    /* renamed from: c */
    public void m28883c(C12586e eVar) {
        this.f43832c = eVar;
    }
}
