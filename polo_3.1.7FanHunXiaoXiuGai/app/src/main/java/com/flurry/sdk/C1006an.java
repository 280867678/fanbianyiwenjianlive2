package com.flurry.sdk;

import android.content.Context;
import android.text.TextUtils;
import com.flurry.sdk.C1010ao;
import com.google.android.instantapps.InstantApps;

/* renamed from: com.flurry.sdk.an */
/* loaded from: classes.dex */
public final class C1006an extends C1409m<C1005am> {

    /* renamed from: a */
    public String f2244a;

    /* renamed from: b */
    public ComponentCallbacks2C1012ap f2245b;

    /* renamed from: d */
    public boolean f2246d;

    /* renamed from: e */
    public String f2247e;

    /* renamed from: f */
    public AbstractC1416o<C1010ao> f2248f = new AbstractC1416o<C1010ao>() { // from class: com.flurry.sdk.an.1
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1010ao aoVar) {
            final C1010ao aoVar2 = aoVar;
            C1006an.this.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.an.1.1
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() throws Exception {
                    if (C1006an.this.f2247e == null && aoVar2.f2253a.equals(C1010ao.EnumC1011a.CREATED)) {
                        C1006an.this.f2247e = aoVar2.f2254b.getString("activity_name");
                        C1006an.this.m19859b();
                        C1006an.this.f2245b.unsubscribe(C1006an.this.f2248f);
                    }
                }
            });
        }
    };

    public C1006an(ComponentCallbacks2C1012ap apVar) {
        super("InstantAppProvider");
        this.f2245b = apVar;
        this.f2245b.subscribe(this.f2248f);
    }

    @Override // com.flurry.sdk.C1409m
    public final void destroy() {
        super.destroy();
        this.f2245b.unsubscribe(this.f2248f);
    }

    @Override // com.flurry.sdk.C1409m
    public final void start() {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.an.2
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                Context a = C1038b.m19815a();
                if (a == null) {
                    C1150cy.m19609a(6, "InstantAppProvider", "Context is null");
                    return;
                }
                try {
                    Class.forName("com.google.android.instantapps.InstantApps");
                    C1006an.this.f2246d = InstantApps.isInstantApp(a);
                    C1150cy.m19609a(3, "InstantAppProvider", "isInstantApp: " + String.valueOf(C1006an.this.f2246d));
                } catch (ClassNotFoundException unused) {
                    C1150cy.m19609a(3, "InstantAppProvider", "isInstantApps dependency is not added");
                }
                C1006an.this.m19859b();
            }
        });
    }

    /* renamed from: b */
    public final void m19859b() {
        if (!this.f2246d || m19864a() != null) {
            boolean z = this.f2246d;
            notifyObservers(new C1005am(z, z ? m19864a() : null));
            return;
        }
        C1150cy.m19609a(3, "InstantAppProvider", "Fetching instant app name");
    }

    /* renamed from: a */
    public final String m19864a() {
        if (!this.f2246d) {
            return null;
        }
        return !TextUtils.isEmpty(this.f2244a) ? this.f2244a : this.f2247e;
    }
}
