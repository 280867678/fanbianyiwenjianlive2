package org.xutils.common.task;

/* renamed from: org.xutils.common.task.a */
/* loaded from: classes.dex */
class RunnableC21574a implements Runnable {

    /* renamed from: a */
    long f66826a;

    /* renamed from: b */
    public final Priority f66827b;

    /* renamed from: c */
    private final Runnable f66828c;

    public RunnableC21574a(Priority priority, Runnable runnable) {
        this.f66827b = priority == null ? Priority.DEFAULT : priority;
        this.f66828c = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f66828c.run();
    }
}
