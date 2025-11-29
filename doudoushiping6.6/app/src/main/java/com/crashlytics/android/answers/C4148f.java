package com.crashlytics.android.answers;

import android.content.Context;
import com.crashlytics.android.answers.SessionEvent;
import io.fabric.sdk.android.AbstractC17568i;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.network.AbstractC17691c;
import io.fabric.sdk.android.services.p462b.AbstractC17592h;
import io.fabric.sdk.android.services.settings.C17698b;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: com.crashlytics.android.answers.f */
/* loaded from: classes2.dex */
class C4148f implements AbstractC17592h {

    /* renamed from: a */
    final ScheduledExecutorService f12129a;

    /* renamed from: b */
    AbstractC4137am f12130b = new C4166p();

    /* renamed from: c */
    private final AbstractC17568i f12131c;

    /* renamed from: d */
    private final Context f12132d;

    /* renamed from: e */
    private final C4155g f12133e;

    /* renamed from: f */
    private final C4140ap f12134f;

    /* renamed from: g */
    private final AbstractC17691c f12135g;

    /* renamed from: h */
    private final C4170t f12136h;

    public C4148f(AbstractC17568i iVar, Context context, C4155g gVar, C4140ap apVar, AbstractC17691c cVar, ScheduledExecutorService scheduledExecutorService, C4170t tVar) {
        this.f12131c = iVar;
        this.f12132d = context;
        this.f12133e = gVar;
        this.f12134f = apVar;
        this.f12135g = cVar;
        this.f12129a = scheduledExecutorService;
        this.f12136h = tVar;
    }

    /* renamed from: a */
    public void m56788a(SessionEvent.C4123a aVar) {
        m56787a(aVar, false, false);
    }

    /* renamed from: b */
    public void m56782b(SessionEvent.C4123a aVar) {
        m56787a(aVar, false, true);
    }

    /* renamed from: c */
    public void m56778c(SessionEvent.C4123a aVar) {
        m56787a(aVar, true, false);
    }

    /* renamed from: a */
    public void m56785a(final C17698b bVar, final String str) {
        m56780b(new Runnable() { // from class: com.crashlytics.android.answers.f.1
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C4148f.this.f12130b.mo56750a(bVar, str);
                } catch (Exception e) {
                    C17558d.m18063i().mo17992e(C4144b.f12116a, "Failed to set analytics settings data", e);
                }
            }
        });
    }

    /* renamed from: a */
    public void m56789a() {
        m56780b(new Runnable() { // from class: com.crashlytics.android.answers.f.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC4137am amVar = C4148f.this.f12130b;
                    C4148f.this.f12130b = new C4166p();
                    amVar.mo56749b();
                } catch (Exception e) {
                    C17558d.m18063i().mo17992e(C4144b.f12116a, "Failed to disable events", e);
                }
            }
        });
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17592h
    /* renamed from: a */
    public void mo17956a(String str) {
        m56780b(new Runnable() { // from class: com.crashlytics.android.answers.f.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C4148f.this.f12130b.mo56753a();
                } catch (Exception e) {
                    C17558d.m18063i().mo17992e(C4144b.f12116a, "Failed to send events files", e);
                }
            }
        });
    }

    /* renamed from: b */
    public void m56783b() {
        m56780b(new Runnable() { // from class: com.crashlytics.android.answers.f.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C4138an a = C4148f.this.f12134f.m56829a();
                    C4134aj a2 = C4148f.this.f12133e.m56773a();
                    a2.m17978a((AbstractC17592h) C4148f.this);
                    C4148f.this.f12130b = new C4167q(C4148f.this.f12131c, C4148f.this.f12132d, C4148f.this.f12129a, a2, C4148f.this.f12135g, a, C4148f.this.f12136h);
                } catch (Exception e) {
                    C17558d.m18063i().mo17992e(C4144b.f12116a, "Failed to enable events", e);
                }
            }
        });
    }

    /* renamed from: c */
    public void m56779c() {
        m56780b(new Runnable() { // from class: com.crashlytics.android.answers.f.5
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C4148f.this.f12130b.mo17954c();
                } catch (Exception e) {
                    C17558d.m18063i().mo17992e(C4144b.f12116a, "Failed to flush events", e);
                }
            }
        });
    }

    /* renamed from: a */
    void m56787a(final SessionEvent.C4123a aVar, boolean z, final boolean z2) {
        Runnable runnable = new Runnable() { // from class: com.crashlytics.android.answers.f.6
            @Override // java.lang.Runnable
            public void run() {
                try {
                    C4148f.this.f12130b.mo56751a(aVar);
                    if (z2) {
                        C4148f.this.f12130b.mo17954c();
                    }
                } catch (Exception e) {
                    C17558d.m18063i().mo17992e(C4144b.f12116a, "Failed to process event", e);
                }
            }
        };
        if (z) {
            m56784a(runnable);
        } else {
            m56780b(runnable);
        }
    }

    /* renamed from: a */
    private void m56784a(Runnable runnable) {
        try {
            this.f12129a.submit(runnable).get();
        } catch (Exception e) {
            C17558d.m18063i().mo17992e(C4144b.f12116a, "Failed to run events task", e);
        }
    }

    /* renamed from: b */
    private void m56780b(Runnable runnable) {
        try {
            this.f12129a.submit(runnable);
        } catch (Exception e) {
            C17558d.m18063i().mo17992e(C4144b.f12116a, "Failed to submit events task", e);
        }
    }
}
