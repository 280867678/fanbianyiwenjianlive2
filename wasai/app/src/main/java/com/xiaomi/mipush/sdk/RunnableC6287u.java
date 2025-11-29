package com.xiaomi.mipush.sdk;

import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* renamed from: com.xiaomi.mipush.sdk.u */
/* loaded from: classes2.dex */
class RunnableC6287u implements Runnable {

    /* renamed from: a */
    final /* synthetic */ NotificationClickedActivity f23962a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6287u(NotificationClickedActivity notificationClickedActivity) {
        this.f23962a = notificationClickedActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC6188c.m3173a("clicked activity finish by timeout.");
        this.f23962a.finish();
    }
}
