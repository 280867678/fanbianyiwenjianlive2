package com.alipay.sdk.data;

import android.content.Context;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.c;

/* loaded from: classes2.dex */
public class b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ a f362a;

    /* renamed from: b */
    final /* synthetic */ Context f363b;
    final /* synthetic */ a c;

    public b(a aVar, a aVar2, Context context) {
        this.c = aVar;
        this.f362a = aVar2;
        this.f363b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.alipay.sdk.packet.b a2 = new com.alipay.sdk.packet.impl.b().a(this.f362a, this.f363b);
            if (a2 != null) {
                this.c.b(a2.b());
                this.c.a(a.a());
            }
        } catch (Throwable th) {
            c.a(th);
        }
    }
}
