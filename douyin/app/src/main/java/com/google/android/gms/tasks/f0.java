package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class f0<TResult> {

    /* renamed from: a  reason: collision with root package name */
    private final Object f6720a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b  reason: collision with root package name */
    private Queue<e0<TResult>> f6721b;
    @GuardedBy("mLock")

    /* renamed from: c  reason: collision with root package name */
    private boolean f6722c;

    public final void a(@NonNull e0<TResult> e0Var) {
        synchronized (this.f6720a) {
            if (this.f6721b == null) {
                this.f6721b = new ArrayDeque();
            }
            this.f6721b.add(e0Var);
        }
    }

    public final void a(@NonNull k<TResult> kVar) {
        e0<TResult> poll;
        synchronized (this.f6720a) {
            if (this.f6721b != null && !this.f6722c) {
                this.f6722c = true;
                while (true) {
                    synchronized (this.f6720a) {
                        poll = this.f6721b.poll();
                        if (poll == null) {
                            this.f6722c = false;
                            return;
                        }
                    }
                    poll.a(kVar);
                }
            }
        }
    }
}
