package com.vivo.push.p420c;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;
import java.util.List;

/* compiled from: OnSetTagsReceiveTask.java */
/* renamed from: com.vivo.push.c.c */
/* loaded from: classes2.dex */
final class RunnableC4584c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f19102a;

    /* renamed from: b */
    final /* synthetic */ List f19103b;

    /* renamed from: c */
    final /* synthetic */ List f19104c;

    /* renamed from: d */
    final /* synthetic */ String f19105d;

    /* renamed from: e */
    final /* synthetic */ OnSetTagsReceiveTask f19106e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4584c(OnSetTagsReceiveTask agVar, int i, List list, List list2, String str) {
        this.f19106e = agVar;
        this.f19102a = i;
        this.f19103b = list;
        this.f19104c = list2;
        this.f19105d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        PushMessageCallback aVar = this.f19106e.f19096a;
        context = this.f19106e.f19297b;
        aVar.m5045c(context, this.f19102a, this.f19103b, this.f19104c, this.f19105d);
    }
}
