package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzbr;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.kd */
/* loaded from: classes.dex */
public final class C4123kd extends AbstractC4124ke {

    /* renamed from: g */
    private zzbj.C3807d f23399g;

    /* renamed from: h */
    private final /* synthetic */ C4116jx f23400h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4123kd(C4116jx jxVar, String str, int i, zzbj.C3807d dVar) {
        super(str, i);
        this.f23400h = jxVar;
        this.f23399g = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.AbstractC4124ke
    /* renamed from: a */
    public final int mo18430a() {
        return this.f23399g.m19771b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m18431a(Long l, zzbr.C3829j jVar, boolean z) {
        boolean d = this.f23400h.mo18278A_().m18406d(this.f23401a, C4132o.f23488as);
        boolean d2 = this.f23400h.mo18278A_().m18406d(this.f23401a, C4132o.f23494ay);
        boolean e = this.f23399g.m19768e();
        boolean f = this.f23399g.m19767f();
        boolean z2 = d && this.f23399g.m19765h();
        boolean z3 = e || f || z2;
        Boolean bool = null;
        Integer num = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        if (!z || z3) {
            zzbj.C3805c d3 = this.f23399g.m19769d();
            boolean f2 = d3.m19779f();
            if (jVar.m19309f()) {
                if (!d3.m19782c()) {
                    this.f23400h.mo18276C_().m19021e().m19013a("No number filter for long property. property", this.f23400h.mo18273F_().m19037c(jVar.m19313c()));
                } else {
                    bool = m18427a(m18428a(jVar.m19308g(), d3.m19781d()), f2);
                }
            } else if (jVar.m19307h()) {
                if (!d3.m19782c()) {
                    this.f23400h.mo18276C_().m19021e().m19013a("No number filter for double property. property", this.f23400h.mo18273F_().m19037c(jVar.m19313c()));
                } else {
                    bool = m18427a(m18429a(jVar.m19306i(), d3.m19781d()), f2);
                }
            } else if (!jVar.m19311d()) {
                this.f23400h.mo18276C_().m19021e().m19013a("User property has no value, property", this.f23400h.mo18273F_().m19037c(jVar.m19313c()));
            } else if (d3.m19786a()) {
                bool = m18427a(m18424a(jVar.m19310e(), d3.m19783b(), this.f23400h.mo18276C_()), f2);
            } else if (!d3.m19782c()) {
                this.f23400h.mo18276C_().m19021e().m19013a("No string or number filter defined. property", this.f23400h.mo18273F_().m19037c(jVar.m19313c()));
            } else if (C4108jp.m18530a(jVar.m19310e())) {
                bool = m18427a(m18426a(jVar.m19310e(), d3.m19781d()), f2);
            } else {
                this.f23400h.mo18276C_().m19021e().m19012a("Invalid user property value for Numeric number filter. property, value", this.f23400h.mo18273F_().m19037c(jVar.m19313c()), jVar.m19310e());
            }
            this.f23400h.mo18276C_().m19016x().m19013a("Property filter result", bool == null ? "null" : bool);
            if (bool == null) {
                return false;
            }
            this.f23403c = true;
            if (d && z2 && !bool.booleanValue()) {
                return true;
            }
            if (!z || this.f23399g.m19768e()) {
                this.f23404d = bool;
            }
            if (!bool.booleanValue() || !z3 || !jVar.m19327a()) {
                return true;
            }
            long b = jVar.m19319b();
            if (d2 && l != null) {
                b = l.longValue();
            }
            if (f) {
                this.f23406f = Long.valueOf(b);
            } else {
                this.f23405e = Long.valueOf(b);
            }
            return true;
        }
        C3954dy x = this.f23400h.mo18276C_().m19016x();
        Integer valueOf = Integer.valueOf(this.f23402b);
        if (this.f23399g.m19774a()) {
            num = Integer.valueOf(this.f23399g.m19771b());
        }
        x.m19012a("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", valueOf, num);
        return true;
    }
}
