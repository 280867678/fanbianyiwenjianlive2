package com.flurry.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.flurry.sdk.ao;
import com.google.android.instantapps.InstantApps;

/* loaded from: classes.dex */
public final class an extends m<am> {

    /* renamed from: a  reason: collision with root package name */
    public String f1485a;

    /* renamed from: b  reason: collision with root package name */
    public ap f1486b;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1487d;

    /* renamed from: e  reason: collision with root package name */
    public String f1488e;

    /* renamed from: f  reason: collision with root package name */
    public o<ao> f1489f = new o<ao>() { // from class: com.flurry.sdk.an.1
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(ao aoVar) {
            final ao aoVar2 = aoVar;
            an.this.runAsync(new eb() { // from class: com.flurry.sdk.an.1.1
                @Override // com.flurry.sdk.eb
                public final void a() throws Exception {
                    if (an.this.f1488e == null && aoVar2.f1494a.equals(ao.a.CREATED)) {
                        an.this.f1488e = aoVar2.f1495b.getString("activity_name");
                        an.this.b();
                        an.this.f1486b.unsubscribe(an.this.f1489f);
                    }
                }
            });
        }
    };

    public an(ap apVar) {
        super("InstantAppProvider");
        this.f1486b = apVar;
        this.f1486b.subscribe(this.f1489f);
    }

    @Override // com.flurry.sdk.m
    public final void destroy() {
        super.destroy();
        this.f1486b.unsubscribe(this.f1489f);
    }

    @Override // com.flurry.sdk.m
    public final void start() {
        runAsync(new eb() { // from class: com.flurry.sdk.an.2
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                Context a2 = b.a();
                if (a2 == null) {
                    cy.a(6, "InstantAppProvider", "Context is null");
                    return;
                }
                try {
                    Class.forName("com.google.android.instantapps.InstantApps");
                    an.this.f1487d = InstantApps.isInstantApp(a2);
                    cy.a(3, "InstantAppProvider", "isInstantApp: " + String.valueOf(an.this.f1487d));
                } catch (ClassNotFoundException unused) {
                    cy.a(3, "InstantAppProvider", "isInstantApps dependency is not added");
                }
                an.this.b();
            }
        });
    }

    public final void b() {
        if (!this.f1487d || a() != null) {
            boolean z = this.f1487d;
            notifyObservers(new am(z, z ? a() : null));
            return;
        }
        cy.a(3, "InstantAppProvider", "Fetching instant app name");
    }

    public final String a() {
        if (!this.f1487d) {
            return null;
        }
        return !TextUtils.isEmpty(this.f1485a) ? this.f1485a : this.f1488e;
    }
}
