package com.vivo.push.p420c;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.p419b.OnAppReceiveCommand;
import com.vivo.push.sdk.PushMessageCallback;

/* compiled from: OnBindAppReceiveTask.java */
/* renamed from: com.vivo.push.c.m */
/* loaded from: classes2.dex */
final class RunnableC4586m implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f19109a;

    /* renamed from: b */
    final /* synthetic */ OnAppReceiveCommand f19110b;

    /* renamed from: c */
    final /* synthetic */ OnBindAppReceiveTask f19111c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4586m(OnBindAppReceiveTask lVar, String str, OnAppReceiveCommand gVar) {
        this.f19111c = lVar;
        this.f19109a = str;
        this.f19110b = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Context context2;
        if (!TextUtils.isEmpty(this.f19109a)) {
            PushMessageCallback aVar = this.f19111c.f19096a;
            context2 = this.f19111c.f19297b;
            aVar.m5050a(context2, this.f19109a);
        }
        PushMessageCallback aVar2 = this.f19111c.f19096a;
        context = this.f19111c.f19297b;
        aVar2.m5048b(context, this.f19110b.m5373e(), this.f19110b.m5392a());
    }
}
