package com.alipay.sdk.widget;

import android.os.Handler;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.widget.C1055a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.c */
/* loaded from: classes.dex */
public class RunnableC1058c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C1055a f687a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1058c(C1055a aVar) {
        this.f687a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1055a.AlertDialogC1056a aVar;
        C1055a.AlertDialogC1056a aVar2;
        Handler handler;
        C1055a.AlertDialogC1056a aVar3;
        aVar = this.f687a.f677e;
        if (aVar != null) {
            aVar2 = this.f687a.f677e;
            if (aVar2.isShowing()) {
                try {
                    handler = this.f687a.f684l;
                    handler.removeMessages(1);
                    aVar3 = this.f687a.f677e;
                    aVar3.dismiss();
                } catch (Exception e) {
                    C1040c.m2158a(e);
                }
            }
        }
    }
}
