package com.vivo.push;

import android.content.Context;
import android.text.TextUtils;
import com.vivo.push.p424g.C4596ad;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PushClientManager.java */
/* renamed from: com.vivo.push.i */
/* loaded from: classes2.dex */
public final class RunnableC4600i implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f19294a;

    /* renamed from: b */
    final /* synthetic */ PushClientManager f19295b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC4600i(PushClientManager hVar, String str) {
        this.f19295b = hVar;
        this.f19294a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Context context;
        Context context2;
        Context context3;
        context = this.f19295b.f19279h;
        if (context != null && !TextUtils.isEmpty(this.f19294a)) {
            context2 = this.f19295b.f19279h;
            context3 = this.f19295b.f19279h;
            if (C4596ad.m5214a(context2, context3.getPackageName(), this.f19294a)) {
                this.f19295b.m5080g();
            }
        }
    }
}
