package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.g;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class l1 implements Runnable {
    private final /* synthetic */ g.a o0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public l1(g.a aVar) {
        this.o0 = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.o0.o();
    }
}
