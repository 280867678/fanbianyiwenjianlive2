package com.tencent.wxop.stat;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.tencent.wxop.stat.o */
/* loaded from: classes5.dex */
public final class RunnableC13433o implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f46989a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC13433o(Context context) {
        this.f46989a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatServiceImpl.flushDataToDB(this.f46989a);
    }
}
