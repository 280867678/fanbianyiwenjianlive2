package com.flurry.sdk;

import android.os.Bundle;
import android.support.annotation.NonNull;
import com.flurry.sdk.ao;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class q extends m<r> {

    /* renamed from: a  reason: collision with root package name */
    public o<ao> f2337a = new o<ao>() { // from class: com.flurry.sdk.q.2
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(ao aoVar) {
            Bundle bundle;
            ao aoVar2 = aoVar;
            int i2 = AnonymousClass3.f2344a[aoVar2.f1494a.ordinal()];
            if (i2 == 1) {
                q.a(q.this, true);
            } else if (i2 == 2) {
                q.a(q.this, false);
            } else if (i2 == 3 && (bundle = aoVar2.f1495b) != null && bundle.containsKey("trim_memory_level") && bundle.getInt("trim_memory_level") == 20) {
                q.a(q.this, false);
            }
        }
    };

    /* renamed from: b  reason: collision with root package name */
    public ap f2338b;

    /* renamed from: d  reason: collision with root package name */
    public r f2339d;

    /* renamed from: com.flurry.sdk.q$3  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass3 {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f2344a = new int[ao.a.values().length];

        static {
            try {
                f2344a[ao.a.STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2344a[ao.a.APP_BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f2344a[ao.a.TRIM_MEMORY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public q(@NonNull ap apVar) {
        super("AppStateChangeProvider");
        this.f2339d = null;
        this.f2338b = apVar;
        p pVar = p.UNKNOWN;
        this.f2339d = new r(pVar, pVar);
        this.f2338b.subscribe(this.f2337a);
    }

    public final p a() {
        r rVar = this.f2339d;
        if (rVar == null) {
            return p.UNKNOWN;
        }
        return rVar.f2346b;
    }

    @Override // com.flurry.sdk.m
    public final void destroy() {
        super.destroy();
        this.f2338b.unsubscribe(this.f2337a);
    }

    @Override // com.flurry.sdk.m
    public final void subscribe(final o<r> oVar) {
        super.subscribe(oVar);
        final r rVar = this.f2339d;
        runAsync(new eb() { // from class: com.flurry.sdk.q.1
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                oVar.a(rVar);
            }
        });
    }

    public static /* synthetic */ void a(q qVar, boolean z) {
        p pVar = z ? p.FOREGROUND : p.BACKGROUND;
        p pVar2 = qVar.f2339d.f2346b;
        if (pVar2 != pVar) {
            qVar.f2339d = new r(pVar2, pVar);
            cy.a(2, "AppStateChangeProvider", "AppStateChangeRule: prev " + qVar.f2339d.f2345a + " stateData.currentState:" + qVar.f2339d.f2346b);
            HashMap hashMap = new HashMap();
            hashMap.put("previous_state", qVar.f2339d.f2345a.name());
            hashMap.put("current_state", qVar.f2339d.f2346b.name());
            be.a();
            be.b("AppStateChangeProvider: app state change", hashMap);
            r rVar = qVar.f2339d;
            qVar.notifyObservers(new r(rVar.f2345a, rVar.f2346b));
        }
    }
}
