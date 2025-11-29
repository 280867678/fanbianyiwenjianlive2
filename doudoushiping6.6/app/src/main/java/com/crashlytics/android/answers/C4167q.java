package com.crashlytics.android.answers;

import android.content.Context;
import com.crashlytics.android.answers.SessionEvent;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.AbstractC17571l;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.common.C17617g;
import io.fabric.sdk.android.services.common.CommonUtils;
import io.fabric.sdk.android.services.network.AbstractC17691c;
import io.fabric.sdk.android.services.p462b.AbstractC17595k;
import io.fabric.sdk.android.services.p462b.RunnableC17598n;
import io.fabric.sdk.android.services.settings.C17698b;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.crashlytics.android.answers.q */
/* loaded from: classes2.dex */
class C4167q implements AbstractC4137am {

    /* renamed from: a */
    static final int f12189a = -1;

    /* renamed from: b */
    final C4138an f12190b;

    /* renamed from: c */
    AbstractC17595k f12191c;

    /* renamed from: k */
    private final AbstractC17568i f12199k;

    /* renamed from: l */
    private final AbstractC17691c f12200l;

    /* renamed from: m */
    private final Context f12201m;

    /* renamed from: n */
    private final C4134aj f12202n;

    /* renamed from: o */
    private final ScheduledExecutorService f12203o;

    /* renamed from: q */
    private final C4170t f12205q;

    /* renamed from: p */
    private final AtomicReference<ScheduledFuture<?>> f12204p = new AtomicReference<>();

    /* renamed from: d */
    C17617g f12192d = new C17617g();

    /* renamed from: e */
    AbstractC4168r f12193e = new C4174x();

    /* renamed from: f */
    boolean f12194f = true;

    /* renamed from: g */
    boolean f12195g = true;

    /* renamed from: h */
    volatile int f12196h = -1;

    /* renamed from: i */
    boolean f12197i = false;

    /* renamed from: j */
    boolean f12198j = false;

    public C4167q(AbstractC17568i iVar, Context context, ScheduledExecutorService scheduledExecutorService, C4134aj ajVar, AbstractC17691c cVar, C4138an anVar, C4170t tVar) {
        this.f12199k = iVar;
        this.f12201m = context;
        this.f12203o = scheduledExecutorService;
        this.f12202n = ajVar;
        this.f12200l = cVar;
        this.f12190b = anVar;
        this.f12205q = tVar;
    }

    @Override // com.crashlytics.android.answers.AbstractC4137am
    /* renamed from: a */
    public void mo56750a(C17698b bVar, String str) {
        this.f12191c = C4158j.m56769a(new C4135ak(this.f12199k, str, bVar.f56172a, this.f12200l, this.f12192d.m17815b(this.f12201m)));
        this.f12202n.m56843a(bVar);
        this.f12197i = bVar.f56177f;
        this.f12198j = bVar.f56178g;
        AbstractC17571l i = C17558d.m18063i();
        StringBuilder sb = new StringBuilder();
        sb.append("Firebase analytics forwarding ");
        String str2 = "enabled";
        sb.append(this.f12197i ? str2 : "disabled");
        i.mo18001a(C4144b.f12116a, sb.toString());
        AbstractC17571l i2 = C17558d.m18063i();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Firebase analytics including purchase events ");
        sb2.append(this.f12198j ? str2 : "disabled");
        i2.mo18001a(C4144b.f12116a, sb2.toString());
        this.f12194f = bVar.f56179h;
        AbstractC17571l i3 = C17558d.m18063i();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Custom event tracking ");
        sb3.append(this.f12194f ? str2 : "disabled");
        i3.mo18001a(C4144b.f12116a, sb3.toString());
        this.f12195g = bVar.f56180i;
        AbstractC17571l i4 = C17558d.m18063i();
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Predefined event tracking ");
        if (!this.f12195g) {
            str2 = "disabled";
        }
        sb4.append(str2);
        i4.mo18001a(C4144b.f12116a, sb4.toString());
        if (bVar.f56182k > 1) {
            C17558d.m18063i().mo18001a(C4144b.f12116a, "Event sampling enabled");
            this.f12193e = new C4132ah(bVar.f56182k);
        }
        this.f12196h = bVar.f56173b;
        m56752a(0L, this.f12196h);
    }

    @Override // com.crashlytics.android.answers.AbstractC4137am
    /* renamed from: a */
    public void mo56751a(SessionEvent.C4123a aVar) {
        SessionEvent a = aVar.m56874a(this.f12190b);
        if (!this.f12194f && SessionEvent.Type.CUSTOM.equals(a.f12009g)) {
            AbstractC17571l i = C17558d.m18063i();
            i.mo18001a(C4144b.f12116a, "Custom events tracking disabled - skipping event: " + a);
        } else if (!this.f12195g && SessionEvent.Type.PREDEFINED.equals(a.f12009g)) {
            AbstractC17571l i2 = C17558d.m18063i();
            i2.mo18001a(C4144b.f12116a, "Predefined events tracking disabled - skipping event: " + a);
        } else if (this.f12193e.mo56728a(a)) {
            AbstractC17571l i3 = C17558d.m18063i();
            i3.mo18001a(C4144b.f12116a, "Skipping filtered event: " + a);
        } else {
            try {
                this.f12202n.m17977a((C4134aj) a);
            } catch (IOException e) {
                AbstractC17571l i4 = C17558d.m18063i();
                i4.mo17992e(C4144b.f12116a, "Failed to write event: " + a, e);
            }
            mo17953d();
            boolean z = SessionEvent.Type.CUSTOM.equals(a.f12009g) || SessionEvent.Type.PREDEFINED.equals(a.f12009g);
            boolean equals = "purchase".equals(a.f12013k);
            if (this.f12197i && z) {
                if (!equals || this.f12198j) {
                    try {
                        this.f12205q.m56745a(a);
                    } catch (Exception e2) {
                        AbstractC17571l i5 = C17558d.m18063i();
                        i5.mo17992e(C4144b.f12116a, "Failed to map event to Firebase: " + a, e2);
                    }
                }
            }
        }
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17594j
    /* renamed from: d */
    public void mo17953d() {
        if (this.f12196h != -1) {
            m56752a(this.f12196h, this.f12196h);
        }
    }

    @Override // com.crashlytics.android.answers.AbstractC4137am
    /* renamed from: a */
    public void mo56753a() {
        if (this.f12191c == null) {
            CommonUtils.m17914a(this.f12201m, "skipping files send because we don't yet know the target endpoint");
            return;
        }
        CommonUtils.m17914a(this.f12201m, "Sending all files");
        List<File> f = this.f12202n.m17969f();
        int i = 0;
        while (f.size() > 0) {
            try {
                CommonUtils.m17914a(this.f12201m, String.format(Locale.US, "attempt to send batch of %d files", Integer.valueOf(f.size())));
                boolean a = this.f12191c.mo17951a(f);
                if (a) {
                    i += f.size();
                    this.f12202n.m17975a(f);
                }
                if (!a) {
                    break;
                }
                f = this.f12202n.m17969f();
            } catch (Exception e) {
                Context context = this.f12201m;
                CommonUtils.m17912a(context, "Failed to send batch of analytics files to server: " + e.getMessage(), e);
            }
        }
        if (i == 0) {
            this.f12202n.m17967h();
        }
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17594j
    /* renamed from: e */
    public void mo17952e() {
        if (this.f12204p.get() != null) {
            CommonUtils.m17914a(this.f12201m, "Cancelling time-based rollover because no events are currently being generated.");
            this.f12204p.get().cancel(false);
            this.f12204p.set(null);
        }
    }

    @Override // com.crashlytics.android.answers.AbstractC4137am
    /* renamed from: b */
    public void mo56749b() {
        this.f12202n.m17968g();
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17594j
    /* renamed from: c */
    public boolean mo17954c() {
        try {
            return this.f12202n.m17971d();
        } catch (IOException e) {
            CommonUtils.m17912a(this.f12201m, "Failed to roll file over.", e);
            return false;
        }
    }

    /* renamed from: a */
    void m56752a(long j, long j2) {
        if (this.f12204p.get() == null) {
            RunnableC17598n nVar = new RunnableC17598n(this.f12201m, this);
            Context context = this.f12201m;
            CommonUtils.m17914a(context, "Scheduling time based file roll over every " + j2 + " seconds");
            try {
                this.f12204p.set(this.f12203o.scheduleAtFixedRate(nVar, j, j2, TimeUnit.SECONDS));
            } catch (RejectedExecutionException e) {
                CommonUtils.m17912a(this.f12201m, "Failed to schedule time based file roll over", e);
            }
        }
    }
}
