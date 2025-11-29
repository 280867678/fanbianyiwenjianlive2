package com.vivo.push.p420c;

import android.content.Context;
import com.vivo.push.sdk.PushMessageCallback;
import java.util.List;

/* compiled from: OnDelTagsReceiveTask.java */
/* renamed from: com.vivo.push.c.r */
/* loaded from: classes2.dex */
final class RunnableC4588r implements Runnable {

    /* renamed from: a */
    final /* synthetic */ int f19117a;

    /* renamed from: b */
    final /* synthetic */ List f19118b;

    /* renamed from: c */
    final /* synthetic */ List f19119c;

    /* renamed from: d */
    final /* synthetic */ String f19120d;

    /* renamed from: e */
    final /* synthetic */ OnDelTagsReceiveTask f19121e;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4588r(OnDelTagsReceiveTask pVar, int i, List list, List list2, String str) {
        this.f19121e = pVar;
        this.f19117a = i;
        this.f19118b = list;
        this.f19119c = list2;
        this.f19120d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        PushMessageCallback aVar = this.f19121e.f19096a;
        context = this.f19121e.f19297b;
        aVar.m5044d(context, this.f19117a, this.f19118b, this.f19119c, this.f19120d);
    }
}
