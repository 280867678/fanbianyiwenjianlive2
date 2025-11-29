package com.alipay.sdk.widget;

import com.alipay.sdk.util.C0986c;
import com.alipay.sdk.widget.C1001a;

/* access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.b */
public class RunnableC1003b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C1001a f1093a;

    RunnableC1003b(C1001a aVar) {
        this.f1093a = aVar;
    }

    public void run() {
        if (this.f1093a.f1087e == null) {
            C1001a aVar = this.f1093a;
            aVar.f1087e = new C1001a.AlertDialogC1002a(aVar.f1088f);
            this.f1093a.f1087e.setCancelable(this.f1093a.f1090k);
        }
        try {
            if (!this.f1093a.f1087e.isShowing()) {
                this.f1093a.f1087e.show();
                this.f1093a.f1091l.sendEmptyMessageDelayed(1, 15000);
            }
        } catch (Exception e) {
            C0986c.m1317a(e);
        }
    }
}
