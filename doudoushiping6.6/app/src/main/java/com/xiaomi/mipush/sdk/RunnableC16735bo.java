package com.xiaomi.mipush.sdk;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.bo */
/* loaded from: classes3.dex */
public final class RunnableC16735bo implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f52568a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16735bo(Context context) {
        this.f52568a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        MessageHandleService.m21910d(this.f52568a);
    }
}
