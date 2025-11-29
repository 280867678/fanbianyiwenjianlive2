package org.eclipse.jetty.p561io;

import java.io.IOException;
import org.eclipse.jetty.util.p574c.AbstractC20904e;
import org.eclipse.jetty.util.p574c.C20902d;

/* renamed from: org.eclipse.jetty.io.c */
/* loaded from: classes.dex */
public abstract class AbstractC20590c implements AbstractC20603m {

    /* renamed from: a */
    private static final AbstractC20904e f63965a = C20902d.m3444a(AbstractC20590c.class);

    /* renamed from: b */
    private final long f63966b;

    /* renamed from: j */
    protected final AbstractC20604n f63967j;

    public AbstractC20590c(AbstractC20604n nVar) {
        this.f63967j = nVar;
        this.f63966b = System.currentTimeMillis();
    }

    public AbstractC20590c(AbstractC20604n nVar, long j) {
        this.f63967j = nVar;
        this.f63966b = j;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: p */
    public long mo4523p() {
        return this.f63966b;
    }

    /* renamed from: q */
    public AbstractC20604n m5474q() {
        return this.f63967j;
    }

    @Override // org.eclipse.jetty.p561io.AbstractC20603m
    /* renamed from: a */
    public void mo4539a(long j) {
        try {
            f63965a.mo3394c("onIdleExpired {}ms {} {}", Long.valueOf(j), this, this.f63967j);
            if (!this.f63967j.mo5389i() && !this.f63967j.mo5390f()) {
                this.f63967j.mo4646c();
            }
            this.f63967j.mo4644j();
        } catch (IOException e) {
            f63965a.mo3390d(e);
            try {
                this.f63967j.mo4644j();
            } catch (IOException e2) {
                f63965a.mo3390d(e2);
            }
        }
    }

    public String toString() {
        return String.format("%s@%x", getClass().getSimpleName(), Integer.valueOf(hashCode()));
    }
}
