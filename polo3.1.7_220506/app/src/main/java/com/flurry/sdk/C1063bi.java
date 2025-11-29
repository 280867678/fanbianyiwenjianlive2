package com.flurry.sdk;

import android.text.TextUtils;

/* renamed from: com.flurry.sdk.bi */
/* loaded from: classes.dex */
public final class C1063bi {

    /* renamed from: c */
    public static C1063bi f2414c;

    /* renamed from: a */
    public String f2415a;

    /* renamed from: b */
    public String f2416b;

    /* renamed from: a */
    public static C1063bi m19795a() {
        if (f2414c == null) {
            f2414c = new C1063bi();
        }
        return f2414c;
    }

    /* renamed from: d */
    public static boolean m19792d() {
        return C1152d.m19593a() == 0;
    }

    /* renamed from: b */
    public final String m19794b() {
        if (TextUtils.isEmpty(this.f2415a)) {
            m19793c();
        }
        C1150cy.m19609a(3, "APIKeyProvider", "Getting streaming apikey: " + this.f2415a);
        return this.f2415a;
    }

    /* renamed from: c */
    public final void m19793c() {
        if (TextUtils.isEmpty(this.f2415a)) {
            this.f2415a = this.f2416b;
            if (!m19792d()) {
                this.f2415a += "0";
            }
            C1150cy.m19609a(3, "APIKeyProvider", "Generating a streaming apikey: " + this.f2415a);
        }
    }
}
