package org.xutils.common.task;

/* compiled from: PriorityRunnable.java */
/* loaded from: classes2.dex */
class a implements Runnable {
    long a;
    public final Priority b;
    private final Runnable c;

    public a(Priority priority, Runnable runnable) {
        this.b = priority == null ? Priority.DEFAULT : priority;
        this.c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.run();
    }
}
