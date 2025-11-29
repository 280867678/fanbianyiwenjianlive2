package com.crashlytics.android.answers;

import com.google.android.exoplayer2.C6240h;
import io.fabric.sdk.android.C17558d;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: com.crashlytics.android.answers.l */
/* loaded from: classes2.dex */
class C4160l {

    /* renamed from: c */
    private static final int f12167c = 5000;

    /* renamed from: d */
    private final ScheduledExecutorService f12170d;

    /* renamed from: e */
    private final List<AbstractC4162a> f12171e = new ArrayList();

    /* renamed from: f */
    private volatile boolean f12172f = true;

    /* renamed from: a */
    final AtomicReference<ScheduledFuture<?>> f12168a = new AtomicReference<>();

    /* renamed from: b */
    boolean f12169b = true;

    /* renamed from: com.crashlytics.android.answers.l$a */
    /* loaded from: classes2.dex */
    public interface AbstractC4162a {
        /* renamed from: a */
        void mo56758a();
    }

    public C4160l(ScheduledExecutorService scheduledExecutorService) {
        this.f12170d = scheduledExecutorService;
    }

    /* renamed from: a */
    public void m56761a(boolean z) {
        this.f12172f = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public void m56759c() {
        for (AbstractC4162a aVar : this.f12171e) {
            aVar.mo56758a();
        }
    }

    /* renamed from: a */
    public void m56763a(AbstractC4162a aVar) {
        this.f12171e.add(aVar);
    }

    /* renamed from: a */
    public void m56764a() {
        this.f12169b = false;
        ScheduledFuture<?> andSet = this.f12168a.getAndSet(null);
        if (andSet != null) {
            andSet.cancel(false);
        }
    }

    /* renamed from: b */
    public void m56760b() {
        if (this.f12172f && !this.f12169b) {
            this.f12169b = true;
            try {
                this.f12168a.compareAndSet(null, this.f12170d.schedule(new Runnable() { // from class: com.crashlytics.android.answers.l.1
                    @Override // java.lang.Runnable
                    public void run() {
                        C4160l.this.f12168a.set(null);
                        C4160l.this.m56759c();
                    }
                }, C6240h.f19327a, TimeUnit.MILLISECONDS));
            } catch (RejectedExecutionException e) {
                C17558d.m18063i().mo18000a(C4144b.f12116a, "Failed to schedule background detector", e);
            }
        }
    }
}
