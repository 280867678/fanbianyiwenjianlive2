package com.xiaomi.mipush.sdk;

import com.xiaomi.mipush.sdk.C16761s;
import java.util.concurrent.ScheduledFuture;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.y */
/* loaded from: classes3.dex */
public class RunnableC16772y implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C16761s.C16762a.C16763a f52698a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16772y(C16761s.C16762a.C16763a aVar) {
        this.f52698a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ScheduledFuture scheduledFuture;
        ScheduledFuture scheduledFuture2;
        if (this.f52698a.f52662a.size() != 0) {
            this.f52698a.m21515b();
            return;
        }
        scheduledFuture = this.f52698a.f52665d;
        if (scheduledFuture != null) {
            scheduledFuture2 = this.f52698a.f52665d;
            scheduledFuture2.cancel(false);
            this.f52698a.f52665d = null;
        }
    }
}
