package com.tencent.liteav.f;

import com.tencent.liteav.c.i;
import com.tencent.liteav.d.e;
import com.tencent.liteav.d.g;
import com.tencent.liteav.i.a;

/* compiled from: BasicFilterChain.java */
/* loaded from: classes3.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    protected int f1098a;

    /* renamed from: b  reason: collision with root package name */
    protected int f1099b;
    protected e c;

    public void a(g gVar) {
        this.f1098a = gVar.f1001a;
        this.f1099b = gVar.f1002b;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public g b(e eVar) {
        g gVar = new g();
        float m = (this.f1098a * 1.0f) / eVar.m();
        float n = (this.f1099b * 1.0f) / eVar.n();
        if (i.a().s != 2 ? m < n : m > n) {
            m = n;
        }
        gVar.f1001a = (int) (eVar.m() * m);
        gVar.f1002b = (int) (eVar.n() * m);
        return gVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public a.g a(a.g gVar, g gVar2) {
        a.g gVar3 = new a.g();
        float f = gVar.f1213a;
        int i = this.f1098a;
        int i2 = gVar2.f1001a;
        gVar3.f1213a = (f - ((i - i2) / 2)) / i2;
        float f2 = gVar.f1214b;
        int i3 = this.f1099b;
        int i4 = gVar2.f1002b;
        gVar3.f1214b = (f2 - ((i3 - i4) / 2)) / i4;
        gVar3.c = gVar.c / i2;
        return gVar3;
    }

    public void c(e eVar) {
        this.c = eVar;
    }
}
