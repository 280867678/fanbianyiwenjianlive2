package com.alipay.sdk.widget;

import android.os.Handler;
import com.alipay.sdk.widget.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class c implements Runnable {
    final /* synthetic */ a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public c(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.AlertDialogC0015a aVar;
        a.AlertDialogC0015a aVar2;
        Handler handler;
        a.AlertDialogC0015a aVar3;
        aVar = this.a.e;
        if (aVar != null) {
            aVar2 = this.a.e;
            if (aVar2.isShowing()) {
                try {
                    handler = this.a.l;
                    handler.removeMessages(1);
                    aVar3 = this.a.e;
                    aVar3.dismiss();
                } catch (Exception e) {
                    com.alipay.sdk.util.c.a(e);
                }
            }
        }
    }
}
