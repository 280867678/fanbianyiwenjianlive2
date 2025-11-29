package com.alipay.sdk.p211k;

import android.os.Handler;
import com.alipay.sdk.p211k.C1934a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.k.b */
/* loaded from: classes.dex */
public final class RunnableC1936b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C1934a f8347a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1936b(C1934a aVar) {
        this.f8347a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1934a.AlertDialogC1935a aVar;
        C1934a.AlertDialogC1935a aVar2;
        C1934a.AlertDialogC1935a aVar3;
        Handler handler;
        C1934a.AlertDialogC1935a aVar4;
        boolean z;
        aVar = this.f8347a.f8339c;
        if (aVar == null) {
            C1934a aVar5 = this.f8347a;
            aVar5.f8339c = new C1934a.AlertDialogC1935a(aVar5.f8340d);
            aVar4 = this.f8347a.f8339c;
            z = this.f8347a.f8338b;
            aVar4.setCancelable(z);
        }
        try {
            aVar2 = this.f8347a.f8339c;
            if (!aVar2.isShowing()) {
                aVar3 = this.f8347a.f8339c;
                aVar3.show();
                handler = this.f8347a.f8345i;
                handler.sendEmptyMessageDelayed(1, 15000L);
            }
        } catch (Exception unused) {
        }
    }
}
