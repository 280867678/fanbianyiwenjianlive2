package com.coloros.ocs.base.task;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes6.dex */
public final class q<TResult> {
    private Object a = new Object();
    @GuardedBy("mLock")
    private Queue<b<TResult>> b;
    @GuardedBy("mLock")
    private boolean c;

    public final void a(@NonNull b<TResult> bVar) {
        synchronized (this.a) {
            if (this.b == null) {
                this.b = new ArrayDeque();
            }
            this.b.add(bVar);
        }
    }

    public final void a(@NonNull Task<TResult> task) {
        b<TResult> poll;
        synchronized (this.a) {
            if (this.b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        poll = this.b.poll();
                        if (poll == null) {
                            this.c = false;
                            return;
                        }
                    }
                    poll.a(task);
                }
            }
        }
    }
}
