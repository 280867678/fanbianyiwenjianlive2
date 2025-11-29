package com.vivo.push.p420c;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;
import java.util.List;

/* compiled from: OnSetTagsReceiveTask.java */
/* renamed from: com.vivo.push.c.b */
/* loaded from: classes2.dex */
final class RunnableC4583b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f19097a;

    /* renamed from: b */
    final /* synthetic */ List f19098b;

    /* renamed from: c */
    final /* synthetic */ List f19099c;

    /* renamed from: d */
    final /* synthetic */ String f19100d;

    /* renamed from: e */
    final /* synthetic */ OnSetTagsReceiveTask f19101e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4583b(OnSetTagsReceiveTask agVar, int i, List list, List list2, String str) {
        this.f19101e = agVar;
        this.f19097a = i;
        this.f19098b = list;
        this.f19099c = list2;
        this.f19100d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        PushMessageCallback aVar = this.f19101e.f19096a;
        context = this.f19101e.f19297b;
        aVar.m5053a(context, this.f19097a, this.f19098b, this.f19099c, this.f19100d);
    }
}
