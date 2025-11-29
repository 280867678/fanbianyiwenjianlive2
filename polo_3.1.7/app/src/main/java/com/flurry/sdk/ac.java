package com.flurry.sdk;

import android.text.TextUtils;
import com.google.android.gms.common.GoogleApiAvailability;

/* loaded from: classes.dex */
public final class ac extends m<ad> {

    /* renamed from: a  reason: collision with root package name */
    public String f1411a;

    /* renamed from: b  reason: collision with root package name */
    public String f1412b;

    /* renamed from: f  reason: collision with root package name */
    public am f1415f;

    /* renamed from: h  reason: collision with root package name */
    public an f1417h;

    /* renamed from: i  reason: collision with root package name */
    public q f1418i;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1413d = false;

    /* renamed from: e  reason: collision with root package name */
    public boolean f1414e = false;

    /* renamed from: g  reason: collision with root package name */
    public o<am> f1416g = new o<am>() { // from class: com.flurry.sdk.ac.1
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(am amVar) {
            final am amVar2 = amVar;
            ac.this.runAsync(new eb() { // from class: com.flurry.sdk.ac.1.1
                @Override // com.flurry.sdk.eb
                public final void a() throws Exception {
                    cy.a(3, "FlurryProvider", "isInstantApp: " + amVar2.f1483a);
                    ac.this.f1415f = amVar2;
                    ac.a(ac.this);
                    ac.this.f1417h.unsubscribe(ac.this.f1416g);
                }
            });
        }
    };
    public o<r> j = new o<r>() { // from class: com.flurry.sdk.ac.2
        @Override // com.flurry.sdk.o
        public final /* bridge */ /* synthetic */ void a(r rVar) {
            ac.a(ac.this);
        }
    };

    /* loaded from: classes.dex */
    public enum a {
        UNAVAILABLE(-2),
        UNKNOWN(-1),
        SUCCESS(0),
        SERVICE_MISSING(1),
        SERVICE_UPDATING(2),
        SERVICE_VERSION_UPDATE_REQUIRED(3),
        SERVICE_DISABLED(4),
        SERVICE_INVALID(5);
        

        /* renamed from: i  reason: collision with root package name */
        public int f1432i;

        a(int i2) {
            this.f1432i = i2;
        }
    }

    public ac(an anVar, q qVar) {
        super("FlurryProvider");
        this.f1417h = anVar;
        this.f1417h.subscribe(this.f1416g);
        this.f1418i = qVar;
        this.f1418i.subscribe(this.j);
    }

    public static /* synthetic */ void d(ac acVar) {
        if (TextUtils.isEmpty(acVar.f1411a)) {
            cy.a(6, "FlurryProvider", "Streaming API Key is invalid");
            return;
        }
        int b2 = fe.b("prev_streaming_api_key", 0);
        int hashCode = fe.b("api_key", "").hashCode();
        int hashCode2 = acVar.f1411a.hashCode();
        if (b2 != hashCode2 && hashCode != hashCode2) {
            cy.a(3, "FlurryProvider", "Streaming API key is refreshed");
            fe.a("prev_streaming_api_key", hashCode2);
            final bb bbVar = n.a().k;
            cy.a(3, "ReportingProvider", "Reset initial timestamp.");
            bbVar.runAsync(new eb() { // from class: com.flurry.sdk.bb.3
                @Override // com.flurry.sdk.eb
                public final void a() throws Exception {
                    bb.this.f1585g = Long.MIN_VALUE;
                }
            });
        }
    }

    @Override // com.flurry.sdk.m
    public final void destroy() {
        super.destroy();
        this.f1417h.unsubscribe(this.f1416g);
        this.f1418i.unsubscribe(this.j);
    }

    public static a a() {
        try {
            int isGooglePlayServicesAvailable = GoogleApiAvailability.getInstance().isGooglePlayServicesAvailable(b.a());
            if (isGooglePlayServicesAvailable == 0) {
                return a.SUCCESS;
            }
            if (isGooglePlayServicesAvailable == 1) {
                return a.SERVICE_MISSING;
            }
            if (isGooglePlayServicesAvailable == 2) {
                return a.SERVICE_VERSION_UPDATE_REQUIRED;
            }
            if (isGooglePlayServicesAvailable == 3) {
                return a.SERVICE_DISABLED;
            }
            if (isGooglePlayServicesAvailable == 9) {
                return a.SERVICE_INVALID;
            }
            if (isGooglePlayServicesAvailable != 18) {
                return a.UNAVAILABLE;
            }
            return a.SERVICE_UPDATING;
        } catch (Exception | NoClassDefFoundError unused) {
            cy.a(3, "FlurryProvider", "Error retrieving Google Play Services Availability. This probably means google play services is unavailable.");
            return a.UNAVAILABLE;
        }
    }

    public static /* synthetic */ void a(ac acVar) {
        if (!TextUtils.isEmpty(acVar.f1411a) && acVar.f1415f != null) {
            acVar.notifyObservers(new ad(bi.a().b(), acVar.f1413d, a(), acVar.f1415f));
        }
    }
}
