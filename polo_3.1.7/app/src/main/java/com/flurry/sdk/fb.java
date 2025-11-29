package com.flurry.sdk;

/* loaded from: classes.dex */
public final class fb {

    /* renamed from: a  reason: collision with root package name */
    public static fb f2005a;

    /* renamed from: b  reason: collision with root package name */
    public fi f2006b = new fi();

    /* renamed from: c  reason: collision with root package name */
    public jv f2007c;

    /* renamed from: d  reason: collision with root package name */
    public jr f2008d;

    public fb() {
        jr jrVar;
        int a2 = d.a();
        if (a2 == 0 || a2 == 2) {
            jrVar = d.c() ? new ez() : new ey();
        } else {
            jrVar = null;
        }
        this.f2008d = jrVar;
        this.f2007c = new jv(this.f2008d);
    }

    public static synchronized fb a() {
        fb fbVar;
        synchronized (fb.class) {
            if (f2005a == null) {
                f2005a = new fb();
            }
            fbVar = f2005a;
        }
        return fbVar;
    }

    public static void b() {
        fb fbVar = f2005a;
        if (fbVar != null) {
            jv jvVar = fbVar.f2007c;
            if (jvVar != null) {
                jvVar.f2298a.stopWatching();
                jvVar.f2299b = null;
                fbVar.f2007c = null;
            }
            fi fiVar = fbVar.f2006b;
            if (fiVar != null) {
                fiVar.f2020a.b();
                fiVar.f2020a = null;
                fbVar.f2006b = null;
            }
            f2005a = null;
        }
    }

    public final void a(jq jqVar) {
        if (jqVar != null) {
            this.f2006b.a(jqVar);
        } else {
            cy.a(5, "StreamingManager", "sendFrameToStreaming failed -- message is null");
        }
    }
}
