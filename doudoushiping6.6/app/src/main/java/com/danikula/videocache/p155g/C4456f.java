package com.danikula.videocache.p155g;

import java.io.IOException;
import okhttp3.AbstractC20158w;
import okhttp3.C19971ab;
import okhttp3.C19977ad;
import p026c.p027a.C1002b;

/* renamed from: com.danikula.videocache.g.f */
/* loaded from: classes2.dex */
public class C4456f implements AbstractC20158w {

    /* renamed from: a */
    public int f12995a;

    /* renamed from: b */
    private int f12996b = 0;

    public C4456f(int i) {
        this.f12995a = i;
    }

    @Override // okhttp3.AbstractC20158w
    public C19977ad intercept(AbstractC20158w.AbstractC20159a aVar) throws IOException {
        int i;
        C19971ab a = aVar.mo7636a();
        C19977ad a2 = aVar.mo7634a(a);
        while (!a2.m8535d() && (i = this.f12996b) < this.f12995a) {
            this.f12996b = i + 1;
            C1002b.AbstractC1005b a3 = C1002b.m70391a("TTT");
            a3.mo70352c("retryNum=" + this.f12996b, new Object[0]);
            a2 = aVar.mo7634a(a);
        }
        return a2;
    }

    /* renamed from: a */
    public void m55715a(int i) {
        this.f12996b = i;
    }
}
