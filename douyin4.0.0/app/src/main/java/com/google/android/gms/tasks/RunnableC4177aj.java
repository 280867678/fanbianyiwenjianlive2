package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.tasks.aj */
/* loaded from: classes.dex */
public final class RunnableC4177aj implements Runnable {

    /* renamed from: a */
    private final /* synthetic */ C4175ai f23656a;

    /* renamed from: b */
    private final /* synthetic */ Callable f23657b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4177aj(C4175ai aiVar, Callable callable) {
        this.f23656a = aiVar;
        this.f23657b = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.f23656a.m18191a((C4175ai) this.f23657b.call());
        } catch (Exception e) {
            this.f23656a.m18192a(e);
        }
    }
}
