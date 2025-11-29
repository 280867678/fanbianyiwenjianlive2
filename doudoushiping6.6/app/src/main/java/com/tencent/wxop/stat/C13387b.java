package com.tencent.wxop.stat;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.wxop.stat.common.C13397e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.b */
/* loaded from: classes5.dex */
public class C13387b extends BroadcastReceiver {

    /* renamed from: a */
    final /* synthetic */ C13360a f46831a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C13387b(C13360a aVar) {
        this.f46831a = aVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        C13397e eVar;
        C13397e eVar2;
        eVar = this.f46831a.f46752e;
        if (eVar != null) {
            eVar2 = this.f46831a.f46752e;
            eVar2.m26273a(new RunnableC13392c(this));
        }
    }
}
