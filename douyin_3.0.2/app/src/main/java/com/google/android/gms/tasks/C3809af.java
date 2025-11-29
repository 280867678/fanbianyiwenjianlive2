package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.tasks.af */
/* loaded from: classes.dex */
public final class C3809af<TResult> {

    /* renamed from: a */
    private final Object f21619a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b */
    private Queue<AbstractC3808ae<TResult>> f21620b;
    @GuardedBy("mLock")

    /* renamed from: c */
    private boolean f21621c;

    /* renamed from: a */
    public final void m15609a(@NonNull AbstractC3808ae<TResult> aeVar) {
        synchronized (this.f21619a) {
            if (this.f21620b == null) {
                this.f21620b = new ArrayDeque();
            }
            this.f21620b.add(aeVar);
        }
    }

    /* renamed from: a */
    public final void m15608a(@NonNull AbstractC3826k<TResult> kVar) {
        AbstractC3808ae<TResult> poll;
        synchronized (this.f21619a) {
            if (this.f21620b != null && !this.f21621c) {
                this.f21621c = true;
                while (true) {
                    synchronized (this.f21619a) {
                        poll = this.f21620b.poll();
                        if (poll == null) {
                            this.f21621c = false;
                            return;
                        }
                    }
                    poll.mo15528a(kVar);
                }
            }
        }
    }
}
