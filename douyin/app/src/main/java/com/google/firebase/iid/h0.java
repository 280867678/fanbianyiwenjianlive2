package com.google.firebase.iid;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
final class h0 {

    /* renamed from: a  reason: collision with root package name */
    final Intent f7116a;

    /* renamed from: b  reason: collision with root package name */
    private final BroadcastReceiver.PendingResult f7117b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f7118c = false;

    /* renamed from: d  reason: collision with root package name */
    private final ScheduledFuture<?> f7119d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public h0(final Intent intent, BroadcastReceiver.PendingResult pendingResult, ScheduledExecutorService scheduledExecutorService) {
        this.f7116a = intent;
        this.f7117b = pendingResult;
        this.f7119d = scheduledExecutorService.schedule(new Runnable(this, intent) { // from class: com.google.firebase.iid.g0
            private final h0 o0;
            private final Intent p0;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.o0 = this;
                this.p0 = intent;
            }

            @Override // java.lang.Runnable
            public final void run() {
                h0 h0Var = this.o0;
                String action = this.p0.getAction();
                StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 61);
                sb.append("Service took too long to process intent: ");
                sb.append(action);
                sb.append(" App may get closed.");
                Log.w("EnhancedIntentService", sb.toString());
                h0Var.a();
            }
        }, 9000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final synchronized void a() {
        if (!this.f7118c) {
            this.f7117b.finish();
            this.f7119d.cancel(false);
            this.f7118c = true;
        }
    }
}
