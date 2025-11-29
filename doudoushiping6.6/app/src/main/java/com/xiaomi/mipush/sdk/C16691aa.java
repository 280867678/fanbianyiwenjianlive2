package com.xiaomi.mipush.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;

/* renamed from: com.xiaomi.mipush.sdk.aa */
/* loaded from: classes5.dex */
class C16691aa extends BroadcastReceiver {

    /* renamed from: a */
    final /* synthetic */ NotificationClickedActivity f52474a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16691aa(NotificationClickedActivity notificationClickedActivity) {
        this.f52474a = notificationClickedActivity;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC16662c.m22018b("clicked activity finish by normal.");
        this.f52474a.finish();
    }
}
