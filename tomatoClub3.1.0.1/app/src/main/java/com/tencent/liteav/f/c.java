package com.tencent.liteav.f;

import com.tencent.liteav.c.i;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.i.a;

/* compiled from: BasicFilterChain.java */
/* loaded from: classes2.dex */
public class c {
    protected int a;
    protected int b;
    protected e c;

    public void a(g gVar) {
        this.a = gVar.a;
        this.b = gVar.b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g b(e eVar) {
        g gVar = new g();
        float m = (this.a * 1.0f) / eVar.m();
        float n = (this.b * 1.0f) / eVar.n();
        if (i.a().s != 2 ? m < n : m > n) {
            m = n;
        }
        gVar.a = (int) (eVar.m() * m);
        gVar.b = (int) (eVar.n() * m);
        return gVar;
    }

    public void c(e eVar) {
        this.c = eVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a.g a(a.g gVar, g gVar2) {
        a.g gVar3 = new a.g();
        float f = gVar.a;
        int i = this.a;
        int i2 = gVar2.a;
        gVar3.a = (f - ((i - i2) / 2)) / i2;
        float f2 = gVar.b;
        int i3 = this.b;
        int i4 = gVar2.b;
        gVar3.b = (f2 - ((i3 - i4) / 2)) / i4;
        gVar3.c = gVar.c / i2;
        return gVar3;
    }
}
