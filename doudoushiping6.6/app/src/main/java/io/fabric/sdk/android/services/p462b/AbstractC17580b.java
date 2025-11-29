package io.fabric.sdk.android.services.p462b;

import android.content.Context;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* renamed from: io.fabric.sdk.android.services.b.b */
/* loaded from: classes.dex */
public abstract class AbstractC17580b<T> implements AbstractC17593i<T> {

    /* renamed from: a */
    static final int f55799a = -1;

    /* renamed from: b */
    protected final Context f55800b;

    /* renamed from: c */
    protected final AbstractC17582d<T> f55801c;

    /* renamed from: d */
    final ScheduledExecutorService f55802d;

    /* renamed from: f */
    volatile int f55804f = -1;

    /* renamed from: e */
    final AtomicReference<ScheduledFuture<?>> f55803e = new AtomicReference<>();

    public AbstractC17580b(Context context, ScheduledExecutorService scheduledExecutorService, AbstractC17582d<T> dVar) {
        this.f55800b = context;
        this.f55802d = scheduledExecutorService;
        this.f55801c = dVar;
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17594j
    /* renamed from: d */
    public void mo17953d() {
        if (this.f55804f != -1) {
            m17984a(this.f55804f, this.f55804f);
        }
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17590f
    /* renamed from: a */
    public void mo17959a() {
        m17982h();
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17594j
    /* renamed from: e */
    public void mo17952e() {
        if (this.f55803e.get() != null) {
            CommonUtils.m17914a(this.f55800b, "Cancelling time-based rollover because no events are currently being generated.");
            this.f55803e.get().cancel(false);
            this.f55803e.set(null);
        }
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17590f
    /* renamed from: b */
    public void mo17957b() {
        this.f55801c.m17968g();
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17590f
    /* renamed from: a */
    public void mo17958a(T t) {
        CommonUtils.m17914a(this.f55800b, t.toString());
        try {
            this.f55801c.m17977a((AbstractC17582d<T>) t);
        } catch (IOException e) {
            CommonUtils.m17912a(this.f55800b, "Failed to write event.", e);
        }
        mo17953d();
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17594j
    /* renamed from: c */
    public boolean mo17954c() {
        try {
            return this.f55801c.m17971d();
        } catch (IOException e) {
            CommonUtils.m17912a(this.f55800b, "Failed to roll file over.", e);
            return false;
        }
    }

    /* renamed from: a */
    protected void m17985a(int i) {
        this.f55804f = i;
        m17984a(0L, this.f55804f);
    }

    /* renamed from: g */
    public int m17983g() {
        return this.f55804f;
    }

    /* renamed from: a */
    void m17984a(long j, long j2) {
        if (this.f55803e.get() == null) {
            RunnableC17598n nVar = new RunnableC17598n(this.f55800b, this);
            Context context = this.f55800b;
            CommonUtils.m17914a(context, "Scheduling time based file roll over every " + j2 + " seconds");
            try {
                this.f55803e.set(this.f55802d.scheduleAtFixedRate(nVar, j, j2, TimeUnit.SECONDS));
            } catch (RejectedExecutionException e) {
                CommonUtils.m17912a(this.f55800b, "Failed to schedule time based file roll over", e);
            }
        }
    }

    /* renamed from: h */
    void m17982h() {
        AbstractC17595k f = mo17955f();
        if (f == null) {
            CommonUtils.m17914a(this.f55800b, "skipping files send because we don't yet know the target endpoint");
            return;
        }
        CommonUtils.m17914a(this.f55800b, "Sending all files");
        List<File> f2 = this.f55801c.m17969f();
        int i = 0;
        while (f2.size() > 0) {
            try {
                CommonUtils.m17914a(this.f55800b, String.format(Locale.US, "attempt to send batch of %d files", Integer.valueOf(f2.size())));
                boolean a = f.mo17951a(f2);
                if (a) {
                    i += f2.size();
                    this.f55801c.m17975a(f2);
                }
                if (!a) {
                    break;
                }
                f2 = this.f55801c.m17969f();
            } catch (Exception e) {
                Context context = this.f55800b;
                CommonUtils.m17912a(context, "Failed to send batch of analytics files to server: " + e.getMessage(), e);
            }
        }
        if (i == 0) {
            this.f55801c.m17967h();
        }
    }
}
