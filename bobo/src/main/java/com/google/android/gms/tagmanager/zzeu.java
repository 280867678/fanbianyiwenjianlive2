package com.google.android.gms.tagmanager;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* access modifiers changed from: package-private */
public final class zzeu implements zzex {
    zzeu(zzet zzet) {
    }

    @Override // com.google.android.gms.tagmanager.zzex
    public final ScheduledExecutorService zzbfs() {
        return Executors.newSingleThreadScheduledExecutor();
    }
}
