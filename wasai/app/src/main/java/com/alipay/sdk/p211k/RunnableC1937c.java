package com.alipay.sdk.p211k;

import android.os.Handler;
import com.alipay.sdk.p211k.C1934a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.k.c */
/* loaded from: classes.dex */
public final class RunnableC1937c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C1934a f8348a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1937c(C1934a aVar) {
        this.f8348a = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1934a.AlertDialogC1935a aVar;
        C1934a.AlertDialogC1935a aVar2;
        Handler handler;
        C1934a.AlertDialogC1935a aVar3;
        aVar = this.f8348a.f8339c;
        if (aVar != null) {
            aVar2 = this.f8348a.f8339c;
            if (aVar2.isShowing()) {
                try {
                    handler = this.f8348a.f8345i;
                    handler.removeMessages(1);
                    aVar3 = this.f8348a.f8339c;
                    aVar3.dismiss();
                } catch (Exception unused) {
                }
            }
        }
    }
}
