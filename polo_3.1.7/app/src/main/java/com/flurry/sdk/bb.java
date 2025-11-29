package com.flurry.sdk;

import com.flurry.android.FlurryAgentListener;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class bb extends m<ba> {

    /* renamed from: e  reason: collision with root package name */
    public long f1583e;

    /* renamed from: g  reason: collision with root package name */
    public long f1585g;

    /* renamed from: h  reason: collision with root package name */
    public q f1586h;

    /* renamed from: a  reason: collision with root package name */
    public AtomicLong f1580a = new AtomicLong(0);

    /* renamed from: b  reason: collision with root package name */
    public AtomicLong f1581b = new AtomicLong(0);

    /* renamed from: d  reason: collision with root package name */
    public AtomicBoolean f1582d = new AtomicBoolean(true);

    /* renamed from: i  reason: collision with root package name */
    public o<r> f1587i = new o<r>() { // from class: com.flurry.sdk.bb.1
        @Override // com.flurry.sdk.o
        public final /* synthetic */ void a(r rVar) {
            int i2 = AnonymousClass7.f1599a[rVar.f2346b.ordinal()];
            if (i2 == 1) {
                bb.this.a(bd.FOREGROUND, false);
            } else if (i2 == 2) {
                bb.this.b(bd.FOREGROUND, false);
            }
        }
    };

    /* renamed from: f  reason: collision with root package name */
    public List<FlurryAgentListener> f1584f = new ArrayList();

    /* renamed from: com.flurry.sdk.bb$7  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass7 {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f1599a = new int[p.values().length];

        static {
            try {
                f1599a[p.FOREGROUND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f1599a[p.BACKGROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public bb(q qVar) {
        super("ReportingProvider");
        this.f1586h = qVar;
        this.f1586h.subscribe(this.f1587i);
        runAsync(new eb() { // from class: com.flurry.sdk.bb.2
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                bb.this.f1585g = fe.b("initial_run_time", Long.MIN_VALUE);
            }
        });
    }

    public final void b(final bd bdVar, final boolean z) {
        runAsync(new eb() { // from class: com.flurry.sdk.bb.6
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                cy.a(3, "ReportingProvider", "End session: " + bdVar.name() + ", isManualSession: " + z);
                bb.a(bb.this, bdVar, bc.SESSION_END, z);
            }
        });
    }

    @Override // com.flurry.sdk.m
    public final void destroy() {
        super.destroy();
        this.f1586h.unsubscribe(this.f1587i);
    }

    public final void a(FlurryAgentListener flurryAgentListener) {
        if (flurryAgentListener == null) {
            cy.a(2, "ReportingProvider", "Cannot register with null listener");
        } else {
            this.f1584f.add(flurryAgentListener);
        }
    }

    public final String a() {
        return String.valueOf(this.f1580a.get());
    }

    public final void a(long j, long j2) {
        this.f1580a.set(j);
        this.f1581b.set(j2);
        if (!this.f1584f.isEmpty()) {
            final ArrayList arrayList = new ArrayList(this.f1584f);
            postOnMainThread(new eb() { // from class: com.flurry.sdk.bb.4
                @Override // com.flurry.sdk.eb
                public final void a() throws Exception {
                    for (FlurryAgentListener flurryAgentListener : arrayList) {
                        if (flurryAgentListener != null) {
                            flurryAgentListener.onSessionStarted();
                        }
                    }
                }
            });
        }
    }

    public final void a(final bd bdVar, final boolean z) {
        runAsync(new eb() { // from class: com.flurry.sdk.bb.5
            @Override // com.flurry.sdk.eb
            public final void a() throws Exception {
                cy.a(3, "ReportingProvider", "Start session: " + bdVar.name() + ", isManualSession: " + z);
                bb.a(bb.this, bdVar, bc.SESSION_START, z);
            }
        });
    }

    public static /* synthetic */ void a(bb bbVar, bd bdVar, bc bcVar, boolean z) {
        long currentTimeMillis = System.currentTimeMillis();
        if (bbVar.f1585g == Long.MIN_VALUE) {
            bbVar.f1585g = currentTimeMillis;
            fe.a("initial_run_time", bbVar.f1585g);
            cy.a(3, "ReportingProvider", "Refresh initial timestamp");
        }
        bbVar.notifyObservers(new ba(bdVar, currentTimeMillis, bbVar.f1585g, bdVar.equals(bd.FOREGROUND) ? bbVar.f1583e : 60000L, bcVar, z));
    }
}
