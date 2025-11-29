package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.tasks.aj */
/* loaded from: classes.dex */
public final class RunnableC3814aj implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C3812ai f21630a;

    /* renamed from: b */
    private final /* synthetic */ Callable f21631b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC3814aj(C3812ai aiVar, Callable callable) {
        this.f21630a = aiVar;
        this.f21631b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f21630a.m15606a((C3812ai) this.f21631b.call());
        } catch (Exception e) {
            this.f21630a.m15607a(e);
        }
    }
}
