package com.google.android.gms.internal;

import java.util.concurrent.Callable;

/* access modifiers changed from: package-private */
public final class zzapy implements Callable<Void> {
    private /* synthetic */ zzapr zzdsu;

    zzapy(zzapr zzapr) {
        this.zzdsu = zzapr;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Void call() throws Exception {
        this.zzdsu.zzdss.zzye();
        return null;
    }
}
