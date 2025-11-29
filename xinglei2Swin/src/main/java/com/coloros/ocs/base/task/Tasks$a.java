package com.coloros.ocs.base.task;

import androidx.annotation.GuardedBy;
import androidx.annotation.NonNull;
import com.coloros.ocs.base.task.Tasks.c;

class Tasks$a implements c {
    private final Object a = new Object();
    private TaskImpl<Void> b;
    @GuardedBy("mLock")
    private Exception c;
    private volatile int d;
    @GuardedBy("mLock")
    private volatile int e;
    @GuardedBy("mLock")
    private volatile int f;
    @GuardedBy("mLock")
    private volatile int g;
    @GuardedBy("mLock")
    private volatile boolean h;

    public Tasks$a(int i, TaskImpl<Void> taskImpl) {
        this.d = i;
        this.b = taskImpl;
    }

    public final void onFailure(@NonNull Exception exception) {
        synchronized (this.a) {
            this.f++;
            this.c = exception;
            a();
        }
    }

    public final void onSuccess(Object obj) {
        synchronized (this.a) {
            this.e++;
            a();
        }
    }

    public final void onCanceled() {
        synchronized (this.a) {
            this.g++;
            this.h = true;
            a();
        }
    }

    /* JADX WARNING: inconsistent code. */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @androidx.annotation.GuardedBy("mLock")
    private void a() {
        /*
        r5 = this;
        r0 = r5.a;
        monitor-enter(r0);
        r1 = r5.e;	 Catch:{ all -> 0x0051 }
        r2 = r5.f;	 Catch:{ all -> 0x0051 }
        r1 = r1 + r2;
        r2 = r5.g;	 Catch:{ all -> 0x0051 }
        r1 = r1 + r2;
        r2 = r5.d;	 Catch:{ all -> 0x0051 }
        if (r1 == r2) goto L_0x0011;
    L_0x000f:
        monitor-exit(r0);	 Catch:{ all -> 0x0051 }
        return;
    L_0x0011:
        r1 = r5.c;	 Catch:{ all -> 0x0051 }
        if (r1 == 0) goto L_0x003f;
    L_0x0015:
        r1 = r5.b;	 Catch:{ all -> 0x0051 }
        r2 = r5.f;	 Catch:{ all -> 0x0051 }
        r3 = new java.util.concurrent.ExecutionException;	 Catch:{ all -> 0x0051 }
        r4 = new java.lang.StringBuilder;	 Catch:{ all -> 0x0051 }
        r4.<init>();	 Catch:{ all -> 0x0051 }
        r4.append(r2);	 Catch:{ all -> 0x0051 }
        r2 = " out of ";
        r4.append(r2);	 Catch:{ all -> 0x0051 }
        r2 = r5.d;	 Catch:{ all -> 0x0051 }
        r4.append(r2);	 Catch:{ all -> 0x0051 }
        r2 = " underlying tasks failed";
        r4.append(r2);	 Catch:{ all -> 0x0051 }
        r2 = r4.toString();	 Catch:{ all -> 0x0051 }
        r4 = r5.c;	 Catch:{ all -> 0x0051 }
        r3.<init>(r2, r4);	 Catch:{ all -> 0x0051 }
        r1.setException(r3);	 Catch:{ all -> 0x0051 }
        goto L_0x004f;
    L_0x003f:
        r1 = r5.h;	 Catch:{ all -> 0x0051 }
        if (r1 == 0) goto L_0x0049;
    L_0x0043:
        r1 = r5.b;	 Catch:{ all -> 0x0051 }
        r1.tryCancel();	 Catch:{ all -> 0x0051 }
        goto L_0x004f;
    L_0x0049:
        r1 = r5.b;	 Catch:{ all -> 0x0051 }
        r2 = 0;
        r1.setResult(r2);	 Catch:{ all -> 0x0051 }
    L_0x004f:
        monitor-exit(r0);	 Catch:{ all -> 0x0051 }
        return;
    L_0x0051:
        r1 = move-exception;
        monitor-exit(r0);	 Catch:{ all -> 0x0051 }
        throw r1;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coloros.ocs.base.task.Tasks$a.a():void");
    }
}
