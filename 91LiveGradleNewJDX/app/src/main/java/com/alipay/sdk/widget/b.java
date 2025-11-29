package com.alipay.sdk.widget;

import android.os.Handler;
import com.alipay.sdk.util.c;
import com.alipay.sdk.widget.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ a f396a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar) {
        this.f396a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.AlertDialogC0012a aVar;
        a.AlertDialogC0012a aVar2;
        a.AlertDialogC0012a aVar3;
        Handler handler;
        a.AlertDialogC0012a aVar4;
        boolean z;
        aVar = this.f396a.e;
        if (aVar == null) {
            a aVar5 = this.f396a;
            aVar5.e = new a.AlertDialogC0012a(aVar5.f);
            aVar4 = this.f396a.e;
            z = this.f396a.k;
            aVar4.setCancelable(z);
        }
        try {
            aVar2 = this.f396a.e;
            if (!aVar2.isShowing()) {
                aVar3 = this.f396a.e;
                aVar3.show();
                handler = this.f396a.l;
                handler.sendEmptyMessageDelayed(1, 15000L);
            }
        } catch (Exception e) {
            c.a(e);
        }
    }
}
