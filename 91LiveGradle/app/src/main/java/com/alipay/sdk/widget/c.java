package com.alipay.sdk.widget;

import android.os.Handler;
import com.alipay.sdk.widget.a;

/* loaded from: classes2.dex */
public class c implements Runnable {

    /* renamed from: a */
    final /* synthetic */ a f397a;

    public c(a aVar) {
        this.f397a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.AlertDialogC0012a aVar;
        a.AlertDialogC0012a aVar2;
        Handler handler;
        a.AlertDialogC0012a aVar3;
        aVar = this.f397a.e;
        if (aVar != null) {
            aVar2 = this.f397a.e;
            if (aVar2.isShowing()) {
                try {
                    handler = this.f397a.l;
                    handler.removeMessages(1);
                    aVar3 = this.f397a.e;
                    aVar3.dismiss();
                } catch (Exception e) {
                    com.alipay.sdk.util.c.a(e);
                }
            }
        }
    }
}
