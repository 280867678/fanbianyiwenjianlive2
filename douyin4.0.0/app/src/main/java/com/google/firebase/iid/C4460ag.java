package com.google.firebase.iid;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.firebase.iid.ag */
/* loaded from: classes2.dex */
final class C4460ag {

    /* renamed from: a */
    final Intent f25176a;

    /* renamed from: b */
    private final BroadcastReceiver.PendingResult f25177b;

    /* renamed from: c */
    private boolean f25178c = false;

    /* renamed from: d */
    private final ScheduledFuture<?> f25179d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4460ag(final Intent intent, BroadcastReceiver.PendingResult pendingResult, ScheduledExecutorService scheduledExecutorService) {
        this.f25176a = intent;
        this.f25177b = pendingResult;
        this.f25179d = scheduledExecutorService.schedule(new Runnable(this, intent) { // from class: com.google.firebase.iid.af

            /* renamed from: a */
            private final C4460ag f25174a;

            /* renamed from: b */
            private final Intent f25175b;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25174a = this;
                this.f25175b = intent;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C4460ag agVar = this.f25174a;
                String action = this.f25175b.getAction();
                StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 61);
                sb.append("Service took too long to process intent: ");
                sb.append(action);
                sb.append(" App may get closed.");
                Log.w("EnhancedIntentService", sb.toString());
                agVar.m16593a();
            }
        }, 9000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m16593a() {
        if (!this.f25178c) {
            this.f25177b.finish();
            this.f25179d.cancel(false);
            this.f25178c = true;
        }
    }
}
