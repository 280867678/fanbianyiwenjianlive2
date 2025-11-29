package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;
import javax.annotation.concurrent.GuardedBy;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.tasks.af */
/* loaded from: classes.dex */
public final class C4172af<TResult> {

    /* renamed from: a */
    private final Object f23645a = new Object();
    @GuardedBy("mLock")

    /* renamed from: b */
    private Queue<AbstractC4171ae<TResult>> f23646b;
    @GuardedBy("mLock")

    /* renamed from: c */
    private boolean f23647c;

    /* renamed from: a */
    public final void m18194a(@NonNull AbstractC4171ae<TResult> aeVar) {
        synchronized (this.f23645a) {
            if (this.f23646b == null) {
                this.f23646b = new ArrayDeque();
            }
            this.f23646b.add(aeVar);
        }
    }

    /* renamed from: a */
    public final void m18193a(@NonNull AbstractC4189k<TResult> kVar) {
        AbstractC4171ae<TResult> poll;
        synchronized (this.f23645a) {
            if (this.f23646b != null && !this.f23647c) {
                this.f23647c = true;
                while (true) {
                    synchronized (this.f23645a) {
                        poll = this.f23646b.poll();
                        if (poll == null) {
                            this.f23647c = false;
                            return;
                        }
                    }
                    poll.mo18113a(kVar);
                }
            }
        }
    }
}
