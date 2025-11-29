package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import com.xiaomi.p446a.p447a.p448a.AbstractC6188c;

/* renamed from: com.xiaomi.mipush.sdk.bk */
/* loaded from: classes2.dex */
final class RunnableC6259bk implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f23899a;

    /* renamed from: b */
    final /* synthetic */ Intent f23900b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6259bk(Context context, Intent intent) {
        this.f23899a = context;
        this.f23900b = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f23899a.startService(this.f23900b);
        } catch (Exception e) {
            AbstractC6188c.m3173a(e.getMessage());
        }
    }
}
