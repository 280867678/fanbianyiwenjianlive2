package com.flurry.sdk;

import android.text.TextUtils;

/* loaded from: classes.dex */
public final class bi {

    /* renamed from: c  reason: collision with root package name */
    public static bi f1642c;

    /* renamed from: a  reason: collision with root package name */
    public String f1643a;

    /* renamed from: b  reason: collision with root package name */
    public String f1644b;

    public static bi a() {
        if (f1642c == null) {
            f1642c = new bi();
        }
        return f1642c;
    }

    public static boolean d() {
        return d.a() == 0;
    }

    public final String b() {
        if (TextUtils.isEmpty(this.f1643a)) {
            c();
        }
        cy.a(3, "APIKeyProvider", "Getting streaming apikey: " + this.f1643a);
        return this.f1643a;
    }

    public final void c() {
        if (TextUtils.isEmpty(this.f1643a)) {
            this.f1643a = this.f1644b;
            if (!d()) {
                this.f1643a += "0";
            }
            cy.a(3, "APIKeyProvider", "Generating a streaming apikey: " + this.f1643a);
        }
    }
}
