package com.flurry.sdk;

import com.flurry.sdk.be;

/* loaded from: classes.dex */
public final class fo {

    /* renamed from: e  reason: collision with root package name */
    public fl f2041e = new fl();

    /* renamed from: b  reason: collision with root package name */
    public fq f2038b = new fq(this.f2041e);

    /* renamed from: d  reason: collision with root package name */
    public fk f2040d = new fk(this.f2038b);

    /* renamed from: c  reason: collision with root package name */
    public fp f2039c = new fp(this.f2040d);

    /* renamed from: a  reason: collision with root package name */
    public fj f2037a = new fj(this.f2039c);

    public final void a() {
        this.f2037a.a((fn) null);
    }

    public final void b() {
        this.f2037a.b();
        this.f2037a = null;
        this.f2039c = null;
        this.f2038b = null;
        this.f2040d = null;
        this.f2041e = null;
    }

    public final be.a c() {
        return this.f2040d.a();
    }

    public final void a(jq jqVar) {
        fj fjVar = this.f2037a;
        if (fjVar != null) {
            fjVar.c(jqVar);
        }
    }

    public final void b(jq jqVar) {
        fj fjVar = this.f2037a;
        if (fjVar != null) {
            fjVar.b(jqVar);
        }
    }
}
