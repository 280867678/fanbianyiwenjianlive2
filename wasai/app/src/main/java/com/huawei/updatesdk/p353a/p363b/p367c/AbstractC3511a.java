package com.huawei.updatesdk.p353a.p363b.p367c;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

/* renamed from: com.huawei.updatesdk.a.b.c.a */
/* loaded from: classes.dex */
public abstract class AbstractC3511a extends BroadcastReceiver {
    /* renamed from: a */
    public abstract void mo7399a(Context context, C3512b bVar);

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        mo7399a(context, C3512b.m7666a(intent));
    }
}
