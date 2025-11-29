package com.coloros.ocs.base.task;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* renamed from: com.coloros.ocs.base.task.q */
/* loaded from: classes7.dex */
public final class C1646q<TResult> {

    /* renamed from: a */
    private Object f1053a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b */
    private Queue<AbstractC1631b<TResult>> f1054b;
    @GuardedBy("mLock")

    /* renamed from: c */
    private boolean f1055c;

    /* renamed from: a */
    public final void m1675a(@NonNull AbstractC1631b<TResult> bVar) {
        synchronized (this.f1053a) {
            if (this.f1054b == null) {
                this.f1054b = new ArrayDeque();
            }
            this.f1054b.add(bVar);
        }
    }

    /* renamed from: a */
    public final void m1676a(@NonNull Task<TResult> task) {
        AbstractC1631b<TResult> poll;
        synchronized (this.f1053a) {
            if (this.f1054b != null && !this.f1055c) {
                this.f1055c = true;
                while (true) {
                    synchronized (this.f1053a) {
                        poll = this.f1054b.poll();
                        if (poll == null) {
                            this.f1055c = false;
                            return;
                        }
                    }
                    poll.mo1677a(task);
                }
            }
        }
    }
}
