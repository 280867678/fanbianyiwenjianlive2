package com.alipay.sdk.widget;

import android.os.Handler;
import com.alipay.sdk.util.c;
import com.alipay.sdk.widget.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ a f412a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(a aVar) {
        this.f412a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        a.AlertDialogC0013a aVar;
        a.AlertDialogC0013a aVar2;
        a.AlertDialogC0013a aVar3;
        Handler handler;
        a.AlertDialogC0013a aVar4;
        boolean z;
        aVar = this.f412a.e;
        if (aVar == null) {
            a aVar5 = this.f412a;
            aVar5.e = new a.AlertDialogC0013a(aVar5.f);
            aVar4 = this.f412a.e;
            z = this.f412a.k;
            aVar4.setCancelable(z);
        }
        try {
            aVar2 = this.f412a.e;
            if (!aVar2.isShowing()) {
                aVar3 = this.f412a.e;
                aVar3.show();
                handler = this.f412a.l;
                handler.sendEmptyMessageDelayed(1, 15000L);
            }
        } catch (Exception e) {
            c.a(e);
        }
    }
}
