package com.slzhibo.library.service;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import p067e.slzhibo.library.utils.C6047s;

/* loaded from: classes2.dex */
public class NetworkChangeReceiver extends BroadcastReceiver {

    /* renamed from: a */
    public AbstractC1977a f4652a = null;

    /* renamed from: b */
    public int f4653b = 100;

    /* renamed from: com.slzhibo.library.service.NetworkChangeReceiver$a */
    /* loaded from: classes.dex */
    public interface AbstractC1977a {
        /* renamed from: h */
        void mo18205h(int i);
    }

    /* renamed from: a */
    public void m18387a(AbstractC1977a aVar) {
        if (aVar != null) {
            this.f4652a = aVar;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        int b;
        if (TextUtils.equals(intent.getAction(), "android.net.conn.CONNECTIVITY_CHANGE") && this.f4653b != (b = C6047s.m1134b())) {
            this.f4653b = b;
            AbstractC1977a aVar = this.f4652a;
            if (aVar != null) {
                aVar.mo18205h(b);
            }
        }
    }
}
