package com.xiaomi.mipush.sdk;

import com.xiaomi.mipush.sdk.C6280p;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.t */
/* loaded from: classes2.dex */
public class RunnableC6286t implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C6280p.C6281a.C6282a f23961a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6286t(C6280p.C6281a.C6282a aVar) {
        this.f23961a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ScheduledFuture scheduledFuture;
        ScheduledFuture scheduledFuture2;
        if (this.f23961a.f23949a.size() != 0) {
            this.f23961a.m2739b();
            return;
        }
        scheduledFuture = this.f23961a.f23952d;
        if (scheduledFuture != null) {
            scheduledFuture2 = this.f23961a.f23952d;
            scheduledFuture2.cancel(false);
            this.f23961a.f23952d = null;
        }
    }
}
