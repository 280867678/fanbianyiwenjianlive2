package com.google.android.datatransport.runtime.scheduling.jobscheduling;

/* loaded from: classes.dex */
public final /* synthetic */ class WorkInitializer$$Lambda$1 implements Runnable {

    /* renamed from: a */
    public final WorkInitializer f13615a;

    public WorkInitializer$$Lambda$1(WorkInitializer workInitializer) {
        this.f13615a = workInitializer;
    }

    /* renamed from: a */
    public static Runnable m30935a(WorkInitializer workInitializer) {
        return new WorkInitializer$$Lambda$1(workInitializer);
    }

    @Override // java.lang.Runnable
    public void run() {
        r0.f13614d.mo30830a(WorkInitializer$$Lambda$2.m30934a(this.f13615a));
    }
}
