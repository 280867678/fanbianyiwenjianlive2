package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.xiaomi.push.C17095q;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.r */
/* loaded from: classes3.dex */
public class HandlerC17098r extends Handler {

    /* renamed from: a */
    final /* synthetic */ C17095q f54460a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC17098r(C17095q qVar, Looper looper) {
        super(looper);
        this.f54460a = qVar;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        C17095q.AbstractC17097b bVar = (C17095q.AbstractC17097b) message.obj;
        if (message.what == 0) {
            bVar.m19586a();
        } else if (message.what == 1) {
            bVar.mo19433c();
        }
        super.handleMessage(message);
    }
}
