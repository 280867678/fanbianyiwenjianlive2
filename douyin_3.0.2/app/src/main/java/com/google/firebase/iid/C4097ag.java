package com.google.firebase.iid;

import android.content.BroadcastReceiver;
import android.content.Intent;
import android.util.Log;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.firebase.iid.ag */
/* loaded from: classes.dex */
final class C4097ag {

    /* renamed from: a */
    final Intent f23150a;

    /* renamed from: b */
    private final BroadcastReceiver.PendingResult f23151b;

    /* renamed from: c */
    private boolean f23152c = false;

    /* renamed from: d */
    private final ScheduledFuture<?> f23153d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C4097ag(final Intent intent, BroadcastReceiver.PendingResult pendingResult, ScheduledExecutorService scheduledExecutorService) {
        this.f23150a = intent;
        this.f23151b = pendingResult;
        this.f23153d = scheduledExecutorService.schedule(new Runnable(this, intent) { // from class: com.google.firebase.iid.af

            /* renamed from: a */
            private final C4097ag f23148a;

            /* renamed from: b */
            private final Intent f23149b;

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23148a = this;
                this.f23149b = intent;
            }

            @Override // java.lang.Runnable
            public final void run() {
                C4097ag agVar = this.f23148a;
                String action = this.f23149b.getAction();
                StringBuilder sb = new StringBuilder(String.valueOf(action).length() + 61);
                sb.append("Service took too long to process intent: ");
                sb.append(action);
                sb.append(" App may get closed.");
                Log.w("EnhancedIntentService", sb.toString());
                agVar.m14008a();
            }
        }, 9000L, TimeUnit.MILLISECONDS);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public final synchronized void m14008a() {
        if (!this.f23152c) {
            this.f23151b.finish();
            this.f23153d.cancel(false);
            this.f23152c = true;
        }
    }
}
