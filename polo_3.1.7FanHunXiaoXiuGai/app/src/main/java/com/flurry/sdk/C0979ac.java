package com.flurry.sdk;

import android.text.TextUtils;
import com.google.android.gms.common.GoogleApiAvailability;

/* renamed from: com.flurry.sdk.ac */
/* loaded from: classes.dex */
public final class C0979ac extends C1409m<C0985ad> {

    /* renamed from: a */
    public String f2168a;

    /* renamed from: b */
    public String f2169b;

    /* renamed from: f */
    public C1005am f2172f;

    /* renamed from: h */
    public C1006an f2174h;

    /* renamed from: i */
    public C1418q f2175i;

    /* renamed from: d */
    public boolean f2170d = false;

    /* renamed from: e */
    public boolean f2171e = false;

    /* renamed from: g */
    public AbstractC1416o<C1005am> f2173g = new AbstractC1416o<C1005am>() { // from class: com.flurry.sdk.ac.1
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1005am amVar) {
            final C1005am amVar2 = amVar;
            C0979ac.this.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.ac.1.1
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() throws Exception {
                    C1150cy.m19609a(3, "FlurryProvider", "isInstantApp: " + amVar2.f2242a);
                    C0979ac.this.f2172f = amVar2;
                    C0979ac.m19894a(C0979ac.this);
                    C0979ac.this.f2174h.unsubscribe(C0979ac.this.f2173g);
                }
            });
        }
    };

    /* renamed from: j */
    public AbstractC1416o<C1422r> f2176j = new AbstractC1416o<C1422r>() { // from class: com.flurry.sdk.ac.2
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* bridge */ /* synthetic */ void mo19294a(C1422r rVar) {
            C0979ac.m19894a(C0979ac.this);
        }
    };

    /* renamed from: com.flurry.sdk.ac$a */
    /* loaded from: classes.dex */
    public enum EnumC0984a {
        UNAVAILABLE(-2),
        UNKNOWN(-1),
        SUCCESS(0),
        SERVICE_MISSING(1),
        SERVICE_UPDATING(2),
        SERVICE_VERSION_UPDATE_REQUIRED(3),
        SERVICE_DISABLED(4),
        SERVICE_INVALID(5);
        

        /* renamed from: i */
        public int f2191i;

        EnumC0984a(int i) {
            this.f2191i = i;
        }
    }

    public C0979ac(C1006an anVar, C1418q qVar) {
        super("FlurryProvider");
        this.f2174h = anVar;
        this.f2174h.subscribe(this.f2173g);
        this.f2175i = qVar;
        this.f2175i.subscribe(this.f2176j);
    }

    /* renamed from: d */
    public static /* synthetic */ void m19889d(C0979ac acVar) {
        if (TextUtils.isEmpty(acVar.f2168a)) {
            C1150cy.m19609a(6, "FlurryProvider", "Streaming API Key is invalid");
            return;
        }
        int b = C1241fe.m19451b("prev_streaming_api_key", 0);
        int hashCode = C1241fe.m19449b("api_key", "").hashCode();
        int hashCode2 = acVar.f2168a.hashCode();
        if (b != hashCode2 && hashCode != hashCode2) {
            C1150cy.m19609a(3, "FlurryProvider", "Streaming API key is refreshed");
            C1241fe.m19454a("prev_streaming_api_key", hashCode2);
            final C1040bb bbVar = C1415n.m19299a().f3194k;
            C1150cy.m19609a(3, "ReportingProvider", "Reset initial timestamp.");
            bbVar.runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bb.3
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() throws Exception {
                    C1040bb.this.f2353g = Long.MIN_VALUE;
                }
            });
        }
    }

    @Override // com.flurry.sdk.C1409m
    public final void destroy() {
        super.destroy();
        this.f2174h.unsubscribe(this.f2173g);
        this.f2175i.unsubscribe(this.f2176j);
    }

    /* renamed from: a */
    public static EnumC0984a m19895a() {
        try {
            int isGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(C1038b.m19815a());
            if (isGooglePlayServicesAvailable == 0) {
                return EnumC0984a.SUCCESS;
            }
            if (isGooglePlayServicesAvailable == 1) {
                return EnumC0984a.SERVICE_MISSING;
            }
            if (isGooglePlayServicesAvailable == 2) {
                return EnumC0984a.SERVICE_VERSION_UPDATE_REQUIRED;
            }
            if (isGooglePlayServicesAvailable == 3) {
                return EnumC0984a.SERVICE_DISABLED;
            }
            if (isGooglePlayServicesAvailable == 9) {
                return EnumC0984a.SERVICE_INVALID;
            }
            if (isGooglePlayServicesAvailable != 18) {
                return EnumC0984a.UNAVAILABLE;
            }
            return EnumC0984a.SERVICE_UPDATING;
        } catch (Exception | NoClassDefFoundError unused) {
            C1150cy.m19609a(3, "FlurryProvider", "Error retrieving Google Play Services Availability. This probably means google play services is unavailable.");
            return EnumC0984a.UNAVAILABLE;
        }
    }

    /* renamed from: a */
    public static /* synthetic */ void m19894a(C0979ac acVar) {
        if (!TextUtils.isEmpty(acVar.f2168a) && acVar.f2172f != null) {
            acVar.notifyObservers(new C0985ad(C1063bi.m19795a().m19794b(), acVar.f2170d, m19895a(), acVar.f2172f));
        }
    }
}
