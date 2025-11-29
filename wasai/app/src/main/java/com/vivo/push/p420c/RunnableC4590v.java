package com.vivo.push.p420c;

import android.content.Context;
import com.vivo.push.p419b.OnLogReceiveCommand;
import com.vivo.push.sdk.PushMessageCallback;

/* compiled from: OnLogReceiveTask.java */
/* renamed from: com.vivo.push.c.v */
/* loaded from: classes2.dex */
final class RunnableC4590v implements Runnable {

    /* renamed from: a */
    final /* synthetic */ OnLogReceiveCommand f19124a;

    /* renamed from: b */
    final /* synthetic */ OnLogReceiveTask f19125b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4590v(OnLogReceiveTask uVar, OnLogReceiveCommand jVar) {
        this.f19125b = uVar;
        this.f19124a = jVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        PushMessageCallback aVar = this.f19125b.f19096a;
        context = this.f19125b.f19297b;
        aVar.m5049a(context, this.f19124a.m5387a(), this.f19124a.m5382l_(), this.f19124a.m5383c());
    }
}
