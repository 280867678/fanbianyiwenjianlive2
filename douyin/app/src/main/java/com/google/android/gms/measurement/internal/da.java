package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzbr;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class da extends ea {
    private zzbj.d g;
    private final /* synthetic */ x9 h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(x9 x9Var, String str, int i, zzbj.d dVar) {
        super(str, i);
        this.h = x9Var;
        this.g = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.ea
    public final int a() {
        return this.g.n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final boolean a(Long l, zzbr.j jVar, boolean z) {
        boolean d2 = this.h.m().d(this.f6475a, o.w0);
        boolean d3 = this.h.m().d(this.f6475a, o.C0);
        boolean q = this.g.q();
        boolean r = this.g.r();
        boolean z2 = d2 && this.g.v();
        boolean z3 = q || r || z2;
        Boolean bool = null;
        Integer num = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        if (!z || z3) {
            zzbj.c p = this.g.p();
            boolean r2 = p.r();
            if (jVar.r()) {
                if (!p.o()) {
                    this.h.b().x().a("No number filter for long property. property", this.h.i().c(jVar.o()));
                } else {
                    bool = ea.a(ea.a(jVar.s(), p.p()), r2);
                }
            } else if (jVar.v()) {
                if (!p.o()) {
                    this.h.b().x().a("No number filter for double property. property", this.h.i().c(jVar.o()));
                } else {
                    bool = ea.a(ea.a(jVar.w(), p.p()), r2);
                }
            } else if (!jVar.p()) {
                this.h.b().x().a("User property has no value, property", this.h.i().c(jVar.o()));
            } else if (p.zza()) {
                bool = ea.a(ea.a(jVar.q(), p.n(), this.h.b()), r2);
            } else if (!p.o()) {
                this.h.b().x().a("No string or number filter defined. property", this.h.i().c(jVar.o()));
            } else if (p9.a(jVar.q())) {
                bool = ea.a(ea.a(jVar.q(), p.p()), r2);
            } else {
                this.h.b().x().a("Invalid user property value for Numeric number filter. property, value", this.h.i().c(jVar.o()), jVar.q());
            }
            this.h.b().C().a("Property filter result", bool == null ? "null" : bool);
            if (bool == null) {
                return false;
            }
            this.f6477c = true;
            if (d2 && z2 && !bool.booleanValue()) {
                return true;
            }
            if (!z || this.g.q()) {
                this.f6478d = bool;
            }
            if (bool.booleanValue() && z3 && jVar.zza()) {
                long n = jVar.n();
                if (d3 && l != null) {
                    n = l.longValue();
                }
                if (r) {
                    this.f = Long.valueOf(n);
                } else {
                    this.e = Long.valueOf(n);
                }
            }
            return true;
        }
        y3 C = this.h.b().C();
        Integer valueOf = Integer.valueOf(this.f6476b);
        if (this.g.zza()) {
            num = Integer.valueOf(this.g.n());
        }
        C.a("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", valueOf, num);
        return true;
    }
}
