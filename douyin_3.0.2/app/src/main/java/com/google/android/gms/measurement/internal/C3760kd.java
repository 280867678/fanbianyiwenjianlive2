package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzbj;
import com.google.android.gms.internal.measurement.zzbr;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* renamed from: com.google.android.gms.measurement.internal.kd */
/* loaded from: classes.dex */
public final class C3760kd extends AbstractC3761ke {

    /* renamed from: g */
    private zzbj.C3444d f21373g;

    /* renamed from: h */
    private final /* synthetic */ C3753jx f21374h;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3760kd(C3753jx jxVar, String str, int i, zzbj.C3444d dVar) {
        super(str, i);
        this.f21374h = jxVar;
        this.f21373g = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.measurement.internal.AbstractC3761ke
    /* renamed from: a */
    public final int mo15845a() {
        return this.f21373g.m17186b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final boolean m15846a(Long l, zzbr.C3466j jVar, boolean z) {
        boolean d = this.f21374h.mo15692B_().m15821d(this.f21375a, C3769o.f21462as);
        boolean d2 = this.f21374h.mo15692B_().m15821d(this.f21375a, C3769o.f21468ay);
        boolean e = this.f21373g.m17183e();
        boolean f = this.f21373g.m17182f();
        boolean z2 = d && this.f21373g.m17180h();
        boolean z3 = e || f || z2;
        Boolean bool = null;
        Integer num = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        if (!z || z3) {
            zzbj.C3442c d3 = this.f21373g.m17184d();
            boolean f2 = d3.m17194f();
            if (jVar.m16724f()) {
                if (!d3.m17197c()) {
                    this.f21374h.mo15690D_().m16436e().m16428a("No number filter for long property. property", this.f21374h.mo15687G_().m16452c(jVar.m16728c()));
                } else {
                    bool = m15842a(m15843a(jVar.m16723g(), d3.m17196d()), f2);
                }
            } else if (jVar.m16722h()) {
                if (!d3.m17197c()) {
                    this.f21374h.mo15690D_().m16436e().m16428a("No number filter for double property. property", this.f21374h.mo15687G_().m16452c(jVar.m16728c()));
                } else {
                    bool = m15842a(m15844a(jVar.m16721i(), d3.m17196d()), f2);
                }
            } else if (!jVar.m16726d()) {
                this.f21374h.mo15690D_().m16436e().m16428a("User property has no value, property", this.f21374h.mo15687G_().m16452c(jVar.m16728c()));
            } else if (d3.m17201a()) {
                bool = m15842a(m15839a(jVar.m16725e(), d3.m17198b(), this.f21374h.mo15690D_()), f2);
            } else if (!d3.m17197c()) {
                this.f21374h.mo15690D_().m16436e().m16428a("No string or number filter defined. property", this.f21374h.mo15687G_().m16452c(jVar.m16728c()));
            } else if (C3745jp.m15945a(jVar.m16725e())) {
                bool = m15842a(m15841a(jVar.m16725e(), d3.m17196d()), f2);
            } else {
                this.f21374h.mo15690D_().m16436e().m16427a("Invalid user property value for Numeric number filter. property, value", this.f21374h.mo15687G_().m16452c(jVar.m16728c()), jVar.m16725e());
            }
            this.f21374h.mo15690D_().m16431x().m16428a("Property filter result", bool == null ? "null" : bool);
            if (bool == null) {
                return false;
            }
            this.f21377c = true;
            if (d && z2 && !bool.booleanValue()) {
                return true;
            }
            if (!z || this.f21373g.m17183e()) {
                this.f21378d = bool;
            }
            if (!bool.booleanValue() || !z3 || !jVar.m16742a()) {
                return true;
            }
            long b = jVar.m16734b();
            if (d2 && l != null) {
                b = l.longValue();
            }
            if (f) {
                this.f21380f = Long.valueOf(b);
            } else {
                this.f21379e = Long.valueOf(b);
            }
            return true;
        }
        C3591dy x = this.f21374h.mo15690D_().m16431x();
        Integer valueOf = Integer.valueOf(this.f21376b);
        if (this.f21373g.m17189a()) {
            num = Integer.valueOf(this.f21373g.m17186b());
        }
        x.m16427a("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", valueOf, num);
        return true;
    }
}
