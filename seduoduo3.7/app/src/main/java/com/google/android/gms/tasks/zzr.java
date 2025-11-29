package com.google.android.gms.tasks;

import androidx.annotation.NonNull;
import java.util.ArrayDeque;
import java.util.Queue;

/* loaded from: classes.dex */
public final class zzr<TResult> {

    /* renamed from: a */
    public final Object f22097a = new Object();

    /* renamed from: b */
    public Queue<zzq<TResult>> f22098b;

    /* renamed from: c */
    public boolean f22099c;

    /* renamed from: a */
    public final void m21855a(@NonNull zzq<TResult> zzqVar) {
        synchronized (this.f22097a) {
            if (this.f22098b == null) {
                this.f22098b = new ArrayDeque();
            }
            this.f22098b.add(zzqVar);
        }
    }

    /* renamed from: a */
    public final void m21856a(@NonNull Task<TResult> task) {
        zzq<TResult> poll;
        synchronized (this.f22097a) {
            if (this.f22098b != null && !this.f22099c) {
                this.f22099c = true;
                while (true) {
                    synchronized (this.f22097a) {
                        poll = this.f22098b.poll();
                        if (poll == null) {
                            this.f22099c = false;
                            return;
                        }
                    }
                    poll.mo21857a(task);
                }
            }
        }
    }
}
