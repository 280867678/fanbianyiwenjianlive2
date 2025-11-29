package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class j0 implements Runnable {
    private final /* synthetic */ i0 o0;
    private final /* synthetic */ Callable p0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j0(i0 i0Var, Callable callable) {
        this.o0 = i0Var;
        this.p0 = callable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.o0.a((i0) this.p0.call());
        } catch (Exception e) {
            this.o0.a(e);
        }
    }
}
