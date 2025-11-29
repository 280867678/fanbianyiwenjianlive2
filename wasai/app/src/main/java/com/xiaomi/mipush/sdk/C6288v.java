package com.xiaomi.mipush.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* renamed from: com.xiaomi.mipush.sdk.v */
/* loaded from: classes2.dex */
class C6288v extends BroadcastReceiver {

    /* renamed from: a */
    final /* synthetic */ NotificationClickedActivity f23963a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6288v(NotificationClickedActivity notificationClickedActivity) {
        this.f23963a = notificationClickedActivity;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        AbstractC6188c.m3168b("clicked activity finish by normal.");
        this.f23963a.finish();
    }
}
