package com.vivo.push.p420c;

import android.content.Context;
import com.vivo.push.p419b.OnPublishReceiveCommand;
import com.vivo.push.sdk.PushMessageCallback;

/* compiled from: OnPublishReceiveTask.java */
/* renamed from: com.vivo.push.c.ae */
/* loaded from: classes2.dex */
final class RunnableC4582ae implements Runnable {

    /* renamed from: a */
    final /* synthetic */ OnPublishReceiveCommand f19094a;

    /* renamed from: b */
    final /* synthetic */ OnPublishReceiveTask f19095b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4582ae(OnPublishReceiveTask adVar, OnPublishReceiveCommand nVar) {
        this.f19095b = adVar;
        this.f19094a = nVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        PushMessageCallback aVar = this.f19095b.f19096a;
        context = this.f19095b.f19297b;
        aVar.m5055a(context, this.f19094a.m5373e(), this.f19094a.m5374d());
    }
}
