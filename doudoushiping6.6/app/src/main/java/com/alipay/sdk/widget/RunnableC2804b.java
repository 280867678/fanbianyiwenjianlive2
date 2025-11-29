package com.alipay.sdk.widget;

import android.os.Handler;
import com.alipay.sdk.util.C2788e;
import com.alipay.sdk.widget.C2802a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.b */
/* loaded from: classes2.dex */
public class RunnableC2804b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C2802a f5801a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2804b(C2802a aVar) {
        this.f5801a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        C2802a.AlertDialogC2803a aVar;
        C2802a.AlertDialogC2803a aVar2;
        C2802a.AlertDialogC2803a aVar3;
        Handler handler;
        C2802a.AlertDialogC2803a aVar4;
        boolean z;
        aVar = this.f5801a.f5792e;
        if (aVar == null) {
            C2802a aVar5 = this.f5801a;
            aVar5.f5792e = new C2802a.AlertDialogC2803a(aVar5.f5793f);
            aVar4 = this.f5801a.f5792e;
            z = this.f5801a.f5798k;
            aVar4.setCancelable(z);
        }
        try {
            aVar2 = this.f5801a.f5792e;
            if (!aVar2.isShowing()) {
                aVar3 = this.f5801a.f5792e;
                aVar3.show();
                handler = this.f5801a.f5799l;
                handler.sendEmptyMessageDelayed(1, 15000L);
            }
        } catch (Exception e) {
            C2788e.m66577a(e);
        }
    }
}
