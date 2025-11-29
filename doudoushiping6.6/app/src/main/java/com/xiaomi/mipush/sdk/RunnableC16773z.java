package com.xiaomi.mipush.sdk;

import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;

/* renamed from: com.xiaomi.mipush.sdk.z */
/* loaded from: classes5.dex */
class RunnableC16773z implements Runnable {

    /* renamed from: a */
    final /* synthetic */ NotificationClickedActivity f52699a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16773z(NotificationClickedActivity notificationClickedActivity) {
        this.f52699a = notificationClickedActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        AbstractC16662c.m22023a("clicked activity finish by timeout.");
        this.f52699a.finish();
    }
}
