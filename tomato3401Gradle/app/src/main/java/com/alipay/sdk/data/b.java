package com.alipay.sdk.data;

import android.content.Context;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ a f378a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Context f379b;
    final /* synthetic */ a c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar, a aVar2, Context context) {
        this.c = aVar;
        this.f378a = aVar2;
        this.f379b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            com.alipay.sdk.packet.b a2 = new com.alipay.sdk.packet.impl.b().a(this.f378a, this.f379b);
            if (a2 != null) {
                this.c.b(a2.b());
                this.c.a(a.a());
            }
        } catch (Throwable th) {
            c.a(th);
        }
    }
}
