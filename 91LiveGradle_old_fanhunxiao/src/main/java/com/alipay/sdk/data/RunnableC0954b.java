package com.alipay.sdk.data;

import android.content.Context;
import com.alipay.sdk.packet.C0967b;
import com.alipay.sdk.packet.impl.C0972b;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.util.C0986c;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.data.b */
public class RunnableC0954b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C0978a f989a;

    /* renamed from: b */
    final /* synthetic */ Context f990b;

    /* renamed from: c */
    final /* synthetic */ C0952a f991c;

    RunnableC0954b(C0952a aVar, C0978a aVar2, Context context) {
        this.f991c = aVar;
        this.f989a = aVar2;
        this.f990b = context;
    }

    public void run() {
        try {
            C0967b a = new C0972b().mo12699a(this.f989a, this.f990b);
            if (a != null) {
                this.f991c.m1148b(a.mo12692b());
                this.f991c.m1145a((C0952a) C0978a.m1258a());
            }
        } catch (Throwable th) {
            C0986c.m1317a(th);
        }
    }
}
