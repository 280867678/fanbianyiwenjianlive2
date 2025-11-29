package com;

import arm.al;
import arm.ek;
import arm.el;
import arm.hl;
import arm.ik;
import java.util.List;

/* compiled from: ۢۖۖۢۖۖۢۢۖۢۖۢۖۖۢۢۖۖۢۢۢۢۢۖۢۖۖۖۢۢ */
/* renamed from: com.ip */
/* loaded from: classes6.dex */
public final class C7696ip implements AbstractC4374dN {

    /* renamed from: a */
    public final List<ek> f25621a;

    /* renamed from: b */
    public final C4377dQ f25622b;

    /* renamed from: c */
    public final AbstractC5197gb f25623c;

    /* renamed from: d */
    public final C2414ah f25624d;

    /* renamed from: e */
    public final int f25625e;

    /* renamed from: f */
    public final C5177gH f25626f;

    /* renamed from: g */
    public int f25627g;

    public C7696ip(List<ek> list, el elVar, hl hlVar, al alVar, int i, ik ikVar) {
        this.f25621a = list;
        this.f25624d = alVar;
        this.f25622b = elVar;
        this.f25623c = hlVar;
        this.f25625e = i;
        this.f25626f = ikVar;
    }

    /* renamed from: a */
    public C7952jb m44066a(C5177gH gHVar) {
        return m44065a(gHVar, this.f25622b, this.f25623c, this.f25624d);
    }

    /* renamed from: a */
    public C7952jb m44065a(C5177gH gHVar, C4377dQ dQVar, AbstractC5197gb gbVar, C2414ah ahVar) {
        if (this.f25625e < this.f25621a.size()) {
            this.f25627g++;
            if (this.f25623c != null && !this.f25624d.m67770a(gHVar.f15409a)) {
                StringBuilder a = C7565hQ.m44562a("network interceptor ");
                a.append(this.f25621a.get(this.f25625e - 1));
                a.append(" must retain the same host and port");
                throw new IllegalStateException(a.toString());
            } else if (this.f25623c == null || this.f25627g <= 1) {
                C7696ip ipVar = new C7696ip(this.f25621a, dQVar, gbVar, ahVar, this.f25625e + 1, gHVar);
                AbstractC4375dO dOVar = this.f25621a.get(this.f25625e);
                C7952jb a2 = dOVar.mo31155a(ipVar);
                if (gbVar != null && this.f25625e + 1 < this.f25621a.size() && ipVar.f25627g != 1) {
                    throw new IllegalStateException("network interceptor " + dOVar + " must call proceed() exactly once");
                } else if (a2 != null) {
                    return a2;
                } else {
                    throw new NullPointerException("interceptor " + dOVar + " returned null");
                }
            } else {
                StringBuilder a3 = C7565hQ.m44562a("network interceptor ");
                a3.append(this.f25621a.get(this.f25625e - 1));
                a3.append(" must call proceed() exactly once");
                throw new IllegalStateException(a3.toString());
            }
        } else {
            throw new AssertionError();
        }
    }
}
