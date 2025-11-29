package com.xiaomi.mipush.sdk;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.rtmp.TXLiveConstants;
import com.xiaomi.mipush.sdk.MessageHandleService;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;
import com.xiaomi.push.C16905dr;

/* loaded from: classes3.dex */
public abstract class PushMessageReceiver extends BroadcastReceiver {
    /* renamed from: a */
    public void mo21886a(Context context, MiPushCommandMessage miPushCommandMessage) {
    }

    /* renamed from: a */
    public void mo21885a(Context context, MiPushMessage miPushMessage) {
    }

    /* renamed from: a */
    public void m21884a(Context context, String[] strArr) {
    }

    /* renamed from: b */
    public void mo21883b(Context context, MiPushCommandMessage miPushCommandMessage) {
    }

    /* renamed from: b */
    public void mo21882b(Context context, MiPushMessage miPushMessage) {
    }

    /* renamed from: c */
    public void mo21881c(Context context, MiPushMessage miPushMessage) {
    }

    @Deprecated
    /* renamed from: d */
    public void m21880d(Context context, MiPushMessage miPushMessage) {
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        MessageHandleService.m21914a(context.getApplicationContext(), new MessageHandleService.C16688a(intent, this));
        try {
            int intExtra = intent.getIntExtra("eventMessageType", -1);
            if (intExtra == 2000) {
                C16905dr.m20798a(context.getApplicationContext()).m20795a(context.getPackageName(), intent, TXLiveConstants.PLAY_EVT_RCV_FIRST_I_FRAME, (String) null);
            } else if (intExtra == 6000) {
                C16905dr.m20798a(context.getApplicationContext()).m20795a(context.getPackageName(), intent, 6005, (String) null);
            }
        } catch (Exception e) {
            AbstractC16662c.m22020a(e);
        }
    }
}
