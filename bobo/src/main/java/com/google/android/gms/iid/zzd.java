package com.google.android.gms.iid;

import android.content.BroadcastReceiver;
import android.content.Intent;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* access modifiers changed from: package-private */
public final class zzd {
    final Intent intent;
    private final BroadcastReceiver.PendingResult zzieu;
    private boolean zziev = false;
    private final ScheduledFuture<?> zziew;

    zzd(Intent intent2, BroadcastReceiver.PendingResult pendingResult, ScheduledExecutorService scheduledExecutorService) {
        this.intent = intent2;
        this.zzieu = pendingResult;
        this.zziew = scheduledExecutorService.schedule(new zze(this, intent2), 9500, TimeUnit.MILLISECONDS);
    }

    /* access modifiers changed from: package-private */
    public final synchronized void finish() {
        if (!this.zziev) {
            this.zzieu.finish();
            this.zziew.cancel(false);
            this.zziev = true;
        }
    }
}
