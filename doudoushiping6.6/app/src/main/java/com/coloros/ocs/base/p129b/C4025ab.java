package com.coloros.ocs.base.p129b;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: com.coloros.ocs.base.b.ab */
/* loaded from: classes2.dex */
public final class C4025ab<TResult> {

    /* renamed from: a */
    private Object f11738a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b */
    private Queue<AbstractC4042m<TResult>> f11739b;
    @GuardedBy("mLock")

    /* renamed from: c */
    private boolean f11740c;

    /* renamed from: a */
    public final void m57119a(@NonNull AbstractC4042m<TResult> mVar) {
        synchronized (this.f11738a) {
            if (this.f11739b == null) {
                this.f11739b = new ArrayDeque();
            }
            this.f11739b.add(mVar);
        }
    }

    /* renamed from: a */
    public final void m57120a(@NonNull AbstractC4032g<TResult> gVar) {
        AbstractC4042m<TResult> poll;
        synchronized (this.f11738a) {
            if (this.f11739b != null && !this.f11740c) {
                this.f11740c = true;
                while (true) {
                    synchronized (this.f11738a) {
                        poll = this.f11739b.poll();
                        if (poll == null) {
                            this.f11740c = false;
                            return;
                        }
                    }
                    poll.mo57055a(gVar);
                }
            }
        }
    }
}
