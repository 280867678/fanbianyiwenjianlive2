package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import com.xiaomi.p442a.p443a.p444a.AbstractC16662c;

/* renamed from: com.xiaomi.mipush.sdk.bn */
/* loaded from: classes3.dex */
final class RunnableC16734bn implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f52566a;

    /* renamed from: b */
    final /* synthetic */ Intent f52567b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16734bn(Context context, Intent intent) {
        this.f52566a = context;
        this.f52567b = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f52566a.startService(this.f52567b);
        } catch (Exception e) {
            AbstractC16662c.m22023a(e.getMessage());
        }
    }
}
