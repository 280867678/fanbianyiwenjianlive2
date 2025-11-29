package com.google.android.gms.analytics;

import android.content.BroadcastReceiver;

final class zzc implements Runnable {
    private /* synthetic */ BroadcastReceiver.PendingResult zzdop;

    zzc(CampaignTrackingReceiver campaignTrackingReceiver, BroadcastReceiver.PendingResult pendingResult) {
        this.zzdop = pendingResult;
    }

    public final void run() {
        BroadcastReceiver.PendingResult pendingResult = this.zzdop;
        if (pendingResult != null) {
            pendingResult.finish();
        }
    }
}
