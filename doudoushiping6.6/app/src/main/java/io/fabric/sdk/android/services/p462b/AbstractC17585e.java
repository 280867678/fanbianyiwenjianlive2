package io.fabric.sdk.android.services.p462b;

import android.content.Context;
import io.fabric.sdk.android.services.common.CommonUtils;
import java.util.concurrent.ScheduledExecutorService;

/* renamed from: io.fabric.sdk.android.services.b.e */
/* loaded from: classes.dex */
public abstract class AbstractC17585e<T> implements AbstractC17592h {

    /* renamed from: a */
    protected final Context f55819a;

    /* renamed from: b */
    protected final ScheduledExecutorService f55820b;

    /* renamed from: c */
    protected AbstractC17593i<T> f55821c;

    /* renamed from: b */
    protected abstract AbstractC17593i<T> m17961b();

    public AbstractC17585e(Context context, AbstractC17593i<T> iVar, AbstractC17582d dVar, ScheduledExecutorService scheduledExecutorService) {
        this.f55819a = context.getApplicationContext();
        this.f55820b = scheduledExecutorService;
        this.f55821c = iVar;
        dVar.m17978a((AbstractC17592h) this);
    }

    /* renamed from: a */
    public void m17963a(final T t, final boolean z) {
        m17960b(new Runnable() { // from class: io.fabric.sdk.android.services.b.e.1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC17585e.this.f55821c.mo17958a(t);
                    if (z) {
                        AbstractC17585e.this.f55821c.mo17954c();
                    }
                } catch (Exception e) {
                    CommonUtils.m17912a(AbstractC17585e.this.f55819a, "Failed to record event.", e);
                }
            }
        });
    }

    /* renamed from: a */
    public void m17964a(final T t) {
        m17962a(new Runnable() { // from class: io.fabric.sdk.android.services.b.e.2
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC17585e.this.f55821c.mo17958a(t);
                } catch (Exception e) {
                    CommonUtils.m17912a(AbstractC17585e.this.f55819a, "Crashlytics failed to record event", e);
                }
            }
        });
    }

    @Override // io.fabric.sdk.android.services.p462b.AbstractC17592h
    /* renamed from: a */
    public void mo17956a(String str) {
        m17960b(new Runnable() { // from class: io.fabric.sdk.android.services.b.e.3
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC17585e.this.f55821c.mo17959a();
                } catch (Exception e) {
                    CommonUtils.m17912a(AbstractC17585e.this.f55819a, "Failed to send events files.", e);
                }
            }
        });
    }

    /* renamed from: a */
    public void m17965a() {
        m17960b(new Runnable() { // from class: io.fabric.sdk.android.services.b.e.4
            @Override // java.lang.Runnable
            public void run() {
                try {
                    AbstractC17593i<T> iVar = AbstractC17585e.this.f55821c;
                    AbstractC17585e.this.f55821c = AbstractC17585e.this.m17961b();
                    iVar.mo17957b();
                } catch (Exception e) {
                    CommonUtils.m17912a(AbstractC17585e.this.f55819a, "Failed to disable events.", e);
                }
            }
        });
    }

    /* renamed from: a */
    protected void m17962a(Runnable runnable) {
        try {
            this.f55820b.submit(runnable).get();
        } catch (Exception e) {
            CommonUtils.m17912a(this.f55819a, "Failed to run events task", e);
        }
    }

    /* renamed from: b */
    protected void m17960b(Runnable runnable) {
        try {
            this.f55820b.submit(runnable);
        } catch (Exception e) {
            CommonUtils.m17912a(this.f55819a, "Failed to submit events task", e);
        }
    }
}
