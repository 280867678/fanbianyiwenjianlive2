package com.flurry.sdk;

import com.flurry.android.FlurryAgentListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.flurry.sdk.bb */
/* loaded from: classes.dex */
public final class C1040bb extends C1409m<C1039ba> {

    /* renamed from: e */
    public long f2351e;

    /* renamed from: g */
    public long f2353g;

    /* renamed from: h */
    public C1418q f2354h;

    /* renamed from: a */
    public AtomicLong f2348a = new AtomicLong(0);

    /* renamed from: b */
    public AtomicLong f2349b = new AtomicLong(0);

    /* renamed from: d */
    public AtomicBoolean f2350d = new AtomicBoolean(true);

    /* renamed from: i */
    public AbstractC1416o<C1422r> f2355i = new AbstractC1416o<C1422r>() { // from class: com.flurry.sdk.bb.1
        @Override // com.flurry.sdk.AbstractC1416o
        /* renamed from: a */
        public final /* synthetic */ void mo19294a(C1422r rVar) {
            int i = C10477.f2367a[rVar.f3214b.ordinal()];
            if (i == 1) {
                C1040bb.this.m19808a(EnumC1049bd.FOREGROUND, false);
            } else if (i == 2) {
                C1040bb.this.m19807b(EnumC1049bd.FOREGROUND, false);
            }
        }
    };

    /* renamed from: f */
    public List<FlurryAgentListener> f2352f = new ArrayList();

    /* renamed from: com.flurry.sdk.bb$7 */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C10477 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2367a = new int[EnumC1417p.values().length];

        static {
            try {
                f2367a[EnumC1417p.FOREGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f2367a[EnumC1417p.BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C1040bb(C1418q qVar) {
        super("ReportingProvider");
        this.f2354h = qVar;
        this.f2354h.subscribe(this.f2355i);
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bb.2
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                C1040bb.this.f2353g = C1241fe.m19450b("initial_run_time", Long.MIN_VALUE);
            }
        });
    }

    /* renamed from: b */
    public final void m19807b(final EnumC1049bd bdVar, final boolean z) {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bb.6
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                C1150cy.m19609a(3, "ReportingProvider", "End session: " + bdVar.name() + ", isManualSession: " + z);
                C1040bb.m19809a(C1040bb.this, bdVar, EnumC1048bc.SESSION_END, z);
            }
        });
    }

    @Override // com.flurry.sdk.C1409m
    public final void destroy() {
        super.destroy();
        this.f2354h.unsubscribe(this.f2355i);
    }

    /* renamed from: a */
    public final void m19811a(FlurryAgentListener flurryAgentListener) {
        if (flurryAgentListener == null) {
            C1150cy.m19609a(2, "ReportingProvider", "Cannot register with null listener");
        } else {
            this.f2352f.add(flurryAgentListener);
        }
    }

    /* renamed from: a */
    public final String m19813a() {
        return String.valueOf(this.f2348a.get());
    }

    /* renamed from: a */
    public final void m19812a(long j, long j2) {
        this.f2348a.set(j);
        this.f2349b.set(j2);
        if (!this.f2352f.isEmpty()) {
            final ArrayList arrayList = new ArrayList(this.f2352f);
            postOnMainThread(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bb.4
                @Override // com.flurry.sdk.AbstractRunnableC1204eb
                /* renamed from: a */
                public final void mo19295a() throws Exception {
                    for (FlurryAgentListener flurryAgentListener : arrayList) {
                        if (flurryAgentListener != null) {
                            flurryAgentListener.onSessionStarted();
                        }
                    }
                }
            });
        }
    }

    /* renamed from: a */
    public final void m19808a(final EnumC1049bd bdVar, final boolean z) {
        runAsync(new AbstractRunnableC1204eb() { // from class: com.flurry.sdk.bb.5
            @Override // com.flurry.sdk.AbstractRunnableC1204eb
            /* renamed from: a */
            public final void mo19295a() throws Exception {
                C1150cy.m19609a(3, "ReportingProvider", "Start session: " + bdVar.name() + ", isManualSession: " + z);
                C1040bb.m19809a(C1040bb.this, bdVar, EnumC1048bc.SESSION_START, z);
            }
        });
    }

    /* renamed from: a */
    public static /* synthetic */ void m19809a(C1040bb bbVar, EnumC1049bd bdVar, EnumC1048bc bcVar, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (bbVar.f2353g == Long.MIN_VALUE) {
            bbVar.f2353g = currentTimeMillis;
            C1241fe.m19453a("initial_run_time", bbVar.f2353g);
            C1150cy.m19609a(3, "ReportingProvider", "Refresh initial timestamp");
        }
        bbVar.notifyObservers(new C1039ba(bdVar, currentTimeMillis, bbVar.f2353g, bdVar.equals(EnumC1049bd.FOREGROUND) ? bbVar.f2351e : 60000L, bcVar, z));
    }
}
