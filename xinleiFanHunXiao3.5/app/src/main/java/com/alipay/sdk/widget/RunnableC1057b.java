package com.alipay.sdk.widget;

import android.os.Handler;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.widget.C1055a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.widget.b */
/* loaded from: classes.dex */
public class RunnableC1057b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C1055a f686a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1057b(C1055a aVar) {
        this.f686a = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        C1055a.AlertDialogC1056a aVar;
        C1055a.AlertDialogC1056a aVar2;
        C1055a.AlertDialogC1056a aVar3;
        Handler handler;
        C1055a.AlertDialogC1056a aVar4;
        boolean z;
        aVar = this.f686a.f677e;
        if (aVar == null) {
            C1055a aVar5 = this.f686a;
            aVar5.f677e = new C1055a.AlertDialogC1056a(aVar5.f678f);
            aVar4 = this.f686a.f677e;
            z = this.f686a.f683k;
            aVar4.setCancelable(z);
        }
        try {
            aVar2 = this.f686a.f677e;
            if (!aVar2.isShowing()) {
                aVar3 = this.f686a.f677e;
                aVar3.show();
                handler = this.f686a.f684l;
                handler.sendEmptyMessageDelayed(1, 15000L);
            }
        } catch (Exception e) {
            C1040c.m2031a(e);
        }
    }
}
