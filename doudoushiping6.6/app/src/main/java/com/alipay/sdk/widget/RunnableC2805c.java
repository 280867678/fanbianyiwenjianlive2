package com.alipay.sdk.widget;

import android.os.Handler;
import com.alipay.sdk.util.C2788e;
import com.alipay.sdk.widget.C2802a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.c */
/* loaded from: classes2.dex */
public class RunnableC2805c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C2802a f5802a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2805c(C2802a aVar) {
        this.f5802a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        C2802a.AlertDialogC2803a aVar;
        C2802a.AlertDialogC2803a aVar2;
        Handler handler;
        C2802a.AlertDialogC2803a aVar3;
        aVar = this.f5802a.f5792e;
        if (aVar != null) {
            aVar2 = this.f5802a.f5792e;
            if (aVar2.isShowing()) {
                try {
                    handler = this.f5802a.f5799l;
                    handler.removeMessages(1);
                    aVar3 = this.f5802a.f5792e;
                    aVar3.dismiss();
                } catch (Exception e) {
                    C2788e.m66577a(e);
                }
            }
        }
    }
}
