package com.flurry.sdk;

import android.os.Bundle;
import android.support.annotation.NonNull;
import com.flurry.sdk.C1010ao;
import java.util.HashMap;

/* renamed from: com.flurry.sdk.q */
/* loaded from: classes.dex */
public final class C1418q extends C1409m<C1422r> {

    /* renamed from: a */
    public AbstractC1416o<C1010ao> f3205a = new AbstractC1416o<C1010ao>() { // from class: com.flurry.sdk.q.2
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1010ao aoVar) {
            Bundle bundle;
            C1010ao aoVar2 = aoVar;
            int i = C14213.f3212a[aoVar2.f2253a.ordinal()];
            if (i == 1) {
                C1418q.m19296a(C1418q.this, true);
            } else if (i == 2) {
                C1418q.m19296a(C1418q.this, false);
            } else if (i == 3 && (bundle = aoVar2.f2254b) != null && bundle.containsKey("trim_memory_level") && bundle.getInt("trim_memory_level") == 20) {
                C1418q.m19296a(C1418q.this, false);
            }
        }
    };

    /* renamed from: b */
    public ComponentCallbacks2C1012ap f3206b;

    /* renamed from: d */
    public C1422r f3207d;

    /* renamed from: com.flurry.sdk.q$3 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C14213 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f3212a = new int[C1010ao.EnumC1011a.values().length];

        static {
            try {
                f3212a[C1010ao.EnumC1011a.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3212a[C1010ao.EnumC1011a.APP_BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3212a[C1010ao.EnumC1011a.TRIM_MEMORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C1418q(@NonNull ComponentCallbacks2C1012ap apVar) {
        super("AppStateChangeProvider");
        this.f3207d = null;
        this.f3206b = apVar;
        EnumC1417p pVar = EnumC1417p.UNKNOWN;
        this.f3207d = new C1422r(pVar, pVar);
        this.f3206b.subscribe(this.f3205a);
    }

    /* renamed from: a */
    public final EnumC1417p m19297a() {
        C1422r rVar = this.f3207d;
        if (rVar == null) {
            return EnumC1417p.UNKNOWN;
        }
        return rVar.f3214b;
    }

    @Override // com.flurry.sdk.C1409m
    public final void destroy() {
        super.destroy();
        this.f3206b.unsubscribe(this.f3205a);
    }

    @Override // com.flurry.sdk.C1409m
    public final void subscribe(final AbstractC1416o<C1422r> oVar) {
        super.subscribe(oVar);
        final C1422r rVar = this.f3207d;
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.q.1
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                oVar.mo19294a(rVar);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m19296a(C1418q qVar, boolean z) {
        EnumC1417p pVar = z ? EnumC1417p.FOREGROUND : EnumC1417p.BACKGROUND;
        EnumC1417p pVar2 = qVar.f3207d.f3214b;
        if (pVar2 != pVar) {
            qVar.f3207d = new C1422r(pVar2, pVar);
            C1150cy.m19609a(2, "AppStateChangeProvider", "AppStateChangeRule: prev " + qVar.f3207d.f3213a + " stateData.currentState:" + qVar.f3207d.f3214b);
            HashMap hashMap = new HashMap();
            hashMap.put("previous_state", qVar.f3207d.f3213a.name());
            hashMap.put("current_state", qVar.f3207d.f3214b.name());
            C1050be.m19806a();
            C1050be.m19802b("AppStateChangeProvider: app state change", hashMap);
            C1422r rVar = qVar.f3207d;
            qVar.notifyObservers(new C1422r(rVar.f3213a, rVar.f3214b));
        }
    }
}
