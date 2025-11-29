package com.vivo.push.p420c;

import android.content.Context;
import com.vivo.push.p419b.OnAppReceiveCommand;
import com.vivo.push.sdk.PushMessageCallback;

/* compiled from: OnUnBindAppReceiveTask.java */
/* renamed from: com.vivo.push.c.e */
/* loaded from: classes2.dex */
final class RunnableC4585e implements Runnable {

    /* renamed from: a */
    final /* synthetic */ OnAppReceiveCommand f19107a;

    /* renamed from: b */
    final /* synthetic */ OnUnBindAppReceiveTask f19108b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4585e(OnUnBindAppReceiveTask dVar, OnAppReceiveCommand gVar) {
        this.f19108b = dVar;
        this.f19107a = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        PushMessageCallback aVar = this.f19108b.f19096a;
        context = this.f19108b.f19297b;
        aVar.m5046c(context, this.f19107a.m5373e(), this.f19107a.m5392a());
    }
}
