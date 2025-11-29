package com.vivo.push.p420c;

import android.content.Context;
import com.vivo.push.p419b.OnListTagReceiveCommand;
import com.vivo.push.sdk.PushMessageCallback;

/* compiled from: OnListTagReceiveTask.java */
/* renamed from: com.vivo.push.c.t */
/* loaded from: classes2.dex */
final class RunnableC4589t implements Runnable {

    /* renamed from: a */
    final /* synthetic */ OnListTagReceiveCommand f19122a;

    /* renamed from: b */
    final /* synthetic */ OnListTagReceiveTask f19123b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4589t(OnListTagReceiveTask sVar, OnListTagReceiveCommand iVar) {
        this.f19123b = sVar;
        this.f19122a = iVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        PushMessageCallback aVar = this.f19123b.f19096a;
        context = this.f19123b.f19297b;
        aVar.m5054a(context, this.f19122a.m5373e(), this.f19122a.m5388a(), this.f19122a.m5374d());
    }
}
