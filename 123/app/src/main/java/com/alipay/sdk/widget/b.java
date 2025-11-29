package com.alipay.sdk.widget;

import android.os.Handler;
import com.alipay.sdk.util.c;
import com.alipay.sdk.widget.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class b implements Runnable {
    final /* synthetic */ a a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar) {
        this.a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.AlertDialogC0015a aVar;
        a.AlertDialogC0015a aVar2;
        a.AlertDialogC0015a aVar3;
        Handler handler;
        a.AlertDialogC0015a aVar4;
        boolean z;
        aVar = this.a.e;
        if (aVar == null) {
            a aVar5 = this.a;
            aVar5.e = new a.AlertDialogC0015a(aVar5.f);
            aVar4 = this.a.e;
            z = this.a.k;
            aVar4.setCancelable(z);
        }
        try {
            aVar2 = this.a.e;
            if (!aVar2.isShowing()) {
                aVar3 = this.a.e;
                aVar3.show();
                handler = this.a.l;
                handler.sendEmptyMessageDelayed(1, 15000L);
            }
        } catch (Exception e) {
            c.a(e);
        }
    }
}
