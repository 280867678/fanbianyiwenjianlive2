package com.alipay.sdk.data;

import android.content.Context;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b implements Runnable {
    final /* synthetic */ a a;
    final /* synthetic */ Context b;
    final /* synthetic */ a c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar, a aVar2, Context context) {
        this.c = aVar;
        this.a = aVar2;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.alipay.sdk.packet.b a = new com.alipay.sdk.packet.impl.b().a(this.a, this.b);
            if (a != null) {
                this.c.b(a.b());
                this.c.a(a.a());
            }
        } catch (Throwable th) {
            c.a(th);
        }
    }
}
