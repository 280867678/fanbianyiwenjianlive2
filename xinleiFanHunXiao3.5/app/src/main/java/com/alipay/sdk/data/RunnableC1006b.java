package com.alipay.sdk.data;

import android.content.Context;
import com.alipay.sdk.packet.C1019b;
import com.alipay.sdk.packet.impl.C1024b;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1040c;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.data.b */
/* loaded from: classes.dex */
public class RunnableC1006b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C1031a f492a;

    /* renamed from: b */
    final /* synthetic */ Context f493b;

    /* renamed from: c */
    final /* synthetic */ C1004a f494c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1006b(C1004a aVar, C1031a aVar2, Context context) {
        this.f494c = aVar;
        this.f492a = aVar2;
        this.f493b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C1019b a = new C1024b().m2124a(this.f492a, this.f493b);
            if (a != null) {
                this.f494c.m2200b(a.m2138b());
                this.f494c.m2206a(C1031a.m2104a());
            }
        } catch (Throwable th) {
            C1040c.m2031a(th);
        }
    }
}
