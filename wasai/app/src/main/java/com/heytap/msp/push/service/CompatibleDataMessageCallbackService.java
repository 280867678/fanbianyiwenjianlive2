package com.heytap.msp.push.service;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.heytap.msp.push.p288a.AbstractC3151b;
import com.heytap.msp.push.p289b.C3153b;
import com.heytap.p283a.C3130a;

/* loaded from: classes.dex */
public class CompatibleDataMessageCallbackService extends Service implements AbstractC3151b {
    @Override // com.heytap.msp.push.p288a.AbstractC3151b
    /* renamed from: a */
    public void mo9570a(Context context, C3153b bVar) {
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        C3130a.m9627a(getApplicationContext(), intent, this);
        return 2;
    }
}
