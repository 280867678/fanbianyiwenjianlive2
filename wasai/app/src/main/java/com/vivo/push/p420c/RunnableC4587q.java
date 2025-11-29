package com.vivo.push.p420c;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;
import java.util.List;

/* compiled from: OnDelTagsReceiveTask.java */
/* renamed from: com.vivo.push.c.q */
/* loaded from: classes2.dex */
final class RunnableC4587q implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f19112a;

    /* renamed from: b */
    final /* synthetic */ List f19113b;

    /* renamed from: c */
    final /* synthetic */ List f19114c;

    /* renamed from: d */
    final /* synthetic */ String f19115d;

    /* renamed from: e */
    final /* synthetic */ OnDelTagsReceiveTask f19116e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4587q(OnDelTagsReceiveTask pVar, int i, List list, List list2, String str) {
        this.f19116e = pVar;
        this.f19112a = i;
        this.f19113b = list;
        this.f19114c = list2;
        this.f19115d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        PushMessageCallback aVar = this.f19116e.f19096a;
        context = this.f19116e.f19297b;
        aVar.m5047b(context, this.f19112a, this.f19113b, this.f19114c, this.f19115d);
    }
}
