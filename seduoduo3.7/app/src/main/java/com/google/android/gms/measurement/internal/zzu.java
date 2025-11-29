package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.zzbv;
import com.google.android.gms.internal.measurement.zzcd;
import com.google.android.gms.internal.measurement.zzms;

/* compiled from: com.google.android.gms:play-services-measurement@@17.5.0 */
/* loaded from: classes.dex */
public final class zzu extends zzv {

    /* renamed from: g */
    public zzbv.zze f22013g;

    /* renamed from: h */
    public final /* synthetic */ zzo f22014h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzu(zzo zzoVar, String str, int i, zzbv.zze zzeVar) {
        super(str, i);
        this.f22014h = zzoVar;
        this.f22013g = zzeVar;
    }

    @Override // com.google.android.gms.measurement.internal.zzv
    /* renamed from: a */
    public final int mo21941a() {
        return this.f22013g.m24499o();
    }

    @Override // com.google.android.gms.measurement.internal.zzv
    /* renamed from: b */
    public final boolean mo21933b() {
        return true;
    }

    @Override // com.google.android.gms.measurement.internal.zzv
    /* renamed from: c */
    public final boolean mo21932c() {
        return false;
    }

    /* renamed from: a */
    public final boolean m21942a(Long l, Long l2, zzcd.zzk zzkVar, boolean z) {
        boolean z2 = zzms.m22977a() && this.f22014h.m22337l().m21918d(this.f22015a, zzat.f21172ca);
        boolean r = this.f22013g.m24496r();
        boolean s = this.f22013g.m24495s();
        boolean u = this.f22013g.m24493u();
        boolean z3 = r || s || u;
        Boolean bool = null;
        Integer num = null;
        bool = null;
        bool = null;
        bool = null;
        bool = null;
        if (!z || z3) {
            zzbv.zzc q = this.f22013g.m24497q();
            boolean s2 = q.m24521s();
            if (zzkVar.m23977s()) {
                if (!q.m24524p()) {
                    this.f22014h.mo22086h().m22573v().m22566a("No number filter for long property. property", this.f22014h.m22340e().m22592c(zzkVar.m23980p()));
                } else {
                    bool = zzv.m21938a(zzv.m21939a(zzkVar.m23976t(), q.m24523q()), s2);
                }
            } else if (zzkVar.m23975u()) {
                if (!q.m24524p()) {
                    this.f22014h.mo22086h().m22573v().m22566a("No number filter for double property. property", this.f22014h.m22340e().m22592c(zzkVar.m23980p()));
                } else {
                    bool = zzv.m21938a(zzv.m21940a(zzkVar.m23974v(), q.m24523q()), s2);
                }
            } else if (!zzkVar.m23979q()) {
                this.f22014h.mo22086h().m22573v().m22566a("User property has no value, property", this.f22014h.m22340e().m22592c(zzkVar.m23980p()));
            } else if (q.m24526b()) {
                bool = zzv.m21938a(zzv.m21935a(zzkVar.m23978r(), q.m24525o(), this.f22014h.mo22086h()), s2);
            } else if (!q.m24524p()) {
                this.f22014h.mo22086h().m22573v().m22566a("No string or number filter defined. property", this.f22014h.m22340e().m22592c(zzkVar.m23980p()));
            } else if (zzkt.m22051a(zzkVar.m23978r())) {
                bool = zzv.m21938a(zzv.m21937a(zzkVar.m23978r(), q.m24523q()), s2);
            } else {
                this.f22014h.mo22086h().m22573v().m22565a("Invalid user property value for Numeric number filter. property, value", this.f22014h.m22340e().m22592c(zzkVar.m23980p()), zzkVar.m23978r());
            }
            this.f22014h.mo22086h().m22590A().m22566a("Property filter result", bool == null ? "null" : bool);
            if (bool == null) {
                return false;
            }
            this.f22017c = true;
            if (u && !bool.booleanValue()) {
                return true;
            }
            if (!z || this.f22013g.m24496r()) {
                this.f22018d = bool;
            }
            if (bool.booleanValue() && z3 && zzkVar.m23988b()) {
                long o = zzkVar.m23981o();
                if (l != null) {
                    o = l.longValue();
                }
                if (z2 && this.f22013g.m24496r() && !this.f22013g.m24495s() && l2 != null) {
                    o = l2.longValue();
                }
                if (this.f22013g.m24495s()) {
                    this.f22020f = Long.valueOf(o);
                } else {
                    this.f22019e = Long.valueOf(o);
                }
            }
            return true;
        }
        zzez A = this.f22014h.mo22086h().m22590A();
        Integer valueOf = Integer.valueOf(this.f22016b);
        if (this.f22013g.m24500b()) {
            num = Integer.valueOf(this.f22013g.m24499o());
        }
        A.m22565a("Property filter already evaluated true and it is not associated with an enhanced audience. audience ID, filter ID", valueOf, num);
        return true;
    }
}
