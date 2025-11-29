package com.xiaomi.mipush.sdk;

import android.content.Context;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.bl */
/* loaded from: classes2.dex */
public final class RunnableC6260bl implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f23901a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6260bl(Context context) {
        this.f23901a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        MessageHandleService.m3068d(this.f23901a);
    }
}
