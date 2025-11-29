package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.mipush.sdk.ai */
/* loaded from: classes3.dex */
public final class RunnableC16699ai implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f52487a;

    /* renamed from: b */
    final /* synthetic */ Intent f52488b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16699ai(Context context, Intent intent) {
        this.f52487a = context;
        this.f52488b = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        PushMessageHandler.m21891b(this.f52487a, this.f52488b);
    }
}
