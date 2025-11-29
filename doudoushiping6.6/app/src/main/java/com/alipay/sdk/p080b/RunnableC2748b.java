package com.alipay.sdk.p080b;

import android.content.Context;
import com.alipay.sdk.p084f.C2769b;
import com.alipay.sdk.p084f.p085a.C2764b;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2788e;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.b.b */
/* loaded from: classes2.dex */
public class RunnableC2748b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C2773a f5602a;

    /* renamed from: b */
    final /* synthetic */ Context f5603b;

    /* renamed from: c */
    final /* synthetic */ C2746a f5604c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2748b(C2746a aVar, C2773a aVar2, Context context) {
        this.f5604c = aVar;
        this.f5602a = aVar2;
        this.f5603b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C2769b a = new C2764b().m66690a(this.f5602a, this.f5603b);
            if (a != null) {
                this.f5604c.m66770b(a.m66705b());
                this.f5604c.m66776a(C2773a.m66679a());
            }
        } catch (Throwable th) {
            C2788e.m66577a(th);
        }
    }
}
