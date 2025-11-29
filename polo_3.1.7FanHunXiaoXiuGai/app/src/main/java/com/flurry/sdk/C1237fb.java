package com.flurry.sdk;

/* renamed from: com.flurry.sdk.fb */
/* loaded from: classes.dex */
public final class C1237fb {

    /* renamed from: a */
    public static C1237fb f2807a;

    /* renamed from: b */
    public C1246fi f2808b = new C1246fi();

    /* renamed from: c */
    public C1402jv f2809c;

    /* renamed from: d */
    public AbstractC1398jr f2810d;

    public C1237fb() {
        AbstractC1398jr jrVar;
        int a = C1152d.m19593a();
        if (a == 0 || a == 2) {
            jrVar = C1152d.m19587c() ? new C1230ez() : new C1227ey();
        } else {
            jrVar = null;
        }
        this.f2810d = jrVar;
        this.f2809c = new C1402jv(this.f2810d);
    }

    /* renamed from: a */
    public static synchronized C1237fb m19463a() {
        C1237fb fbVar;
        synchronized (C1237fb.class) {
            if (f2807a == null) {
                f2807a = new C1237fb();
            }
            fbVar = f2807a;
        }
        return fbVar;
    }

    /* renamed from: b */
    public static void m19461b() {
        C1237fb fbVar = f2807a;
        if (fbVar != null) {
            C1402jv jvVar = fbVar.f2809c;
            if (jvVar != null) {
                jvVar.f3158a.stopWatching();
                jvVar.f3159b = null;
                fbVar.f2809c = null;
            }
            C1246fi fiVar = fbVar.f2808b;
            if (fiVar != null) {
                fiVar.f2822a.m19425b();
                fiVar.f2822a = null;
                fbVar.f2808b = null;
            }
            f2807a = null;
        }
    }

    /* renamed from: a */
    public final void m19462a(AbstractC1397jq jqVar) {
        if (jqVar != null) {
            this.f2808b.m19440a(jqVar);
        } else {
            C1150cy.m19609a(5, "StreamingManager", "sendFrameToStreaming failed -- message is null");
        }
    }
}
