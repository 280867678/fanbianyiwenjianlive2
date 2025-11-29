package com.google.android.gms.internal;

import java.util.concurrent.Callable;

/* access modifiers changed from: package-private */
public final class zzaqv implements Callable<String> {
    private /* synthetic */ zzaqu zzdvf;

    zzaqv(zzaqu zzaqu) {
        this.zzdvf = zzaqu;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final /* synthetic */ String call() throws Exception {
        return this.zzdvf.zzym();
    }
}
