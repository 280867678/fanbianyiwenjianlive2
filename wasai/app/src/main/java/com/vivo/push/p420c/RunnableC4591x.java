package com.vivo.push.p420c;

import android.content.Context;
import com.vivo.push.p423f.UnvarnishedMessage;
import com.vivo.push.sdk.PushMessageCallback;

/* compiled from: OnMessageReceiveTask.java */
/* renamed from: com.vivo.push.c.x */
/* loaded from: classes2.dex */
final class RunnableC4591x implements Runnable {

    /* renamed from: a */
    final /* synthetic */ UnvarnishedMessage f19126a;

    /* renamed from: b */
    final /* synthetic */ OnMessageReceiveTask f19127b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4591x(OnMessageReceiveTask wVar, UnvarnishedMessage cVar) {
        this.f19127b = wVar;
        this.f19126a = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        PushMessageCallback aVar = this.f19127b.f19096a;
        context = this.f19127b.f19297b;
        aVar.m5051a(context, this.f19126a);
    }
}
